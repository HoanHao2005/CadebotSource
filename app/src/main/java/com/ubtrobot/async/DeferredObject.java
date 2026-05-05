package com.ubtrobot.async;

import android.os.Handler;
import android.os.Looper;
import java.lang.Throwable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class DeferredObject<D, F extends Throwable> extends AbstractPromise<D, F> implements Deferred<D, F> {
    public DeferredObject(Executor executor) {
        super(executor);
    }

    public DeferredObject(final Handler handler) {
        super(new Executor() { // from class: com.ubtrobot.async.DeferredObject.1
            @Override // java.util.concurrent.Executor
            public void execute(Runnable command) {
                handler.post(command);
            }
        });
    }

    public DeferredObject() {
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

    @Override // com.ubtrobot.async.AbstractPromise
    public Executor executor() {
        return super.executor();
    }

    @Override // com.ubtrobot.async.Deferred
    public Promise<D, F> promise() {
        return this;
    }
}
