package com.ubtechinc.umap.request;

/* JADX INFO: loaded from: classes.dex */
public class ModifyMapNameRequest extends BaseRequest {
    private String newMapName;

    public String getNewMapName() {
        return this.newMapName;
    }

    public void setNewMapName(String newMapName) {
        this.newMapName = newMapName;
    }

    public static class Builder {
        ModifyMapNameRequest request = new ModifyMapNameRequest();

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

        public Builder setCurrentStep(int currentStep) {
            this.request.currentStep = currentStep;
            return this;
        }

        public Builder setNewMapName(String newMapName) {
            this.request.newMapName = newMapName;
            return this;
        }

        public Builder setByRemoteClient(boolean byRemoteClient) {
            this.request.byRemoteClient = byRemoteClient;
            return this;
        }

        public ModifyMapNameRequest build() {
            return this.request;
        }
    }
}
