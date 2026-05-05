package com.ubtechinc.umap.request;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class UpgradeRequest extends BaseRequest {
    private boolean autoFixIds;
    private boolean autoUploadToRobot = true;
    List<String> mapIds;

    public List<String> getMapIds() {
        return this.mapIds;
    }

    public void setMapIds(List<String> mapIds) {
        this.mapIds = mapIds;
    }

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
        UpgradeRequest request = new UpgradeRequest();

        public Builder setMapId(String mapId) {
            this.request.mapId = mapId;
            return this;
        }

        public Builder setMapIds(List<String> mapIds) {
            this.request.mapIds = mapIds;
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

        public Builder setAutoUploadToRobot(boolean autoUploadToRobot) {
            this.request.autoUploadToRobot = autoUploadToRobot;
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

        public UpgradeRequest build() {
            return this.request;
        }
    }
}
