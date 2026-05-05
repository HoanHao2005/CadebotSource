package com.ubtechinc.umap.data;

/* JADX INFO: loaded from: classes.dex */
public class PointContentItem {
    private OriginCoordinate originCoordinate;

    public OriginCoordinate getOriginCoordinate() {
        return this.originCoordinate;
    }

    public void setOriginCoordinate(OriginCoordinate originCoordinate) {
        this.originCoordinate = originCoordinate;
    }

    public static class OriginCoordinate {
        private int keyFrame_index;
        private double offset_theta;
        private double offset_x;
        private double offset_y;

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
    }
}
