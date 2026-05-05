package com.ubtechinc.coreservice.robotcontrolsdk.interfaces;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.LoraAddrMsg;
import com.ubtechinc.coreservice.robotcontrol.message.LoraBandMsg;
import com.ubtechinc.coreservice.robotcontrol.message.LoraConfigMsg;
import com.ubtechinc.coreservice.robotcontrol.message.LoraNetStateMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.delivery.common.exception.CodeException;
import kotlin.Metadata;

/* JADX INFO: compiled from: ILoraService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H&J\u0014\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003H&J\u0014\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u0003H&J\u0014\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u0003H&J\u001e\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fH&J(\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000fH&JF\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u000f2\b\b\u0002\u0010\u0016\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u000f2\b\b\u0002\u0010\u0018\u001a\u00020\u000fH&¨\u0006\u0019"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/ILoraService;", RobotConst.EMPTY_STR, "getBand", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", "Lcom/ubtechinc/coreservice/robotcontrol/message/LoraBandMsg;", "Lcom/ubtechinc/delivery/common/exception/CodeException;", "getLoraAddr", "Lcom/ubtechinc/coreservice/robotcontrol/message/LoraAddrMsg;", "getLoraConfig", "Lcom/ubtechinc/coreservice/robotcontrol/message/LoraConfigMsg;", "getLoraDevList", "Lcom/ubtechinc/coreservice/robotcontrol/message/LoraNetStateMsg;", "setBand", RobotConst.EMPTY_STR, "data", RobotConst.EMPTY_STR, "setLoraAddr", "srcAddr", "dstAddr", "setLoraConfig", "bpsChannel", "bpsLevel", "dbmLevel", "transMode", "workMode", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ILoraService {
    AsyncTask<LoraBandMsg, CodeException> getBand();

    AsyncTask<LoraAddrMsg, CodeException> getLoraAddr();

    AsyncTask<LoraConfigMsg, CodeException> getLoraConfig();

    AsyncTask<LoraNetStateMsg, CodeException> getLoraDevList();

    AsyncTask<String, CodeException> setBand(int data);

    AsyncTask<LoraAddrMsg, CodeException> setLoraAddr(int srcAddr, int dstAddr);

    AsyncTask<LoraConfigMsg, CodeException> setLoraConfig(int bpsChannel, int bpsLevel, int dbmLevel, int transMode, int workMode);

    /* JADX INFO: compiled from: ILoraService.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AsyncTask setLoraConfig$default(ILoraService iLoraService, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setLoraConfig");
            }
            if ((i6 & 1) != 0) {
                i = 23;
            }
            if ((i6 & 2) != 0) {
                i2 = 2;
            }
            int i7 = i2;
            int i8 = (i6 & 4) != 0 ? 3 : i3;
            if ((i6 & 8) != 0) {
                i4 = 0;
            }
            return iLoraService.setLoraConfig(i, i7, i8, i4, (i6 & 16) == 0 ? i5 : 3);
        }

        public static /* synthetic */ AsyncTask setLoraAddr$default(ILoraService iLoraService, int i, int i2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setLoraAddr");
            }
            if ((i3 & 1) != 0) {
                i = 1;
            }
            if ((i3 & 2) != 0) {
                i2 = 0;
            }
            return iLoraService.setLoraAddr(i, i2);
        }

        public static /* synthetic */ AsyncTask setBand$default(ILoraService iLoraService, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setBand");
            }
            if ((i2 & 1) != 0) {
                i = 1;
            }
            return iLoraService.setBand(i);
        }
    }
}
