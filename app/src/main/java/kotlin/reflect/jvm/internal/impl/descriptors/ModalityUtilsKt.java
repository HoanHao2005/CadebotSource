package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModalityUtils.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class ModalityUtilsKt {
    public static final boolean isFinalClass(ClassDescriptor $this$isFinalClass) {
        Intrinsics.checkNotNullParameter($this$isFinalClass, "<this>");
        return $this$isFinalClass.getModality() == Modality.FINAL && $this$isFinalClass.getKind() != ClassKind.ENUM_CLASS;
    }
}
