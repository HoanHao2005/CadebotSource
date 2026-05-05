package com.ubtechinc.umap.task;

import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.delivery.common.utils.ThreadUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.callback.IUMapCallback;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.module.upgrade.MapUpgradeManager;
import com.ubtechinc.umap.request.BaseRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.utils.UMapCodeUtils;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public class AsyncRunTask implements Runnable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final String TAG;
    protected RunTask iuMapTask;
    protected final String name;
    protected IUMapCallback responseCallback;
    private RetryTask retryTask;
    protected Runnable timeoutRunnable;

    public AsyncRunTask(String format, Object... args) {
        this.TAG = "AsyncRunTask";
        this.name = String.format(Locale.US, format, args);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AsyncRunTask(RunTask iuMapTask, IUMapCallback responseCallback) {
        Object[] objArr = new Object[1];
        objArr[0] = iuMapTask == null ? "unkown" : iuMapTask.getTaskId();
        this("UMap %s", objArr);
        this.iuMapTask = iuMapTask;
        this.responseCallback = responseCallback;
    }

    public IRealRunTask getRealTask() {
        return this.iuMapTask.getRealRunTask();
    }

    public boolean cancel() {
        cancelTimeout();
        if (1 == 0) {
            return true;
        }
        boolean result = this.iuMapTask.getRealRunTask().cancel();
        return result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String oldName = Thread.currentThread().getName();
        Thread.currentThread().setName(this.name);
        try {
            execute();
        } finally {
            Thread.currentThread().setName(oldName);
        }
    }

    private void cancelTimeout() {
        if (this.timeoutRunnable != null) {
            ThreadUtils.INSTANCE.removeRunnable(this.timeoutRunnable);
        }
    }

    private void startTimeout(long timeout) {
        if (timeout <= 0) {
            return;
        }
        cancelTimeout();
        if (this.timeoutRunnable == null) {
            this.timeoutRunnable = new Runnable() { // from class: com.ubtechinc.umap.task.AsyncRunTask.1
                @Override // java.lang.Runnable
                public void run() {
                    TaskDispathcer taskDispathcer = UMapManager.getInstance().getTaskDispathcer();
                    IRealRunTask realRunTask = AsyncRunTask.this.iuMapTask.getRealRunTask();
                    if (AsyncRunTask.this.iuMapTask.isRunning()) {
                        CodeException CodeException = new CodeException(4, "executor timeout");
                        LogUtils.d(UMapConst.TAG, " AsyncRunTask; executeOn : taskId: " + realRunTask.getTaskId() + "; future timeoutException");
                        AsyncRunTask.this.m159lambda$doOnFail$1$comubtechincumaptaskAsyncRunTask(CodeException);
                    }
                    taskDispathcer.finished(AsyncRunTask.this);
                }
            };
        }
        ThreadUtils.INSTANCE.runInMainDelay(this.timeoutRunnable, timeout);
    }

    public void executeOn(ExecutorService executorService) {
        TaskDispathcer taskDispathcer = UMapManager.getInstance().getTaskDispathcer();
        if (Thread.holdsLock(UMapManager.getInstance().getTaskDispathcer())) {
            throw new AssertionError();
        }
        boolean success = false;
        IRealRunTask realRunTask = this.iuMapTask.getRealRunTask();
        LogUtils.d(UMapConst.TAG, " AsyncRunTask; executeOn : taskId: " + realRunTask.getTaskId() + " start");
        try {
            try {
                long timeout = realRunTask.getTimeout();
                executorService.execute(this);
                startTimeout(timeout);
                success = true;
            } catch (RejectedExecutionException e) {
                CodeException CodeException = new CodeException(UMapCode.ERR_DISPATCH, "executor rejected");
                CodeException.initCause(e);
                m159lambda$doOnFail$1$comubtechincumaptaskAsyncRunTask(CodeException);
                if (0 == 0) {
                }
            }
            if (1 == 0) {
                taskDispathcer.finished(this);
            }
        } catch (Throwable th) {
            if (!success) {
                taskDispathcer.finished(this);
            }
            throw th;
        }
    }

    protected void execute() {
        long endTime;
        StringBuilder sb;
        TaskDispathcer taskDispathcer = UMapManager.getInstance().getTaskDispathcer();
        long startTime = System.currentTimeMillis();
        IRealRunTask realRunTask = this.iuMapTask.getRealRunTask();
        realRunTask.setStartTime(startTime);
        try {
            try {
                LogUtils.d(UMapConst.TAG, " AsyncRunTask execute:");
                RetryTask retryTask = this.retryTask;
                if (retryTask == null) {
                    this.retryTask = new RetryTask(realRunTask);
                } else {
                    retryTask.setRealRunTask(realRunTask);
                }
                BaseResponse response = this.retryTask.run();
                if (this.iuMapTask.isCanceled()) {
                    LogUtils.d(UMapConst.TAG, " AsyncRunTask execute task canceled taskId: " + this.iuMapTask.getTaskId());
                    CodeException CodeException = new CodeException(5, "Canceled");
                    if (response != null) {
                        CodeException.setOriginCode(response.getOriginCode());
                    }
                } else if (realRunTask.isFinished()) {
                    LogUtils.d(UMapConst.TAG, " AsyncRunTask; execute isFinished");
                    return;
                } else if (response == null || response.isSuccess()) {
                    m160lambda$doOnSuccess$0$comubtechincumaptaskAsyncRunTask(response);
                } else {
                    CodeException exception = 0 == 0 ? new CodeException(response.getCode(), "Err: " + response.getCode()) : null;
                    if (response != null) {
                        exception.setOriginCode(response.getOriginCode());
                    }
                    m159lambda$doOnFail$1$comubtechincumaptaskAsyncRunTask(exception);
                }
                endTime = System.currentTimeMillis();
                sb = new StringBuilder();
            } catch (Exception e) {
                if (0 != 0) {
                    LogUtils.d("AsyncRunTask Callback failure for " + e.getMessage());
                } else {
                    CodeException CodeException2 = new CodeException(3, "execute exception");
                    CodeException2.initCause(e);
                    m159lambda$doOnFail$1$comubtechincumaptaskAsyncRunTask(CodeException2);
                }
                endTime = System.currentTimeMillis();
                sb = new StringBuilder();
            }
            LogUtils.d(sb.append("AsyncRunTask task-id: ").append(this.iuMapTask.getTaskId()).append("; use time: ").append(endTime - startTime).toString());
            taskDispathcer.finished(this);
        } finally {
            long endTime2 = System.currentTimeMillis();
            LogUtils.d("AsyncRunTask task-id: " + this.iuMapTask.getTaskId() + "; use time: " + (endTime2 - startTime));
            taskDispathcer.finished(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.ubtechinc.umap.request.BaseRequest] */
    /* JADX INFO: renamed from: doOnSuccess, reason: merged with bridge method [inline-methods] */
    public void m160lambda$doOnSuccess$0$comubtechincumaptaskAsyncRunTask(final BaseResponse response) {
        cancelTimeout();
        IRealRunTask realRunTask = this.iuMapTask.getRealRunTask();
        if (realRunTask.getRequest().isResponseOnUiThread() && !ThreadUtils.INSTANCE.isInMain()) {
            ThreadUtils.INSTANCE.runInMain(new Runnable() { // from class: com.ubtechinc.umap.task.AsyncRunTask$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m160lambda$doOnSuccess$0$comubtechincumaptaskAsyncRunTask(response);
                }
            });
            return;
        }
        LogUtils.d(UMapConst.TAG, " AsyncRunTask; doOnSuccess : taskId: " + this.iuMapTask.getTaskId());
        if (realRunTask.isFinished()) {
            LogUtils.d(UMapConst.TAG, " AsyncRunTask; doOnSuccess isFinished");
            return;
        }
        realRunTask.onSuccess();
        IUMapCallback iUMapCallback = this.responseCallback;
        if (iUMapCallback != null) {
            iUMapCallback.onSuccess(response);
        }
        if (response != null && response.isHadAutoUpgraded()) {
            BaseResponse<BaseRequest, Object> upgradeResponse = new BaseResponse<>();
            upgradeResponse.setOriginRequest(response.getOriginRequest());
            upgradeResponse.setHadAutoUpgraded(response.isHadAutoUpgraded());
            upgradeResponse.setMapZipMd5(response.getMapZipMd5());
            upgradeResponse.setCode(response.getCode());
            MapUpgradeManager.getInstance().notifyMapUpgradeResult(upgradeResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.ubtechinc.umap.request.BaseRequest] */
    /* JADX INFO: renamed from: doOnFail, reason: merged with bridge method [inline-methods] */
    public void m159lambda$doOnFail$1$comubtechincumaptaskAsyncRunTask(final CodeException CodeException) {
        cancelTimeout();
        IRealRunTask realRunTask = this.iuMapTask.getRealRunTask();
        if (realRunTask.getRequest().isResponseOnUiThread() && !ThreadUtils.INSTANCE.isInMain()) {
            ThreadUtils.INSTANCE.runInMain(new Runnable() { // from class: com.ubtechinc.umap.task.AsyncRunTask$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m159lambda$doOnFail$1$comubtechincumaptaskAsyncRunTask(CodeException);
                }
            });
            return;
        }
        LogUtils.d(UMapConst.TAG, " AsyncRunTask; doOnFail : CodeException: " + CodeException.getStateMsg() + " " + CodeException.getStateMsg());
        if (realRunTask.isFinished()) {
            LogUtils.d(UMapConst.TAG, " AsyncRunTask; doOnFail isFinished");
            return;
        }
        if (CodeException != null) {
            CodeException.setStateMsg(UMapCodeUtils.getCodeMsg(UMapManager.getInstance().getContext(), CodeException.getCode(), CodeException.getOriginCode()));
        }
        realRunTask.onFail(CodeException);
        IUMapCallback iUMapCallback = this.responseCallback;
        if (iUMapCallback != null) {
            iUMapCallback.onFail(CodeException);
        }
    }
}
