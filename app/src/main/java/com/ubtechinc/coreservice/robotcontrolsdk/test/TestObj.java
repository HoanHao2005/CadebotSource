package com.ubtechinc.coreservice.robotcontrolsdk.test;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;

/* JADX INFO: compiled from: TestObj.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/test/TestObj;", RobotConst.EMPTY_STR, "()V", "a", RobotConst.EMPTY_STR, "getA", "()I", "setA", "(I)V", "b", RobotConst.EMPTY_STR, "getB", "()Ljava/lang/String;", MapJsonKey.POINTS.KEY_TYPE, RobotConst.EMPTY_STR, "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TestObj {
    private static int a;
    public static final TestObj INSTANCE = new TestObj();
    private static final String b = "a";

    private TestObj() {
    }

    public final int getA() {
        return a;
    }

    public final void setA(int i) {
        a = i;
    }

    public final String getB() {
        return b;
    }

    public final void action() {
        System.out.println("a：" + a + ", b: " + b);
    }
}
