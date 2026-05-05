package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: flexibleTypes.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class FlexibleTypesKt {
    public static final boolean isFlexible(KotlinType $this$isFlexible) {
        Intrinsics.checkNotNullParameter($this$isFlexible, "<this>");
        return $this$isFlexible.unwrap() instanceof FlexibleType;
    }

    public static final FlexibleType asFlexibleType(KotlinType $this$asFlexibleType) {
        Intrinsics.checkNotNullParameter($this$asFlexibleType, "<this>");
        return (FlexibleType) $this$asFlexibleType.unwrap();
    }

    public static final SimpleType lowerIfFlexible(KotlinType $this$lowerIfFlexible) {
        Intrinsics.checkNotNullParameter($this$lowerIfFlexible, "<this>");
        UnwrappedType $this$lowerIfFlexible_u24lambda_u2d4 = $this$lowerIfFlexible.unwrap();
        if ($this$lowerIfFlexible_u24lambda_u2d4 instanceof FlexibleType) {
            return ((FlexibleType) $this$lowerIfFlexible_u24lambda_u2d4).getLowerBound();
        }
        if ($this$lowerIfFlexible_u24lambda_u2d4 instanceof SimpleType) {
            return (SimpleType) $this$lowerIfFlexible_u24lambda_u2d4;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final SimpleType upperIfFlexible(KotlinType $this$upperIfFlexible) {
        Intrinsics.checkNotNullParameter($this$upperIfFlexible, "<this>");
        UnwrappedType $this$upperIfFlexible_u24lambda_u2d5 = $this$upperIfFlexible.unwrap();
        if ($this$upperIfFlexible_u24lambda_u2d5 instanceof FlexibleType) {
            return ((FlexibleType) $this$upperIfFlexible_u24lambda_u2d5).getUpperBound();
        }
        if ($this$upperIfFlexible_u24lambda_u2d5 instanceof SimpleType) {
            return (SimpleType) $this$upperIfFlexible_u24lambda_u2d5;
        }
        throw new NoWhenBranchMatchedException();
    }
}
