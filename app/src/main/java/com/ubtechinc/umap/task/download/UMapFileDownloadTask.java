package com.ubtechinc.umap.task.download;

import android.text.TextUtils;
import com.ubtechinc.delivery.common.utils.FileUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.delivery.common.utils.StreamUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.callback.IUMapProgressCallback;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.ftp.FtpClientImpl;
import com.ubtechinc.umap.ftp.FtpConst;
import com.ubtechinc.umap.ftp.FtpRequest;
import com.ubtechinc.umap.request.DownloadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import com.ubtechinc.umap.utils.MapFileUtils;
import com.ubtechinc.umap.utils.ZipUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;

/* JADX INFO: loaded from: classes.dex */
public class UMapFileDownloadTask extends BaseUMapTask<DownloadRequest, BaseResponse<DownloadRequest, Boolean>> {
    IUMapProgressCallback<DownloadRequest, BaseResponse<DownloadRequest, Boolean>> callback;
    FtpClientImpl ftpClientImpl;
    FtpRequest ftpRequest;
    final String TAG = "UMapDownloadTask";
    Object ftpLock = new Object();

    public UMapFileDownloadTask(IUMapProgressCallback<DownloadRequest, BaseResponse<DownloadRequest, Boolean>> callback) {
        this.callback = callback;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 3;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public boolean cancel() {
        FtpClientImpl ftpClientImpl;
        LogUtils.d(UMapConst.TAG, "UMapDownloadTask cancel");
        synchronized (this.ftpLock) {
            try {
                ftpClientImpl = this.ftpClientImpl;
            } finally {
            }
            if (ftpClientImpl != null) {
                ftpClientImpl.disconnect();
            }
        }
        super.cancel();
        return true;
    }

    private int checkLocalFileSysValid() {
        if (this.request == 0) {
            return UMapCode.ERR_PARAM;
        }
        UMapManager.getInstance().getContext();
        if (!MapFileUtils.isSdEnable()) {
            return 1001;
        }
        if (MapFileUtils.isSdStorageSpaceEnough(UMapConst.MIN_AVAILABLE_SIZE)) {
            return 0;
        }
        return 1002;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0280, code lost:
    
        if (r3 == 0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0282, code lost:
    
        r0.setCode(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x020f, code lost:
    
        if (com.ubtechinc.umap.utils.MapFileUtils.isSdStorageSpaceEnough(r16.getSize()) != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0211, code lost:
    
        r0.setCode(1002);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x021f, code lost:
    
        com.ubtechinc.delivery.common.utils.LogUtils.d(com.ubtechinc.umap.data.UMapConst.TAG, " UMapDownloadTask run no enought space for ftp file: " + r16.getName());
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0235, code lost:
    
        r3 = r14 + java.io.File.separator;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x024e, code lost:
    
        if (android.text.TextUtils.isEmpty(r5) == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0250, code lost:
    
        r15 = r3 + r16.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0268, code lost:
    
        r15 = r3 + r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x027b, code lost:
    
        r3 = downloadSingleFile(r0, r16, r15);
     */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ubtechinc.umap.response.DownloadResponse run() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 802
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.umap.task.download.UMapFileDownloadTask.run():com.ubtechinc.umap.response.DownloadResponse");
    }

    private int downloadSingleFile(FTPClient ftpClient, FTPFile ftpFile, String localFilePath) {
        int result;
        float stepSize;
        float readedSize;
        String localFileTempPath;
        int result2;
        float progress;
        String remoteFilePath = ftpFile.getName();
        LogUtils.d(UMapConst.TAG, " UMapDownloadTask downloadSingleFile localFilePath: " + localFilePath + "; remoteFilePath： " + remoteFilePath);
        if (ftpFile == null || TextUtils.isEmpty(remoteFilePath)) {
            LogUtils.d(UMapConst.TAG, " UMapDownloadTask downloadSingleFile false because param not right, localFilePath: " + localFilePath + "; remoteFilePath： " + remoteFilePath);
            return 1003;
        }
        if (ftpClient == null || !ftpClient.isConnected()) {
            LogUtils.d(UMapConst.TAG, " UMapDownloadTask downloadSingleFile false because ftpClient is null or is not connect, localFilePath: " + localFilePath + "; remoteFilePath： " + remoteFilePath);
            return 2000;
        }
        FileOutputStream fos = null;
        InputStream is = null;
        String localFileTempPath2 = null;
        File writeFile = null;
        boolean isTemp = false;
        try {
            LogUtils.d(UMapConst.TAG, " UMapDownloadTask uploadSingleFile remoteCurrFolder: " + ftpClient.printWorkingDirectory());
            Charset localCharset = Charset.forName(this.ftpRequest.getLocalEncoding());
            Charset remoteCharset = Charset.forName(this.ftpRequest.getServerEncoding());
            String newString = new String(ftpFile.getName().getBytes(localCharset), remoteCharset);
            is = ftpClient.retrieveFileStream(newString);
            byte[] bytes = new byte[4096];
            result = 2002;
            long totalSize = ftpFile.getSize();
            float stepSize2 = totalSize / 100.0f;
            if (stepSize2 >= 1.0f) {
                stepSize = stepSize2;
            } else {
                stepSize = 1.0f;
            }
            float progress2 = 0.0f;
            if (stepSize != 0.0f) {
                progress2 = 0.0f / stepSize;
            }
            try {
                FileUtils.makeDirs(localFilePath);
                if (MapFileUtils.getSdAvailableSize() >= 3 * totalSize) {
                    readedSize = 0.0f;
                    String localFileTempPath3 = localFilePath + FtpConst.TEMP_SUFFIX;
                    isTemp = true;
                    localFileTempPath = localFileTempPath3;
                } else {
                    readedSize = 0.0f;
                    isTemp = false;
                    localFileTempPath = localFilePath;
                }
            } catch (Throwable th) {
                e = th;
                localFileTempPath2 = null;
            }
            try {
                writeFile = new File(localFileTempPath);
                if (!writeFile.exists()) {
                    writeFile.createNewFile();
                }
                fos = new FileOutputStream(writeFile);
                while (true) {
                    long totalSize2 = totalSize;
                    byte[] bytes2 = bytes;
                    int readLen = is.read(bytes2);
                    Charset localCharset2 = localCharset;
                    if (readLen == -1) {
                        break;
                    }
                    fos.write(bytes2, 0, readLen);
                    readedSize += readLen;
                    int newProgress = (int) Math.floor(readedSize / stepSize);
                    if (newProgress >= 100) {
                        progress = 100;
                        IUMapProgressCallback<DownloadRequest, BaseResponse<DownloadRequest, Boolean>> iUMapProgressCallback = this.callback;
                        if (iUMapProgressCallback != null) {
                            iUMapProgressCallback.onProgressChange((DownloadRequest) this.request, progress);
                        }
                    } else {
                        float progress3 = newProgress;
                        if (progress3 >= progress2 + 5.0f) {
                            progress = newProgress;
                            LogUtils.d(UMapConst.TAG, " UMapDownloadTask downloadSingleFile newProgress: " + progress);
                            IUMapProgressCallback<DownloadRequest, BaseResponse<DownloadRequest, Boolean>> iUMapProgressCallback2 = this.callback;
                            if (iUMapProgressCallback2 != null) {
                                iUMapProgressCallback2.onProgressChange((DownloadRequest) this.request, progress);
                            }
                        } else {
                            totalSize = totalSize2;
                            bytes = bytes2;
                            localCharset = localCharset2;
                        }
                    }
                    progress2 = progress;
                    totalSize = totalSize2;
                    bytes = bytes2;
                    localCharset = localCharset2;
                }
                fos.flush();
                fos.close();
                is.close();
                if (isTemp) {
                    File localFile = new File(localFilePath);
                    if (localFile.exists()) {
                        try {
                            if (localFile.delete()) {
                                LogUtils.d(UMapConst.TAG, " UMapDownloadTask downloadSingleFile remoteFileExists = true and delete succcess localFilePath: " + localFilePath + "; remoteFilePath： " + remoteFilePath);
                            } else {
                                LogUtils.d(UMapConst.TAG, " UMapDownloadTask downloadSingleFile remoteFileExists = true and delete false localFilePath: " + localFilePath + "; remoteFilePath： " + remoteFilePath);
                            }
                        } catch (Throwable e) {
                            e.printStackTrace();
                            LogUtils.d(UMapConst.TAG, " UMapDownloadTask downloadSingleFile remoteFileExists = true and delete exception: " + e.getMessage() + "; localFilePath: " + localFilePath + "; remoteFilePath： " + remoteFilePath);
                        }
                    } else {
                        LogUtils.d(UMapConst.TAG, " UMapDownloadTask downloadSingleFile remoteFileExists = false localFilePath: " + localFilePath + "; remoteFilePath： " + remoteFilePath);
                    }
                    if (FileUtils.copyFile(localFileTempPath, localFilePath, true)) {
                        LogUtils.d(UMapConst.TAG, " UMapDownloadTask downloadSingleFile rename true tempFile: " + localFileTempPath + " to  localFilePath: " + localFilePath + "; remoteFilePath： " + remoteFilePath);
                        if (((DownloadRequest) this.request).isAutoUnZip() && localFilePath.endsWith(UMapConst.MAP_SUFFIX)) {
                            boolean unzipResult = ZipUtils.unTarGz(localFilePath, null).booleanValue();
                            LogUtils.d(UMapConst.TAG, " UMapDownloadTask downloadSingleFile unzipResult：" + unzipResult);
                        }
                        result2 = 0;
                    } else {
                        LogUtils.d(UMapConst.TAG, " UMapDownloadTask downloadSingleFile rename false tempFile: " + localFileTempPath + " to  localFilePath: " + localFilePath + "; remoteFilePath： " + remoteFilePath);
                        result2 = 2002;
                    }
                } else {
                    result2 = 0;
                }
                StreamUtils.closeStream(fos);
                StreamUtils.closeStream(is);
                if (!isTemp) {
                    return result2;
                }
                try {
                    if (!writeFile.exists()) {
                        return result2;
                    }
                    writeFile.delete();
                    return result2;
                } catch (Throwable e2) {
                    e2.printStackTrace();
                    return result2;
                }
            } catch (Throwable th2) {
                e = th2;
                localFileTempPath2 = localFileTempPath;
                try {
                    e.printStackTrace();
                    LogUtils.d(UMapConst.TAG, " UMapDownloadTask downloadSingleFile exception: " + e.getMessage() + ";  localFilePath: " + localFilePath + "; remoteFilePath： " + remoteFilePath);
                    StreamUtils.closeStream(fos);
                    StreamUtils.closeStream(is);
                    if (isTemp && writeFile != null) {
                        try {
                            if (writeFile.exists()) {
                                writeFile.delete();
                            }
                        } catch (Throwable e3) {
                            e3.printStackTrace();
                        }
                    }
                    return result;
                } catch (Throwable th3) {
                    StreamUtils.closeStream(fos);
                    StreamUtils.closeStream(is);
                    if (isTemp && writeFile != null) {
                        try {
                            if (writeFile.exists()) {
                                writeFile.delete();
                                throw th3;
                            }
                            throw th3;
                        } catch (Throwable e4) {
                            e4.printStackTrace();
                            throw th3;
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            e = th4;
            result = 2002;
        }
    }
}
