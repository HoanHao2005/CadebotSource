package com.ubtechinc.umap.request;

/* JADX INFO: loaded from: classes.dex */
public class ReadRequest extends BaseRequest {
    protected String customMapFilePath;
    protected String loadFileDir;
    protected String loadFileName;
    protected boolean readOnlyUMapData;
    protected int readType;
    protected String targetId;
    protected String targetType;
    protected String[] targetTypes;
    protected boolean updateByUMap;

    public String getLoadFileDir() {
        return this.loadFileDir;
    }

    public String getLoadFileName() {
        return this.loadFileName;
    }

    public int getReadType() {
        return this.readType;
    }

    public String getTargetType() {
        return this.targetType;
    }

    public String getTargetId() {
        return this.targetId;
    }

    public boolean isUpdateByUMap() {
        return this.updateByUMap;
    }

    public boolean isReadOnlyUMapData() {
        return this.readOnlyUMapData;
    }

    public String[] getTargetTypes() {
        return this.targetTypes;
    }

    public String getCustomMapFilePath() {
        return this.customMapFilePath;
    }

    public void setCustomMapFilePath(String customMapFilePath) {
        this.customMapFilePath = customMapFilePath;
    }

    public static class Builder {
        ReadRequest request = new ReadRequest();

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

        public Builder setReadType(int readType) {
            this.request.readType = readType;
            return this;
        }

        public Builder setTargetType(String targetType) {
            this.request.targetType = targetType;
            return this;
        }

        public Builder setTargetTypes(String[] targetTypes) {
            this.request.targetTypes = targetTypes;
            return this;
        }

        public Builder setTargetId(String targetId) {
            this.request.targetId = targetId;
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

        public Builder setUpdateByUMap(boolean updateByUMap) {
            this.request.updateByUMap = updateByUMap;
            return this;
        }

        public Builder setReadOnlyUMapData(boolean readOnlyUMapData) {
            this.request.readOnlyUMapData = readOnlyUMapData;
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

        public Builder setCustomMapFilePath(String customMapFilePath) {
            this.request.customMapFilePath = customMapFilePath;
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

        public ReadRequest build() {
            return this.request;
        }
    }
}
