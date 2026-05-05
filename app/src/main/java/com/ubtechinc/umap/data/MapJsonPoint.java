package com.ubtechinc.umap.data;

/* JADX INFO: loaded from: classes.dex */
public class MapJsonPoint {
    private int keyFrame_index;
    private double offset_theta;
    private double offset_x;
    private double offset_y;
    private String point_id;
    private double theta;
    private double x;
    private double y;

    public String getPoint_id() {
        return this.point_id;
    }

    public void setPoint_id(String point_id) {
        this.point_id = point_id;
    }

    public int getKeyFrame_index() {
        return this.keyFrame_index;
    }

    public void setKeyFrame_index(int keyFrame_index) {
        this.keyFrame_index = keyFrame_index;
    }

    public double getOffset_x() {
        return this.offset_x;
    }

    public void setOffset_x(double offset_x) {
        this.offset_x = offset_x;
    }

    public double getOffset_y() {
        return this.offset_y;
    }

    public void setOffset_y(double offset_y) {
        this.offset_y = offset_y;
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
