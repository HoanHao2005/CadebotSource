package com.ubtechinc.umap.data;

import com.google.gson.annotations.SerializedName;
import com.ubtechinc.coreservice.robotcontrol.message.map.LogicMapPoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapRoute;
import com.ubtechinc.coreservice.robotcontrol.message.map.QrcodePoint;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LogicMapData implements Cloneable {
    private String mapFilesMd5;
    MapInfo0 mapInfo;

    @SerializedName("meta_data")
    private MetaData metaData;
    private List<LogicMapPoint> points;
    private List<QrcodePoint> qrCodes;
    private List<MapRoute> routes;
    private List<VirtualPathLine> tracks;
    private List<VirtualWallLine> virtualWalls;
    private List<com.ubtechinc.coreservice.robotcontrol.message.map.Zone> zones;

    public MapInfo0 getMapInfo() {
        return this.mapInfo;
    }

    public void setMapInfo(MapInfo0 mapInfo) {
        this.mapInfo = mapInfo;
    }

    public MetaData getMetaData() {
        return this.metaData;
    }

    public void setMetaData(MetaData metaData) {
        this.metaData = metaData;
    }

    public List<LogicMapPoint> getPoints() {
        return this.points;
    }

    public void setPoints(List<LogicMapPoint> points) {
        this.points = points;
    }

    public List<QrcodePoint> getQrCodes() {
        return this.qrCodes;
    }

    public void setQrCodes(List<QrcodePoint> qrCodes) {
        this.qrCodes = qrCodes;
    }

    public List<MapRoute> getRoutes() {
        return this.routes;
    }

    public void setRoutes(List<MapRoute> routes) {
        this.routes = routes;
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

    public String getMapFilesMd5() {
        return this.mapFilesMd5;
    }

    public void setMapFilesMd5(String mapFilesMd5) {
        this.mapFilesMd5 = mapFilesMd5;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
