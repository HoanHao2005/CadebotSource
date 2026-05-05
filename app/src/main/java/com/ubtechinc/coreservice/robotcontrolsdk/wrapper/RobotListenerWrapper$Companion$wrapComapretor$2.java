package com.ubtechinc.coreservice.robotcontrolsdk.wrapper;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotListenerWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/util/Comparator;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotListenerWrapper;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class RobotListenerWrapper$Companion$wrapComapretor$2 extends Lambda implements Function0<Comparator<RobotListenerWrapper>> {
    public static final RobotListenerWrapper$Companion$wrapComapretor$2 INSTANCE = new RobotListenerWrapper$Companion$wrapComapretor$2();

    RobotListenerWrapper$Companion$wrapComapretor$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Comparator<RobotListenerWrapper> invoke() {
        return new Comparator() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RobotListenerWrapper$Companion$wrapComapretor$2$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return RobotListenerWrapper$Companion$wrapComapretor$2.m127invoke$lambda0((RobotListenerWrapper) obj, (RobotListenerWrapper) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    public static final int m127invoke$lambda0(RobotListenerWrapper o1, RobotListenerWrapper o2) {
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        return o1.compareTo(o2);
    }
}
