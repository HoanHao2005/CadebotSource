package com.ubtrobot.async;

import android.os.Handler;
import android.os.Looper;
import java.lang.Throwable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class ProgressiveAsyncTask<D, F extends Throwable, P> extends AsyncTask<D, F> {
    private final ProgressiveDeferredObject<D, F, P> mDeferred;

    public ProgressiveAsyncTask(Executor executor) {
        this(new ProgressiveDeferredObject(executor));
    }

    private ProgressiveAsyncTask(ProgressiveDeferredObject<D, F, P> deferred) {
        super(deferred, deferred.executor());
        this.mDeferred = deferred;
    }

    public ProgressiveAsyncTask(Handler handler) {
        this(new ProgressiveDeferredObject(handler));
    }

    public ProgressiveAsyncTask() {
        this(new ProgressiveDeferredObject(new Handler(Looper.getMainLooper())));
    }

    public boolean report(P progress) {
        return this.mDeferred.report(progress);
    }

    @Override // com.ubtrobot.async.AsyncTask
    public ProgressivePromise<D, F, P> promise() {
        return this.mDeferred.promise();
    }
}
