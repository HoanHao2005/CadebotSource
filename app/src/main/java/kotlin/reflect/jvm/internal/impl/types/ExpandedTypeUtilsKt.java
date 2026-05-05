package kotlin.reflect.jvm.internal.impl.types;

import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;

/* JADX INFO: compiled from: expandedTypeUtils.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class ExpandedTypeUtilsKt {
    public static final KotlinTypeMarker computeExpandedTypeForInlineClass(TypeSystemCommonBackendContext $this$computeExpandedTypeForInlineClass, KotlinTypeMarker inlineClassType) {
        Intrinsics.checkNotNullParameter($this$computeExpandedTypeForInlineClass, "<this>");
        Intrinsics.checkNotNullParameter(inlineClassType, "inlineClassType");
        return computeExpandedTypeInner($this$computeExpandedTypeForInlineClass, inlineClassType, new HashSet());
    }

    private static final KotlinTypeMarker computeExpandedTypeInner(TypeSystemCommonBackendContext $this$computeExpandedTypeInner, KotlinTypeMarker kotlinType, HashSet<TypeConstructorMarker> hashSet) {
        KotlinTypeMarker expandedUnderlyingType;
        KotlinTypeMarker expandedUpperBound;
        TypeConstructorMarker classifier = $this$computeExpandedTypeInner.typeConstructor(kotlinType);
        if (!hashSet.add(classifier)) {
            return null;
        }
        TypeParameterMarker typeParameter = $this$computeExpandedTypeInner.getTypeParameterClassifier(classifier);
        if (typeParameter != null) {
            KotlinTypeMarker expandedUpperBound2 = computeExpandedTypeInner($this$computeExpandedTypeInner, $this$computeExpandedTypeInner.getRepresentativeUpperBound(typeParameter), hashSet);
            if (expandedUpperBound2 == null) {
                return null;
            }
            if ($this$computeExpandedTypeInner.isNullableType(expandedUpperBound2) || !$this$computeExpandedTypeInner.isMarkedNullable(kotlinType)) {
                expandedUpperBound = expandedUpperBound2;
            } else {
                expandedUpperBound = $this$computeExpandedTypeInner.makeNullable(expandedUpperBound2);
            }
            return expandedUpperBound;
        }
        if ($this$computeExpandedTypeInner.isInlineClass(classifier)) {
            KotlinTypeMarker underlyingType = $this$computeExpandedTypeInner.getSubstitutedUnderlyingType(kotlinType);
            if (underlyingType == null || (expandedUnderlyingType = computeExpandedTypeInner($this$computeExpandedTypeInner, underlyingType, hashSet)) == null) {
                return null;
            }
            if (!$this$computeExpandedTypeInner.isNullableType(kotlinType)) {
                return expandedUnderlyingType;
            }
            if (!$this$computeExpandedTypeInner.isNullableType(expandedUnderlyingType) && (!(expandedUnderlyingType instanceof SimpleTypeMarker) || !$this$computeExpandedTypeInner.isPrimitiveType((SimpleTypeMarker) expandedUnderlyingType))) {
                return $this$computeExpandedTypeInner.makeNullable(expandedUnderlyingType);
            }
        }
        return kotlinType;
    }
}
