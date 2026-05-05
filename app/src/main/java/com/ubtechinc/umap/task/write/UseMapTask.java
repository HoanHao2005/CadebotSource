package com.ubtechinc.umap.task.write;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ubtechinc.coreservice.robotcontrol.message.ExtraParams;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.callback.IUMapProgressCallback;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.MapInfo;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.request.ReadRequest;
import com.ubtechinc.umap.request.UpgradeSingleRequest;
import com.ubtechinc.umap.request.UploadRequest;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import com.ubtechinc.umap.task.read.MapReadTask;
import com.ubtechinc.umap.task.upgrade.UpgradeMapFileTask;
import com.ubtechinc.umap.task.upload.UMapUploadTask;
import com.ubtechinc.umap.utils.MapFileUtils;
import com.ubtechinc.umap.utils.Md5Utils;
import com.ubtechinc.umap.utils.UMapCodeUtils;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class UseMapTask extends BaseUMapTask<WriteRequest, BaseResponse<WriteRequest, Boolean>> {
    boolean asyncTaskSuccess;
    String currRequestSetMapId;
    String currentUseMapId;
    CodeException exception;
    String[] mapList;
    String remoteMapMd5;
    final String TAG = "UseMapTask";
    Gson gson = new Gson();
    Object lock = new Object();
    int currRequestSetMapIdOwnerId = -1;

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 7;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public boolean cancel() {
        super.cancel();
        return true;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    public BaseResponse<WriteRequest, Boolean> run() throws Throwable {
        if (!isCanceled()) {
            setState(1);
            BaseResponse<WriteRequest, Boolean> response = new BaseResponse<>();
            response.setOriginRequest((WriteRequest) this.request);
            UMapManager.getInstance().getContext();
            String mapId = ((WriteRequest) this.request).getMapId();
            this.currRequestSetMapId = mapId;
            this.currRequestSetMapIdOwnerId = -1;
            LogUtils.d(UMapConst.TAG, " UseMapTask run mapIds: " + mapId);
            if (TextUtils.isEmpty(mapId)) {
                response.setCode(UMapCode.ERR_PARAM);
                LogUtils.d(UMapConst.TAG, " UseMapTask run mapIds is null or empty");
                return response;
            }
            double targetUseMapSize = calcMapSize(mapId, true, response);
            LogUtils.d(UMapConst.TAG, " UseMapTask 目标地图大小: " + targetUseMapSize + " 平方");
            if (targetUseMapSize <= 0.0d || !response.isSuccess()) {
                LogUtils.d(UMapConst.TAG, " UseMapTask calc map size fail and set map direct");
                response.setCode(0);
                return setUseMap(mapId, 300000, false, response);
            }
            int setMapTimeout = calcSetMapTimeout(targetUseMapSize);
            if (targetUseMapSize < 10000.0d) {
                LogUtils.d(UMapConst.TAG, " UseMapTask target  map size < SUPPORT_MAX_SIZE and set map direct");
                return setUseMap(mapId, setMapTimeout, false, response);
            }
            LogUtils.d(UMapConst.TAG, " UseMapTask target  map size >= SUPPORT_MAX_SIZE and compare current map size");
            this.currentUseMapId = null;
            BaseResponse<WriteRequest, Boolean> response2 = getCurrentUseMap(response);
            if (response2 == null || !response2.isSuccess()) {
                LogUtils.d(UMapConst.TAG, " UseMapTask get current set map fail, and set map direct");
                response2.setCode(0);
                return setUseMap(mapId, setMapTimeout, false, response2);
            }
            if (TextUtils.isEmpty(this.currentUseMapId)) {
                LogUtils.d(UMapConst.TAG, " UseMapTask currentUseMapId is empty, and set map direct");
                return setUseMap(mapId, setMapTimeout, false, response2);
            }
            if (!TextUtils.equals(this.currentUseMapId, mapId)) {
                double currentUseMapSize = calcMapSize(this.currentUseMapId, false, response2);
                LogUtils.d(UMapConst.TAG, " UseMapTask 当前设置地图大小: " + currentUseMapSize + " 平方");
                if (currentUseMapSize < 10000.0d) {
                    LogUtils.d(UMapConst.TAG, " UseMapTask current set  map size < SUPPORT_MAX_SIZE and set map direct");
                    response2.setCode(0);
                    return setUseMap(mapId, setMapTimeout, false, response2);
                }
                LogUtils.d(UMapConst.TAG, " UseMapTask target  map size >= SUPPORT_MAX_SIZE and current map size >= SUPPORT_MAX_SIZE, then compare current map size");
                if (!checkRobotHasSmallMap()) {
                    LogUtils.d(UMapConst.TAG, " UseMapTask checkRobotHasMap fail or not exists small map");
                    response2 = uploadSmallMap(response2);
                    if (response2 == null || !response2.isSuccess()) {
                        LogUtils.d(UMapConst.TAG, " UseMapTask upload small map fail, and set map direct");
                        response2.setCode(0);
                        return setUseMap(mapId, setMapTimeout, false, response2);
                    }
                    LogUtils.d(UMapConst.TAG, " UseMapTask upload small map success, and set small map");
                } else {
                    LogUtils.d(UMapConst.TAG, " UseMapTask checkRobotHasMap true or exists small map");
                }
                BaseResponse<WriteRequest, Boolean> response3 = setUseMap(UMapConst.SMALL_MAP_ID, UMapConst.Timeout.GET_MAP, false, response2);
                int newTimeout = (response3 == null || !response3.isSuccess()) ? UMapConst.Timeout.SET_MAX_MAP : setMapTimeout;
                response3.setCode(0);
                BaseResponse<WriteRequest, Boolean> response4 = setUseMap(mapId, newTimeout, false, response3);
                if (response4 != null && response4.isSuccess()) {
                    response4.setData(true);
                }
                return response4;
            }
            LogUtils.d(UMapConst.TAG, " UseMapTask currentUseMapId == targetMapId, and return true");
            response2.setCode(0);
            response2.setData(true);
            return response2;
        }
        LogUtils.d(UMapConst.TAG, " UseMapTask run task canceled");
        return null;
    }

    private BaseResponse<WriteRequest, Boolean> getCurrentUseMap(BaseResponse<WriteRequest, Boolean> response) {
        this.asyncTaskSuccess = false;
        ExtraParams extraParams = new ExtraParams().conflictStategy(1).fixConflictTimeout(-2L).ignoreConflictFail(false);
        MapService.INSTANCE.get().getMap(extraParams).timeout(30000L).done(new DoneCallback() { // from class: com.ubtechinc.umap.task.write.UseMapTask$$ExternalSyntheticLambda2
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m168x94a903cb((String) obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.umap.task.write.UseMapTask$$ExternalSyntheticLambda3
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                this.f$0.m169x9c0e38ea((CodeException) obj);
            }
        }).start();
        synchronized (this.lock) {
            try {
                try {
                    this.lock.wait(30000L);
                    if (!this.asyncTaskSuccess) {
                        LogUtils.d(UMapConst.TAG, " UseMapTask getCurrentUseMap get current map fail 2222");
                        return response;
                    }
                    LogUtils.d(UMapConst.TAG, " UseMapTask getCurrentUseMap get current map  success 2222");
                    return response;
                } catch (InterruptedException e) {
                    LogUtils.d(UMapConst.TAG, " UseMapTask getCurrentUseMap wait InterruptedException: " + e.getMessage());
                    return response;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: lambda$getCurrentUseMap$0$com-ubtechinc-umap-task-write-UseMapTask, reason: not valid java name */
    /* synthetic */ void m168x94a903cb(String result) {
        LogUtils.d(UMapConst.TAG, " UseMapTask getCurrentUseMap currUseMap: " + result);
        synchronized (this.lock) {
            this.currentUseMapId = result;
            this.asyncTaskSuccess = true;
            this.lock.notifyAll();
        }
    }

    /* JADX INFO: renamed from: lambda$getCurrentUseMap$1$com-ubtechinc-umap-task-write-UseMapTask, reason: not valid java name */
    /* synthetic */ void m169x9c0e38ea(CodeException throwable) {
        LogUtils.d(UMapConst.TAG, " UseMapTask getCurrentUseMap fail: " + throwable.getMessage());
        synchronized (this.lock) {
            this.currentUseMapId = null;
            this.asyncTaskSuccess = false;
            this.exception = throwable;
            this.lock.notifyAll();
        }
    }

    private double calcMapSize(String mapId, boolean needUpateResponse, BaseResponse<WriteRequest, Boolean> response) throws Throwable {
        ReadRequest readRequest = new ReadRequest.Builder().setMapId(mapId).setReadType(1).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        MapReadTask readTask = new MapReadTask();
        readTask.setRequest(readRequest);
        BaseResponse<ReadRequest, MapInfo> readResponse = readTask.run();
        MapInfo mapInfo = (readResponse == null || !readResponse.isSuccess()) ? null : readResponse.getData();
        if (mapInfo == null) {
            if (needUpateResponse) {
                if (readResponse != null) {
                    response.setCode(readResponse.getCode());
                    response.setMessage(readResponse.getMessage());
                    response.setOriginCode(readResponse.getOriginCode());
                    response.setOriginErrMsg(readResponse.getOriginErrMsg());
                } else {
                    response.setCode(1005);
                }
            }
            LogUtils.d(UMapConst.TAG, " UseMapTask run read fail");
            return -1.0d;
        }
        double resolution = mapInfo.getResolution();
        if (resolution == 0.0d) {
            resolution = 0.05d;
        }
        double mapSize = ((double) mapInfo.getWidth()) * resolution * ((double) mapInfo.getHeight()) * resolution;
        this.currRequestSetMapIdOwnerId = mapInfo.getOwnerId();
        return mapSize;
    }

    private boolean checkRobotHasSmallMap() {
        int i = 0;
        ExtraParams extraParams = new ExtraParams().conflictStategy(1).fixConflictTimeout(-2L).ignoreConflictFail(false);
        this.asyncTaskSuccess = false;
        MapService.INSTANCE.get().getMapList(extraParams).timeout(MapConst.RELOCATE_TIMEOUT).done(new DoneCallback() { // from class: com.ubtechinc.umap.task.write.UseMapTask$$ExternalSyntheticLambda4
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m166x26c2bd0e((String[]) obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.umap.task.write.UseMapTask$$ExternalSyntheticLambda5
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                this.f$0.m167x2e27f22d((CodeException) obj);
            }
        }).start();
        synchronized (this.lock) {
            System.currentTimeMillis();
            try {
                this.lock.wait(MapConst.RELOCATE_TIMEOUT);
                if (!this.asyncTaskSuccess) {
                    LogUtils.d(UMapConst.TAG, " UseMapTask checkRobotHasSmallMap run async fail 2222");
                    return false;
                }
                LogUtils.d(UMapConst.TAG, " UseMapTask checkRobotHasSmallMap run run success 2222");
                String[] strArr = this.mapList;
                if (strArr != null && strArr.length >= 1) {
                    boolean hasSmallMap = false;
                    int length = strArr.length;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        String item = strArr[i];
                        if (!UMapConst.SMALL_MAP_ID.equals(item)) {
                            i++;
                        } else {
                            hasSmallMap = true;
                            break;
                        }
                    }
                    return hasSmallMap;
                }
                return false;
            } catch (InterruptedException e) {
                LogUtils.d(UMapConst.TAG, " UseMapTask run wait InterruptedException: " + e.getMessage());
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: lambda$checkRobotHasSmallMap$2$com-ubtechinc-umap-task-write-UseMapTask, reason: not valid java name */
    /* synthetic */ void m166x26c2bd0e(String[] result) {
        synchronized (this.lock) {
            this.mapList = result;
            this.asyncTaskSuccess = true;
            this.lock.notifyAll();
        }
    }

    /* JADX INFO: renamed from: lambda$checkRobotHasSmallMap$3$com-ubtechinc-umap-task-write-UseMapTask, reason: not valid java name */
    /* synthetic */ void m167x2e27f22d(CodeException throwable) {
        synchronized (this.lock) {
            this.asyncTaskSuccess = false;
            this.exception = throwable;
            this.lock.notifyAll();
        }
    }

    private BaseResponse<WriteRequest, Boolean> uploadSmallMap(BaseResponse<WriteRequest, Boolean> response) {
        Context context = UMapManager.getInstance().getContext();
        File mapsFolder = MapFileUtils.getMapsDir(context);
        String smallMapZipFileName = MapFileUtils.getMapZipFileName(UMapConst.SMALL_MAP_ID);
        File smallMapFile = new File(mapsFolder, smallMapZipFileName);
        if (!smallMapFile.exists()) {
            LogUtils.d(UMapConst.TAG, " UseMapTask uploadSmallMap smallMapZipFile not in maps folder, and then copy from asset");
            if (!MapFileUtils.copyAssets(context, UMapConst.SMALL_MAP_ID, smallMapZipFileName, MapFileUtils.getMapsDir(context))) {
                LogUtils.d(UMapConst.TAG, " UseMapTask uploadSmallMap copyAssets small map file fail");
                response.setCode(1003);
                return response;
            }
            LogUtils.d(UMapConst.TAG, " UseMapTask uploadSmallMap copyAssets small map file success");
            smallMapFile = new File(mapsFolder, smallMapZipFileName);
        } else {
            LogUtils.d(UMapConst.TAG, " UseMapTask uploadSmallMap smallMapZipFile in maps folder");
        }
        if (!smallMapFile.exists()) {
            LogUtils.d(UMapConst.TAG, " UseMapTask uploadSmallMap smallMapZipFile not in maps folder");
            response.setCode(1003);
            return response;
        }
        return uploadMap(UMapConst.SMALL_MAP_ID, response);
    }

    private BaseResponse<WriteRequest, Boolean> setUseMap(String mapId, int timeout, boolean enableUpgrade, BaseResponse<WriteRequest, Boolean> response) throws InterruptedException {
        if (enableUpgrade) {
            UpgradeMapFileTask upgradeMapFileTask = new UpgradeMapFileTask();
            UpgradeSingleRequest upgradeRequest = new UpgradeSingleRequest.Builder().setMapId(mapId).setReadMd5(((WriteRequest) this.request).isReadMd5()).setTimeout(180000L).setRetryTimes(3).setAutoUploadToRobot(true).build();
            upgradeMapFileTask.setRequest(upgradeRequest);
            BaseResponse<UpgradeSingleRequest, MapFileData> upgradeResponse = upgradeMapFileTask.run();
            if (!upgradeResponse.isSuccess()) {
                response.setCode(4000);
                LogUtils.d(UMapConst.TAG, " UseMapTask setUseMap fail： upgrade fail");
                return response;
            }
            response.setHadAutoUpgraded(upgradeResponse.isHadAutoUpgraded());
            response.setMapZipMd5(upgradeResponse.getMapZipMd5());
            LogUtils.d(UMapConst.TAG, " UseMapTask setUseMap upgrade success");
        } else {
            LogUtils.d(UMapConst.TAG, " UseMapTask setUseMap not need upgrade");
        }
        if (TextUtils.equals(mapId, this.currRequestSetMapId)) {
            response = checkMapMd5AndAutoUploadWhileMd5NotEqual(mapId, timeout, response);
            if (!response.isSuccess()) {
                LogUtils.d(UMapConst.TAG, " UseMapTask setUseMap checkMapMd5AndAutoUploadWhileMd5NotEqual is not ok");
                return response;
            }
            LogUtils.d(UMapConst.TAG, " UseMapTask setUseMap checkMapMd5AndAutoUploadWhileMd5NotEqual is ok");
        }
        if (timeout <= 0) {
            timeout = 300000;
        }
        this.asyncTaskSuccess = false;
        ExtraParams extraParams = new ExtraParams().conflictStategy(2).fixConflictTimeout(-2L).ignoreConflictFail(false);
        MapService.INSTANCE.get().setMap(mapId, extraParams).timeout(timeout).done(new DoneCallback() { // from class: com.ubtechinc.umap.task.write.UseMapTask$$ExternalSyntheticLambda6
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m170lambda$setUseMap$4$comubtechincumaptaskwriteUseMapTask((Integer) obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.umap.task.write.UseMapTask$$ExternalSyntheticLambda7
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                this.f$0.m171lambda$setUseMap$5$comubtechincumaptaskwriteUseMapTask((CodeException) obj);
            }
        }).start();
        LogUtils.d(UMapConst.TAG, "UseMapTask setUseMap asyncTaskSuccess: " + this.asyncTaskSuccess + "; mapId: " + mapId);
        synchronized (this.lock) {
            long startWaitTime = System.currentTimeMillis();
            try {
                this.lock.wait(timeout);
                if (System.currentTimeMillis() - startWaitTime >= timeout) {
                    response.setCode(4);
                    LogUtils.d(UMapConst.TAG, " UseMapTask run async set map timeout");
                    return response;
                }
                if (!this.asyncTaskSuccess) {
                    LogUtils.d(UMapConst.TAG, " UseMapTask run set map fail 2222");
                    response.setCode(5000);
                    UMapCodeUtils.convertCodeByTcp(response, this.exception);
                    return response;
                }
                LogUtils.d(UMapConst.TAG, " UseMapTask run set map success 2222");
                if (mapId != UMapConst.SMALL_MAP_ID) {
                    response.setData(true);
                    if (response.isSuccess()) {
                        UMapManager.getInstance().getMapOperateObserver().m152x874ffa2(mapId, ((WriteRequest) this.request).isByRemoteClient());
                    }
                }
                return response;
            } catch (InterruptedException e) {
                LogUtils.d(UMapConst.TAG, " UseMapTask run wait InterruptedException: " + e.getMessage());
                response.setCode(5000);
                return response;
            }
        }
    }

    /* JADX INFO: renamed from: lambda$setUseMap$4$com-ubtechinc-umap-task-write-UseMapTask, reason: not valid java name */
    /* synthetic */ void m170lambda$setUseMap$4$comubtechincumaptaskwriteUseMapTask(Integer result) {
        synchronized (this.lock) {
            this.asyncTaskSuccess = true;
            this.lock.notifyAll();
        }
    }

    /* JADX INFO: renamed from: lambda$setUseMap$5$com-ubtechinc-umap-task-write-UseMapTask, reason: not valid java name */
    /* synthetic */ void m171lambda$setUseMap$5$comubtechincumaptaskwriteUseMapTask(CodeException throwable) {
        synchronized (this.lock) {
            this.asyncTaskSuccess = false;
            this.exception = throwable;
            this.lock.notifyAll();
        }
    }

    private BaseResponse<WriteRequest, Boolean> checkMapMd5AndAutoUploadWhileMd5NotEqual(String mapId, long timeout, BaseResponse<WriteRequest, Boolean> response) throws InterruptedException {
        long timeout2;
        LogUtils.d(UMapConst.TAG, "UseMapTask setUseMap checkMapMd5AndAutoUploadWhileMd5NotEqual 000 mapId: " + mapId);
        File mapsFolder = MapFileUtils.getMapsDir(UMapManager.getInstance().getContext());
        if (mapsFolder == null || !mapsFolder.exists()) {
            return response;
        }
        File mapFolder = new File(mapsFolder, mapId);
        if (!mapFolder.exists()) {
            return response;
        }
        File mapIdFile = new File(mapFolder, mapId + UMapConst.MapFile.JSON_FILE_SUFFIX);
        if (!mapIdFile.exists()) {
            return response;
        }
        String localMapIdFileMd5 = Md5Utils.getFileMD5(mapIdFile, true);
        this.asyncTaskSuccess = false;
        this.remoteMapMd5 = null;
        if (timeout > 0) {
            timeout2 = timeout;
        } else {
            timeout2 = MapConst.RELOCATE_TIMEOUT;
        }
        MapService.INSTANCE.get().getMapIdJsonMd5(mapId).timeout(timeout2).done(new DoneCallback() { // from class: com.ubtechinc.umap.task.write.UseMapTask$$ExternalSyntheticLambda0
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m164xdf5356f2((String) obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.umap.task.write.UseMapTask$$ExternalSyntheticLambda1
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                this.f$0.m165xe6b88c11((CodeException) obj);
            }
        }).start();
        LogUtils.d(UMapConst.TAG, "UseMapTask checkMapMd5AndAutoUploadWhileMd5NotEqual localMapIdFileMd5: " + localMapIdFileMd5 + "; mapId: " + mapId);
        synchronized (this.lock) {
            try {
                try {
                    long startWaitTime = System.currentTimeMillis();
                    try {
                        try {
                            this.lock.wait(timeout2 + 500);
                            if (System.currentTimeMillis() - startWaitTime >= 500 + timeout2) {
                                response.setCode(4);
                                LogUtils.d(UMapConst.TAG, " UseMapTask checkMapMd5AndAutoUploadWhileMd5NotEqual run async  timeout");
                                return response;
                            }
                            if (!this.asyncTaskSuccess) {
                                LogUtils.d(UMapConst.TAG, " UseMapTask checkMapMd5AndAutoUploadWhileMd5NotEqual run  fail 2222");
                                response.setCode(5000);
                                UMapCodeUtils.convertCodeByTcp(response, this.exception);
                                return response;
                            }
                            LogUtils.d(UMapConst.TAG, " UseMapTask checkMapMd5AndAutoUploadWhileMd5NotEqual run  success 2222");
                            if (TextUtils.equals(localMapIdFileMd5, this.remoteMapMd5)) {
                                LogUtils.d(UMapConst.TAG, " UseMapTask checkMapMd5AndAutoUploadWhileMd5NotEqual run  md5 equal");
                                return response;
                            }
                            LogUtils.d(UMapConst.TAG, " UseMapTask checkMapMd5AndAutoUploadWhileMd5NotEqual run  md5 not equal");
                            return uploadMap(mapId, response);
                        } catch (InterruptedException e) {
                            e = e;
                            LogUtils.d(UMapConst.TAG, " UseMapTask checkMapMd5AndAutoUploadWhileMd5NotEqual run wait InterruptedException: " + e.getMessage());
                            response.setCode(5000);
                            return response;
                        }
                    } catch (InterruptedException e2) {
                        e = e2;
                    }
                } catch (Throwable th) {
                    e = th;
                    throw e;
                }
            } catch (Throwable th2) {
                e = th2;
                throw e;
            }
        }
    }

    /* JADX INFO: renamed from: lambda$checkMapMd5AndAutoUploadWhileMd5NotEqual$6$com-ubtechinc-umap-task-write-UseMapTask, reason: not valid java name */
    /* synthetic */ void m164xdf5356f2(String result) {
        LogUtils.d(UMapConst.TAG, "UseMapTask checkMapMd5AndAutoUploadWhileMd5NotEqual remouteMapMd5: " + result);
        synchronized (this.lock) {
            this.asyncTaskSuccess = true;
            this.remoteMapMd5 = result;
            this.lock.notifyAll();
        }
    }

    /* JADX INFO: renamed from: lambda$checkMapMd5AndAutoUploadWhileMd5NotEqual$7$com-ubtechinc-umap-task-write-UseMapTask, reason: not valid java name */
    /* synthetic */ void m165xe6b88c11(CodeException throwable) {
        synchronized (this.lock) {
            this.asyncTaskSuccess = false;
            this.exception = throwable;
            this.lock.notifyAll();
        }
    }

    private BaseResponse<WriteRequest, Boolean> uploadMap(String mapId, BaseResponse<WriteRequest, Boolean> response) throws Throwable {
        LogUtils.d(UMapConst.TAG, " UseMapTask uploadMap mapId: " + mapId);
        int ownerId = 0;
        if (TextUtils.equals(mapId, this.currentUseMapId)) {
            ownerId = this.currRequestSetMapIdOwnerId;
        } else {
            ReadRequest readRequest = new ReadRequest.Builder().setMapId(mapId).setReadType(1).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
            MapReadTask readTask = new MapReadTask();
            readTask.setRequest(readRequest);
            BaseResponse<ReadRequest, MapInfo> readResponse = readTask.run();
            MapInfo mapInfo = (readResponse == null || !readResponse.isSuccess()) ? null : readResponse.getData();
            if (mapInfo != null) {
                ownerId = mapInfo.getOwnerId();
            }
        }
        UploadRequest uploadRequest = new UploadRequest.Builder().setMapId(mapId).setOwnerId(ownerId).setUsingMap(false).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        UMapUploadTask uploadTask = new UMapUploadTask(new IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>>() { // from class: com.ubtechinc.umap.task.write.UseMapTask.1
            @Override // com.ubtechinc.umap.callback.IUMapProgressCallback
            public void onProgressChange(UploadRequest request, float process) {
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " UseMapTask uploadMap upload start");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<UploadRequest, Boolean> response2) {
                LogUtils.d(UMapConst.TAG, " UseMapTask uploadMap upload onSuccess");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " UseMapTask uploadMap upload onFail");
            }
        });
        uploadTask.setRequest(uploadRequest);
        LogUtils.d(UMapConst.TAG, " UseMapTask uploadMap before run");
        BaseResponse uploadResponse = uploadTask.run();
        if (uploadResponse == null || !uploadResponse.isSuccess()) {
            LogUtils.d(UMapConst.TAG, " UseMapTask uploadMap fail");
            response.setCode(uploadResponse == null ? 2002 : uploadResponse.getCode());
            if (uploadResponse != null) {
                response.setOriginCode(uploadResponse.getOriginCode());
            }
            return response;
        }
        LogUtils.d(UMapConst.TAG, " UseMapTask uploadMap upload success");
        return response;
    }

    private int calcSetMapTimeout(double mapSize) {
        if (mapSize <= 480.0d) {
            return 12000;
        }
        if (mapSize <= 720.0d) {
            return UMapConst.Timeout.GET_MAP;
        }
        if (mapSize <= 1024.0d) {
            return 60000;
        }
        if (mapSize <= 2048.0d) {
            return 120000;
        }
        if (mapSize <= 4096.0d) {
            return UMapConst.Timeout.WRITE;
        }
        if (mapSize <= 6400.0d) {
            return 240000;
        }
        if (mapSize <= 8400.0d) {
            return 300000;
        }
        if (mapSize <= 10000.0d) {
            return 360000;
        }
        if (mapSize <= 20000.0d) {
            return UMapConst.Timeout.SWITCH_PALLET;
        }
        if (mapSize <= 30000.0d) {
            return 480000;
        }
        return UMapConst.Timeout.SET_MAX_MAP;
    }
}
