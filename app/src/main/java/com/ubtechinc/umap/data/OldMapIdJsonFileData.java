package com.ubtechinc.umap.data;

import com.google.gson.annotations.SerializedName;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapInfo;
import com.ubtechinc.umap.data.MapIdJsonFileData;

/* JADX INFO: loaded from: classes.dex */
public class OldMapIdJsonFileData {

    @SerializedName(MapJsonKey.KEY_MAP_INFO)
    private LogicMapInfo logicMapInfo;

    @SerializedName("point")
    private MapIdJsonFileData.PointObj pointObj;

    public LogicMapInfo getLogicMapInfo() {
        return this.logicMapInfo;
    }

    public void setLogicMapInfo(LogicMapInfo logicMapInfo) {
        this.logicMapInfo = logicMapInfo;
    }

    public MapIdJsonFileData.PointObj getPointObj() {
        return this.pointObj;
    }

    public void setPointObj(MapIdJsonFileData.PointObj pointObj) {
        this.pointObj = pointObj;
    }
}
