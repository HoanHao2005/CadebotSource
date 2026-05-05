package com.ubtechinc.coreservice.robotcontrolsdk.service.chassis;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.ChassisPoseMsg;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChassisUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/chassis/ChassisUtils;", RobotConst.EMPTY_STR, "()V", "isDiffChassisPose", RobotConst.EMPTY_STR, "pose1", "Lcom/ubtechinc/coreservice/robotcontrol/message/ChassisPoseMsg;", "pose2", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChassisUtils {
    public static final ChassisUtils INSTANCE = new ChassisUtils();

    private ChassisUtils() {
    }

    public final boolean isDiffChassisPose(ChassisPoseMsg pose1, ChassisPoseMsg pose2) {
        return pose1 == null ? pose2 != null : pose2 == null || Math.abs(pose1.getX() - pose2.getX()) > 1.0E-8d || Math.abs(pose1.getY() - pose2.getY()) > 1.0E-8d || Math.abs(pose1.getTheta() - pose2.getTheta()) > 1.0E-8d || Math.abs(pose1.getLinearSpeed() - pose2.getLinearSpeed()) > 1.0E-8d || Math.abs(pose1.getAngleSpeed() - pose2.getAngleSpeed()) > 1.0E-8d;
    }
}
