package com.ubtechinc.umap.utils;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.FileProvider;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.utils.Closer;
import com.ubtechinc.delivery.common.utils.FileUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.ftp.FtpConst;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class MapFileUtils {
    public static final int CPY_BUFFER_SIZE = 4096;
    private static int modelCurrentCount;
    private static int modelTotalCount;

    public static boolean isSdEnable() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    public static String getMapZipFileName(String mapId) {
        return mapId + UMapConst.MAP_SUFFIX;
    }

    public static File getMapsDir(Context context) {
        if (context != null && isSdEnable()) {
            File rootDir = UMapManager.getInstance().getContext().getExternalFilesDir(null);
            if (!rootDir.exists()) {
                rootDir.mkdirs();
            }
            File mapsDir = new File(rootDir, FtpConst.MAP_DIR);
            if (!mapsDir.exists()) {
                mapsDir.mkdirs();
            }
            return mapsDir;
        }
        return null;
    }

    public static String generateMapBakPalletPath(String mapFolder) {
        if (TextUtils.isEmpty(mapFolder)) {
            return null;
        }
        return mapFolder + UMapConst.MapFile.BAK_PALLET_SUFFIX;
    }

    public static String generateMapZipPath(Context context, String mapId) {
        File folder = getMapsDir(context);
        if (folder == null || !folder.exists()) {
            return null;
        }
        String folderPath = folder.getAbsolutePath();
        String zipFileName = getMapZipFileName(mapId);
        return fixLocalFilePath(context, folderPath, zipFileName, null);
    }

    public static String generateMapImagePath(Context context, String mapId) {
        if (context != null && isSdEnable()) {
            File rootDir = UMapManager.getInstance().getContext().getExternalFilesDir(null);
            if (!rootDir.exists()) {
                rootDir.mkdirs();
            }
            File mapsDir = new File(rootDir, FtpConst.MAP_DIR);
            if (!mapsDir.exists()) {
                mapsDir.mkdirs();
            }
            String path = mapsDir.getAbsolutePath() + File.separator + mapId + File.separator + UMapConst.MapFile.MAP_PNG_FILE_NAME;
            return FileUtils.fixFileSeparator(path);
        }
        return null;
    }

    public static String generateMapThumbnailPath(Context context, String mapId) {
        if (context != null && isSdEnable()) {
            File rootDir = UMapManager.getInstance().getContext().getExternalFilesDir(null);
            if (!rootDir.exists()) {
                rootDir.mkdirs();
            }
            File mapsDir = new File(rootDir, FtpConst.MAP_DIR);
            if (!mapsDir.exists()) {
                mapsDir.mkdirs();
            }
            String path = mapsDir.getAbsolutePath() + File.separator + mapId + File.separator + UMapConst.MapFile.MAP_THUMBNAIL_FILE_NAME;
            return FileUtils.fixFileSeparator(path);
        }
        return null;
    }

    public static File getMapDownloadTempName(Context context, String fileName) {
        File dir = getMapsDir(context);
        if (dir == null) {
            return null;
        }
        if (TextUtils.isEmpty(fileName)) {
            fileName = System.currentTimeMillis() + RobotConst.EMPTY_STR + (((int) Math.random()) * 10000);
        }
        File file = new File(dir, fileName);
        return file;
    }

    public static long getSdAvailableSize() {
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        long blockSize = statFs.getBlockSizeLong();
        long availableBlocks = statFs.getAvailableBlocksLong();
        long availableSize = blockSize * availableBlocks;
        return availableSize;
    }

    public static boolean isSdStorageSpaceEnough() {
        return isSdStorageSpaceEnough(UMapConst.MIN_AVAILABLE_SIZE);
    }

    public static boolean isSdStorageSpaceEnough(long minSize) {
        return getSdAvailableSize() >= minSize;
    }

    public static String fixLocalFilePath(Context context, String localFileDir, String localFileName, String defaultFileName) {
        File dir = getMapsDir(context);
        String defaultDir = null;
        if (dir != null) {
            defaultDir = dir.getAbsolutePath();
        }
        return fixFilePath(context, localFileDir, localFileName, defaultDir, defaultFileName);
    }

    public static String fixRemoteFilePath(Context context, String fileDir, String fileName, String defaultFileName) {
        return fixFilePath(context, fileDir, fileName, FtpConst.REMOTE_DIR, defaultFileName);
    }

    public static String fixFilePath(Context context, String localFileDir, String localFileName, String defaultDir, String defaultFileName) {
        if (TextUtils.isEmpty(localFileDir)) {
            localFileDir = defaultDir;
        }
        if (TextUtils.isEmpty(localFileDir)) {
            return null;
        }
        if (TextUtils.isEmpty(localFileName)) {
            localFileName = defaultFileName;
        }
        if (TextUtils.isEmpty(localFileName)) {
            return null;
        }
        String filePath = localFileDir + File.separator + localFileName;
        return FileUtils.fixFileSeparator(filePath);
    }

    public static String getMapProviderDir(Context context, String mapId, String providerAuth) throws XmlPullParserException, IOException {
        File folder = getMapsDir(context);
        File mapFolder = new File(folder, mapId);
        Uri uri = FileProvider.getUriForFile(context, providerAuth, mapFolder);
        String uriStr = uri.toString();
        return uriStr;
    }

    public static String getMapImageProviderUri(Context context, String mapId, String toPackage, String providerAuth) throws XmlPullParserException, IOException {
        File folder = getMapsDir(context);
        File mapFolder = new File(folder, mapId);
        File imageFile = new File(mapFolder, UMapConst.MapFile.MAP_PNG_FILE_NAME);
        Uri uri = FileProvider.getUriForFile(context, providerAuth, imageFile);
        try {
            context.grantUriPermission(toPackage, uri, 3);
        } catch (Throwable e) {
            e.printStackTrace();
        }
        return uri.toString();
    }

    public static boolean generateMapFolderPermission(Context context, String mapId, String toPackage, String providerAuth) {
        return generateMapFolderPermission(context, mapId, toPackage, providerAuth, true, true);
    }

    public static boolean generateMapFolderPermission(Context context, String mapId, String toPackage, String providerAuth, boolean enableRead, boolean enableWrite) {
        File folder = getMapsDir(context);
        File mapFolder = new File(folder, mapId);
        return generateFolderPermission(context, mapFolder, toPackage, providerAuth, true, true);
    }

    public static boolean generateFolderPermission(Context context, File folder, String toPackage, String providerAuth, boolean enableRead, boolean enableWrite) throws XmlPullParserException, IOException {
        if (folder == null || !folder.exists()) {
            return true;
        }
        File[] files = folder.listFiles();
        if (files != null && files.length > 0) {
            for (File file : files) {
                if (file != null && file.exists()) {
                    if (file.isFile()) {
                        Uri uri = FileProvider.getUriForFile(context, providerAuth, file);
                        context.grantUriPermission(toPackage, uri, 3);
                    } else if (!generateFolderPermission(context, file, toPackage, providerAuth, enableRead, enableWrite)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static String getMapThumbnailProviderUri(Context context, String mapId, String toPackage, String providerAuth) throws XmlPullParserException, IOException {
        File folder = getMapsDir(context);
        File mapFolder = new File(folder, mapId);
        File imageFile = new File(mapFolder, UMapConst.MapFile.MAP_THUMBNAIL_FILE_NAME);
        Uri uri = FileProvider.getUriForFile(context, providerAuth, imageFile);
        try {
            context.grantUriPermission(toPackage, uri, 3);
        } catch (Throwable e) {
            e.printStackTrace();
        }
        return uri.toString();
    }

    public static String getMapProviderUri(Context context, String mapId, String fileName, String toPackage, String providerAuth) throws XmlPullParserException, IOException {
        File folder = getMapsDir(context);
        File mapFolder = new File(folder, mapId);
        File file = new File(mapFolder, fileName);
        Uri uri = FileProvider.getUriForFile(context, providerAuth, file);
        try {
            context.grantUriPermission(toPackage, uri, 3);
        } catch (Throwable e) {
            e.printStackTrace();
        }
        return uri.toString();
    }

    public static String generateServerProviderUri(String providerAuth, String mapId, String fileName) {
        StringBuilder sb = new StringBuilder("content://");
        if (TextUtils.isEmpty(providerAuth)) {
            providerAuth = UMapConst.FileProvider.HOST;
        }
        sb.append(providerAuth).append(File.separator).append(UMapConst.FileProvider.DIR).append(File.separator).append(mapId).append(File.separator).append(fileName);
        return FileUtils.fixFileSeparator(sb.toString());
    }

    public static boolean copyFolder(File sourceLocation, File targetLocation) {
        if (sourceLocation.isDirectory()) {
            if (!targetLocation.exists() && !targetLocation.mkdirs()) {
                return false;
            }
            String[] children = sourceLocation.list();
            for (int i = 0; i < children.length; i++) {
                if (!copyFolder(new File(sourceLocation, children[i]), new File(targetLocation, children[i]))) {
                    return false;
                }
            }
            return true;
        }
        File directory = targetLocation.getParentFile();
        if (directory == null || directory.exists() || directory.mkdirs()) {
            return copyFile(sourceLocation, targetLocation);
        }
        return false;
    }

    public static boolean copyFile(File srcFile, File dstFile) {
        boolean resu;
        FileInputStream fis = null;
        BufferedOutputStream fos = null;
        try {
            try {
                fis = new FileInputStream(srcFile);
                fos = new BufferedOutputStream(new FileOutputStream(dstFile));
                byte[] buffer = new byte[4096];
                while (true) {
                    int readLen = fis.read(buffer);
                    if (-1 == readLen) {
                        break;
                    }
                    fos.write(buffer, 0, readLen);
                }
                fos.flush();
                resu = true;
            } catch (IOException e) {
                resu = false;
                e.printStackTrace();
            }
            return resu;
        } finally {
            Closer.close(fos);
            Closer.close(fis);
        }
    }

    public static boolean copyAssetsToDst(Context context, String srcPath, String dstPath) {
        try {
            String[] fileNames = context.getAssets().list(srcPath);
            if (fileNames.length > 0) {
                Log.e(UMapConst.TAG, "models length=" + fileNames.length);
                File file = new File(dstPath);
                if (!file.exists()) {
                    file.mkdirs();
                }
                for (String fileName : fileNames) {
                    if (!srcPath.equals(RobotConst.EMPTY_STR)) {
                        if (!copyAssetsToDst(context, srcPath + File.separator + fileName, dstPath + File.separator + fileName)) {
                            return false;
                        }
                    } else if (!copyAssetsToDst(context, fileName, dstPath + File.separator + fileName)) {
                        return false;
                    }
                }
                return true;
            }
            File outFile = new File(dstPath);
            InputStream is = context.getAssets().open(srcPath);
            FileOutputStream fos = new FileOutputStream(outFile);
            byte[] buffer = new byte[1024];
            while (true) {
                int byteCount = is.read(buffer);
                if (byteCount != -1) {
                    fos.write(buffer, 0, byteCount);
                } else {
                    fos.flush();
                    is.close();
                    fos.close();
                    return true;
                }
            }
        } catch (Exception e) {
            Log.i(UMapConst.TAG, "复制 face model 失败");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean copyAssets(Context context, String filterFileName, File targetDir) {
        String targetFileName;
        String tempFileName;
        String targetFileName2;
        InputStream in;
        OutputStream out;
        AssetManager assetManager = context.getAssets();
        try {
            String[] files = assetManager.list(RobotConst.EMPTY_STR);
            if (targetDir == null) {
                Log.e(UMapConst.TAG, "Failed targetDir is null.");
                return false;
            }
            if (!targetDir.exists() && !targetDir.mkdirs()) {
                Log.e(UMapConst.TAG, "Failed targetDir is not exists.");
                return false;
            }
            boolean enableFilter = !TextUtils.isEmpty(filterFileName);
            if (!enableFilter) {
                targetFileName = null;
                tempFileName = filterFileName;
            } else if (filterFileName.endsWith(UMapConst.MAP_SUFFIX)) {
                String tempFileName2 = filterFileName.substring(0, filterFileName.lastIndexOf("."));
                targetFileName = tempFileName2;
                tempFileName = filterFileName;
            } else if (filterFileName.endsWith(".tar")) {
                String targetFileName3 = filterFileName + ".gz";
                targetFileName = null;
                tempFileName = targetFileName3;
            } else {
                String targetFileName4 = filterFileName + UMapConst.MAP_SUFFIX;
                targetFileName = null;
                tempFileName = targetFileName4;
            }
            for (String filename : files) {
                try {
                    try {
                        if (enableFilter) {
                            if (TextUtils.equals(filterFileName, filename) || TextUtils.equals(filename, targetFileName)) {
                            }
                        } else {
                            tempFileName = filename;
                        }
                        in = assetManager.open(filename);
                        File outFile = new File(targetDir, targetFileName2);
                        out = new FileOutputStream(outFile);
                        copyFile(in, out);
                        out.flush();
                        Closer.close(in);
                        Closer.close(out);
                        tempFileName = targetFileName2;
                    } catch (IOException e) {
                        Log.e(UMapConst.TAG, "Failed to copy asset file: " + filename, e);
                        Closer.close(in);
                        Closer.close(out);
                        return false;
                    }
                } catch (Throwable th) {
                    Closer.close(in);
                    Closer.close(out);
                    throw th;
                }
                targetFileName2 = TextUtils.isEmpty(tempFileName) ? filename : tempFileName;
                in = null;
                out = null;
            }
            return true;
        } catch (IOException e2) {
            Log.e(UMapConst.TAG, "Failed to get asset file list.", e2);
            return false;
        }
    }

    public static boolean copyAssets(Context context, String filterFileName, String targetFileName, File targetDir) {
        AssetManager assetManager = context.getAssets();
        try {
            String[] files = assetManager.list(RobotConst.EMPTY_STR);
            if (targetDir == null) {
                Log.e(UMapConst.TAG, "Failed targetDir is null.");
                return false;
            }
            if (!targetDir.exists() && !targetDir.mkdirs()) {
                Log.e(UMapConst.TAG, "Failed targetDir is not exists.");
                return false;
            }
            boolean enableFilter = !TextUtils.isEmpty(filterFileName);
            boolean enableTargetFileName = !TextUtils.isEmpty(targetFileName);
            String targetFileName2 = targetFileName;
            for (String filename : files) {
                if (!enableFilter || TextUtils.equals(filterFileName, filename)) {
                    if (!enableTargetFileName) {
                        targetFileName2 = filename;
                    }
                    InputStream in = null;
                    OutputStream out = null;
                    try {
                        in = assetManager.open(filename);
                        File outFile = new File(targetDir, targetFileName2);
                        out = new FileOutputStream(outFile);
                        copyFile(in, out);
                        out.flush();
                    } catch (IOException e) {
                        Log.e(UMapConst.TAG, "Failed to copy asset file: " + filename, e);
                        return false;
                    } finally {
                        Closer.close(in);
                        Closer.close(out);
                    }
                }
            }
            return true;
        } catch (IOException e2) {
            Log.e(UMapConst.TAG, "Failed to get asset file list.", e2);
            return false;
        }
    }

    public static void copyFile(InputStream in, OutputStream out) throws IOException {
        byte[] buffer = new byte[1024];
        while (true) {
            int read = in.read(buffer);
            if (read != -1) {
                out.write(buffer, 0, read);
            } else {
                return;
            }
        }
    }
}
