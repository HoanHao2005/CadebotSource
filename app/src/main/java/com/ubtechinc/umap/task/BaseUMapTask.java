package com.ubtechinc.umap.task;

import android.text.TextUtils;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.umap.request.BaseRequest;
import com.ubtechinc.umap.response.BaseResponse;

/* JADX INFO: loaded from: classes.dex */
public class BaseUMapTask<R extends BaseRequest, T extends BaseResponse> implements IRealRunTask<R, T> {
    protected long enqueueTime;
    protected R request;
    protected volatile boolean runningConflictTask;
    protected long startTime;
    protected String taskId;
    protected volatile int state = 1;
    protected int retryTimes = 3;

    @Override // com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 0;
    }

    @Override // com.ubtechinc.umap.task.IUMapTask
    public String getTaskId() {
        if (TextUtils.isEmpty(this.taskId)) {
            R r = this.request;
            this.taskId = r == null ? null : r.getMapId();
        }
        return this.taskId;
    }

    public synchronized void setState(int state) {
        this.state = state;
    }

    @Override // com.ubtechinc.umap.task.IUMapTask
    public synchronized boolean isRunning() {
        return this.state == 1;
    }

    @Override // com.ubtechinc.umap.task.IUMapTask
    public synchronized int getState() {
        return this.state;
    }

    @Override // com.ubtechinc.umap.task.IRealRunTask
    public int getRetryTimes() {
        return this.retryTimes;
    }

    @Override // com.ubtechinc.umap.task.IRealRunTask
    public void setRetryTimes(int retryTimes) {
        this.retryTimes = retryTimes;
    }

    @Override // com.ubtechinc.umap.task.IRealRunTask
    public long getTimeout() {
        R r = this.request;
        if (r == null) {
            return 0L;
        }
        return r.getTimeout();
    }

    @Override // com.ubtechinc.umap.task.IRealRunTask
    public void setTimeout(long timeout) {
        R r = this.request;
        if (r != null) {
            r.setTimeout(timeout);
        }
    }

    @Override // com.ubtechinc.umap.task.IRealRunTask
    public long getEnqueueTime() {
        return this.enqueueTime;
    }

    @Override // com.ubtechinc.umap.task.IRealRunTask
    public void setEnqueueTime(long time) {
        this.enqueueTime = time;
    }

    @Override // com.ubtechinc.umap.task.IRealRunTask
    public long getStartTime() {
        return this.startTime;
    }

    @Override // com.ubtechinc.umap.task.IRealRunTask
    public void setStartTime(long time) {
        this.startTime = time;
    }

    @Override // com.ubtechinc.umap.task.IUMapTask
    public R getRequest() {
        return this.request;
    }

    @Override // com.ubtechinc.umap.task.IRealRunTask
    public void setRequest(R request) {
        this.request = request;
    }

    @Override // com.ubtechinc.umap.task.IRealRunTask
    public void onSuccess() {
        synchronized (this) {
            this.state = 2;
        }
    }

    @Override // com.ubtechinc.umap.task.IRealRunTask
    public void onFail(CodeException CodeException) {
        synchronized (this) {
            this.state = 2;
        }
    }

    @Override // com.ubtechinc.umap.task.IRealRunTask
    public synchronized boolean isRunningConflictTask() {
        return this.runningConflictTask;
    }

    @Override // com.ubtechinc.umap.task.IRealRunTask
    public synchronized void setRunningConflictTask(boolean runningConflictTask) {
        this.runningConflictTask = runningConflictTask;
    }

    @Override // com.ubtechinc.umap.task.IRealRunTask
    public T run() {
        return null;
    }

    @Override // com.ubtechinc.umap.task.IUMapTask
    public boolean cancel() {
        synchronized (this) {
            this.state = 3;
        }
        return true;
    }

    @Override // com.ubtechinc.umap.task.IUMapTask
    public synchronized boolean isCanceled() {
        return this.state == 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
    @Override // com.ubtechinc.umap.task.IUMapTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean isFinished() {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.isCanceled()     // Catch: java.lang.Throwable -> L16
            if (r0 != 0) goto L13
            int r0 = r2.state     // Catch: java.lang.Throwable -> L16
            r1 = 2
            if (r0 == r1) goto L13
            int r0 = r2.state     // Catch: java.lang.Throwable -> L16
            if (r0 != r1) goto L11
            goto L13
        L11:
            r0 = 0
            goto L14
        L13:
            r0 = 1
        L14:
            monitor-exit(r2)
            return r0
        L16:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.umap.task.BaseUMapTask.isFinished():boolean");
    }
}
