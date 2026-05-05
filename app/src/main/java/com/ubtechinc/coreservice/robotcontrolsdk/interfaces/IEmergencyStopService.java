package com.ubtechinc.coreservice.robotcontrolsdk.interfaces;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.EmergencyStateListener;
import kotlin.Metadata;

/* JADX INFO: compiled from: IEmergencyStopService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IEmergencyStopService;", RobotConst.EMPTY_STR, "addEmergencyListener", RobotConst.EMPTY_STR, "listener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/EmergencyStateListener;", "isEmergencyStop", RobotConst.EMPTY_STR, "removeEmergencyListener", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IEmergencyStopService {
    void addEmergencyListener(EmergencyStateListener listener);

    boolean isEmergencyStop();

    void removeEmergencyListener(EmergencyStateListener listener);
}
