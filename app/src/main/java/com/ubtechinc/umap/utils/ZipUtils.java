package com.ubtechinc.umap.utils;

import android.text.TextUtils;
import com.ubtechinc.delivery.common.utils.FileUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.delivery.common.utils.StreamUtils;
import com.ubtechinc.umap.data.UMapConst;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream;
import org.apache.commons.compress.archivers.tar.TarArchiveOutputStream;
import org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream;

/* JADX INFO: loaded from: classes.dex */
public class ZipUtils {
    static final int BUFER_SIZE = 8192;

    public static Boolean tar(File srcFile, TarArchiveOutputStream taros, String baseDir) throws IOException {
        if (srcFile == null || !srcFile.exists() || taros == null) {
            return true;
        }
        if (srcFile.isFile()) {
            byte[] buffer = new byte[8192];
            FileInputStream fis = null;
            TarArchiveEntry tarArchiveEntry = null;
            try {
                taros.setLongFileMode(3);
                fis = new FileInputStream(srcFile);
                tarArchiveEntry = new TarArchiveEntry(baseDir + srcFile.getName());
                tarArchiveEntry.setSize(srcFile.length());
                tarArchiveEntry.setModTime(srcFile.lastModified());
                taros.putArchiveEntry(tarArchiveEntry);
                while (true) {
                    int len = fis.read(buffer);
                    if (len == -1) {
                        break;
                    }
                    taros.write(buffer, 0, len);
                }
                taros.flush();
                StreamUtils.closeStream(fis);
                try {
                    taros.closeArchiveEntry();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable e2) {
                try {
                    e2.printStackTrace();
                    StreamUtils.closeStream(fis);
                    if (tarArchiveEntry != null) {
                        try {
                            taros.closeArchiveEntry();
                        } catch (IOException e3) {
                            throw new RuntimeException(e3);
                        }
                    }
                    return false;
                } catch (Throwable e4) {
                    StreamUtils.closeStream(fis);
                    if (tarArchiveEntry != null) {
                        try {
                            taros.closeArchiveEntry();
                        } catch (IOException e5) {
                            throw new RuntimeException(e5);
                        }
                    }
                    throw e4;
                }
            }
        } else {
            File[] files = srcFile.listFiles();
            for (File file : files) {
                if (!tar(file, taros, baseDir + srcFile.getName() + File.separator).booleanValue()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Boolean tarGz(java.lang.String r17, java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.umap.utils.ZipUtils.tarGz(java.lang.String, java.lang.String):java.lang.Boolean");
    }

    public static Boolean unTarGz(String sourcePath, String targetPath) {
        String targetPath2;
        String sourcePath2;
        String targetPath3;
        LogUtils.d(UMapConst.TAG, " unTarGz sourcePath: " + sourcePath + "; targetPath: " + targetPath);
        if (TextUtils.isEmpty(sourcePath)) {
            LogUtils.d(UMapConst.TAG, " unTarGz sourcePath is empty");
            return false;
        }
        String sourcePath3 = FileUtils.fixFileSeparator(sourcePath);
        File sourceFile = new File(sourcePath3);
        if (!sourceFile.exists()) {
            LogUtils.d(UMapConst.TAG, " unTarGz sourcePath is not exists");
            return false;
        }
        String sourceFileNameNoSuffix = sourceFile.getName();
        int suffixIndex = sourceFileNameNoSuffix.lastIndexOf(".");
        if (suffixIndex > 0) {
            sourceFileNameNoSuffix.substring(0, suffixIndex);
        }
        if (!TextUtils.isEmpty(targetPath)) {
            targetPath2 = targetPath;
        } else {
            targetPath2 = FileUtils.getFolder(sourcePath3);
        }
        if (TextUtils.isEmpty(targetPath2)) {
            LogUtils.d(UMapConst.TAG, " unTarGz targetPath is empty");
            return false;
        }
        String targetPath4 = FileUtils.fixFileSeparator(targetPath2);
        File targetFolder = new File(targetPath4);
        if (!targetFolder.exists() || !targetFolder.isDirectory()) {
            targetFolder.mkdirs();
        }
        InputStream is = null;
        InputStream gzipCompressorInputStream = null;
        TarArchiveInputStream taris = null;
        byte[] buffer = new byte[8192];
        FileOutputStream fos = null;
        boolean result = false;
        try {
            is = new FileInputStream(sourceFile);
            gzipCompressorInputStream = new GzipCompressorInputStream(is);
            taris = new TarArchiveInputStream(gzipCompressorInputStream);
            while (true) {
                TarArchiveEntry tarArchiveEntry = taris.getNextTarEntry();
                if (tarArchiveEntry == null) {
                    break;
                }
                String name = tarArchiveEntry.getName();
                boolean isFolder = false;
                if (!name.endsWith(File.separator)) {
                    sourcePath2 = sourcePath3;
                } else {
                    try {
                        sourcePath2 = sourcePath3;
                    } catch (Throwable th) {
                        e = th;
                    }
                    try {
                        name = name.substring(0, name.length() - 1);
                        isFolder = true;
                    } catch (Throwable th2) {
                        e = th2;
                        try {
                            e.printStackTrace();
                            LogUtils.d(UMapConst.TAG, " unTarGz Throwable:" + e.getMessage());
                            return Boolean.valueOf(result);
                        } finally {
                            StreamUtils.closeStream(taris);
                            StreamUtils.closeStream(gzipCompressorInputStream);
                            StreamUtils.closeStream(is);
                            StreamUtils.closeStream(fos);
                        }
                    }
                }
                try {
                    targetPath3 = targetPath4;
                } catch (Throwable th3) {
                    e = th3;
                }
                try {
                    File f = new File(targetPath4 + File.separator + name);
                    if (f.isDirectory() || isFolder) {
                        File f2 = f;
                        f2.mkdirs();
                        sourcePath3 = sourcePath2;
                        targetPath4 = targetPath3;
                    } else {
                        File parent = f.getParentFile();
                        if (!parent.exists()) {
                            parent.mkdirs();
                        }
                        fos = new FileOutputStream(f);
                        while (true) {
                            int len = taris.read(buffer);
                            String name2 = name;
                            if (len == -1) {
                                break;
                            }
                            fos.write(buffer, 0, len);
                            name = name2;
                        }
                        f.setLastModified(tarArchiveEntry.getLastModifiedDate().getTime());
                        fos.flush();
                        fos.close();
                        sourcePath3 = sourcePath2;
                        targetPath4 = targetPath3;
                    }
                } catch (Throwable th4) {
                    e = th4;
                    e.printStackTrace();
                    LogUtils.d(UMapConst.TAG, " unTarGz Throwable:" + e.getMessage());
                    return Boolean.valueOf(result);
                }
            }
            result = true;
        } catch (Throwable th5) {
            e = th5;
        }
        return Boolean.valueOf(result);
    }
}
