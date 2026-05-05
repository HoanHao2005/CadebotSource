package com.ubtechinc.umap.data;

import android.text.TextUtils;
import com.google.gson.Gson;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Zone extends Element {
    private List<ElementContent> contentList;
    private List<Element> edgeList;
    private int messageType;
    private String name;
    private List<Element> pointList;
    private String traceId;

    public int getMessageType() {
        return this.messageType;
    }

    public void setMessageType(int messageType) {
        this.messageType = messageType;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public void setTraceId(String traceId) {
        this.traceId = traceId;
    }

    public List<Element> getPointList() {
        return this.pointList;
    }

    public void setPointList(List<Element> pointList) {
        this.pointList = pointList;
    }

    public List<Element> getEdgeList() {
        return this.edgeList;
    }

    public void setEdgeList(List<Element> edgeList) {
        this.edgeList = edgeList;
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

    public float getLimitSpeed() {
        List<ElementContent> list = this.contentList;
        if (list == null || list.isEmpty()) {
            return 0.3f;
        }
        Gson gson = new Gson();
        int l = this.contentList.size();
        for (int i = 0; i < l; i++) {
            ElementContent elementContent = this.contentList.get(i);
            if (elementContent != null) {
                String contentStr = elementContent.getContent();
                if (TextUtils.isEmpty(contentStr)) {
                    continue;
                } else {
                    ZoneContentItem zoneContentItem = null;
                    try {
                        zoneContentItem = (ZoneContentItem) gson.fromJson(contentStr, ZoneContentItem.class);
                    } catch (Throwable e) {
                        e.printStackTrace();
                    }
                    if (zoneContentItem != null) {
                        float speed = zoneContentItem.getLimit_speed();
                        return speed;
                    }
                }
            }
        }
        return 0.3f;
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
        List<Element> list2 = this.edgeList;
        if (list2 != null) {
            for (Element item2 : list2) {
                if (item2 != null) {
                    item2.fixIds();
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
        }
        List<Element> list2 = this.edgeList;
        if (list2 != null) {
            for (Element item2 : list2) {
                if (item2 != null && item2.externalIdNullExists()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
