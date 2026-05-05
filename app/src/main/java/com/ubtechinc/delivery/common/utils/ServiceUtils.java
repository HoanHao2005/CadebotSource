package com.ubtechinc.delivery.common.utils;

import android.content.Context;
import android.content.Intent;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\n"}, d2 = {"Lcom/ubtechinc/delivery/common/utils/ServiceUtils;", RobotConst.EMPTY_STR, "()V", "startService", RobotConst.EMPTY_STR, "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "stopService", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ServiceUtils {
    public static final ServiceUtils INSTANCE = new ServiceUtils();

    private ServiceUtils() {
    }

    public final void startService(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            context.startForegroundService(intent);
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    public final void stopService(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            context.stopService(intent);
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }
}
