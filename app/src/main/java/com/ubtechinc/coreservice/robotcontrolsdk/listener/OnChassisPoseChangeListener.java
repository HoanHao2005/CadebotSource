package com.ubtechinc.coreservice.robotcontrolsdk.listener;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.ChassisPoseMsg;
import kotlin.Metadata;

/* JADX INFO: compiled from: OnChassisPoseChangeListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnChassisPoseChangeListener;", RobotConst.EMPTY_STR, "onChassisPoseChange", RobotConst.EMPTY_STR, "chassisPose", "Lcom/ubtechinc/coreservice/robotcontrol/message/ChassisPoseMsg;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface OnChassisPoseChangeListener {
    void onChassisPoseChange(ChassisPoseMsg chassisPose);
}
