package com.ubtechinc.coreservice.robotcontrolsdk.interfaces;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.exception.AdverScreenException;
import kotlin.Metadata;

/* JADX INFO: compiled from: IAdverScreenService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003H&J\u0014\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003H&J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\t\u001a\u00020\u0004H&¨\u0006\n"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IAdverScreenService;", RobotConst.EMPTY_STR, "getAdverScreenSwitch", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrolsdk/exception/AdverScreenException;", "getDeviceVersion", RobotConst.EMPTY_STR, "setAdverScreenSwitch", "open", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IAdverScreenService {
    AsyncTask<Boolean, AdverScreenException> getAdverScreenSwitch();

    AsyncTask<Integer, AdverScreenException> getDeviceVersion();

    AsyncTask<Boolean, AdverScreenException> setAdverScreenSwitch(boolean open);
}
