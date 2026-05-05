package com.ubtechinc.cadebot_demo.util;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class ThreadUtils {
    public static final String TAG = "ThreadUtils";
    private static Handler sMainHandler = new Handler(Looper.getMainLooper());
    private static ExecutorService sExecutor = Executors.newFixedThreadPool(4);
    private static ScheduledExecutorService sScheduledExecutor = Executors.newScheduledThreadPool(2);

    public static void runInMain(Runnable runnable) {
        sMainHandler.post(runnable);
    }

    public static void runInMainDelay(Runnable runnable, long delayInMills) {
        sMainHandler.postDelayed(runnable, delayInMills);
    }

    public static void removeRunnable(Runnable runnable) {
        sMainHandler.removeCallbacks(runnable);
    }

    public static void removeAllCallbacks() {
        sMainHandler.removeCallbacksAndMessages(null);
    }

    public static void runInThread(Runnable runnable) {
        sExecutor.execute(runnable);
    }

    public static void runInThreadDelay(Runnable runnable, long delayInMills) {
        sScheduledExecutor.schedule(runnable, delayInMills, TimeUnit.MILLISECONDS);
    }

    public static void sleep(long time) {
        try {
            TimeUnit.MILLISECONDS.sleep(time);
        } catch (Exception e) {
            LogUtils.e(TAG, "sleep error ", e);
        }
    }
}
