package com.ubtechinc.coreservice.robotcontrolsdk.service.chassis;

import androidx.core.app.NotificationCompat;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.ChassisPoseMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.decoder.JsonDecoder;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChassisResponseParser.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001¨\u0006\n"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/chassis/ChassisResponseParser;", RobotConst.EMPTY_STR, "()V", "paseNotifyPose", RobotConst.EMPTY_STR, NotificationCompat.CATEGORY_SERVICE, "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/chassis/ChassisService;", "responseCode", RobotConst.EMPTY_STR, "msg", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChassisResponseParser {
    public final void paseNotifyPose(ChassisService service, int responseCode, Object msg) {
        Intrinsics.checkNotNullParameter(service, "service");
        if (MapUtils.INSTANCE.isResponseSuccess(responseCode)) {
            ChassisPoseMsg chassisePose = (ChassisPoseMsg) JsonDecoder.INSTANCE.decode(msg, ChassisPoseMsg.class);
            ChassisPoseMsg oldPose = service.get_chassisPose();
            boolean isChanged = ChassisUtils.INSTANCE.isDiffChassisPose(oldPose, chassisePose);
            if (isChanged) {
                service.doSetCurrChassisPose(chassisePose);
            }
        }
    }
}
