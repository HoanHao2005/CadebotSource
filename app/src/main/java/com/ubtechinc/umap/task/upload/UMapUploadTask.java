package com.ubtechinc.umap.task.upload;

import android.text.TextUtils;
import com.ubtechinc.coreservice.robotcontrol.message.ExtraParams;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.callback.IUMapProgressCallback;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.request.UploadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.response.UploadResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import com.ubtechinc.umap.utils.MapFileUtils;
import com.ubtechinc.umap.utils.Md5Utils;
import com.ubtechinc.umap.utils.UMapCodeUtils;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;

/* JADX INFO: loaded from: classes.dex */
public class UMapUploadTask extends BaseUMapTask<UploadRequest, BaseResponse<UploadRequest, Boolean>> {
    IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>> callback;
    CodeException exception;
    private boolean fromInterfaceDirectCall;
    boolean notifyUploadSuccess;
    UMapFileUploadTask uMapFileUploadTask;
    final String TAG = "UMapUploadTask";
    Object lock = new Object();

    public boolean isFromInterfaceDirectCall() {
        return this.fromInterfaceDirectCall;
    }

    public void setFromInterfaceDirectCall(boolean fromInterfaceDirectCall) {
        this.fromInterfaceDirectCall = fromInterfaceDirectCall;
    }

    public UMapUploadTask(IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>> callback) {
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
            LogUtils.d(UMapConst.TAG, " UMapUploadTask run task canceled");
            return null;
        }
        setState(1);
        UploadResponse uploadResponse = new UploadResponse();
        uploadResponse.setOriginRequest(this.request);
        UMapManager.getInstance().getContext();
        String mapId = ((UploadRequest) this.request).getMapId();
        if (TextUtils.isEmpty(mapId)) {
            uploadResponse.setCode(UMapCode.ERR_PARAM);
            LogUtils.d(UMapConst.TAG, " UMapUploadTask run mapId is null or empty");
            return uploadResponse;
        }
        if (this.uMapFileUploadTask == null) {
            this.uMapFileUploadTask = new UMapFileUploadTask(this.callback);
        }
        this.uMapFileUploadTask.setRequest((UploadRequest) this.request);
        UploadResponse uploadResponse2 = this.uMapFileUploadTask.run();
        if (uploadResponse2 == null || !uploadResponse2.isSuccess()) {
            LogUtils.d(UMapConst.TAG, " UMapUploadTask run mapId uplaod fail");
            return uploadResponse2;
        }
        ExtraParams extraParams = new ExtraParams().conflictStategy(1).fixConflictTimeout(-2L).ignoreConflictFail(false);
        MapService.INSTANCE.get().notifyUploadResult(((UploadRequest) this.request).getOwnerId(), mapId, ((UploadRequest) this.request).isUsingMap(), extraParams).done((DoneCallback<? super Boolean>) new DoneCallback<Boolean>() { // from class: com.ubtechinc.umap.task.upload.UMapUploadTask.2
            @Override // com.ubtrobot.async.DoneCallback
            public void onDone(Boolean aBoolean) {
                synchronized (UMapUploadTask.this.lock) {
                    UMapUploadTask.this.notifyUploadSuccess = aBoolean.booleanValue();
                    UMapUploadTask.this.lock.notifyAll();
                }
            }
        }).fail((FailCallback) new FailCallback<CodeException>() { // from class: com.ubtechinc.umap.task.upload.UMapUploadTask.1
            @Override // com.ubtrobot.async.FailCallback
            public void onFail(CodeException e) {
                synchronized (UMapUploadTask.this.lock) {
                    UMapUploadTask.this.notifyUploadSuccess = false;
                    UMapUploadTask.this.exception = e;
                    UMapUploadTask.this.lock.notifyAll();
                }
            }
        }).timeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).start();
        synchronized (this.lock) {
            long startWaitTime = System.currentTimeMillis();
            try {
                this.lock.wait(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT);
                if (System.currentTimeMillis() - startWaitTime >= MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT) {
                    uploadResponse2.setCode(4);
                    LogUtils.d(UMapConst.TAG, " UMapUploadTask run getDownloadInfo timeout");
                    return uploadResponse2;
                }
                if (this.notifyUploadSuccess) {
                    LogUtils.d(UMapConst.TAG, " UMapUploadTask run upload success notify success 2222");
                    if (uploadResponse2.isSuccess() && this.fromInterfaceDirectCall) {
                        String md5 = uploadResponse2.getMapZipMd5();
                        if (TextUtils.isEmpty(md5)) {
                            String mapzipfile = MapFileUtils.generateMapZipPath(UMapManager.getInstance().getContext(), mapId);
                            md5 = Md5Utils.getFileMD5(mapzipfile, true);
                            uploadResponse2.setMapZipMd5(md5);
                        }
                        UMapManager.getInstance().getMapOperateObserver().m149xb5b47136(mapId, md5, ((UploadRequest) this.request).isByRemoteClient());
                    }
                    return uploadResponse2;
                }
                LogUtils.d(UMapConst.TAG, " UMapUploadTask run upload success notify fail 2222");
                uploadResponse2.setCode(2002);
                UMapCodeUtils.convertCodeByTcp(uploadResponse2, this.exception);
                return uploadResponse2;
            } catch (InterruptedException e) {
                LogUtils.d(UMapConst.TAG, " UMapUploadTask run wait InterruptedException: " + e.getMessage());
                uploadResponse2.setCode(2002);
                return uploadResponse2;
            }
        }
    }
}
