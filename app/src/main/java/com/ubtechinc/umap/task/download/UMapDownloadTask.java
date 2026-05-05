package com.ubtechinc.umap.task.download;

import android.text.TextUtils;
import com.ubtechinc.coreservice.robotcontrol.message.ExtraParams;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapDownloadInfo;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.callback.IUMapProgressCallback;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.request.DownloadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.response.DownloadResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import com.ubtechinc.umap.utils.UMapCodeUtils;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;

/* JADX INFO: loaded from: classes.dex */
public class UMapDownloadTask extends BaseUMapTask<DownloadRequest, BaseResponse<DownloadRequest, Boolean>> {
    IUMapProgressCallback<DownloadRequest, BaseResponse<DownloadRequest, Boolean>> callback;
    MapDownloadInfo downloadInfo;
    CodeException exception;
    boolean getDownloadInfoSucces;
    UMapFileDownloadTask uMapFileDownloadTask;
    final String TAG = "UMapDownloadTask";
    Object lock = new Object();

    public UMapDownloadTask(IUMapProgressCallback<DownloadRequest, BaseResponse<DownloadRequest, Boolean>> callback) {
        this.callback = callback;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 3;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public boolean cancel() {
        UMapFileDownloadTask uMapFileDownloadTask = this.uMapFileDownloadTask;
        if (uMapFileDownloadTask != null) {
            uMapFileDownloadTask.cancel();
        }
        super.cancel();
        return true;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    public DownloadResponse run() {
        long timeout;
        if (isCanceled()) {
            LogUtils.d(UMapConst.TAG, " UMapDownloadTask run task canceled");
            return null;
        }
        setState(1);
        DownloadResponse response = new DownloadResponse();
        response.setOriginRequest(this.request);
        UMapManager.getInstance().getContext();
        String mapId = ((DownloadRequest) this.request).getMapId();
        if (TextUtils.isEmpty(mapId)) {
            response.setCode(UMapCode.ERR_PARAM);
            LogUtils.d(UMapConst.TAG, " UMapDownloadTask run mapId is null or empty");
            return response;
        }
        synchronized (this.lock) {
            this.getDownloadInfoSucces = false;
        }
        ExtraParams extraParams = new ExtraParams().conflictStategy(1).fixConflictTimeout(-2L).ignoreConflictFail(false);
        MapService.INSTANCE.get().getDownloadInfo(mapId, extraParams).done((DoneCallback<? super MapDownloadInfo>) new DoneCallback<MapDownloadInfo>() { // from class: com.ubtechinc.umap.task.download.UMapDownloadTask.2
            @Override // com.ubtrobot.async.DoneCallback
            public void onDone(MapDownloadInfo mapDownloadInfo) {
                LogUtils.d(UMapConst.TAG, " UMapDownloadTask run mapId getDownloadInfo success mapDownloadInfo: " + mapDownloadInfo);
                synchronized (UMapDownloadTask.this.lock) {
                    UMapDownloadTask.this.getDownloadInfoSucces = true;
                    UMapDownloadTask.this.downloadInfo = mapDownloadInfo;
                    UMapDownloadTask.this.lock.notifyAll();
                }
            }
        }).fail((FailCallback) new FailCallback<CodeException>() { // from class: com.ubtechinc.umap.task.download.UMapDownloadTask.1
            @Override // com.ubtrobot.async.FailCallback
            public void onFail(CodeException e) {
                LogUtils.d(UMapConst.TAG, " UMapDownloadTask run mapId getDownloadInfo fail CodeException: " + e.getMessage());
                synchronized (UMapDownloadTask.this.lock) {
                    UMapDownloadTask.this.getDownloadInfoSucces = false;
                    UMapDownloadTask.this.exception = e;
                    UMapDownloadTask.this.lock.notifyAll();
                }
            }
        }).timeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).start();
        long timeout2 = ((DownloadRequest) this.request).getTimeout();
        if (timeout2 > 0) {
            timeout = timeout2;
        } else {
            timeout = 300000;
        }
        synchronized (this.lock) {
            long startWaitTime = System.currentTimeMillis();
            try {
                this.lock.wait(timeout);
                if (System.currentTimeMillis() - startWaitTime >= timeout) {
                    response.setCode(4);
                    LogUtils.d(UMapConst.TAG, " UMapDownloadTask run getDownloadInfo timeout");
                    return response;
                }
                if (this.getDownloadInfoSucces) {
                    if (this.uMapFileDownloadTask == null) {
                        this.uMapFileDownloadTask = new UMapFileDownloadTask(this.callback);
                    }
                    if (this.downloadInfo != null) {
                        LogUtils.d(UMapConst.TAG, " UMapDownloadTask run getDownloadInfo success remoteFileDir：" + this.downloadInfo.getDir() + "; remoteFileName: " + this.downloadInfo.getFileName());
                        ((DownloadRequest) this.request).setRemoteFileDir(this.downloadInfo.getDir());
                        ((DownloadRequest) this.request).setRemoteFileName(this.downloadInfo.getFileName());
                    }
                    this.uMapFileDownloadTask.setRequest((DownloadRequest) this.request);
                    LogUtils.d(UMapConst.TAG, " UMapDownloadTask run getDownloadInfoSucces success 2222");
                    return this.uMapFileDownloadTask.run();
                }
                LogUtils.d(UMapConst.TAG, " UMapDownloadTask run getDownloadInfo fail 2222");
                response.setCode(2003);
                UMapCodeUtils.convertCodeByTcp(response, this.exception);
                return response;
            } catch (InterruptedException e) {
                LogUtils.d(UMapConst.TAG, " UMapDownloadTask run wait InterruptedException: " + e.getMessage());
                response.setCode(2003);
                return response;
            }
        }
    }
}
