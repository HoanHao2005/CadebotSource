package com.ubtechinc.umap.data;

import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Line extends Element {
    private List<ElementContent> contentList;
    private String endPointId;
    private String externalEndPointId;
    private String externalStartPointId;
    private int messageType;
    private String name;
    private String startPointId;
    private String tempEndPointId;
    private String tempStartPointId;
    private String traceId;
    private int bidirectional = 3;
    private int orientation = 1;

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getExternalStartPointId() {
        return this.externalStartPointId;
    }

    public void setExternalStartPointId(String externalStartPointId) {
        this.externalStartPointId = externalStartPointId;
    }

    public String getExternalEndPointId() {
        return this.externalEndPointId;
    }

    public void setExternalEndPointId(String externalEndPointId) {
        this.externalEndPointId = externalEndPointId;
    }

    public String getTempStartPointId() {
        return this.tempStartPointId;
    }

    public void setTempStartPointId(String tempStartPointId) {
        this.tempStartPointId = tempStartPointId;
    }

    public String getTempEndPointId() {
        return this.tempEndPointId;
    }

    public void setTempEndPointId(String tempEndPointId) {
        this.tempEndPointId = tempEndPointId;
    }

    public String getStartPointId() {
        return this.startPointId;
    }

    public void setStartPointId(String startPointId) {
        this.startPointId = startPointId;
    }

    public String getEndPointId() {
        return this.endPointId;
    }

    public void setEndPointId(String endPointId) {
        this.endPointId = endPointId;
    }

    public int getBidirectional() {
        return this.bidirectional;
    }

    public void setBidirectional(int bidirectional) {
        this.bidirectional = bidirectional;
    }

    public int getOrientation() {
        return this.orientation;
    }

    public void setOrientation(int orientation) {
        this.orientation = orientation;
    }

    public int getMessageType() {
        return this.messageType;
    }

    public void setMessageType(int messageType) {
        this.messageType = messageType;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public void setTraceId(String traceId) {
        this.traceId = traceId;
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
        if (TextUtils.isEmpty(this.externalStartPointId)) {
            this.externalStartPointId = this.startPointId;
        }
        if (TextUtils.isEmpty(this.externalEndPointId)) {
            this.externalEndPointId = this.endPointId;
        }
    }

    @Override // com.ubtechinc.umap.data.Element
    public boolean externalIdNullExists() {
        return TextUtils.isEmpty(this.externalId) || TextUtils.isEmpty(this.externalStartPointId) || TextUtils.isEmpty(this.externalEndPointId);
    }
}
