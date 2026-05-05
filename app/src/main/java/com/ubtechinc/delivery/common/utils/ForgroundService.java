package com.ubtechinc.delivery.common.utils;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ForgroundService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\fH&J\n\u0010\u000e\u001a\u0004\u0018\u00010\fH&J\n\u0010\u000f\u001a\u0004\u0018\u00010\fH&J\b\u0010\u0010\u001a\u00020\u0011H&J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\nH\u0016J\b\u0010\u0017\u001a\u00020\nH\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/ubtechinc/delivery/common/utils/ForgroundService;", "Landroid/app/Service;", "()V", "mNM", "Landroid/app/NotificationManager;", "getMNM", "()Landroid/app/NotificationManager;", "setMNM", "(Landroid/app/NotificationManager;)V", "doSetForeground", RobotConst.EMPTY_STR, "getChannelId", RobotConst.EMPTY_STR, "getChannelTitle", "getContentText", "getContentTitle", "getNotifyId", RobotConst.EMPTY_STR, "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class ForgroundService extends Service {
    private NotificationManager mNM;

    public abstract String getChannelId();

    public abstract String getChannelTitle();

    public abstract String getContentText();

    public abstract String getContentTitle();

    public abstract int getNotifyId();

    public final NotificationManager getMNM() {
        return this.mNM;
    }

    public final void setMNM(NotificationManager notificationManager) {
        this.mNM = notificationManager;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Object systemService = getSystemService("notification");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.NotificationManager");
        }
        this.mNM = (NotificationManager) systemService;
        doSetForeground();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    public final void doSetForeground() {
        try {
            String CHANNEL_ID = getChannelId();
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, getChannelTitle(), 3);
            Object systemService = getSystemService("notification");
            if (systemService != null) {
                ((NotificationManager) systemService).createNotificationChannel(channel);
                Notification notification = new Notification.Builder(this, CHANNEL_ID).setContentTitle(getContentTitle()).setContentText(getContentText()).build();
                Intrinsics.checkNotNullExpressionValue(notification, "Builder(this, CHANNEL_ID…getContentText()).build()");
                startForeground(getNotifyId(), notification);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.app.NotificationManager");
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        try {
            stopForeground(true);
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }
}
