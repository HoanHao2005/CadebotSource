package com.ubtrobot.async;

import android.os.Handler;
import android.os.Looper;
import java.lang.Throwable;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class ProgressiveDeferredObject<D, F extends Throwable, P> extends AbstractPromise<D, F> implements ProgressiveDeferred<D, F, P> {
    private final List<ProgressCallback<? super P>> mProgressCallbacks;

    public ProgressiveDeferredObject(Executor executor) {
        super(executor);
        this.mProgressCallbacks = new LinkedList();
    }

    public ProgressiveDeferredObject(final Handler handler) {
        super(new Executor() { // from class: com.ubtrobot.async.ProgressiveDeferredObject.1
            @Override // java.util.concurrent.Executor
            public void execute(Runnable command) {
                handler.post(command);
            }
        });
        this.mProgressCallbacks = new LinkedList();
    }

    public ProgressiveDeferredObject() {
        this(new Handler(Looper.getMainLooper()));
    }

    @Override // com.ubtrobot.async.AbstractPromise, com.ubtrobot.async.Deferred
    public boolean resolve(D resolve) {
        return super.resolve(resolve);
    }

    @Override // com.ubtrobot.async.AbstractPromise, com.ubtrobot.async.Deferred
    public boolean reject(F reject) {
        return super.reject(reject);
    }

    @Override // com.ubtrobot.async.ProgressiveDeferred
    public boolean report(final P progress) {
        synchronized (this) {
            if (!isPending()) {
                return false;
            }
            for (final ProgressCallback<? super P> callback : this.mProgressCallbacks) {
                executor().execute(new Runnable() { // from class: com.ubtrobot.async.ProgressiveDeferredObject.2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public void run() {
                        callback.onProgress(progress);
                    }
                });
            }
            return true;
        }
    }

    @Override // com.ubtrobot.async.AbstractPromise, com.ubtrobot.async.Promise
    public ProgressivePromise<D, F, P> done(DoneCallback<? super D> callback) {
        super.done((DoneCallback) callback);
        return this;
    }

    @Override // com.ubtrobot.async.AbstractPromise, com.ubtrobot.async.Promise
    public ProgressivePromise<D, F, P> always(AlwaysCallback<? super D, ? super F> callback) {
        super.always((AlwaysCallback) callback);
        return this;
    }

    @Override // com.ubtrobot.async.AbstractPromise, com.ubtrobot.async.Promise
    public ProgressivePromise<D, F, P> fail(FailCallback<? super F> callback) {
        super.fail((FailCallback) callback);
        return this;
    }

    @Override // com.ubtrobot.async.AbstractPromise, com.ubtrobot.async.Promise
    public ProgressivePromise<D, F, P> cancelled(CancelledCallback callback) {
        super.cancelled(callback);
        return this;
    }

    @Override // com.ubtrobot.async.ProgressivePromise
    public ProgressivePromise<D, F, P> progress(ProgressCallback<? super P> callback) {
        synchronized (this) {
            if (isPending()) {
                this.mProgressCallbacks.add(callback);
            }
        }
        return this;
    }

    @Override // com.ubtrobot.async.AbstractPromise
    public Executor executor() {
        return super.executor();
    }

    @Override // com.ubtrobot.async.Deferred
    public ProgressivePromise<D, F, P> promise() {
        return this;
    }
}
