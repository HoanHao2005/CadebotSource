package com.ubtechinc.umap.data;

/* JADX INFO: loaded from: classes.dex */
public class MapInfo {
    private String floorName;
    private int floorNum;
    private int height;
    private String mapName;
    private double[] origin;
    private int ownerId;
    private double resolution;
    private int width;

    public String getMapName() {
        return this.mapName;
    }

    public void setMapName(String mapName) {
        this.mapName = mapName;
    }

    public int getOwnerId() {
        return this.ownerId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public int getFloorNum() {
        return this.floorNum;
    }

    public void setFloorNum(int floorNum) {
        this.floorNum = floorNum;
    }

    public String getFloorName() {
        return this.floorName;
    }

    public void setFloorName(String floorName) {
        this.floorName = floorName;
    }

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
