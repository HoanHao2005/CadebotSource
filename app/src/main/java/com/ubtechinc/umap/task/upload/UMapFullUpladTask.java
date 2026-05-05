package com.ubtechinc.umap.task.upload;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.ubtechinc.coreservice.robotcontrol.message.ExtraParams;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.FileUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.callback.IUMapProgressCallback;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.request.UpgradeSingleRequest;
import com.ubtechinc.umap.request.UploadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.response.UploadResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import com.ubtechinc.umap.task.upgrade.UpgradeMapFileTask;
import com.ubtechinc.umap.utils.MapFileUtils;
import com.ubtechinc.umap.utils.Md5Utils;
import com.ubtechinc.umap.utils.UMapCodeUtils;
import com.ubtechinc.umap.utils.ZipUtils;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class UMapFullUpladTask extends BaseUMapTask<UploadRequest, BaseResponse<UploadRequest, Boolean>> {
    IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>> callback;
    CodeException exception;
    private boolean hasBak;
    private String httpDownloadFilePath;
    private File mapZipFile;
    private String mapZipFilePath;
    boolean notifyUploadSuccess;
    private File realMapFolder;
    private File realMapFolderBak;
    UMapFileUploadTask uMapFileUploadTask;
    final String TAG = "UMapFullUpladTask";
    Object lock = new Object();

    public UMapFullUpladTask(IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>> callback) {
        this.callback = callback;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 4;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public boolean cancel() {
        UMapFileUploadTask uMapFileUploadTask = this.uMapFileUploadTask;
        if (uMapFileUploadTask != null) {
            uMapFileUploadTask.cancel();
        }
        super.cancel();
        return true;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    public UploadResponse run() {
        if (isCanceled()) {
            LogUtils.d(UMapConst.TAG, " UMapFullUpladTask run task canceled");
            return null;
        }
        setState(1);
        UploadResponse uploadResponse = new UploadResponse();
        uploadResponse.setOriginRequest(this.request);
        ((UploadRequest) this.request).setCurrentStep(3000);
        UMapManager.getInstance().getContext();
        String mapId = ((UploadRequest) this.request).getMapId();
        if (TextUtils.isEmpty(mapId)) {
            uploadResponse.setCode(UMapCode.ERR_PARAM);
            LogUtils.d(UMapConst.TAG, " UMapFullUpladTask run mapId is null or empty");
            return uploadResponse;
        }
        calcMapRelatePath(mapId, ((UploadRequest) this.request).getCloudDownloadedMapFilePath());
        UploadResponse uploadResponse2 = doBackupLocalMapFile(uploadResponse);
        if (uploadResponse2 == null || !uploadResponse2.isSuccess()) {
            LogUtils.d(UMapConst.TAG, " UMapFullUpladTask run doBackupLocalMapFile is fail");
            return uploadResponse2;
        }
        UploadResponse uploadResponse3 = copyCloudMapToMapFolder(uploadResponse2);
        if (uploadResponse3 == null || !uploadResponse3.isSuccess()) {
            LogUtils.d(UMapConst.TAG, " UMapFullUpladTask run copyCloudMapToMapFolder is fail");
            return uploadResponse3;
        }
        UploadResponse uploadResponse4 = unZipCloudMapFile(uploadResponse3);
        if (uploadResponse4 == null || !uploadResponse4.isSuccess()) {
            LogUtils.d(UMapConst.TAG, " UMapFullUpladTask run unZipCloudMapFile is fail");
            return uploadResponse4;
        }
        UploadResponse uploadResponse5 = upgradeMapFile(mapId, uploadResponse4);
        if (uploadResponse5 == null || !uploadResponse5.isSuccess()) {
            LogUtils.d(UMapConst.TAG, " UMapFullUpladTask run upgradeMapFile is fail");
            return uploadResponse5;
        }
        UploadResponse uploadResponse6 = uploadToRobot(mapId, uploadResponse5);
        if (uploadResponse6 != null && uploadResponse6.isSuccess()) {
            String md5 = uploadResponse6.getMapZipMd5();
            if (TextUtils.isEmpty(md5)) {
                String mapzipfile = MapFileUtils.generateMapZipPath(UMapManager.getInstance().getContext(), mapId);
                md5 = Md5Utils.getFileMD5(mapzipfile, true);
                uploadResponse6.setMapZipMd5(md5);
            }
            UMapManager.getInstance().getMapOperateObserver().m149xb5b47136(mapId, md5, ((UploadRequest) this.request).isByRemoteClient());
        }
        return uploadResponse6;
    }

    private void calcMapRelatePath(String mapId, String cloudDownloadedFilePath) {
        ((UploadRequest) this.request).setCurrentStep(3001);
        Context context = UMapManager.getInstance().getContext();
        File mapsFolder = MapFileUtils.getMapsDir(context);
        String realFileName = mapId;
        if (TextUtils.isEmpty(realFileName)) {
            realFileName = FileUtils.getFileName(cloudDownloadedFilePath, File.separator);
        }
        int preIndex = realFileName.indexOf("_");
        if (preIndex >= 0) {
            realFileName = realFileName.substring(preIndex + 1);
        }
        this.realMapFolder = new File(mapsFolder, realFileName);
        this.realMapFolderBak = new File(mapsFolder, realFileName + ".bak");
        this.hasBak = false;
        if (!realFileName.endsWith(UMapConst.MAP_SUFFIX)) {
            realFileName = realFileName + UMapConst.MAP_SUFFIX;
        }
        File file = new File(mapsFolder, realFileName);
        this.mapZipFile = file;
        this.mapZipFilePath = file.getAbsolutePath();
        String httpDownloadDir = Environment.getExternalStorageDirectory() + File.separator + "DownloadMapFile";
        this.httpDownloadFilePath = cloudDownloadedFilePath;
        if (!cloudDownloadedFilePath.startsWith(httpDownloadDir)) {
            String str = httpDownloadDir + File.separator + this.httpDownloadFilePath;
            this.httpDownloadFilePath = str;
            this.httpDownloadFilePath = FileUtils.fixFileSeparator(str);
        }
    }

    private UploadResponse doBackupLocalMapFile(UploadResponse uploadResponse) {
        ((UploadRequest) this.request).setCurrentStep(3002);
        File file = this.realMapFolder;
        if (file != null && file.exists()) {
            if (!this.realMapFolderBak.exists()) {
                this.realMapFolderBak.mkdirs();
            }
            if (!MapFileUtils.copyFolder(this.realMapFolder, this.realMapFolderBak)) {
                LogUtils.d(UMapConst.TAG, "UMapFullUpladTask message: copy and bak fail");
                uploadResponse.setCode(UMapCode.ERR_UPLOAD_BAK);
                uploadResponse.setMessage("backup file fail");
                return uploadResponse;
            }
            LogUtils.d(UMapConst.TAG, "UMapFullUpladTask message: copy and bak success");
            this.hasBak = true;
        }
        return uploadResponse;
    }

    private UploadResponse copyCloudMapToMapFolder(UploadResponse response) {
        ((UploadRequest) this.request).setCurrentStep(3003);
        if (!FileUtils.copyFile(this.httpDownloadFilePath, this.mapZipFilePath, false)) {
            LogUtils.d(UMapConst.TAG, "UMapFullUpladTask message: copy fail");
            response.setCode(UMapCode.ERR_UPLOAD_COPY_CLOUD_MAP_FILE);
            response.setMessage("copy cloud map file fail");
            restoreBakMapFile();
            return response;
        }
        return response;
    }

    private UploadResponse unZipCloudMapFile(UploadResponse response) {
        ((UploadRequest) this.request).setCurrentStep(UMapConst.UPLOAD_STEP.UN_ZIP_CLOUND_MAP);
        if (!ZipUtils.unTarGz(this.mapZipFilePath, null).booleanValue()) {
            LogUtils.d(UMapConst.TAG, "UMapFullUpladTask message: unGz fail");
            response.setCode(UMapCode.ERR_UPLOAD_UN_ZIP_CLOUD_MAP_FILE);
            response.setMessage("unGz map file fail");
            restoreBakMapFile();
            return response;
        }
        return response;
    }

    private UploadResponse upgradeMapFile(String mapId, UploadResponse response) {
        ((UploadRequest) this.request).setCurrentStep(UMapConst.UPLOAD_STEP.UPGRADE_MAP);
        UpgradeSingleRequest upgradeRequest = new UpgradeSingleRequest.Builder().setMapId(mapId).setReadMd5(((UploadRequest) this.request).isReadMd5()).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).setAutoFixIds(true).setAutoUploadToRobot(false).build();
        upgradeRequest.setMapId(mapId);
        UpgradeMapFileTask task = new UpgradeMapFileTask();
        task.setRequest(upgradeRequest);
        BaseResponse<UpgradeSingleRequest, MapFileData> taskResponse = task.run();
        if (taskResponse == null || !taskResponse.isSuccess()) {
            response.setCode(4000);
            response.setOriginCode(UMapCode.ERR_UPLOAD_UPGRADE);
            response.setOriginErrMsg("upgrade cloud map file fail");
            if (taskResponse != null) {
                response.setOriginCode(taskResponse.getOriginCode());
            }
            LogUtils.d(UMapConst.TAG, " UMapFullUpladTask run read upgrade is fail");
            restoreBakMapFile();
            return response;
        }
        response.setHadAutoUpgraded(taskResponse.isHadAutoUpgraded());
        response.setMapZipMd5(taskResponse.getMapZipMd5());
        if (this.callback != null) {
            Map<String, String> currStepObj = new ArrayMap<>();
            currStepObj.put("localMapZipFilePath", this.mapZipFilePath);
            currStepObj.put("httpDownloadFilePath", this.httpDownloadFilePath);
            this.callback.onProgressChange((UploadRequest) this.request, 0.0f);
        }
        return response;
    }

    private UploadResponse uploadToRobot(String mapId, UploadResponse response) {
        ((UploadRequest) this.request).setCurrentStep(UMapConst.UPLOAD_STEP.UPLOAD_ING);
        if (this.uMapFileUploadTask == null) {
            this.uMapFileUploadTask = new UMapFileUploadTask(this.callback);
        }
        this.uMapFileUploadTask.setRequest((UploadRequest) this.request);
        UploadResponse taskResponse = this.uMapFileUploadTask.run();
        if (taskResponse == null || !taskResponse.isSuccess()) {
            LogUtils.d(UMapConst.TAG, " UMapFullUpladTask run mapId uplaod fail");
            response.setCode(taskResponse.getCode());
            response.setMessage(taskResponse.getMessage());
            response.setOriginCode(taskResponse.getOriginCode());
            response.setOriginErrMsg(taskResponse.getOriginErrMsg());
            restoreBakMapFile();
            return response;
        }
        ExtraParams extraParams = new ExtraParams().conflictStategy(1).fixConflictTimeout(-2L).ignoreConflictFail(false);
        MapService.INSTANCE.get().notifyUploadResult(((UploadRequest) this.request).getOwnerId(), mapId, ((UploadRequest) this.request).isUsingMap(), extraParams).done((DoneCallback<? super Boolean>) new DoneCallback<Boolean>() { // from class: com.ubtechinc.umap.task.upload.UMapFullUpladTask.2
            @Override // com.ubtrobot.async.DoneCallback
            public void onDone(Boolean aBoolean) {
                synchronized (UMapFullUpladTask.this.lock) {
                    UMapFullUpladTask.this.notifyUploadSuccess = aBoolean.booleanValue();
                    UMapFullUpladTask.this.lock.notifyAll();
                }
            }
        }).fail((FailCallback) new FailCallback<CodeException>() { // from class: com.ubtechinc.umap.task.upload.UMapFullUpladTask.1
            @Override // com.ubtrobot.async.FailCallback
            public void onFail(CodeException e) {
                synchronized (UMapFullUpladTask.this.lock) {
                    UMapFullUpladTask.this.notifyUploadSuccess = false;
                    UMapFullUpladTask.this.exception = e;
                    UMapFullUpladTask.this.lock.notifyAll();
                }
            }
        }).timeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).start();
        synchronized (this.lock) {
            long startWaitTime = System.currentTimeMillis();
            try {
                this.lock.wait(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT);
                if (this.notifyUploadSuccess) {
                    LogUtils.d(UMapConst.TAG, " UMapFullUpladTask run upload success notify success 2222");
                    deleteBakMapFile();
                    response.setCode(0);
                    return response;
                }
                restoreBakMapFile();
                if (System.currentTimeMillis() - startWaitTime >= MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT) {
                    response.setCode(4);
                    LogUtils.d(UMapConst.TAG, " UMapFullUpladTask run getDownloadInfo timeout");
                    return response;
                }
                LogUtils.d(UMapConst.TAG, " UMapFullUpladTask run upload success, but notify robot upload fail 2222");
                response.setCode(2002);
                UMapCodeUtils.convertCodeByTcp(response, this.exception);
                return response;
            } catch (InterruptedException e) {
                LogUtils.d(UMapConst.TAG, " UMapFullUpladTask run wait InterruptedException: " + e.getMessage());
                response.setCode(2002);
                restoreBakMapFile();
                return response;
            }
        }
    }

    private void restoreBakMapFile() {
        if (this.hasBak) {
            File file = this.realMapFolderBak;
            if (file == null || !file.exists()) {
                LogUtils.d(UMapConst.TAG, " UMapFullUpladTask message: restore bak fail: bak file not exists");
                return;
            }
            File file2 = this.realMapFolder;
            if (file2 == null || !file2.exists()) {
                LogUtils.d(UMapConst.TAG, " UMapFullUpladTask message: restore bak fail: target file not exists");
            } else if (MapFileUtils.copyFolder(this.realMapFolderBak, this.realMapFolder)) {
                deleteBakMapFile();
            } else {
                LogUtils.d(UMapConst.TAG, " UMapFullUpladTask message: restore bak fail");
            }
        }
    }

    private void deleteBakMapFile() {
        File file = this.realMapFolderBak;
        if (file == null || !file.exists()) {
            LogUtils.d(UMapConst.TAG, " UMapFullUpladTask message: deletebakMapFile bak file not exists");
        } else {
            FileUtils.deleteFile(this.realMapFolderBak);
        }
    }
}
