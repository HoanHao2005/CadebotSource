package com.ubtechinc.coreservice.robotcontrolsdk.test;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* JADX INFO: compiled from: TestComp.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/test/SingleC;", RobotConst.EMPTY_STR, "()V", "params", RobotConst.EMPTY_STR, "getParams", "()I", "setParams", "(I)V", "init", RobotConst.EMPTY_STR, "Companion", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SingleC {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static SingleC sIntance;
    private int params;

    public /* synthetic */ SingleC(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SingleC() {
    }

    public final int getParams() {
        return this.params;
    }

    public final void setParams(int i) {
        this.params = i;
    }

    public final void init(int params) {
        this.params = params;
    }

    /* JADX INFO: compiled from: TestComp.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/test/SingleC$Companion;", RobotConst.EMPTY_STR, "()V", "sIntance", "Lcom/ubtechinc/coreservice/robotcontrolsdk/test/SingleC;", "getInstance", "params", RobotConst.EMPTY_STR, "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SingleC getInstance(int params) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!new MutablePropertyReference0Impl(this) { // from class: com.ubtechinc.coreservice.robotcontrolsdk.test.SingleC$Companion$getInstance$1
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    SingleC singleC = SingleC.sIntance;
                    if (singleC != null) {
                        return singleC;
                    }
                    Intrinsics.throwUninitializedPropertyAccessException("sIntance");
                    return null;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object value) {
                    Object obj = this.receiver;
                    SingleC.sIntance = (SingleC) value;
                }
            }.isLateinit()) {
                synchronized (SingleC.INSTANCE.getClass()) {
                    final Companion companion = SingleC.INSTANCE;
                    if (!new MutablePropertyReference0Impl(companion) { // from class: com.ubtechinc.coreservice.robotcontrolsdk.test.SingleC$Companion$getInstance$2$1
                        @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                        public Object get() {
                            SingleC singleC = SingleC.sIntance;
                            if (singleC != null) {
                                return singleC;
                            }
                            Intrinsics.throwUninitializedPropertyAccessException("sIntance");
                            return null;
                        }

                        @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                        public void set(Object value) {
                            Object obj = this.receiver;
                            SingleC.sIntance = (SingleC) value;
                        }
                    }.isLateinit()) {
                        Companion companion2 = SingleC.INSTANCE;
                        SingleC.sIntance = new SingleC(defaultConstructorMarker);
                        SingleC singleC = SingleC.sIntance;
                        if (singleC == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sIntance");
                            singleC = null;
                        }
                        singleC.init(params);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (SingleC.sIntance == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sIntance");
            }
            SingleC singleC2 = SingleC.sIntance;
            if (singleC2 != null) {
                return singleC2;
            }
            Intrinsics.throwUninitializedPropertyAccessException("sIntance");
            return null;
        }
    }
}
