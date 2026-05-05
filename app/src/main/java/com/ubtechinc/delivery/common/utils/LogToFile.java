package com.ubtechinc.delivery.common.utils;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class LogToFile {
    private static final char DEBUG = 'd';
    private static final char ERROR = 'e';
    private static final char INFO = 'i';
    private static final char VERBOSE = 'v';
    private static final char WARN = 'w';
    private static BufferedWriter bw;
    private static String fileName;
    private static FileOutputStream fos;
    public static long lastWriteTime;
    public static boolean releaseed;
    private static String TAG = "LogToFile";
    private static String logPath = null;
    private static SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    private static Date date = new Date();
    public static boolean ENABLE = false;

    public static void init(Context context) {
        releaseed = false;
        logPath = getFilePath(context) + "/TcpLogs";
    }

    private static String getFilePath(Context context) {
        String filePath = null;
        try {
            File file = new File("/data/logdata");
            if (file.exists()) {
                filePath = "/data/logdata";
            } else {
                file.mkdirs();
                if (new File("/data/logdata").exists()) {
                    filePath = "/data/logdata";
                }
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
        if (!TextUtils.isEmpty(filePath)) {
            return filePath;
        }
        if ("mounted".equals("mounted") || !Environment.isExternalStorageRemovable()) {
            return context.getExternalCacheDir().getPath();
        }
        return context.getCacheDir().getPath();
    }

    public static void v(String tag, String msg) {
        writeToFile(VERBOSE, tag, msg);
    }

    public static void d(String tag, String msg) {
        writeToFile(DEBUG, tag, msg);
    }

    public static void i(String tag, String msg) {
        writeToFile(INFO, tag, msg);
    }

    public static void w(String tag, String msg) {
        writeToFile(WARN, tag, msg);
    }

    public static void e(String tag, String msg) {
        writeToFile(ERROR, tag, msg);
    }

    private static void autoRemoveFile() {
        File[] files;
        if (TextUtils.isEmpty(logPath)) {
            return;
        }
        File folder = new File(logPath);
        if (!folder.isDirectory() || (files = folder.listFiles(new FilenameFilter() { // from class: com.ubtechinc.delivery.common.utils.LogToFile.1
            @Override // java.io.FilenameFilter
            public boolean accept(File dir, String name) {
                if (name.startsWith("log_")) {
                    return true;
                }
                return false;
            }
        })) == null || files.length <= 5) {
            return;
        }
        List<File> listFiles = Arrays.asList(files);
        Collections.sort(listFiles, new Comparator<File>() { // from class: com.ubtechinc.delivery.common.utils.LogToFile.2
            @Override // java.util.Comparator
            public int compare(File o1, File o2) {
                long time1 = o1.lastModified();
                long time2 = o2.lastModified();
                if (time1 > time2) {
                    return 1;
                }
                if (time1 < time2) {
                    return -1;
                }
                return 0;
            }
        });
        int deleteSize = listFiles.size() - 5;
        for (File file : listFiles) {
            if (file != null) {
                if (file.exists()) {
                    file.delete();
                    deleteSize--;
                }
                if (deleteSize <= 0) {
                    return;
                }
            }
        }
    }

    private static void writeToFile(char type, String tag, String msg) {
        if (!ENABLE) {
            return;
        }
        if (logPath == null) {
            Log.e(TAG, "logPath == null ，未初始化LogToFile");
            return;
        }
        if (date == null) {
            date = new Date();
        }
        long currTime = System.currentTimeMillis();
        date.setTime(currTime);
        String dateTimeStr = dateFormat.format(date);
        String[] dateTimeStrs = dateTimeStr.split(" ");
        String dateStr = dateTimeStrs[0];
        String newFileName = logPath + "/log_" + dateStr + ".log";
        synchronized (LogToFile.class) {
            if (releaseed) {
                return;
            }
            if (!TextUtils.equals(newFileName, fileName)) {
                doRelease();
                fileName = newFileName;
            }
            String log = dateTimeStr + " " + getFunName() + " " + type + " " + tag + " " + msg;
            if (log.lastIndexOf("\n") < 0) {
                log = log + "\n";
            }
            File file = new File(logPath);
            if (!file.exists()) {
                file.mkdirs();
            }
            try {
                if (fos == null || bw == null) {
                    fos = new FileOutputStream(fileName, true);
                    bw = new BufferedWriter(new OutputStreamWriter(fos));
                }
                bw.write(log);
                if (currTime - lastWriteTime >= 10000) {
                    bw.flush();
                    lastWriteTime = currTime;
                }
                autoRemoveFile();
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e2) {
                e2.printStackTrace();
            } catch (Throwable e3) {
                e3.printStackTrace();
            }
        }
    }

    public static String getFunName() {
        StackTraceElement[] ste = Thread.currentThread().getStackTrace();
        if (ste == null) {
            return null;
        }
        for (StackTraceElement item : ste) {
            if (item != null && !item.isNativeMethod() && !item.getClassName().equals(Thread.class.getName()) && !item.getClassName().equals(LogToFile.class.getName())) {
                return "[" + Thread.currentThread().getName() + ":" + item.getFileName() + ":" + item.getLineNumber() + "]";
            }
        }
        return null;
    }

    private static void doRelease() {
        BufferedWriter bufferedWriter = bw;
        if (bufferedWriter != null) {
            try {
                bufferedWriter.flush();
                bw.close();
            } catch (IOException e) {
                e.printStackTrace();
            } catch (Throwable e2) {
                e2.printStackTrace();
            }
            bw = null;
        }
        FileOutputStream fileOutputStream = fos;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.flush();
                fos.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            } catch (Throwable e4) {
                e4.printStackTrace();
            }
            fos = null;
        }
    }

    public static void release() {
        releaseed = true;
        doRelease();
    }
}
