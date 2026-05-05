package com.ubtechinc.delivery.common.service;

import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;

/* JADX INFO: compiled from: IBindServiceListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/delivery/common/service/IBindServiceListener;", RobotConst.EMPTY_STR, "onServiceConnected", RobotConst.EMPTY_STR, NotificationCompat.CATEGORY_SERVICE, "Landroid/os/IBinder;", "onServiceDisConnected", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IBindServiceListener {
    void onServiceConnected(IBinder service);

    void onServiceDisConnected();
}
