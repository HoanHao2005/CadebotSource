package com.ubtrobot.async;

import java.lang.Throwable;

/* JADX INFO: loaded from: classes.dex */
public class ReturnInputFunction<T, F extends Throwable> implements Function<T, T, F> {
    @Override // com.ubtrobot.async.Function
    public T apply(T t) {
        return t;
    }
}
