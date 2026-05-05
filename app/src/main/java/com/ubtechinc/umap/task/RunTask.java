package com.ubtechinc.umap.task;

import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.callback.IUMapCallback;
import com.ubtechinc.umap.request.BaseRequest;

/* JADX INFO: loaded from: classes.dex */
public class RunTask<R extends BaseRequest> implements IUMapTask<R> {
    AsyncRunTask asyncRunTask;
    IUMapCallback callback;
    IRealRunTask realRunTask;

    public RunTask(IRealRunTask realRunTask, IUMapCallback callback) {
        this.realRunTask = realRunTask;
        this.callback = callback;
    }

    @Override // com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return this.realRunTask.getTaskType();
    }

    @Override // com.ubtechinc.umap.task.IUMapTask
    public String getTaskId() {
        return this.realRunTask.getTaskId();
    }

    @Override // com.ubtechinc.umap.task.IUMapTask
    public boolean isRunning() {
        return this.realRunTask.isRunning();
    }

    @Override // com.ubtechinc.umap.task.IUMapTask
    public int getState() {
        return this.realRunTask.getState();
    }

    @Override // com.ubtechinc.umap.task.IUMapTask
    public R getRequest() {
        return (R) this.realRunTask.getRequest();
    }

    @Override // com.ubtechinc.umap.task.IUMapTask
    public boolean cancel() {
        AsyncRunTask asyncRunTask;
        if (this.realRunTask.isFinished() || (asyncRunTask = this.asyncRunTask) == null) {
            return true;
        }
        return asyncRunTask.cancel();
    }

    public IRealRunTask getRealRunTask() {
        return this.realRunTask;
    }

    public IUMapCallback getCallback() {
        return this.callback;
    }

    @Override // com.ubtechinc.umap.task.IUMapTask
    public boolean isCanceled() {
        return this.realRunTask.isCanceled();
    }

    @Override // com.ubtechinc.umap.task.IUMapTask
    public boolean isFinished() {
        return this.realRunTask.isFinished();
    }

    public void execute() {
        if (this.asyncRunTask == null || this.realRunTask.isFinished()) {
            this.asyncRunTask = new AsyncRunTask(this, this.callback);
            UMapManager.getInstance().getTaskDispathcer().enqueue(this.asyncRunTask);
        } else {
            LogUtils.d("RunTask task is run ed");
        }
    }
}
