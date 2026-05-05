package com.ubtechinc.umap.request;

/* JADX INFO: loaded from: classes.dex */
public class UpgradeSingleRequest extends BaseRequest {
    private boolean autoFixIds;
    private boolean autoUploadToRobot = true;

    public boolean isAutoUploadToRobot() {
        return this.autoUploadToRobot;
    }

    public void setAutoUploadToRobot(boolean autoUploadToRobot) {
        this.autoUploadToRobot = autoUploadToRobot;
    }

    public boolean isAutoFixIds() {
        return this.autoFixIds;
    }

    public void setAutoFixIds(boolean autoFixIds) {
        this.autoFixIds = autoFixIds;
    }

    public static class Builder {
        UpgradeSingleRequest request = new UpgradeSingleRequest();

        public Builder setMapId(String mapId) {
            this.request.mapId = mapId;
            return this;
        }

        public Builder setAutoUploadToRobot(boolean autoUploadToRobot) {
            this.request.autoUploadToRobot = autoUploadToRobot;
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

        public Builder setAutoFixIds(boolean autoFixIds) {
            this.request.autoFixIds = autoFixIds;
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

        public UpgradeSingleRequest build() {
            return this.request;
        }
    }
}
