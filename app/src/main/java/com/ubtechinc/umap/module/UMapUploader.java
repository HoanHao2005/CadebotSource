package com.ubtechinc.umap.module;

import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.umap.callback.IUMapProgressCallback;
import com.ubtechinc.umap.request.UploadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.IRealRunTask;
import com.ubtechinc.umap.task.RunTask;
import com.ubtechinc.umap.task.upload.UMapFullUpladTask;
import com.ubtechinc.umap.task.upload.UMapUploadTask;
import com.ubtechinc.umap.utils.UMapUtils;

/* JADX INFO: loaded from: classes.dex */
public class UMapUploader implements IUMapUploader {
    @Override // com.ubtechinc.umap.module.IUMapUploader
    public RunTask uploadMapToRobot(String mapId, int ownerId, boolean usingMap, IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>> callback) {
        UploadRequest request = new UploadRequest.Builder().setMapId(mapId).setOwnerId(ownerId).setUsingMap(usingMap).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).build();
        RunTask runTask = newUploadMapToRobotTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapUploader
    public RunTask fullUploadToRobot(String mapId, int ownerId, boolean usingMap, String cloudDownloadedMapFilePath, IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>> callback) {
        UploadRequest request = new UploadRequest.Builder().setMapId(mapId).setReadMd5(true).setOwnerId(ownerId).setUsingMap(usingMap).setCloudDownloadedMapFilePath(cloudDownloadedMapFilePath).setTimeout(UMapUtils.getFullUploadTotalTimeout()).setRetryTimes(3).build();
        IRealRunTask task = new UMapFullUpladTask(callback);
        task.setRequest(request);
        RunTask runTask = new RunTask(task, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapUploader
    public RunTask newUploadMapToRobotTask(UploadRequest request, IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>> callback) {
        if (request == null) {
            return null;
        }
        UMapUploadTask uploadTask = new UMapUploadTask(callback);
        uploadTask.setFromInterfaceDirectCall(true);
        uploadTask.setRequest(request);
        return new RunTask(uploadTask, callback);
    }
}
