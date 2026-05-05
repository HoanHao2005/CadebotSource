package com.ubtechinc.umap.data;

import com.google.gson.annotations.SerializedName;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapRoute;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.utils.MapDataUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MapJsonFileData {

    @SerializedName("points")
    List<MapJsonPoint> allPoints;

    @SerializedName(UMapJsonKey.KEY_CLIFF_DATAS)
    List<UMapData.Line> cliffDatas;

    @SerializedName(UMapJsonKey.KEY_LIMIT_SPEED_AREAS)
    List<UMapData.Line> limitSpeedAreas;
    UMapData.MetaData metadata;

    @SerializedName("point")
    List<UMapData.Point> points;

    @SerializedName(UMapJsonKey.KEY_QRCODES)
    List<UMapData.QrCode> qrCodes;
    transient List<MapRoute> routes;
    String[] tag_points;

    @SerializedName("virtual_path")
    List<VirtualPathLine> tracks;
    String[] user_makers;
    int version = 0;

    @SerializedName("virtual_wall")
    List<VirtualWallLine> virtualWalls;
    List<MapJsonRelateId> virtual_paths;
    List<MapJsonRelateId> virtual_walls;

    @SerializedName(UMapJsonKey.KEY_WAY_PATHS)
    List<UMapData.Line> wayPaths;

    @SerializedName("zone")
    List<com.ubtechinc.coreservice.robotcontrol.message.map.Zone> zones;

    public static MapJsonFileData generateByUMapData(UMapData uMapData) {
        if (uMapData == null) {
            return null;
        }
        MapJsonFileData fileData = new MapJsonFileData();
        fileData.cliffDatas = uMapData.getCliffDatas();
        fileData.limitSpeedAreas = uMapData.getLimitSpeedAreas();
        fileData.metadata = uMapData.getMetadata();
        fileData.points = uMapData.getPoints();
        fileData.qrCodes = uMapData.getQrCodes();
        fileData.tracks = uMapData.getTracks();
        fileData.virtualWalls = uMapData.getVirtualWalls();
        fileData.zones = uMapData.getZones();
        fileData.wayPaths = uMapData.getWayPaths();
        fileData.user_makers = MapDataUtils.uMapPointsToUserMakers(uMapData.getPoints());
        return fileData;
    }

    public int getVersion() {
        return this.version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public List<UMapData.Line> getCliffDatas() {
        return this.cliffDatas;
    }

    public void setCliffDatas(List<UMapData.Line> cliffDatas) {
        this.cliffDatas = cliffDatas;
    }

    public List<UMapData.Line> getLimitSpeedAreas() {
        return this.limitSpeedAreas;
    }

    public void setLimitSpeedAreas(List<UMapData.Line> limitSpeedAreas) {
        this.limitSpeedAreas = limitSpeedAreas;
    }

    public UMapData.MetaData getMetadata() {
        return this.metadata;
    }

    public void setMetadata(UMapData.MetaData metadata) {
        this.metadata = metadata;
    }

    public List<UMapData.Point> getPoints() {
        return this.points;
    }

    public void setPoints(List<UMapData.Point> points) {
        this.points = points;
    }

    public List<UMapData.QrCode> getQrCodes() {
        return this.qrCodes;
    }

    public void setQrCodes(List<UMapData.QrCode> qrCodes) {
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

    public List<UMapData.Line> getWayPaths() {
        return this.wayPaths;
    }

    public void setWayPaths(List<UMapData.Line> wayPaths) {
        this.wayPaths = wayPaths;
    }

    public List<MapRoute> getRoutes() {
        return this.routes;
    }

    public void setRoutes(List<MapRoute> routes) {
        this.routes = routes;
    }

    public List<com.ubtechinc.coreservice.robotcontrol.message.map.Zone> getZones() {
        return this.zones;
    }

    public void setZones(List<com.ubtechinc.coreservice.robotcontrol.message.map.Zone> zones) {
        this.zones = zones;
    }

    public List<MapJsonPoint> getAllPoints() {
        return this.allPoints;
    }

    public void setAllPoints(List<MapJsonPoint> allPoints) {
        this.allPoints = allPoints;
    }

    public List<MapJsonRelateId> getVirtual_paths() {
        return this.virtual_paths;
    }

    public void setVirtual_paths(List<MapJsonRelateId> virtual_paths) {
        this.virtual_paths = virtual_paths;
    }

    public List<MapJsonRelateId> getVirtual_walls() {
        return this.virtual_walls;
    }

    public void setVirtual_walls(List<MapJsonRelateId> virtual_walls) {
        this.virtual_walls = virtual_walls;
    }

    public String[] getTag_points() {
        return this.tag_points;
    }

    public void setTag_points(String[] tag_points) {
        this.tag_points = tag_points;
    }

    public String[] getUser_makers() {
        return this.user_makers;
    }

    public void setUser_makers(String[] user_makers) {
        this.user_makers = user_makers;
    }
}
