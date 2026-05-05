package com.ubtechinc.delivery.common.utils;

import android.os.Handler;
import android.os.Looper;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThreadUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u000f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0018\u0010\u0010\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/ubtechinc/delivery/common/utils/ThreadUtils;", RobotConst.EMPTY_STR, "()V", "sExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "sMainHandler", "Landroid/os/Handler;", "isInMain", RobotConst.EMPTY_STR, "removeAllCallbacks", RobotConst.EMPTY_STR, "removeRunnable", "runnable", "Ljava/lang/Runnable;", "runInMain", "runInMainDelay", "delayInMills", RobotConst.EMPTY_STR, "runInThread", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ThreadUtils {
    public static final ThreadUtils INSTANCE = new ThreadUtils();
    private static final ExecutorService sExecutor = Executors.newFixedThreadPool(4);
    private static final Handler sMainHandler = new Handler(Looper.getMainLooper());

    private ThreadUtils() {
    }

    public final void runInMain(Runnable runnable) {
        Handler handler = sMainHandler;
        Intrinsics.checkNotNull(runnable);
        handler.post(runnable);
    }

    public final boolean isInMain() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public final void runInMainDelay(Runnable runnable, long delayInMills) {
        Handler handler = sMainHandler;
        Intrinsics.checkNotNull(runnable);
        handler.postDelayed(runnable, delayInMills);
    }

    public final void removeRunnable(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        sMainHandler.removeCallbacks(runnable);
    }

    public final void removeAllCallbacks() {
        sMainHandler.removeCallbacksAndMessages(null);
    }

    public final void runInThread(Runnable runnable) {
        sExecutor.execute(runnable);
    }
}
