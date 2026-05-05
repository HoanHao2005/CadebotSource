package com.ubtechinc.umap.task;

import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.response.BaseResponse;

/* JADX INFO: loaded from: classes.dex */
public class RetryTask {
    static final String TAG = "RetryTask";
    private IRealRunTask realRunTask;
    int retryTimes = 0;

    public RetryTask(IRealRunTask realRunTask) {
        this.realRunTask = realRunTask;
    }

    public IRealRunTask getRealRunTask() {
        return this.realRunTask;
    }

    public void setRealRunTask(IRealRunTask realRunTask) {
        this.realRunTask = realRunTask;
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [com.ubtechinc.umap.request.BaseRequest] */
    public BaseResponse run() {
        LogUtils.d(UMapConst.TAG, " RetryTask run");
        IRealRunTask iRealRunTask = this.realRunTask;
        if (iRealRunTask == null) {
            return null;
        }
        if (iRealRunTask.isCanceled()) {
            LogUtils.d(UMapConst.TAG, " RetryTask run isCanceled 000");
            BaseResponse response = new BaseResponse();
            response.setCode(5);
            return response;
        }
        BaseResponse response2 = this.realRunTask.run();
        if (this.realRunTask.isCanceled()) {
            LogUtils.d(UMapConst.TAG, " RetryTask run isCanceled 111");
            if (response2 != null) {
                response2.setCode(5);
            }
            return response2;
        }
        if (response2 == null || response2.isSuccess()) {
            return response2;
        }
        int totalRetryTimes = this.realRunTask.getRequest().getRetryTimes();
        do {
            int i = this.retryTimes;
            if (i < totalRetryTimes) {
                this.retryTimes = i + 1;
                LogUtils.d(UMapConst.TAG, " RetryTask run requestTimes requestTimes： " + this.retryTimes + "; totalTimes: " + totalRetryTimes);
                response2 = this.realRunTask.run();
                if (this.realRunTask.isCanceled()) {
                    LogUtils.d(UMapConst.TAG, " RetryTask run isCanceled 222");
                    if (response2 != null) {
                        response2.setCode(5);
                    }
                    return response2;
                }
                if (response2 == null) {
                    break;
                }
            } else {
                return response2;
            }
        } while (!response2.isSuccess());
        return response2;
    }

    public boolean cancel() {
        IRealRunTask iRealRunTask = this.realRunTask;
        if (iRealRunTask != null) {
            return iRealRunTask.cancel();
        }
        return true;
    }
}
