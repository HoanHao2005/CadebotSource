package com.ubtechinc.umap.utils;

import android.text.TextUtils;
import java.io.File;
import java.security.MessageDigest;
import java.util.List;
import kotlin.UByte;

/* JADX INFO: loaded from: classes.dex */
public class Md5Utils {
    public static String getFileMD5(String filePath) {
        if (TextUtils.isEmpty(filePath)) {
            return null;
        }
        return getFileMD5(new File(filePath), true);
    }

    public static String getFileMD5(String filePath, boolean autoAppend0) {
        if (TextUtils.isEmpty(filePath)) {
            return null;
        }
        return getFileMD5(new File(filePath), autoAppend0);
    }

    public static String getFileMD5(File file) {
        return getFileMD5(file, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getFileMD5(java.io.File r8, boolean r9) {
        /*
            r0 = 0
            if (r8 == 0) goto L54
            boolean r1 = r8.exists()
            if (r1 == 0) goto L54
            boolean r1 = r8.isFile()
            if (r1 != 0) goto L10
            goto L54
        L10:
            r1 = 0
            r2 = 0
            java.lang.String r3 = "MD5"
            java.security.MessageDigest r3 = java.security.MessageDigest.getInstance(r3)     // Catch: java.lang.Throwable -> L3c java.io.IOException -> L3e java.security.NoSuchAlgorithmException -> L40
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L3c java.io.IOException -> L3e java.security.NoSuchAlgorithmException -> L40
            r4.<init>(r8)     // Catch: java.lang.Throwable -> L3c java.io.IOException -> L3e java.security.NoSuchAlgorithmException -> L40
            r2 = r4
            r4 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L3c java.io.IOException -> L3e java.security.NoSuchAlgorithmException -> L40
        L22:
            int r5 = r2.read(r4)     // Catch: java.lang.Throwable -> L3c java.io.IOException -> L3e java.security.NoSuchAlgorithmException -> L40
            r6 = r5
            r7 = -1
            if (r5 == r7) goto L2f
            r5 = 0
            r3.update(r4, r5, r6)     // Catch: java.lang.Throwable -> L3c java.io.IOException -> L3e java.security.NoSuchAlgorithmException -> L40
            goto L22
        L2f:
            r2.close()     // Catch: java.lang.Throwable -> L3c java.io.IOException -> L3e java.security.NoSuchAlgorithmException -> L40
            byte[] r5 = r3.digest()     // Catch: java.lang.Throwable -> L3c java.io.IOException -> L3e java.security.NoSuchAlgorithmException -> L40
            java.lang.StringBuilder r7 = bytesToHexString(r5, r1, r9)     // Catch: java.lang.Throwable -> L3c java.io.IOException -> L3e java.security.NoSuchAlgorithmException -> L40
            r1 = r7
            goto L44
        L3c:
            r0 = move-exception
            goto L50
        L3e:
            r3 = move-exception
            goto L41
        L40:
            r3 = move-exception
        L41:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L3c
        L44:
            com.ubtechinc.delivery.common.utils.StreamUtils.closeStream(r2)
            if (r1 != 0) goto L4b
            goto L4f
        L4b:
            java.lang.String r0 = r1.toString()
        L4f:
            return r0
        L50:
            com.ubtechinc.delivery.common.utils.StreamUtils.closeStream(r2)
            throw r0
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.umap.utils.Md5Utils.getFileMD5(java.io.File, boolean):java.lang.String");
    }

    public static String getDirMD5(File folder, boolean listChild, boolean autoAppend0, List<String> onlyMatchFileNames) {
        StringBuilder sb = getDirMD5StringBuilder(folder, null, listChild, autoAppend0, onlyMatchFileNames);
        if (sb == null) {
            return null;
        }
        return calcStringMd5(sb.toString());
    }

    public static StringBuilder getDirMD5StringBuilder(File folder, StringBuilder sb, boolean listChild, boolean autoAppend0, List<String> onlyMatchFileNames) {
        if (folder == null || !folder.exists() || !folder.isDirectory()) {
            return null;
        }
        File[] files = folder.listFiles();
        if (sb == null) {
            sb = new StringBuilder();
        }
        for (File file : files) {
            if (file != null && file.exists()) {
                if (file.isDirectory()) {
                    if (listChild) {
                        sb = getDirMD5StringBuilder(file, sb, listChild, autoAppend0, onlyMatchFileNames);
                    }
                } else if (isFileInFileNameList(file, onlyMatchFileNames)) {
                    String md5 = getFileMD5(file, autoAppend0);
                    if (!TextUtils.isEmpty(md5)) {
                        sb.append(md5);
                    }
                }
            }
        }
        return sb;
    }

    private static boolean isFileInFileNameList(File file, List<String> fileNames) {
        if (file == null || !file.exists()) {
            return false;
        }
        if (fileNames == null || fileNames.isEmpty()) {
            return true;
        }
        for (String fileName : fileNames) {
            if (!TextUtils.isEmpty(fileName) && fileName.equals(file.getName())) {
                return true;
            }
        }
        return false;
    }

    public static String calcStringMd5(String str) {
        return calcStringMd5(str, true);
    }

    public static String calcStringMd5(String str, boolean autoAppend0) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            MessageDigest md5 = MessageDigest.getInstance("MD5");
            md5.reset();
            md5.update(str.getBytes());
            byte[] messageDigest = md5.digest();
            return bytesToHexString(messageDigest, autoAppend0);
        } catch (Throwable t) {
            t.printStackTrace();
            return null;
        }
    }

    public static String bytesToHexString(byte[] md5Bytes, boolean autoAppend0) {
        if (md5Bytes == null || md5Bytes.length < 1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            for (byte md5Byte : md5Bytes) {
                String hex = Integer.toHexString(md5Byte & UByte.MAX_VALUE);
                if (autoAppend0 && hex.length() == 1) {
                    sb.append('0');
                }
                sb.append(hex);
            }
        } catch (Throwable t) {
            t.printStackTrace();
        }
        return sb.toString();
    }

    public static StringBuilder bytesToHexString(byte[] md5Bytes, StringBuilder sb, boolean autoAppend0) {
        if (md5Bytes == null || md5Bytes.length < 1) {
            return sb;
        }
        if (sb == null) {
            sb = new StringBuilder();
        }
        try {
            for (byte md5Byte : md5Bytes) {
                String hex = Integer.toHexString(md5Byte & UByte.MAX_VALUE);
                if (autoAppend0 && hex.length() == 1) {
                    sb.append('0');
                }
                sb.append(hex);
            }
        } catch (Throwable t) {
            t.printStackTrace();
        }
        return sb;
    }
}
