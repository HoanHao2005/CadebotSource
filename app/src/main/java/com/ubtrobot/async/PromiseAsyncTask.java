package com.ubtrobot.async;

import android.os.Handler;
import java.lang.Throwable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class PromiseAsyncTask<D, F extends Throwable> extends AsyncTask<D, F> {
    private Promise<D, F> mPromise;

    protected abstract Promise<D, F> doStart();

    public PromiseAsyncTask(Executor executor) {
        super(executor);
    }

    public PromiseAsyncTask(Handler handler) {
        super(handler);
    }

    public PromiseAsyncTask() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ubtrobot.async.AsyncTask
    protected final void onStart() {
        synchronized (this) {
            this.mPromise = doStart().done(new DoneCallback<D>() { // from class: com.ubtrobot.async.PromiseAsyncTask.2
                @Override // com.ubtrobot.async.DoneCallback
                public void onDone(D done) {
                    PromiseAsyncTask.this.resolve(done);
                }
            }).fail(new FailCallback<F>() { // from class: com.ubtrobot.async.PromiseAsyncTask.1
                @Override // com.ubtrobot.async.FailCallback
                public void onFail(F fail) {
                    PromiseAsyncTask.this.reject(fail);
                }
            });
        }
    }

    @Override // com.ubtrobot.async.AsyncTask
    protected final void onCancel() {
        super.onCancel();
        synchronized (this) {
            Promise<D, F> promise = this.mPromise;
            if (promise != null) {
                promise.cancel();
            }
        }
    }
}
