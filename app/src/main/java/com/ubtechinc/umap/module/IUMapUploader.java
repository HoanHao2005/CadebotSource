package com.ubtechinc.umap.module;

import com.ubtechinc.umap.callback.IUMapProgressCallback;
import com.ubtechinc.umap.request.UploadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.RunTask;

/* JADX INFO: loaded from: classes.dex */
public interface IUMapUploader {
    RunTask fullUploadToRobot(String mapId, int ownerId, boolean usingMap, String cloudDownloadedMapFilePath, IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>> callback);

    RunTask newUploadMapToRobotTask(UploadRequest request, IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>> callback);

    RunTask uploadMapToRobot(String mapId, int ownerId, boolean usingMap, IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>> callback);
}
