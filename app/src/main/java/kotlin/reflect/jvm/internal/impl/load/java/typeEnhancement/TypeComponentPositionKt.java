package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TypeComponentPosition.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class TypeComponentPositionKt {
    public static final boolean shouldEnhance(TypeComponentPosition $this$shouldEnhance) {
        Intrinsics.checkNotNullParameter($this$shouldEnhance, "<this>");
        return $this$shouldEnhance != TypeComponentPosition.INFLEXIBLE;
    }
}
