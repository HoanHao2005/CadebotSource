package com.ubtechinc.umap.data;

import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Path extends Element {
    private List<ElementContent> contentList;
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

    public List<ElementContent> getContentList() {
        return this.contentList;
    }

    public void setContentList(List<ElementContent> contentList) {
        this.contentList = contentList;
    }

    public String getDefaulType() {
        String type = null;
        List<ElementContent> list = this.contentList;
        if (list == null || list.isEmpty()) {
            return null;
        }
        int l = this.contentList.size();
        for (int i = 0; i < l; i++) {
            ElementContent elementContent = this.contentList.get(i);
            if (elementContent != null) {
                type = elementContent.getCode();
                if (!TextUtils.isEmpty(type)) {
                    break;
                }
            }
        }
        return type;
    }

    public ElementContent getElementByCode(String code) {
        List<ElementContent> list;
        if (TextUtils.isEmpty(code) || (list = this.contentList) == null || list.isEmpty()) {
            return null;
        }
        for (ElementContent elementContent : this.contentList) {
            if (elementContent != null && code.equals(elementContent.getCode())) {
                return elementContent;
            }
        }
        return null;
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
