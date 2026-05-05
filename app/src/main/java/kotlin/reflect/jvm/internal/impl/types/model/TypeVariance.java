package kotlin.reflect.jvm.internal.impl.types.model;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;

/* JADX INFO: compiled from: TypeSystemContext.kt */
/* JADX INFO: loaded from: classes15.dex */
public enum TypeVariance {
    IN("in"),
    OUT("out"),
    INV(RobotConst.EMPTY_STR);

    private final String presentation;

    TypeVariance(String presentation) {
        this.presentation = presentation;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.presentation;
    }
}
