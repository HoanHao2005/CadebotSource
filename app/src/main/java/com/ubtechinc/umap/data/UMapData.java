package com.ubtechinc.umap.data;

import com.google.gson.annotations.SerializedName;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualPathLine;
import com.ubtechinc.coreservice.robotcontrol.message.map.VirtualWallLine;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class UMapData {

    @SerializedName(UMapJsonKey.KEY_CLIFF_DATAS)
    List<Line> cliffDatas;

    @SerializedName(UMapJsonKey.KEY_LIMIT_SPEED_AREAS)
    List<Line> limitSpeedAreas;
    int[][] mapdata;
    MetaData metadata;

    @SerializedName("point")
    List<Point> points;

    @SerializedName(UMapJsonKey.KEY_QRCODES)
    List<QrCode> qrCodes;

    @SerializedName("virtual_path")
    List<VirtualPathLine> tracks;

    @SerializedName("virtual_wall")
    List<VirtualWallLine> virtualWalls;

    @SerializedName(UMapJsonKey.KEY_WAY_PATHS)
    List<Line> wayPaths;

    @SerializedName("zone")
    transient List<com.ubtechinc.coreservice.robotcontrol.message.map.Zone> zones;

    public List<Line> getCliffDatas() {
        return this.cliffDatas;
    }

    public void setCliffDatas(List<Line> cliffDatas) {
        this.cliffDatas = cliffDatas;
    }

    public List<Line> getLimitSpeedAreas() {
        return this.limitSpeedAreas;
    }

    public void setLimitSpeedAreas(List<Line> limitSpeedAreas) {
        this.limitSpeedAreas = limitSpeedAreas;
    }

    public int[][] getMapdata() {
        return this.mapdata;
    }

    public void setMapdata(int[][] mapdata) {
        this.mapdata = mapdata;
    }

    public MetaData getMetadata() {
        return this.metadata;
    }

    public void setMetadata(MetaData metadata) {
        this.metadata = metadata;
    }

    public List<Point> getPoints() {
        return this.points;
    }

    public void setPoints(List<Point> points) {
        this.points = points;
    }

    public List<QrCode> getQrCodes() {
        return this.qrCodes;
    }

    public void setQrCodes(List<QrCode> qrCodes) {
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

    public List<Line> getWayPaths() {
        return this.wayPaths;
    }

    public void setWayPaths(List<Line> wayPaths) {
        this.wayPaths = wayPaths;
    }

    public List<com.ubtechinc.coreservice.robotcontrol.message.map.Zone> getZones() {
        return this.zones;
    }

    public void setZones(List<com.ubtechinc.coreservice.robotcontrol.message.map.Zone> zones) {
        this.zones = zones;
    }

    public static class MetaData {

        @SerializedName("free_thresh")
        private double freeThresh;
        private int height;

        @SerializedName("modify_time")
        private String modifyTime;
        private int negate;

        @SerializedName("occupied_thresh")
        private double occupied_thresh;
        private double[] origin;
        private double resolution;
        private int width;

        public int getWidth() {
            return this.width;
        }

        public void setWidth(int width) {
            this.width = width;
        }

        public int getHeight() {
            return this.height;
        }

        public void setHeight(int height) {
            this.height = height;
        }

        public double getResolution() {
            return this.resolution;
        }

        public void setResolution(double resolution) {
            this.resolution = resolution;
        }

        public String getModifyTime() {
            return this.modifyTime;
        }

        public void setModifyTime(String modifyTime) {
            this.modifyTime = modifyTime;
        }

        public int getNegate() {
            return this.negate;
        }

        public void setNegate(int negate) {
            this.negate = negate;
        }

        public double getFreeThresh() {
            return this.freeThresh;
        }

        public void setFreeThresh(double freeThresh) {
            this.freeThresh = freeThresh;
        }

        public double getOccupied_thresh() {
            return this.occupied_thresh;
        }

        public void setOccupied_thresh(double occupied_thresh) {
            this.occupied_thresh = occupied_thresh;
        }

        public double[] getOrigin() {
            return this.origin;
        }

        public void setOrigin(double[] origin) {
            this.origin = origin;
        }

        public double getOriginX() {
            double[] dArr = this.origin;
            if (dArr == null || dArr.length < 1) {
                return 0.0d;
            }
            return dArr[0];
        }

        public void initOrigin() {
            double[] dArr = this.origin;
            if (dArr == null) {
                this.origin = new double[3];
            } else if (dArr.length < 3) {
                double[] newOrigin = new double[3];
                System.arraycopy(dArr, 0, newOrigin, 0, dArr.length);
                this.origin = newOrigin;
            }
        }

        public void setOriginX(double x) {
            initOrigin();
            this.origin[0] = x;
        }

        public double getOriginY() {
            double[] dArr = this.origin;
            if (dArr == null || dArr.length < 2) {
                return 0.0d;
            }
            return dArr[1];
        }

        public void setOriginY(double y) {
            initOrigin();
            this.origin[1] = y;
        }

        public double getOriginTheta() {
            double[] dArr = this.origin;
            if (dArr == null || dArr.length < 3) {
                return 0.0d;
            }
            return dArr[2];
        }

        public void setOriginTheta(double theta) {
            initOrigin();
            this.origin[2] = theta;
        }
    }

    public static class Point {
        String id;

        @SerializedName("keyFrame_index")
        int keyFrameIndex;

        @SerializedName("offest_y")
        double offestY;

        @SerializedName("offset_theta")
        double offsetTheta;

        @SerializedName("offset_x")
        double offsetX;
        double theta;
        double x;
        double y;

        public String getId() {
            return this.id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public int getKeyFrameIndex() {
            return this.keyFrameIndex;
        }

        public void setKeyFrameIndex(int keyFrameIndex) {
            this.keyFrameIndex = keyFrameIndex;
        }

        public double getOffsetX() {
            return this.offsetX;
        }

        public void setOffsetX(double offsetX) {
            this.offsetX = offsetX;
        }

        public double getOffestY() {
            return this.offestY;
        }

        public void setOffestY(double offestY) {
            this.offestY = offestY;
        }

        public double getOffsetTheta() {
            return this.offsetTheta;
        }

        public void setOffsetTheta(double offsetTheta) {
            this.offsetTheta = offsetTheta;
        }

        public double getX() {
            return this.x;
        }

        public void setX(double x) {
            this.x = x;
        }

        public double getY() {
            return this.y;
        }

        public void setY(double y) {
            this.y = y;
        }

        public double getTheta() {
            return this.theta;
        }

        public void setTheta(double theta) {
            this.theta = theta;
        }
    }

    public static class QrCode {
        String id;
        int keyFrame_index;
        double offest_x;
        double offest_y;
        double offset_theta;
        double theta;
        double x;
        double y;

        public String getId() {
            return this.id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public int getKeyFrame_index() {
            return this.keyFrame_index;
        }

        public void setKeyFrame_index(int keyFrame_index) {
            this.keyFrame_index = keyFrame_index;
        }

        public double getOffest_x() {
            return this.offest_x;
        }

        public void setOffest_x(double offest_x) {
            this.offest_x = offest_x;
        }

        public double getOffest_y() {
            return this.offest_y;
        }

        public void setOffest_y(double offest_y) {
            this.offest_y = offest_y;
        }

        public double getOffset_theta() {
            return this.offset_theta;
        }

        public void setOffset_theta(double offset_theta) {
            this.offset_theta = offset_theta;
        }

        public double getX() {
            return this.x;
        }

        public void setX(double x) {
            this.x = x;
        }

        public double getY() {
            return this.y;
        }

        public void setY(double y) {
            this.y = y;
        }

        public double getTheta() {
            return this.theta;
        }

        public void setTheta(double theta) {
            this.theta = theta;
        }
    }

    public static class Line {
        private double[] data;
        private String type;

        public double[] getData() {
            return this.data;
        }

        public void setData(double[] data) {
            this.data = data;
        }

        public String getType() {
            return this.type;
        }

        public void setType(String type) {
            this.type = type;
        }
    }
}
