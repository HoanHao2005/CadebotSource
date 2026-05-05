package com.ubtechinc.umap.request;

/* JADX INFO: loaded from: classes.dex */
public class UploadRequest extends BaseRequest {
    protected String cloudDownloadedMapFilePath;
    protected Object currStepObj;
    protected String loadFileDir;
    protected String loadFileName;
    protected int ownerId;
    protected String remoteFileDir;
    protected String remoteFileName;
    protected boolean usingMap;
    protected boolean zipDirAndUpload = true;

    public String getLoadFileDir() {
        return this.loadFileDir;
    }

    public String getLoadFileName() {
        return this.loadFileName;
    }

    public String getRemoteFileDir() {
        return this.remoteFileDir;
    }

    public String getRemoteFileName() {
        return this.remoteFileName;
    }

    public boolean isZipDirAndUpload() {
        return this.zipDirAndUpload;
    }

    public int getOwnerId() {
        return this.ownerId;
    }

    public boolean isUsingMap() {
        return this.usingMap;
    }

    public Object getCurrStepObj() {
        return this.currStepObj;
    }

    public void setCurrStepObj(Object currStepObj) {
        this.currStepObj = currStepObj;
    }

    public String getCloudDownloadedMapFilePath() {
        return this.cloudDownloadedMapFilePath;
    }

    public void setCloudDownloadedMapFilePath(String cloudDownloadedMapFilePath) {
        this.cloudDownloadedMapFilePath = cloudDownloadedMapFilePath;
    }

    public static class Builder {
        UploadRequest request = new UploadRequest();

        public Builder setMapId(String mapId) {
            this.request.mapId = mapId;
            return this;
        }

        public Builder setLoadFileDir(String loadFileDir) {
            this.request.loadFileDir = loadFileDir;
            return this;
        }

        public Builder setLoadFileName(String loadFileName) {
            this.request.loadFileName = loadFileName;
            return this;
        }

        public Builder setRemoteFileDir(String remoteFileDir) {
            this.request.remoteFileDir = remoteFileDir;
            return this;
        }

        public Builder setRemoteFileName(String remoteFileName) {
            this.request.remoteFileName = remoteFileName;
            return this;
        }

        public Builder setZipDirAndUpload(boolean zipDirAndUpload) {
            this.request.zipDirAndUpload = zipDirAndUpload;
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

        public Builder setOwnerId(int ownerId) {
            this.request.ownerId = ownerId;
            return this;
        }

        public Builder setUsingMap(boolean usingMap) {
            this.request.usingMap = usingMap;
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

        public Builder setCloudDownloadedMapFilePath(String cloudDownloadedMapFilePath) {
            this.request.cloudDownloadedMapFilePath = cloudDownloadedMapFilePath;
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

        public UploadRequest build() {
            return this.request;
        }
    }
}
