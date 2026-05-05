package com.ubtechinc.umap.callback;

import com.ubtechinc.delivery.common.exception.CodeException;

/* JADX INFO: loaded from: classes.dex */
public interface IUMapCallback<T> {
    void onFail(CodeException exception);

    void onStart();

    void onSuccess(T response);
}
