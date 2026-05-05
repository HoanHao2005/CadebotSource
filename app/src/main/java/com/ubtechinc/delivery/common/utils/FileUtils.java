package com.ubtechinc.delivery.common.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FileUtils {
    private static final int FAILED = 0;
    private static final int SUCCESS = 1;
    private static final String TAG = "Visual-FileUtils";
    private static FileUtils instance;
    private FileOperateCallback callback;
    private final Context context;
    private final Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.ubtechinc.delivery.common.utils.FileUtils.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (FileUtils.this.callback != null) {
                if (msg.what == 1) {
                    FileUtils.this.callback.onSuccess();
                }
                if (msg.what == 0) {
                    FileUtils.this.callback.onFailed(msg.obj.toString());
                }
            }
        }
    };
    private static volatile int modelTotalCount = 0;
    private static int modelCurrentCount = 0;

    public interface FileOperateCallback {
        void onFailed(String str);

        void onSuccess();
    }

    public static FileUtils getInstance(Context context) {
        if (instance == null) {
            instance = new FileUtils(context);
        }
        return instance;
    }

    private FileUtils(Context context) {
        this.context = context;
    }

    public static String getFileName(String filePath) {
        return getFileName(filePath, File.separator);
    }

    public static String getFileName(String filePath, String separator) {
        if (TextUtils.isEmpty(filePath)) {
            return null;
        }
        if (TextUtils.isEmpty(separator)) {
            separator = File.separator;
        }
        int index = filePath.lastIndexOf(separator);
        int len = filePath.length();
        if (index < 0) {
            return filePath;
        }
        if (index + 1 >= len) {
            return null;
        }
        return filePath.substring(index + 1);
    }

    public static String getFolder(String filePath) {
        return getFolder(filePath, File.separator);
    }

    public static String getFolder(String filePath, String separator) {
        if (TextUtils.isEmpty(filePath)) {
            return null;
        }
        if (TextUtils.isEmpty(separator)) {
            separator = File.separator;
        }
        int index = filePath.lastIndexOf(separator);
        if (index < 0) {
            return filePath;
        }
        return filePath.substring(0, index);
    }

    public static boolean deleteFile(String filePath) {
        if (TextUtils.isEmpty(filePath)) {
            return true;
        }
        return deleteFile(new File(filePath));
    }

    public static boolean deleteFile(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        if (file.isFile()) {
            return file.delete();
        }
        File[] childFile = file.listFiles();
        if (childFile == null || childFile.length == 0) {
            return file.delete();
        }
        for (File f : childFile) {
            deleteFile(f);
        }
        return file.delete();
    }

    public static boolean renameFile(String srcFilePath, String newFilePath) {
        if (!TextUtils.isEmpty(srcFilePath) || TextUtils.isEmpty(newFilePath)) {
            return false;
        }
        return renameFile(new File(srcFilePath), newFilePath);
    }

    public static boolean renameFile(File srcFile, String newFilePath) {
        if (!srcFile.exists() || TextUtils.isEmpty(newFilePath)) {
            return false;
        }
        File newFile = new File(newFilePath);
        return srcFile.renameTo(newFile);
    }

    public static boolean copyFile(String sourceFilePath, String destFilePath, boolean deleteSrc) {
        try {
            InputStream inputStream = new FileInputStream(sourceFilePath);
            boolean res = writeFile(destFilePath, inputStream);
            if (res && deleteSrc) {
                deleteFile(sourceFilePath);
            }
            return res;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean makeDirs(String filePath) {
        String folderName = getFolderName(filePath);
        if (TextUtils.isEmpty(folderName)) {
            return false;
        }
        File folder = new File(folderName);
        return (folder.exists() && folder.isDirectory()) || folder.mkdirs();
    }

    public static String getFolderName(String filePath) {
        if (TextUtils.isEmpty(filePath)) {
            return filePath;
        }
        int filePosi = filePath.lastIndexOf(File.separator);
        return filePosi == -1 ? RobotConst.EMPTY_STR : filePath.substring(0, filePosi);
    }

    public static boolean makeFolders(String filePath) {
        return makeDirs(filePath);
    }

    public static boolean isFileExist(String filePath) {
        if (TextUtils.isEmpty(filePath)) {
            return false;
        }
        File file = new File(filePath);
        return file.exists() && file.isFile();
    }

    public static boolean isFolderExist(String directoryPath) {
        if (TextUtils.isEmpty(directoryPath)) {
            return false;
        }
        File dire = new File(directoryPath);
        return dire.exists() && dire.isDirectory();
    }

    public static boolean writeFile(String filePath, String content, boolean append) {
        if (TextUtils.isEmpty(content)) {
            return false;
        }
        FileWriter fileWriter = null;
        try {
            try {
                makeDirs(filePath);
                fileWriter = new FileWriter(filePath, append);
                fileWriter.write(content);
                fileWriter.close();
                try {
                    fileWriter.close();
                    return true;
                } catch (IOException e) {
                    e.printStackTrace();
                    return true;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                if (fileWriter != null) {
                    try {
                        fileWriter.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                return false;
            }
        } catch (Throwable th) {
            if (fileWriter != null) {
                try {
                    fileWriter.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static boolean writeFile(String filePath, List<String> contentList, boolean append) {
        if (contentList == null || contentList.size() < 1) {
            return false;
        }
        FileWriter fileWriter = null;
        try {
            try {
                makeDirs(filePath);
                fileWriter = new FileWriter(filePath, append);
                int i = 0;
                for (String line : contentList) {
                    int i2 = i + 1;
                    if (i > 0) {
                        fileWriter.write("\r\n");
                    }
                    fileWriter.write(line);
                    i = i2;
                }
                fileWriter.close();
                try {
                    fileWriter.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return true;
            } catch (IOException e2) {
                e2.printStackTrace();
                if (fileWriter != null) {
                    try {
                        fileWriter.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                return false;
            }
        } catch (Throwable th) {
            if (fileWriter != null) {
                try {
                    fileWriter.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static boolean writeFile(String filePath, String content) {
        return writeFile(filePath, content, false);
    }

    public static boolean writeFile(String filePath, List<String> contentList) {
        return writeFile(filePath, contentList, false);
    }

    public static boolean writeFile(String filePath, InputStream stream) {
        return writeFile(filePath, stream, false);
    }

    public static boolean writeFile(String filePath, InputStream stream, boolean append) {
        return writeFile(filePath != null ? new File(filePath) : null, stream, append);
    }

    public static boolean writeFile(File file, InputStream stream) {
        return writeFile(file, stream, false);
    }

    public static boolean writeFile(File file, InputStream stream, boolean append) {
        OutputStream o = null;
        try {
            try {
                try {
                    try {
                        makeDirs(file.getAbsolutePath());
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        o = new FileOutputStream(file, append);
                        byte[] data = new byte[1024];
                        while (true) {
                            int length = stream.read(data);
                            if (length == -1) {
                                break;
                            }
                            o.write(data, 0, length);
                        }
                        o.flush();
                        try {
                            o.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        if (stream == null) {
                            return true;
                        }
                        try {
                            stream.close();
                            return true;
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            return true;
                        }
                    } catch (FileNotFoundException e3) {
                        e3.printStackTrace();
                        if (o != null) {
                            try {
                                o.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        if (stream != null) {
                            stream.close();
                        }
                        return false;
                    }
                } catch (IOException e5) {
                    e5.printStackTrace();
                    if (o != null) {
                        try {
                            o.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    if (stream != null) {
                        stream.close();
                    }
                    return false;
                }
            } finally {
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
    }

    public void copyAssetsToSD(String srcPath, String sdPath) {
    }

    public void copyAssetsToDst(Context context, String srcPath, String dstPath) {
        try {
            String[] fileNames = context.getAssets().list(srcPath);
            if (fileNames.length > 0) {
                if (modelTotalCount == 0) {
                    modelTotalCount = fileNames.length;
                }
                Log.e(TAG, "models length=" + fileNames.length);
                File file = new File(dstPath);
                if (!file.exists()) {
                    file.mkdirs();
                }
                for (String fileName : fileNames) {
                    if (!srcPath.equals(RobotConst.EMPTY_STR)) {
                        copyAssetsToDst(context, srcPath + File.separator + fileName, dstPath + File.separator + fileName);
                    } else {
                        copyAssetsToDst(context, fileName, dstPath + File.separator + fileName);
                    }
                }
                return;
            }
            File outFile = new File(dstPath);
            InputStream is = context.getAssets().open(srcPath);
            FileOutputStream fos = new FileOutputStream(outFile);
            byte[] buffer = new byte[1024];
            while (true) {
                int byteCount = is.read(buffer);
                if (byteCount == -1) {
                    break;
                } else {
                    fos.write(buffer, 0, byteCount);
                }
            }
            fos.flush();
            is.close();
            fos.close();
            int i = modelCurrentCount + 1;
            modelCurrentCount = i;
            if (i == modelTotalCount) {
                Log.i(TAG, "复制 face model 结束");
                this.callback.onSuccess();
            }
        } catch (Exception e) {
            Log.i(TAG, "复制 face model 失败");
            e.printStackTrace();
            this.callback.onFailed(e.getMessage());
        }
    }

    public static String fixFileSeparator(String filePath) {
        if (TextUtils.isEmpty(filePath)) {
            return filePath;
        }
        return filePath.replaceAll("/\\/{2,}/", "/");
    }

    public static FileOutputStream getFileProviderOutputStream(Context context, String fileProviderPath) {
        try {
            ContentResolver resolver = context.getContentResolver();
            ParcelFileDescriptor descriptor = resolver.openFileDescriptor(Uri.parse(fileProviderPath), "w");
            FileOutputStream fos = new FileOutputStream(descriptor.getFileDescriptor());
            return fos;
        } catch (Throwable e) {
            e.getMessage();
            StreamUtils.closeStream(null);
            return null;
        }
    }

    public static FileInputStream getFileProviderInputStream(Context context, String fileProviderPath) {
        try {
            ContentResolver resolver = context.getContentResolver();
            ParcelFileDescriptor descriptor = resolver.openFileDescriptor(Uri.parse(fileProviderPath), "r");
            FileInputStream fis = new FileInputStream(descriptor.getFileDescriptor());
            return fis;
        } catch (Throwable e) {
            e.getMessage();
            StreamUtils.closeStream(null);
            return null;
        }
    }

    public static FileDescriptor getFileProviderDescriptor(Context context, String fileProviderPath) {
        try {
            ContentResolver resolver = context.getContentResolver();
            ParcelFileDescriptor descriptor = resolver.openFileDescriptor(Uri.parse(fileProviderPath), "r");
            FileDescriptor fileDescriptor = descriptor.getFileDescriptor();
            return fileDescriptor;
        } catch (Throwable e) {
            e.getMessage();
            return null;
        }
    }

    public void setFileOperateCallback(FileOperateCallback callback) {
        this.callback = callback;
    }
}
