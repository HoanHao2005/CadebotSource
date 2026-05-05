package com.ubtechinc.coreservice.robotcontrolsdk.interfaces;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;

/* JADX INFO: compiled from: IRobotStateService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH&J\b\u0010\r\u001a\u00020\u000bH&J\b\u0010\u000e\u001a\u00020\u000bH&J\b\u0010\u000f\u001a\u00020\u000bH&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0012H&J\b\u0010\u0014\u001a\u00020\u0012H&J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&¨\u0006\u0017"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IRobotStateService;", RobotConst.EMPTY_STR, "addRobotStateListener", RobotConst.EMPTY_STR, "listener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IRobotStateListener;", "addTcpConnListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/ITcpConnListener;", "clearRobotStateListener", "clearTcpConnListener", "getRobotConnectState", RobotConst.EMPTY_STR, "getRobotServiceConnectState", "getRobotState", "getTcpConnState", "getUslamCode", "init", "isRobotConnected", RobotConst.EMPTY_STR, "isRobotServiceConnected", "isTcpConnected", "removeRobotStateListener", "removeTcpConnListener", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IRobotStateService {
    void addRobotStateListener(IRobotStateListener listener);

    void addTcpConnListener(ITcpConnListener listener);

    void clearRobotStateListener();

    void clearTcpConnListener();

    int getRobotConnectState();

    int getRobotServiceConnectState();

    int getRobotState();

    int getTcpConnState();

    int getUslamCode();

    void init();

    boolean isRobotConnected();

    boolean isRobotServiceConnected();

    boolean isTcpConnected();

    boolean removeRobotStateListener(IRobotStateListener listener);

    void removeTcpConnListener(ITcpConnListener listener);
}
