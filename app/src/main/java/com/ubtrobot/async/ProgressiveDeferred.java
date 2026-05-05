package com.ubtrobot.async;

import java.lang.Throwable;

/* JADX INFO: loaded from: classes.dex */
public interface ProgressiveDeferred<D, F extends Throwable, P> extends Deferred<D, F>, ProgressivePromise<D, F, P> {
    @Override // com.ubtrobot.async.Deferred
    ProgressivePromise<D, F, P> promise();

    boolean report(P p);
}
