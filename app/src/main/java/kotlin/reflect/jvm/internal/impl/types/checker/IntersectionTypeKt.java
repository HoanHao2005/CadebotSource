package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.DynamicTypesKt;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

/* JADX INFO: compiled from: IntersectionType.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class IntersectionTypeKt {
    public static final UnwrappedType intersectTypes(List<? extends UnwrappedType> types) {
        SimpleType lowerBound;
        Intrinsics.checkNotNullParameter(types, "types");
        switch (types.size()) {
            case 0:
                throw new IllegalStateException("Expected some types".toString());
            case 1:
                return (UnwrappedType) CollectionsKt.single((List) types);
            default:
                boolean hasFlexibleTypes = false;
                boolean hasErrorType = false;
                List<? extends UnwrappedType> $this$map$iv = types;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    UnwrappedType it = (UnwrappedType) item$iv$iv;
                    hasErrorType = hasErrorType || KotlinTypeKt.isError(it);
                    if (it instanceof SimpleType) {
                        lowerBound = (SimpleType) it;
                    } else if (it instanceof FlexibleType) {
                        if (DynamicTypesKt.isDynamic(it)) {
                            return it;
                        }
                        hasFlexibleTypes = true;
                        lowerBound = ((FlexibleType) it).getLowerBound();
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    destination$iv$iv.add(lowerBound);
                }
                List lowerBounds = (List) destination$iv$iv;
                if (hasErrorType) {
                    SimpleType simpleTypeCreateErrorType = ErrorUtils.createErrorType(Intrinsics.stringPlus("Intersection of error types: ", types));
                    Intrinsics.checkNotNullExpressionValue(simpleTypeCreateErrorType, "createErrorType(\"Interse… of error types: $types\")");
                    return simpleTypeCreateErrorType;
                }
                if (!hasFlexibleTypes) {
                    return TypeIntersector.INSTANCE.intersectTypes$descriptors(lowerBounds);
                }
                List<? extends UnwrappedType> $this$map$iv2 = types;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                for (Object item$iv$iv2 : $this$map$iv2) {
                    destination$iv$iv2.add(FlexibleTypesKt.upperIfFlexible((UnwrappedType) item$iv$iv2));
                }
                List upperBounds = (List) destination$iv$iv2;
                return KotlinTypeFactory.flexibleType(TypeIntersector.INSTANCE.intersectTypes$descriptors(lowerBounds), TypeIntersector.INSTANCE.intersectTypes$descriptors(upperBounds));
        }
    }
}
