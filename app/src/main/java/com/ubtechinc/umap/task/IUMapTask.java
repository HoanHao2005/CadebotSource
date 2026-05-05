package com.ubtechinc.umap.task;

import com.ubtechinc.umap.request.BaseRequest;

/* JADX INFO: loaded from: classes.dex */
public interface IUMapTask<R extends BaseRequest> {
    boolean cancel();

    R getRequest();

    int getState();

    String getTaskId();

    int getTaskType();

    boolean isCanceled();

    boolean isFinished();

    boolean isRunning();
}
