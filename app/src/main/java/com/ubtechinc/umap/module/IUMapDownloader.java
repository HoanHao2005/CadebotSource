package com.ubtechinc.umap.module;

import com.ubtechinc.umap.callback.IUMapProgressCallback;
import com.ubtechinc.umap.request.DownloadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.RunTask;

/* JADX INFO: loaded from: classes.dex */
public interface IUMapDownloader {
    RunTask downloadFromRobot(String mapId, IUMapProgressCallback<DownloadRequest, BaseResponse<DownloadRequest, Boolean>> callback);

    RunTask newDownloadMapFromRobotTask(DownloadRequest request, IUMapProgressCallback<DownloadRequest, BaseResponse<DownloadRequest, Boolean>> callback);
}
