package com.ubtechinc.coreservice.robotcontrolsdk.utils;

import android.util.Log;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VersionUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/utils/VersionUtils;", RobotConst.EMPTY_STR, "()V", "Companion", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class VersionUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VersionUtils";

    /* JADX INFO: compiled from: VersionUtils.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/utils/VersionUtils$Companion;", RobotConst.EMPTY_STR, "()V", "TAG", RobotConst.EMPTY_STR, "printVersion", RobotConst.EMPTY_STR, "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void printVersion() {
            com.ubtechinc.delivery.common.utils.VersionUtils.INSTANCE.printVersion();
            Log.i(VersionUtils.TAG, "printVersion() robotcontrolsdk_1.2.6");
        }
    }
}
