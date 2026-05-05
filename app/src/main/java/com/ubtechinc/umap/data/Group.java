package com.ubtechinc.umap.data;

import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Group extends Element {
    private String name;
    private List<Element> pointList;

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Element> getPointList() {
        return this.pointList;
    }

    public void setPointList(List<Element> pointList) {
        this.pointList = pointList;
    }

    @Override // com.ubtechinc.umap.data.Element
    public void fixIds() {
        super.fixIds();
        List<Element> list = this.pointList;
        if (list != null) {
            for (Element item : list) {
                if (item != null) {
                    item.fixIds();
                }
            }
        }
    }

    @Override // com.ubtechinc.umap.data.Element
    public boolean externalIdNullExists() {
        if (TextUtils.isEmpty(this.externalId)) {
            return true;
        }
        List<Element> list = this.pointList;
        if (list != null) {
            for (Element item : list) {
                if (item != null && item.externalIdNullExists()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
