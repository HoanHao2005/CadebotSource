package com.ubtechinc.umap.data;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ProviderPath extends Element {
    private List<ElementContent> contentList;
    private String name;
    private List<Point> pointList;

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Point> getPointList() {
        return this.pointList;
    }

    public void setPointList(List<Point> pointList) {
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
        List<Point> list = this.pointList;
        if (list != null) {
            for (Element item : list) {
                if (item != null) {
                    item.fixIds();
                }
            }
        }
    }

    public Path toPath() {
        Path newData = new Path();
        newData.setName(this.name);
        newData.setId(this.id);
        newData.setExternalId(this.externalId);
        newData.setTempId(this.tempId);
        newData.setContentList(this.contentList);
        if (this.pointList != null) {
            List<Element> points = new ArrayList<>(this.pointList.size());
            for (Point item : this.pointList) {
                if (item != null) {
                    points.add(item);
                }
            }
            newData.setPointList(points);
        }
        return newData;
    }

    public static List<Path> toPaths(List<ProviderPath> providerGroups) {
        if (providerGroups == null || providerGroups.isEmpty()) {
            return null;
        }
        List<Path> groups = new ArrayList<>(providerGroups.size());
        for (ProviderPath item : providerGroups) {
            if (item != null) {
                groups.add(item.toPath());
            }
        }
        return groups;
    }
}
