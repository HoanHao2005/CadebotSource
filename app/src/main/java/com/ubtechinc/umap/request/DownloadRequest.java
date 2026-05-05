package com.ubtechinc.umap.request;

/* JADX INFO: loaded from: classes.dex */
public class DownloadRequest extends BaseRequest {
    protected boolean autoUnZip = true;
    protected String loadFileDir;
    protected String loadFileName;
    protected String remoteFileDir;
    protected String remoteFileName;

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

    public boolean isAutoUnZip() {
        return this.autoUnZip;
    }

    public void setLoadFileDir(String loadFileDir) {
        this.loadFileDir = loadFileDir;
    }

    public void setLoadFileName(String loadFileName) {
        this.loadFileName = loadFileName;
    }

    public void setRemoteFileDir(String remoteFileDir) {
        this.remoteFileDir = remoteFileDir;
    }

    public void setRemoteFileName(String remoteFileName) {
        this.remoteFileName = remoteFileName;
    }

    public static class Builder {
        DownloadRequest request = new DownloadRequest();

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

        public Builder setRetryTimes(int retryTimes) {
            this.request.retryTimes = retryTimes;
            return this;
        }

        public Builder setTimeout(long timeout) {
            this.request.timeout = timeout;
            return this;
        }

        public Builder setAutoUnZip(boolean autoUnZip) {
            this.request.autoUnZip = autoUnZip;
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

        public DownloadRequest build() {
            return this.request;
        }
    }
}
