package com.ubtechinc.coreservice.robotcontrolsdk.utils;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Timestamp.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/utils/Timestamp;", RobotConst.EMPTY_STR, "()V", "Companion", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Timestamp {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Timestamp.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004¨\u0006\t"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/utils/Timestamp$Companion;", RobotConst.EMPTY_STR, "()V", "transToString", RobotConst.EMPTY_STR, "time", RobotConst.EMPTY_STR, "transToTimeStamp", "date", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String transToString(long time) {
            String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(time));
            Intrinsics.checkNotNullExpressionValue(str, "SimpleDateFormat(\"yyyy-M…d HH:mm:ss\").format(time)");
            return str;
        }

        public final long transToTimeStamp(String date) {
            Intrinsics.checkNotNullParameter(date, "date");
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(date, new ParsePosition(0)).getTime();
        }
    }
}
