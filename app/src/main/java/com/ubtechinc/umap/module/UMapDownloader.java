package com.ubtechinc.umap.module;

import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.umap.callback.IUMapProgressCallback;
import com.ubtechinc.umap.request.DownloadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.RunTask;
import com.ubtechinc.umap.task.download.UMapDownloadTask;

/* JADX INFO: loaded from: classes.dex */
public class UMapDownloader implements IUMapDownloader {
    @Override // com.ubtechinc.umap.module.IUMapDownloader
    public RunTask downloadFromRobot(String mapId, IUMapProgressCallback<DownloadRequest, BaseResponse<DownloadRequest, Boolean>> callback) {
        DownloadRequest request = new DownloadRequest.Builder().setMapId(mapId).setTimeout(MapConst.STOP_BUILD_SAVE_MAP_TIMEOUT).setRetryTimes(3).setAutoUnZip(true).build();
        RunTask runTask = newDownloadMapFromRobotTask(request, callback);
        runTask.execute();
        return runTask;
    }

    @Override // com.ubtechinc.umap.module.IUMapDownloader
    public RunTask newDownloadMapFromRobotTask(DownloadRequest request, IUMapProgressCallback<DownloadRequest, BaseResponse<DownloadRequest, Boolean>> callback) {
        if (request == null) {
            return null;
        }
        UMapDownloadTask task = new UMapDownloadTask(callback);
        task.setRequest(request);
        return new RunTask(task, callback);
    }
}
