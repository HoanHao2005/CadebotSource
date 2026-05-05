package com.ubtrobot.async;

import java.lang.Throwable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public interface Promise<D, F extends Throwable> extends Cancelable {
    Promise<D, F> always(AlwaysCallback<? super D, ? super F> alwaysCallback);

    Promise<D, F> cancelled(CancelledCallback cancelledCallback);

    Promise<D, F> done(DoneCallback<? super D> doneCallback);

    Promise<D, F> fail(FailCallback<? super F> failCallback);

    D get() throws Throwable;

    D get(long j, TimeUnit timeUnit) throws Throwable;

    F getFail();

    D getInterruptibly(long j, TimeUnit timeUnit) throws Throwable;

    boolean isPending();

    boolean isRejected();

    boolean isResolved();

    int state();
}
