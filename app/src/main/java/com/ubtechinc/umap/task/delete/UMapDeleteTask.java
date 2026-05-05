package com.ubtechinc.umap.task.delete;

import android.content.Context;
import android.text.TextUtils;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.FileUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.request.BaseRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import com.ubtechinc.umap.utils.MapFileUtils;
import com.ubtechinc.umap.utils.UMapCodeUtils;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class UMapDeleteTask extends BaseUMapTask<BaseRequest, BaseResponse> {
    boolean asyncTaskSuccess;
    CodeException exception;
    final String TAG = "UMapDeleteTask";
    Object lock = new Object();

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 5;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public boolean cancel() {
        return super.cancel();
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    public BaseResponse run() {
        if (isCanceled()) {
            LogUtils.d(UMapConst.TAG, " UMapDeleteTask run task canceled");
            return null;
        }
        setState(1);
        BaseResponse response = new BaseResponse();
        response.setOriginRequest(this.request);
        Context context = UMapManager.getInstance().getContext();
        String mapId = this.request.getMapId();
        if (TextUtils.isEmpty(mapId)) {
            response.setCode(UMapCode.ERR_PARAM);
            LogUtils.d(UMapConst.TAG, " UMapDeleteTask run mapId is null or empty");
            return response;
        }
        MapService.INSTANCE.get().deleteLogicMap(mapId).timeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).done((DoneCallback) new DoneCallback<Boolean>() { // from class: com.ubtechinc.umap.task.delete.UMapDeleteTask.2
            @Override // com.ubtrobot.async.DoneCallback
            public void onDone(Boolean aBoolean) {
                synchronized (UMapDeleteTask.this.lock) {
                    UMapDeleteTask.this.asyncTaskSuccess = true;
                    UMapDeleteTask.this.lock.notifyAll();
                }
            }
        }).fail((FailCallback) new FailCallback<CodeException>() { // from class: com.ubtechinc.umap.task.delete.UMapDeleteTask.1
            @Override // com.ubtrobot.async.FailCallback
            public void onFail(CodeException e) {
                synchronized (UMapDeleteTask.this.lock) {
                    UMapDeleteTask.this.asyncTaskSuccess = false;
                    UMapDeleteTask.this.exception = e;
                    UMapDeleteTask.this.lock.notifyAll();
                }
            }
        }).start();
        long timeout = this.request.getTimeout();
        if (timeout <= 0) {
            timeout = MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT;
        }
        synchronized (this.lock) {
            long startWaitTime = System.currentTimeMillis();
            try {
                this.lock.wait(timeout);
                if (System.currentTimeMillis() - startWaitTime >= timeout) {
                    response.setCode(4);
                    LogUtils.d(UMapConst.TAG, " UMapDeleteTask run async delete timeout");
                    return response;
                }
                if (!this.asyncTaskSuccess) {
                    LogUtils.d(UMapConst.TAG, " UMapDeleteTask run deleteLogicMap fail 2222");
                    response.setCode(UMapCode.ERR_DELETE);
                    UMapCodeUtils.convertCodeByTcp(response, this.exception);
                    return response;
                }
                LogUtils.d(UMapConst.TAG, " UMapDeleteTask run deleteLogicMap success 2222");
                File mapsFolder = MapFileUtils.getMapsDir(context);
                File mapFile = new File(mapsFolder, mapId);
                if (!mapFile.exists() || !mapFile.isDirectory()) {
                    response.setCode(0);
                    LogUtils.d(UMapConst.TAG, " UMapDeleteTask run delete map zip result：" + deleteZip(context, mapsFolder, mapId));
                    if (response.isSuccess()) {
                        UMapManager.getInstance().getMapOperateObserver().m147xb0f7ca9e(mapId, this.request.isByRemoteClient());
                    }
                    return response;
                }
                boolean deleteResult = FileUtils.deleteFile(mapFile);
                LogUtils.d(UMapConst.TAG, " UMapDeleteTask run delete map folder result：" + deleteResult);
                if (deleteResult) {
                    LogUtils.d(UMapConst.TAG, " UMapDeleteTask run delete map zip result：" + deleteZip(context, mapsFolder, mapId));
                }
                if (response.isSuccess()) {
                    UMapManager.getInstance().getMapOperateObserver().m147xb0f7ca9e(mapId, this.request.isByRemoteClient());
                }
                return response;
            } catch (InterruptedException e) {
                LogUtils.d(UMapConst.TAG, " UMapDeleteTask run wait InterruptedException: " + e.getMessage());
                response.setCode(UMapCode.ERR_DELETE);
                return response;
            }
        }
    }

    private boolean deleteZip(Context context, File mapsFolder, String mapId) {
        String localFileName = mapId + UMapConst.MAP_SUFFIX;
        String localFilePath = MapFileUtils.fixLocalFilePath(context, mapsFolder.getAbsolutePath(), localFileName, this.request.getMapId() + UMapConst.MAP_SUFFIX);
        if (TextUtils.isEmpty(localFilePath)) {
            return true;
        }
        File localFile = new File(localFilePath);
        if (!localFile.exists()) {
            return true;
        }
        boolean result = localFile.delete();
        LogUtils.d(UMapConst.TAG, " UMapDeleteTask run mapFile delete " + localFileName + " result: " + result);
        return result;
    }
}
