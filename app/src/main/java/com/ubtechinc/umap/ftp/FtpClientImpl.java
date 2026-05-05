package com.ubtechinc.umap.ftp;

import android.text.TextUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.data.UMapConst;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Calendar;
import java.util.Map;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPClientConfig;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTPFileFilter;
import org.apache.commons.net.ftp.FTPReply;

/* JADX INFO: loaded from: classes.dex */
public class FtpClientImpl {
    final String TAG = "FtpTransmissionImpl";
    FTPClient ftpClient;

    private void initFtpClient(FtpRequest ftpRequest) {
        if (this.ftpClient == null) {
            this.ftpClient = new FTPClient();
        }
        this.ftpClient.setConnectTimeout(ftpRequest.getConnectTimeout());
        this.ftpClient.setDataTimeout(ftpRequest.getTransmissionTimeout());
        FTPClientConfig config = ftpRequest.getConfig();
        if (config != null) {
            this.ftpClient.configure(config);
        }
    }

    public boolean connect(FtpRequest ftpRequest) {
        if (ftpRequest == null) {
            LogUtils.d(UMapConst.TAG, " FtpTransmissionImpl connect ftpReuqest is null");
            return false;
        }
        String address = ftpRequest.getAddress();
        int port = ftpRequest.getPort();
        if (TextUtils.isEmpty(address)) {
            LogUtils.d(UMapConst.TAG, " FtpTransmissionImpl connect address is null or empty");
            return false;
        }
        String userName = ftpRequest.getUserName();
        String password = ftpRequest.getPassword();
        if (TextUtils.isEmpty(userName) || TextUtils.isEmpty(password)) {
            LogUtils.d(UMapConst.TAG, " FtpTransmissionImpl connect userName or password is null or empty");
            return false;
        }
        try {
            initFtpClient(ftpRequest);
            if (port == -1) {
                try {
                    this.ftpClient.connect(address);
                } catch (IOException e) {
                    LogUtils.d(UMapConst.TAG, " FtpTransmissionImpl connect exception: " + e.getMessage());
                }
            } else {
                try {
                    this.ftpClient.connect(address, port);
                } catch (IOException e2) {
                    LogUtils.d(UMapConst.TAG, " FtpTransmissionImpl connect exception: " + e2.getMessage());
                }
            }
            LogUtils.d(UMapConst.TAG, " FtpTransmissionImpl connect replyString: " + this.ftpClient.getReplyString());
            int replyCode = this.ftpClient.getReplyCode();
            if (!FTPReply.isPositiveCompletion(replyCode)) {
                LogUtils.d(UMapConst.TAG, " FtpTransmissionImpl connect connect not completion, replyCode: " + replyCode);
                forceDisConnect();
                return false;
            }
            try {
                if (!this.ftpClient.login(userName, password)) {
                    return false;
                }
                LogUtils.d(UMapConst.TAG, " FtpTransmissionImpl connect login success, code: " + this.ftpClient.getReplyCode());
            } catch (IOException e3) {
                LogUtils.d(UMapConst.TAG, " FtpTransmissionImpl connect login exception: " + e3.getMessage());
            }
            String localEncoding = ftpRequest.getLocalEncoding();
            Map<String, String> commands = ftpRequest.getCommands();
            if (commands != null && !commands.isEmpty()) {
                for (Map.Entry<String, String> entry : commands.entrySet()) {
                    if (entry != null) {
                        String key = entry.getKey();
                        if (!TextUtils.isEmpty(key)) {
                            String value = entry.getValue();
                            if (FTPReply.isPositiveCompletion(this.ftpClient.sendCommand(key, value)) && FtpConst.CMD_UTF8_ENCODING_KEY.equals(key)) {
                                localEncoding = FtpConst.ENCODING_UTF8;
                            }
                        }
                    }
                }
            }
            this.ftpClient.setFileType(ftpRequest.getFileType());
            this.ftpClient.enterLocalPassiveMode();
            this.ftpClient.setControlEncoding(localEncoding);
            return true;
        } catch (Exception e4) {
            LogUtils.d(UMapConst.TAG, " FtpTransmissionImpl connect exception: " + e4.getMessage());
            disconnect();
            return false;
        }
    }

    public FTPClient getFtpClient() {
        return this.ftpClient;
    }

