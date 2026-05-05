package com.ubtechinc.umap.task;

import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.umap.request.BaseRequest;
import com.ubtechinc.umap.response.BaseResponse;

/* JADX INFO: loaded from: classes.dex */
public interface IRealRunTask<R extends BaseRequest, T extends BaseResponse> extends IUMapTask<R> {
    long getEnqueueTime();

    int getRetryTimes();

    long getStartTime();

    long getTimeout();

    boolean isRunningConflictTask();

    void onFail(CodeException CodeException);

    void onSuccess();

    T run();

    void setEnqueueTime(long time);

    void setRequest(R request);

    void setRetryTimes(int retryTimes);

    void setRunningConflictTask(boolean runningConflictTask);

    void setStartTime(long time);

    void setTimeout(long timeout);
}
