package com.ubtechinc.coreservice.robotcontrolsdk.interfaces;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;

/* JADX INFO: compiled from: ITcpConnListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/ITcpConnListener;", RobotConst.EMPTY_STR, "onTcpConnected", RobotConst.EMPTY_STR, "onTcpConnecting", "onTcpDisConnected", "code", RobotConst.EMPTY_STR, "onTcpDisConnecting", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ITcpConnListener {
    void onTcpConnected();

    void onTcpConnecting();

    void onTcpDisConnected(int code);

    void onTcpDisConnecting();
}
