package com.ubtrobot.async;

import java.lang.Throwable;

/* JADX INFO: loaded from: classes.dex */
public interface ProgressivePromise<D, F extends Throwable, P> extends Promise<D, F> {
    @Override // com.ubtrobot.async.Promise
    ProgressivePromise<D, F, P> always(AlwaysCallback<? super D, ? super F> alwaysCallback);

    @Override // com.ubtrobot.async.Promise
    ProgressivePromise<D, F, P> cancelled(CancelledCallback cancelledCallback);

    @Override // com.ubtrobot.async.Promise
    ProgressivePromise<D, F, P> done(DoneCallback<? super D> doneCallback);

    @Override // com.ubtrobot.async.Promise
    ProgressivePromise<D, F, P> fail(FailCallback<? super F> failCallback);

    ProgressivePromise<D, F, P> progress(ProgressCallback<? super P> progressCallback);
}
