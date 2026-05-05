package com.ubtechinc.umap.ftp;

import android.text.TextUtils;
import android.util.ArrayMap;
import java.util.Map;
import org.apache.commons.net.ftp.FTPClientConfig;

/* JADX INFO: loaded from: classes.dex */
public class FtpRequest {
    private Map<String, String> commands;
    private FTPClientConfig config;
    private String address = FtpConst.ADDRESS;
    private int port = 21;
    private String userName = "linaro";
    private String password = "linaro";
    private int connectTimeout = 6000;
    private int transmissionTimeout = 60000;
    private int fileType = 2;
    private String serverEncoding = FtpConst.SERVER_ENCODING;
    private String localEncoding = "GBK";
    private int dataConnectionMode = 2;

    public String getAddress() {
        return this.address;
    }

    public int getPort() {
        return this.port;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getPassword() {
        return this.password;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public int getTransmissionTimeout() {
        return this.transmissionTimeout;
    }

    public Map<String, String> getCommands() {
        return this.commands;
    }

    public int getFileType() {
        return this.fileType;
    }

    public String getServerEncoding() {
        return this.serverEncoding;
    }

    public String getLocalEncoding() {
        return this.localEncoding;
    }

    public int getDataConnectionMode() {
        return this.dataConnectionMode;
    }

    public FTPClientConfig getConfig() {
        return this.config;
    }

    public static class Builder {
        FtpRequest request = new FtpRequest();

        public Builder setAddress(String address) {
            this.request.address = address;
            return this;
        }

        public Builder setPort(int port) {
            this.request.port = port;
            return this;
        }

        public Builder setUserName(String userName) {
            this.request.userName = userName;
            return this;
        }

        public Builder setPassword(String password) {
            this.request.password = password;
            return this;
        }

        public Builder setConnectTimeout(int connectTimeout) {
            this.request.connectTimeout = connectTimeout;
            return this;
        }

        public Builder setTransmissionTimeout(int transmissionTimeout) {
            this.request.transmissionTimeout = transmissionTimeout;
            return this;
        }

        public Builder setCommands(Map<String, String> commands) {
            this.request.commands = commands;
            return this;
        }

        public Builder appendCommand(String key, String value) {
            if (TextUtils.isEmpty(key)) {
                return this;
            }
            if (this.request.commands == null) {
                this.request.commands = new ArrayMap();
            }
            this.request.commands.put(key, value);
            return this;
        }

        public Builder setFileType(int fileType) {
            this.request.fileType = fileType;
            return this;
        }

        public Builder setServerEncoding(String serverEncoding) {
            this.request.serverEncoding = serverEncoding;
            return this;
        }

        public Builder setLocalEncoding(String localEncoding) {
            this.request.localEncoding = localEncoding;
            return this;
        }

        public Builder setDataConnectionMode(int dataConnectionMode) {
            this.request.dataConnectionMode = dataConnectionMode;
            return this;
        }

        public Builder setConfig(FTPClientConfig config) {
            this.request.config = config;
            return this;
        }

        public FtpRequest build() {
            if (this.request.commands == null) {
                this.request.commands = new ArrayMap(1);
                this.request.commands.put(FtpConst.CMD_UTF8_ENCODING_KEY, FtpConst.CMD_UTF8_ENCODING_VAL);
            }
            return this.request;
        }
    }
}
