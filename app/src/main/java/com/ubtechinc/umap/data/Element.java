package com.ubtechinc.umap.data;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class Element {
    protected String externalId;
    protected String id;
    protected String tempId;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getExternalId() {
        return this.externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public String getTempId() {
        return this.tempId;
    }

    public void setTempId(String tempId) {
        this.tempId = tempId;
    }

    public void fixIds() {
        if (TextUtils.isEmpty(this.externalId)) {
            this.externalId = this.id;
        }
    }

    public boolean externalIdNullExists() {
        if (TextUtils.isEmpty(this.externalId)) {
            return true;
        }
        return false;
    }
}
