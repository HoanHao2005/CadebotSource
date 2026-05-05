package com.ubtechinc.coreservice.robotcontrolsdk.test;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TestComp.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/test/TestComp;", RobotConst.EMPTY_STR, "()V", "Companion", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TestComp {
    private static int a;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String b = "a";

    @JvmStatic
    public static final void action() {
        INSTANCE.action();
    }

    public static final int getA() {
        return INSTANCE.getA();
    }

    public static final String getB() {
        return INSTANCE.getB();
    }

    public static final void setA(int i) {
        INSTANCE.setA(i);
    }

    /* JADX INFO: compiled from: TestComp.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0007R$\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/test/TestComp$Companion;", RobotConst.EMPTY_STR, "()V", "a", RobotConst.EMPTY_STR, "getA$annotations", "getA", "()I", "setA", "(I)V", "b", RobotConst.EMPTY_STR, "getB$annotations", "getB", "()Ljava/lang/String;", MapJsonKey.POINTS.KEY_TYPE, RobotConst.EMPTY_STR, "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getA$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getB$annotations() {
        }

        private Companion() {
        }

        public final int getA() {
            return TestComp.a;
        }

        public final void setA(int i) {
            TestComp.a = i;
        }

        public final String getB() {
            return TestComp.b;
        }

        @JvmStatic
        public final void action() {
            System.out.println("a：" + TestObj.INSTANCE.getA() + ", b: " + TestObj.INSTANCE.getB());
        }
    }

    private TestComp() {
    }
}
