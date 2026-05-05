package com.ubtechinc.umap.request;

/* JADX INFO: loaded from: classes.dex */
public class RelocationRequest extends BaseRequest {
    protected float theta;
    protected float x;
    protected float y;

    public float getX() {
        return this.x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return this.y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public float getTheta() {
        return this.theta;
    }

    public void setTheta(float theta) {
        this.theta = theta;
    }

    public static class Builder {
        RelocationRequest request = new RelocationRequest();

        public Builder setMapId(String mapId) {
            this.request.mapId = mapId;
            return this;
        }

        public Builder setRetryTimes(int retryTimes) {
            this.request.retryTimes = retryTimes;
            return this;
        }

        public Builder setTimeout(long timeout) {
            this.request.timeout = timeout;
            return this;
        }

        public Builder setResponseOnUiThread(boolean responseOnUiThread) {
            this.request.responseOnUiThread = responseOnUiThread;
            return this;
        }

        public Builder setToPackage(String toPackage) {
            this.request.toPackage = toPackage;
            return this;
        }

        public Builder setReadMd5(boolean readMd5) {
            this.request.readMd5 = readMd5;
            return this;
        }

        public Builder setByRemoteClient(boolean byRemoteClient) {
            this.request.byRemoteClient = byRemoteClient;
            return this;
        }

        public Builder setX(float x) {
            this.request.x = x;
            return this;
        }

        public Builder setY(float y) {
            this.request.y = y;
            return this;
        }

        public Builder setTheta(float theta) {
            this.request.theta = theta;
            return this;
        }

        public RelocationRequest build() {
            return this.request;
        }
    }
}
