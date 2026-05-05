package com.ubtechinc.coreservice.robotcontrolsdk.listener;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;

/* JADX INFO: compiled from: EmergencyStateListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/EmergencyStateListener;", RobotConst.EMPTY_STR, "onEmergencyStop", RobotConst.EMPTY_STR, "releaseEmergencyStop", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface EmergencyStateListener {
    void onEmergencyStop();

    void releaseEmergencyStop();
}
