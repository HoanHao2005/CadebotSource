package com.ubtrobot.async;

import java.lang.Throwable;

/* JADX INFO: loaded from: classes.dex */
public interface Deferred<D, F extends Throwable> extends Promise<D, F> {
    Promise<D, F> promise();

    boolean reject(F f);

    boolean resolve(D d);
}
