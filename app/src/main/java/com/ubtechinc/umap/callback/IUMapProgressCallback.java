package com.ubtechinc.umap.callback;

import com.ubtechinc.umap.request.BaseRequest;

/* JADX INFO: loaded from: classes.dex */
public interface IUMapProgressCallback<R extends BaseRequest, T> extends IUMapCallback<T> {
    void onProgressChange(R request, float process);
}
