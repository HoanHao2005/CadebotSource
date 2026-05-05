package com.ubtrobot.async;

import java.lang.Throwable;

/* JADX INFO: loaded from: classes.dex */
public interface Function<T, R, F extends Throwable> {
    R apply(T t) throws Throwable;
}
