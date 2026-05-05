package com.ubtechinc.umap.data;

import com.google.gson.annotations.SerializedName;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapRoute;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.utils.DateUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PwFileData {

    @SerializedName(UMapJsonKey.KEY_CLIFF_DATAS)
    List<UMapData.Line> cliffDatas;

    @SerializedName(UMapJsonKey.KEY_LIMIT_SPEED_AREAS)
    List<UMapData.Line> limitSpeedAreas;

    @SerializedName("point")
    List<UMapData.Point> points;
    Property property;

    @SerializedName(UMapJsonKey.KEY_QRCODES)
    List<UMapData.QrCode> qrCodes;
    List<MapRoute> routes;

    @SerializedName("virtual_path")
    List<VirtualPathLine> tracks;

    @SerializedName("virtual_wall")
    List<VirtualWallLine> virtualWalls;

    @SerializedName(UMapJsonKey.KEY_WAY_PATHS)
    List<UMapData.Line> wayPaths;

    @SerializedName("zone")
    List<com.ubtechinc.coreservice.robotcontrol.message.map.Zone> zones;

    public static PwFileData generateByUMapData(UMapData uMapData) {
        if (uMapData == null) {
            return null;
        }
        PwFileData fileData = new PwFileData();
        fileData.cliffDatas = uMapData.getCliffDatas();
        fileData.limitSpeedAreas = uMapData.getLimitSpeedAreas();
        fileData.property = Property.generateByMetaData(uMapData.getMetadata());
        fileData.points = uMapData.getPoints();
        fileData.qrCodes = uMapData.getQrCodes();
        fileData.tracks = uMapData.getTracks();
        fileData.virtualWalls = uMapData.getVirtualWalls();
        fileData.zones = uMapData.getZones();
        fileData.wayPaths = uMapData.getWayPaths();
        return fileData;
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

    public Property getProperty() {
        return this.property;
    }

    public void setProperty(Property property) {
        this.property = property;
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

    public static class Property {
        private int bmp_h;
        private int bmp_w;
        private double bmp_x;
        private double bmp_y;
        private String modify_time;
        private double resolution;

        public static Property generateByMetaData(UMapData.MetaData metaData) {
            if (metaData == null) {
                return null;
            }
            Property property = new Property();
            property.bmp_w = metaData.getWidth();
            property.bmp_h = metaData.getHeight();
            double[] origin = metaData.getOrigin();
            if (origin != null) {
                if (origin.length > 0) {
                    property.bmp_x = origin[0] / metaData.getResolution();
                }
                if (origin.length > 1) {
                    property.bmp_y = (origin[1] / metaData.getResolution()) + ((double) metaData.getHeight());
                }
            }
            property.resolution = metaData.getResolution();
            property.modify_time = DateUtils.generateMapModifyTime();
            return property;
        }

        public int getBmp_w() {
            return this.bmp_w;
        }

        public void setBmp_w(int bmp_w) {
            this.bmp_w = bmp_w;
        }

        public int getBmp_h() {
            return this.bmp_h;
        }

        public void setBmp_h(int bmp_h) {
            this.bmp_h = bmp_h;
        }

        public double getBmp_x() {
            return this.bmp_x;
        }

        public void setBmp_x(double bmp_x) {
            this.bmp_x = bmp_x;
        }

        public double getBmp_y() {
            return this.bmp_y;
        }

        public void setBmp_y(double bmp_y) {
            this.bmp_y = bmp_y;
        }

        public String getModify_time() {
            return this.modify_time;
        }

        public void setModify_time(String modify_time) {
            this.modify_time = modify_time;
        }

        public double getResolution() {
            return this.resolution;
        }

        public void setResolution(double resolution) {
            this.resolution = resolution;
        }
    }
}
