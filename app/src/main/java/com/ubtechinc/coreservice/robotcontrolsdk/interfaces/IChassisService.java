package com.ubtechinc.coreservice.robotcontrolsdk.interfaces;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.ChassisPoseMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnChassisPoseChangeListener;
import kotlin.Metadata;

/* JADX INFO: compiled from: IChassisService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000b"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IChassisService;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IRobotStateService;", "addPoseListener", RobotConst.EMPTY_STR, "listener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnChassisPoseChangeListener;", "clearPoseListener", "getCurrChassisPose", "Lcom/ubtechinc/coreservice/robotcontrol/message/ChassisPoseMsg;", "removePoseListener", "resetCurrChassisPose", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IChassisService extends IRobotStateService {
    void addPoseListener(OnChassisPoseChangeListener listener);

    void clearPoseListener(OnChassisPoseChangeListener listener);

    ChassisPoseMsg getCurrChassisPose();

    void removePoseListener(OnChassisPoseChangeListener listener);

    void resetCurrChassisPose();
}