    public boolean createRemoteDirectory(String dir, String localEncoding, String serverEncoding) throws Throwable {
        int start;
        if (TextUtils.isEmpty(dir)) {
            LogUtils.d("FtpTransmissionImpl createRemoteDirectory dir is empty");
            return false;
        }
        if (TextUtils.isEmpty(localEncoding)) {
            localEncoding = "GBK";
            LogUtils.d("FtpTransmissionImpl createRemoteDirectory localEncoding is empty");
        }
        if (TextUtils.isEmpty(serverEncoding)) {
            serverEncoding = FtpConst.SERVER_ENCODING;
            LogUtils.d("FtpTransmissionImpl createRemoteDirectory serverEncoding is empty");
        }
        if (!isConnected()) {
            LogUtils.d("FtpTransmissionImpl createRemoteDirectory is not connect");
            return false;
        }
        Charset localCharset = Charset.forName(localEncoding);
        Charset serverCharset = Charset.forName(serverEncoding);
        String path = new String(dir.getBytes(localCharset), serverCharset);
        if (!this.ftpClient.changeWorkingDirectory(path)) {
            if (dir.startsWith("/")) {
                start = 1;
            } else {
                start = 0;
            }
            int dirLen = dir.length();
            int end = dir.indexOf("/");
            if (end < 0) {
                end = dirLen;
            }
            do {
                String subStr = dir.substring(start, end);
                String subDir = new String(subStr.getBytes(localCharset), serverCharset);
                if (!this.ftpClient.changeWorkingDirectory(subDir)) {
                    if (!this.ftpClient.makeDirectory(subDir)) {
                        return false;
                    }
                    this.ftpClient.changeWorkingDirectory(subDir);
                }
                start = end + 1;
                end = dir.indexOf("/", start);
                if (end < 0) {
                    end = dirLen;
                }
            } while (end > start);
            return true;
        }
        return true;
    }

    public boolean changeToRemoteDirectory(String dir, String localEncoding, String serverEncoding) throws Throwable {
        if (TextUtils.isEmpty(dir)) {
            LogUtils.d("FtpTransmissionImpl changeToRemoteDirectory dir is empty");
            return false;
        }
        if (TextUtils.isEmpty(localEncoding)) {
            localEncoding = "GBK";
            LogUtils.d("FtpTransmissionImpl changeToRemoteDirectory localEncoding is empty");
        }
        if (TextUtils.isEmpty(serverEncoding)) {
            serverEncoding = FtpConst.SERVER_ENCODING;
            LogUtils.d("FtpTransmissionImpl changeToRemoteDirectory serverEncoding is empty");
        }
        if (!isConnected()) {
            LogUtils.d("FtpTransmissionImpl changeToRemoteDirectory is not connect");
            return false;
        }
        Charset localCharset = Charset.forName(localEncoding);
        Charset serverCharset = Charset.forName(serverEncoding);
        String path = new String(dir.getBytes(localCharset), serverCharset);
        if (!this.ftpClient.changeWorkingDirectory(path)) {
            return false;
        }
        return true;
    }

    public void clearTemps() {
        try {
            changeToRemoteDirectory(FtpConst.REMOTE_DIR, null, null);
            FTPFile[] files = this.ftpClient.listFiles(FtpConst.REMOTE_DIR, new FTPFileFilter() { // from class: com.ubtechinc.umap.ftp.FtpClientImpl.1
                public boolean accept(FTPFile file) {
                    if (file != null && file.getName().endsWith(FtpConst.TEMP_SUFFIX)) {
                        return true;
                    }
                    return false;
                }
            });
            if (files != null && files.length > 0) {
                for (FTPFile file : files) {
                    if (file != null) {
                        Calendar calendar = file.getTimestamp();
                        long ftpFileTime = calendar.getTimeInMillis();
                        LogUtils.d(UMapConst.TAG, " FtpTransmissionImpl clearTemps ftpFileTime: " + ftpFileTime);
                        long currTime = System.currentTimeMillis();
                        if (currTime - ftpFileTime >= 172800000) {
                            if (this.ftpClient.deleteFile(file.getName())) {
                                LogUtils.d(UMapConst.TAG, " FtpTransmissionImpl clearTemps delete success ftpFileName: " + file.getName());
                            } else {
                                LogUtils.d(UMapConst.TAG, " FtpTransmissionImpl clearTemps delete fail ftpFileName: " + file.getName());
                            }
                        }
                    }
                }
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    public void logout() {
        FTPClient fTPClient = this.ftpClient;
        if (fTPClient != null) {
            try {
                try {
                    if (fTPClient.isConnected()) {
                        this.ftpClient.logout();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    LogUtils.d(UMapConst.TAG, " FtpTransmissionImpl logout exception: " + e.getMessage());
                }
            } finally {
                this.ftpClient = null;
            }
        }
    }

    public void disconnect() {
        logout();
        FTPClient fTPClient = this.ftpClient;
        if (fTPClient != null) {
            try {
                try {
                    if (fTPClient.isConnected()) {
                        this.ftpClient.disconnect();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    LogUtils.d(UMapConst.TAG, " FtpTransmissionImpl disconnect exception: " + e.getMessage());
                }
            } finally {
                this.ftpClient = null;
            }
        }
    }

    private void forceDisConnect() {
        FTPClient fTPClient = this.ftpClient;
        if (fTPClient == null) {
            return;
        }
        try {
            try {
                fTPClient.disconnect();
            } catch (IOException e) {
                e.printStackTrace();
                LogUtils.d(UMapConst.TAG, " FtpTransmissionImpl forceDisConnect exception: " + e.getMessage());
            }
        } finally {
            this.ftpClient = null;
        }
    }

    public boolean isDisConnected() {
        FTPClient fTPClient = this.ftpClient;
        return fTPClient == null || !fTPClient.isConnected();
    }

    public boolean isConnected() {
        FTPClient fTPClient = this.ftpClient;
        return fTPClient != null && fTPClient.isConnected();
    }
}
