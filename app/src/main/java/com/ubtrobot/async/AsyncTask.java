package com.ubtrobot.async;

import android.os.Handler;
import android.os.Looper;
import java.lang.Throwable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class AsyncTask<D, F extends Throwable> {
    private final Deferred<D, F> mDeferred;
    private final Executor mExecutor;
    private volatile boolean mStarted;

    protected abstract void onStart();

    public AsyncTask(Executor executor) {
        this.mDeferred = new DeferredObject(executor);
        this.mExecutor = executor;
        observeCancel();
    }

    private void observeCancel() {
        this.mDeferred.cancelled(new CancelledCallback() { // from class: com.ubtrobot.async.AsyncTask.1
            @Override // com.ubtrobot.async.CancelledCallback
            public void onCancelled() {
                AsyncTask.this.onCancel();
            }
        });
    }

    public AsyncTask(Handler handler) {
        DeferredObject<D, F> deferred = new DeferredObject<>(handler);
        this.mDeferred = deferred;
        this.mExecutor = deferred.executor();
        observeCancel();
    }

    public AsyncTask() {
        this(new Handler(Looper.getMainLooper()));
    }

    AsyncTask(Deferred<D, F> deferred, Executor executor) {
        this.mDeferred = deferred;
        this.mExecutor = executor;
        observeCancel();
    }

    public boolean start() {
        synchronized (this.mDeferred) {
            if (this.mStarted) {
                return false;
            }
            this.mStarted = true;
            this.mExecutor.execute(new Runnable() { // from class: com.ubtrobot.async.AsyncTask.2
                @Override // java.lang.Runnable
                public void run() {
                    AsyncTask.this.onStart();
                }
            });
            return true;
        }
    }

    public boolean isStarted() {
        return this.mStarted;
    }

    public boolean cancel() {
        synchronized (this.mDeferred) {
            if (!this.mStarted) {
                return false;
            }
            return this.mDeferred.cancel();
        }
    }

    protected void onCancel() {
    }

    public boolean isCanceled() {
        return promise().isCanceled();
    }

    public boolean resolve(D resolve) {
        return this.mDeferred.resolve(resolve);
    }

    public boolean reject(F reject) {
        return this.mDeferred.reject(reject);
    }

    public Promise<D, F> promise() {
        return this.mDeferred.promise();
    }
}
