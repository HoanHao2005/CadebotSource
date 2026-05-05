package com.ubtechinc.umap.request;

/* JADX INFO: loaded from: classes.dex */
public class BaseRequest {
    protected boolean byRemoteClient;
    protected int currentStep;
    protected String mapId;
    protected boolean readMd5;
    protected long timeout;
    protected String toPackage;
    protected int retryTimes = 3;
    protected boolean responseOnUiThread = true;

    public String getMapId() {
        return this.mapId;
    }

    public void setMapId(String mapId) {
        this.mapId = mapId;
    }

    public int getRetryTimes() {
        return this.retryTimes;
    }

    public void setRetryTimes(int retryTimes) {
        this.retryTimes = retryTimes;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public void setTimeout(long timeout) {
        this.timeout = timeout;
    }

    public boolean isResponseOnUiThread() {
        return this.responseOnUiThread;
    }

    public void setResponseOnUiThread(boolean responseOnUiThread) {
        this.responseOnUiThread = responseOnUiThread;
    }

    public String getToPackage() {
        return this.toPackage;
    }

    public void setToPackage(String toPackage) {
        this.toPackage = toPackage;
    }

    public int getCurrentStep() {
        return this.currentStep;
    }

    public void setCurrentStep(int currentStep) {
        this.currentStep = currentStep;
    }

    public boolean isReadMd5() {
        return this.readMd5;
    }

    public void setReadMd5(boolean readMd5) {
        this.readMd5 = readMd5;
    }

    public boolean isByRemoteClient() {
        return this.byRemoteClient;
    }

    public void setByRemoteClient(boolean byRemoteClient) {
        this.byRemoteClient = byRemoteClient;
    }

    public static class Builder {
        protected BaseRequest request = newRequest();

        protected BaseRequest newRequest() {
            return new BaseRequest();
        }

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

        public Builder setCurrentStep(int currentStep) {
            this.request.currentStep = currentStep;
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

        public BaseRequest build() {
            return this.request;
        }
    }
}
