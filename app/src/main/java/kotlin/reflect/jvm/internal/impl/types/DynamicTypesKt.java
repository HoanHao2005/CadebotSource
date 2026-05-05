package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: dynamicTypes.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class DynamicTypesKt {
    public static final boolean isDynamic(KotlinType $this$isDynamic) {
        Intrinsics.checkNotNullParameter($this$isDynamic, "<this>");
        return $this$isDynamic.unwrap() instanceof DynamicType;
    }
}
