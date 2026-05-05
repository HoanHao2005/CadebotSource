package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TypeCapabilities.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class TypeCapabilitiesKt {
    public static final boolean isCustomTypeVariable(KotlinType $this$isCustomTypeVariable) {
        Intrinsics.checkNotNullParameter($this$isCustomTypeVariable, "<this>");
        Object objUnwrap = $this$isCustomTypeVariable.unwrap();
        CustomTypeVariable customTypeVariable = objUnwrap instanceof CustomTypeVariable ? (CustomTypeVariable) objUnwrap : null;
        if (customTypeVariable == null) {
            return false;
        }
        return customTypeVariable.isTypeVariable();
    }

    public static final CustomTypeVariable getCustomTypeVariable(KotlinType $this$getCustomTypeVariable) {
        Intrinsics.checkNotNullParameter($this$getCustomTypeVariable, "<this>");
        Object objUnwrap = $this$getCustomTypeVariable.unwrap();
        CustomTypeVariable it = objUnwrap instanceof CustomTypeVariable ? (CustomTypeVariable) objUnwrap : null;
        if (it != null && it.isTypeVariable()) {
            return it;
        }
        return null;
    }
}
