package com.ubtechinc.umap.task.upload;

import android.text.TextUtils;
import com.ubtechinc.delivery.common.utils.FileUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.delivery.common.utils.StreamUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.callback.IUMapProgressCallback;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.ftp.FtpClientImpl;
import com.ubtechinc.umap.ftp.FtpRequest;
import com.ubtechinc.umap.request.UploadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import com.ubtechinc.umap.utils.MapFileUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import org.apache.commons.net.ftp.FTPClient;

/* JADX INFO: loaded from: classes.dex */
public class UMapFileUploadTask extends BaseUMapTask<UploadRequest, BaseResponse<UploadRequest, Boolean>> {
    IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>> callback;
    FtpClientImpl ftpClientImpl;
    FtpRequest ftpRequest;
    final String TAG = "UMapUploadTask";
    Object ftpLock = new Object();

    public UMapFileUploadTask(IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>> callback) {
        this.callback = callback;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 4;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public boolean cancel() {
        LogUtils.d(UMapConst.TAG, "UMapUploadTask cancel");
        try {
            synchronized (this.ftpLock) {
                FtpClientImpl ftpClientImpl = this.ftpClientImpl;
                if (ftpClientImpl != null) {
                    ftpClientImpl.disconnect();
                }
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
        super.cancel();
        return true;
    }

    private int checkLocalFileSysValid() {
        if (this.request == 0) {
            return UMapCode.ERR_PARAM;
        }
        UMapManager.getInstance().getContext();
        if (MapFileUtils.isSdEnable()) {
            return 0;
        }
        LogUtils.d(UMapConst.TAG, " UMapUploadTask run sdcard not enable");
        return 1001;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0238, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0239, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x024e, code lost:
    
        r0.setCode(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0230, code lost:
    
        r0.setCode(1003);
     */
    /* JADX WARN: Removed duplicated region for block: B:172:0x027c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ubtechinc.umap.response.UploadResponse run() {
        /*
            Method dump skipped, instruction units count: 710
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.umap.task.upload.UMapFileUploadTask.run():com.ubtechinc.umap.response.UploadResponse");
    }

    private int uploadSingleFile(FTPClient ftpClient, File localFile, String remoteFilePath) {
        byte[] bytes;
        String localFilePath = localFile == null ? null : localFile.getAbsolutePath();
        LogUtils.d(UMapConst.TAG, " UMapUploadTask uploadSingleFile localFilePath: " + localFilePath + "; remoteFilePath： " + remoteFilePath);
        if (localFile == null || !localFile.exists() || TextUtils.isEmpty(remoteFilePath)) {
            LogUtils.d(UMapConst.TAG, " UMapUploadTask uploadSingleFile false because param not right, localFilePath: " + localFilePath + "; remoteFilePath： " + remoteFilePath);
            return 1003;
        }
        if (ftpClient == null || !ftpClient.isConnected()) {
            LogUtils.d(UMapConst.TAG, " UMapUploadTask uploadSingleFile false because ftpClient is null or is not connect, localFilePath: " + localFilePath + "; remoteFilePath： " + remoteFilePath);
            return 2000;
        }
        OutputStream os = null;
        FileInputStream fis = null;
        int result = 2002;
        try {
            String remoteFileName = FileUtils.getFileName(remoteFilePath, "/");
            if (TextUtils.isEmpty(remoteFileName)) {
                remoteFileName = remoteFilePath;
            }
            String remoteFolder = FileUtils.getFolder(remoteFilePath, "/");
            if (TextUtils.isEmpty(remoteFolder)) {
                remoteFolder = remoteFilePath;
            }
            Charset localCharset = Charset.forName(this.ftpRequest.getLocalEncoding());
            try {
                Charset remoteCharset = Charset.forName(this.ftpRequest.getServerEncoding());
                if (ftpClient.changeWorkingDirectory(remoteFolder)) {
                    try {
                        String remoteWriteFileName = new String(remoteFileName.getBytes(localCharset), remoteCharset);
                        try {
                            try {
                                LogUtils.d(UMapConst.TAG, " UMapUploadTask uploadSingleFile remoteCurrFolder: " + ftpClient.printWorkingDirectory());
                                os = ftpClient.storeFileStream(remoteWriteFileName);
                                try {
                                    fis = new FileInputStream(localFile);
                                    byte[] bytes2 = new byte[4096];
                                    long localFileSize = localFile.length();
                                    float stepSize = localFileSize / 100;
                                    if (stepSize < 1.0f) {
                                        stepSize = 1.0f;
                                    }
                                    int progressStep = 5;
                                    float readedSize = 0.0f;
                                    float progress = 0.0f;
                                    if (stepSize != 0.0f) {
                                        progress = 0.0f / stepSize;
                                    }
                                    while (true) {
                                        int progressStep2 = progressStep;
                                        int readedLen = fis.read(bytes2);
                                        Charset remoteCharset2 = remoteCharset;
                                        if (readedLen != -1) {
                                            os.write(bytes2, 0, readedLen);
                                            readedSize += readedLen;
                                            float stepSize2 = stepSize;
                                            int newProgress = (int) Math.floor(readedSize / stepSize);
                                            if (newProgress >= 100) {
                                                float progress2 = 100;
                                                bytes = bytes2;
                                                IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>> iUMapProgressCallback = this.callback;
                                                if (iUMapProgressCallback != null) {
                                                    iUMapProgressCallback.onProgressChange((UploadRequest) this.request, progress2);
                                                }
                                                progress = progress2;
                                            } else {
                                                bytes = bytes2;
                                                if (newProgress >= progress + 5.0f) {
                                                    float progress3 = newProgress;
                                                    IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>> iUMapProgressCallback2 = this.callback;
                                                    if (iUMapProgressCallback2 != null) {
                                                        iUMapProgressCallback2.onProgressChange((UploadRequest) this.request, progress3);
                                                    }
                                                    progress = progress3;
                                                }
                                            }
                                            progressStep = progressStep2;
                                            stepSize = stepSize2;
                                            bytes2 = bytes;
                                            remoteCharset = remoteCharset2;
                                        } else {
                                            os.flush();
                                            os.close();
                                            fis.close();
                                            try {
                                                LogUtils.d(UMapConst.TAG, " UMapUploadTask uploadSingleFile remoteFileExists = true localFilePath: " + localFilePath + "; remoteFilePath： " + remoteFilePath);
                                                return 0;
                                            } catch (Throwable th) {
                                                e = th;
                                                result = 0;
                                            }
                                        }
                                    }
                                } catch (Throwable th2) {
                                    e = th2;
                                    result = 2002;
                                }
                            } catch (Throwable th3) {
                                e = th3;
                                result = 2002;
                                os = null;
                            }
                        } catch (Throwable th4) {
                            e = th4;
                            result = 2002;
                        }
                    } catch (Throwable th5) {
                        e = th5;
                        result = 2002;
                    }
                } else {
                    try {
                        try {
                            LogUtils.d(UMapConst.TAG, " UMapUploadTask run changeWorkingDirectory fail remoteFileDir: " + remoteFolder);
                            return 2003;
                        } catch (Throwable th6) {
                            e = th6;
                            result = 2003;
                        }
                    } catch (Throwable th7) {
                        e = th7;
                        result = 2003;
                    }
                }
            } catch (Throwable th8) {
                e = th8;
                result = 2002;
            }
        } catch (Throwable th9) {
            e = th9;
        }
        try {
            e.printStackTrace();
            LogUtils.d(UMapConst.TAG, " UMapUploadTask uploadSingleFile exception: " + e.getMessage() + ";  localFilePath: " + localFilePath + "; remoteFilePath： " + remoteFilePath);
            StreamUtils.closeStream(os);
            StreamUtils.closeStream(fis);
            return result;
        } finally {
            StreamUtils.closeStream(os);
            StreamUtils.closeStream(fis);
        }
    }
}
