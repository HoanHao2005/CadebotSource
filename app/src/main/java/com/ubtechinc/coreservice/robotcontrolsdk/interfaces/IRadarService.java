package com.ubtechinc.coreservice.robotcontrolsdk.interfaces;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnHumanListener;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.OnRadarDataListener;
import kotlin.Metadata;

/* JADX INFO: compiled from: IRadarService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\tH&¨\u0006\u0010"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IRadarService;", RobotConst.EMPTY_STR, "addHumanListener", RobotConst.EMPTY_STR, "listener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnHumanListener;", "addRadarListener", "Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnRadarDataListener;", "getHumanInOutDistance", RobotConst.EMPTY_STR, "isHumanIn", RobotConst.EMPTY_STR, "removeHumanListener", "removeRadarListener", "setHumanInOutDistance", "distance", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IRadarService {
    void addHumanListener(OnHumanListener listener);

    void addRadarListener(OnRadarDataListener listener);

    float getHumanInOutDistance();

    boolean isHumanIn();

    void removeHumanListener(OnHumanListener listener);

    void removeRadarListener(OnRadarDataListener listener);

    void setHumanInOutDistance(float distance);
}
