package com.ubtechinc.umap.module;

import com.ubtechinc.umap.callback.IUMapCallback;
import com.ubtechinc.umap.request.ReadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.RunTask;
import com.ubtechinc.umap.task.read.UMapRemoteReaderTask;

/* JADX INFO: loaded from: classes.dex */
public class UMapRemoteReader extends UMapReader {
    @Override // com.ubtechinc.umap.module.UMapReader, com.ubtechinc.umap.module.IUMapReader
    public <T> RunTask newReadMapTask(ReadRequest request, IUMapCallback<BaseResponse<ReadRequest, T>> callback) {
        if (request == null) {
            return null;
        }
        UMapRemoteReaderTask task = new UMapRemoteReaderTask();
        task.setRequest(request);
        return new RunTask(task, callback);
    }
}
