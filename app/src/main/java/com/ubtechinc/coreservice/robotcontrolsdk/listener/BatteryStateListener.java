package com.ubtechinc.coreservice.robotcontrolsdk.listener;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.BatteryNotifyMsg;
import kotlin.Metadata;

/* JADX INFO: compiled from: BatteryStateListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\bH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\r"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/BatteryStateListener;", RobotConst.EMPTY_STR, "onBatteryChange", RobotConst.EMPTY_STR, "batterInfo", "Lcom/ubtechinc/coreservice/robotcontrol/message/BatteryNotifyMsg;", "onCharging", "chargeType", RobotConst.EMPTY_STR, "onConnecting", "connectType", "onDisCharge", "onDisconnect", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface BatteryStateListener {
    void onBatteryChange(BatteryNotifyMsg batterInfo);

    void onCharging(int chargeType);

    void onConnecting(int connectType);

    void onDisCharge();

    void onDisconnect();
}
