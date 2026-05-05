package com.ubtechinc.cadebot_demo.map.interfaces;

/* JADX INFO: loaded from: classes7.dex */
public interface CommonCallback<R> {
    void onFail(int i, String str);

    void onStart();

    void onSuccess(R r);
}
