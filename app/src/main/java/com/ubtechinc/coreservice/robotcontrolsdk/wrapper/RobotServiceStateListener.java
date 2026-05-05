package com.ubtechinc.coreservice.robotcontrolsdk.wrapper;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotServiceStateListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotServiceStateListener;", RobotConst.EMPTY_STR, "onConnected", RobotConst.EMPTY_STR, "onDisconnected", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface RobotServiceStateListener {
    void onConnected();

    void onDisconnected();
}
