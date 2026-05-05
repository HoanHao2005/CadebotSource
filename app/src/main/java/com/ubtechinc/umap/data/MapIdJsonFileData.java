package com.ubtechinc.umap.data;

import com.google.gson.annotations.SerializedName;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapInfo;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapPoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapRoute;
import com.ubtechinc.coreservice.robotcontrol.message.map.QrcodePoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import com.ubtechinc.umap.utils.DataConverter;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MapIdJsonFileData {

    @SerializedName(MapJsonKey.KEY_MAP_INFO)
    private LogicMapInfo logicMapInfo;

    @SerializedName("meta_data")
    private MetaData metaData;

    @SerializedName("point")
    private PointObj pointObj;

    @SerializedName("qr_codes")
    private List<QrcodePoint> qrCodes;
    private List<MapRoute> routes;

    @SerializedName("virtual_paths")
    private List<VirtualPathLine> tracks;

    @SerializedName("virtual_walls")
    private List<VirtualWallLine> virtualWalls;

    @SerializedName("zones")
    private List<com.ubtechinc.coreservice.robotcontrol.message.map.Zone> zones;

    public static MapIdJsonFileData generateByLogicMapData(LogicMapData logicMapData) {
        if (logicMapData == null) {
            return null;
        }
        MapIdJsonFileData fileData = new MapIdJsonFileData();
        fileData.metaData = logicMapData.getMetaData();
        fileData.logicMapInfo = DataConverter.mapInfoToLogicMapInfo(logicMapData.getMapInfo());
        fileData.pointObj = PointObj.generateByPoints(logicMapData.getPoints());
        fileData.routes = logicMapData.getRoutes();
        fileData.qrCodes = logicMapData.getQrCodes();
        fileData.routes = logicMapData.getRoutes();
        fileData.tracks = logicMapData.getTracks();
        fileData.virtualWalls = logicMapData.getVirtualWalls();
        fileData.zones = logicMapData.getZones();
        return fileData;
    }

    public MetaData getMetaData() {
        return this.metaData;
    }

    public void setMetaData(MetaData metaData) {
        this.metaData = metaData;
    }

    public LogicMapInfo getLogicMapInfo() {
        return this.logicMapInfo;
    }

    public void setLogicMapInfo(LogicMapInfo logicMapInfo) {
        this.logicMapInfo = logicMapInfo;
    }

    public PointObj getPointObj() {
        return this.pointObj;
    }

    public void setPointObj(PointObj pointObj) {
        this.pointObj = pointObj;
    }

    public List<MapRoute> getRoutes() {
        return this.routes;
    }

    public void setRoutes(List<MapRoute> routes) {
        this.routes = routes;
    }

    public List<QrcodePoint> getQrCodes() {
        return this.qrCodes;
    }

    public void setQrCodes(List<QrcodePoint> qrCodes) {
        this.qrCodes = qrCodes;
    }

    public List<VirtualPathLine> getTracks() {
        return this.tracks;
    }

    public void setTracks(List<VirtualPathLine> tracks) {
        this.tracks = tracks;
    }

    public List<VirtualWallLine> getVirtualWalls() {
        return this.virtualWalls;
    }

    public void setVirtualWalls(List<VirtualWallLine> virtualWalls) {
        this.virtualWalls = virtualWalls;
    }

    public List<com.ubtechinc.coreservice.robotcontrol.message.map.Zone> getZones() {
        return this.zones;
    }

    public void setZones(List<com.ubtechinc.coreservice.robotcontrol.message.map.Zone> zones) {
        this.zones = zones;
    }

    public static class PointObj {
        private List<LogicMapPoint> list;
        private int page_index;
        private int page_size = 12;
        private int total = 0;

        public static PointObj generateByPoints(List<LogicMapPoint> points) {
            PointObj pointObj = new PointObj();
            pointObj.list = points;
            if (points != null && !points.isEmpty()) {
                pointObj.total = points.size();
                pointObj.page_size = 12;
            }
            return pointObj;
        }

        public List<LogicMapPoint> getList() {
            return this.list;
        }

        public void setList(List<LogicMapPoint> list) {
            this.list = list;
        }

        public int getPage_index() {
            return this.page_index;
        }

        public void setPage_index(int page_index) {
            this.page_index = page_index;
        }

        public int getPage_size() {
            return this.page_size;
        }

        public void setPage_size(int page_size) {
            this.page_size = page_size;
        }

        public int getTotal() {
            return this.total;
        }

        public void setTotal(int total) {
            this.total = total;
        }
    }
}
