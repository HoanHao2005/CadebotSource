package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class TypeParameterUpperBoundEraser {
    private final Lazy erroneousErasedBound$delegate;
    private final MemoizedFunctionToNotNull<DataToEraseUpperBound, KotlinType> getErasedUpperBound;
    private final RawSubstitution rawSubstitution;
    private final LockBasedStorageManager storage;

    public TypeParameterUpperBoundEraser() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public TypeParameterUpperBoundEraser(RawSubstitution rawSubstitution) {
        LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("Type parameter upper bound erasion results");
        this.storage = lockBasedStorageManager;
        this.erroneousErasedBound$delegate = LazyKt.lazy(new Function0<SimpleType>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.types.TypeParameterUpperBoundEraser$erroneousErasedBound$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final SimpleType invoke() {
                return ErrorUtils.createErrorType("Can't compute erased upper bound of type parameter `" + this.this$0 + '`');
            }
        });
        this.rawSubstitution = rawSubstitution == null ? new RawSubstitution(this) : rawSubstitution;
        MemoizedFunctionToNotNull<DataToEraseUpperBound, KotlinType> memoizedFunctionToNotNullCreateMemoizedFunction = lockBasedStorageManager.createMemoizedFunction(new Function1<DataToEraseUpperBound, KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.types.TypeParameterUpperBoundEraser$getErasedUpperBound$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final KotlinType invoke(TypeParameterUpperBoundEraser.DataToEraseUpperBound it) {
                return this.this$0.getErasedUpperBoundInternal(it.getTypeParameter(), it.isRaw(), it.getTypeAttr());
            }
        });
        Intrinsics.checkNotNullExpressionValue(memoizedFunctionToNotNullCreateMemoizedFunction, "storage.createMemoizedFu… isRaw, typeAttr) }\n    }");
        this.getErasedUpperBound = memoizedFunctionToNotNullCreateMemoizedFunction;
    }

    public /* synthetic */ TypeParameterUpperBoundEraser(RawSubstitution rawSubstitution, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : rawSubstitution);
    }

    private final SimpleType getErroneousErasedBound() {
        return (SimpleType) this.erroneousErasedBound$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
    static final class DataToEraseUpperBound {
        private final boolean isRaw;
        private final JavaTypeAttributes typeAttr;
        private final TypeParameterDescriptor typeParameter;

        public String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.typeParameter + ", isRaw=" + this.isRaw + ", typeAttr=" + this.typeAttr + ')';
        }

        public DataToEraseUpperBound(TypeParameterDescriptor typeParameter, boolean isRaw, JavaTypeAttributes typeAttr) {
            Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
            Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
            this.typeParameter = typeParameter;
            this.isRaw = isRaw;
            this.typeAttr = typeAttr;
        }

        public final TypeParameterDescriptor getTypeParameter() {
            return this.typeParameter;
        }

        public final boolean isRaw() {
            return this.isRaw;
        }

        public final JavaTypeAttributes getTypeAttr() {
            return this.typeAttr;
        }

        public boolean equals(Object other) {
            return (other instanceof DataToEraseUpperBound) && Intrinsics.areEqual(((DataToEraseUpperBound) other).typeParameter, this.typeParameter) && ((DataToEraseUpperBound) other).isRaw == this.isRaw && ((DataToEraseUpperBound) other).typeAttr.getFlexibility() == this.typeAttr.getFlexibility() && ((DataToEraseUpperBound) other).typeAttr.getHowThisTypeIsUsed() == this.typeAttr.getHowThisTypeIsUsed() && ((DataToEraseUpperBound) other).typeAttr.isForAnnotationParameter() == this.typeAttr.isForAnnotationParameter() && Intrinsics.areEqual(((DataToEraseUpperBound) other).typeAttr.getDefaultType(), this.typeAttr.getDefaultType());
        }

        public int hashCode() {
            int iHashCode = this.typeParameter.hashCode();
            int i = iHashCode + (iHashCode * 31) + (this.isRaw ? 1 : 0);
            int iHashCode2 = i + (i * 31) + this.typeAttr.getFlexibility().hashCode();
            int iHashCode3 = iHashCode2 + (iHashCode2 * 31) + this.typeAttr.getHowThisTypeIsUsed().hashCode();
            int i2 = iHashCode3 + (iHashCode3 * 31) + (this.typeAttr.isForAnnotationParameter() ? 1 : 0);
            int i3 = i2 * 31;
            SimpleType defaultType = this.typeAttr.getDefaultType();
            return i2 + i3 + (defaultType == null ? 0 : defaultType.hashCode());
        }
    }

    public final KotlinType getErasedUpperBound$descriptors_jvm(TypeParameterDescriptor typeParameter, boolean isRaw, JavaTypeAttributes typeAttr) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
        return this.getErasedUpperBound.invoke(new DataToEraseUpperBound(typeParameter, isRaw, typeAttr));
    }

    private final KotlinType getDefaultType(JavaTypeAttributes typeAttr) {
        SimpleType defaultType = typeAttr.getDefaultType();
        if (defaultType != null) {
            return TypeUtilsKt.replaceArgumentsWithStarProjections(defaultType);
        }
        SimpleType erroneousErasedBound = getErroneousErasedBound();
        Intrinsics.checkNotNullExpressionValue(erroneousErasedBound, "erroneousErasedBound");
        return erroneousErasedBound;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KotlinType getErasedUpperBoundInternal(TypeParameterDescriptor typeParameter, boolean isRaw, JavaTypeAttributes typeAttr) {
        Set<TypeParameterDescriptor> set;
        Iterable $this$associate$iv;
        TypeProjection typeProjectionComputeProjection;
        boolean z = isRaw;
        Set<TypeParameterDescriptor> visitedTypeParameters = typeAttr.getVisitedTypeParameters();
        if (visitedTypeParameters != null && visitedTypeParameters.contains(typeParameter.getOriginal())) {
            return getDefaultType(typeAttr);
        }
        SimpleType defaultType = typeParameter.getDefaultType();
        Intrinsics.checkNotNullExpressionValue(defaultType, "typeParameter.defaultType");
        Iterable $this$associate$iv2 = TypeUtilsKt.extractTypeParametersFromUpperBounds(defaultType, visitedTypeParameters);
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv2, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associate$iv2) {
            TypeParameterDescriptor it = (TypeParameterDescriptor) element$iv$iv;
            if (visitedTypeParameters == null || !visitedTypeParameters.contains(it)) {
                RawSubstitution rawSubstitution = this.rawSubstitution;
                JavaTypeAttributes javaTypeAttributesWithFlexibility = z ? typeAttr : typeAttr.withFlexibility(JavaTypeFlexibility.INFLEXIBLE);
                set = visitedTypeParameters;
                $this$associate$iv = $this$associate$iv2;
                KotlinType erasedUpperBound$descriptors_jvm = getErasedUpperBound$descriptors_jvm(it, z, typeAttr.withNewVisitedTypeParameter(typeParameter));
                Intrinsics.checkNotNullExpressionValue(erasedUpperBound$descriptors_jvm, "getErasedUpperBound(it, …Parameter(typeParameter))");
                typeProjectionComputeProjection = rawSubstitution.computeProjection(it, javaTypeAttributesWithFlexibility, erasedUpperBound$descriptors_jvm);
            } else {
                typeProjectionComputeProjection = JavaTypeResolverKt.makeStarProjection(it, typeAttr);
                set = visitedTypeParameters;
                $this$associate$iv = $this$associate$iv2;
            }
            TypeProjection boundProjection = typeProjectionComputeProjection;
            Pair pair = TuplesKt.to(it.getTypeConstructor(), boundProjection);
            destination$iv$iv.put(pair.getFirst(), pair.getSecond());
            z = isRaw;
            visitedTypeParameters = set;
            $this$associate$iv2 = $this$associate$iv;
        }
        TypeSubstitutor erasedUpperBoundsSubstitutor = TypeSubstitutor.create(TypeConstructorSubstitution.Companion.createByConstructorsMap$default(TypeConstructorSubstitution.Companion, destination$iv$iv, false, 2, null));
        Intrinsics.checkNotNullExpressionValue(erasedUpperBoundsSubstitutor, "create(TypeConstructorSu…rsMap(erasedUpperBounds))");
        List<KotlinType> upperBounds = typeParameter.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "typeParameter.upperBounds");
        KotlinType firstUpperBound = (KotlinType) CollectionsKt.first((List) upperBounds);
        if (firstUpperBound.getConstructor().mo1460getDeclarationDescriptor() instanceof ClassDescriptor) {
            Intrinsics.checkNotNullExpressionValue(firstUpperBound, "firstUpperBound");
            return TypeUtilsKt.replaceArgumentsWithStarProjectionOrMapped(firstUpperBound, erasedUpperBoundsSubstitutor, destination$iv$iv, Variance.OUT_VARIANCE, typeAttr.getVisitedTypeParameters());
        }
        Set<TypeParameterDescriptor> visitedTypeParameters2 = typeAttr.getVisitedTypeParameters();
        if (visitedTypeParameters2 == null) {
            visitedTypeParameters2 = SetsKt.setOf(this);
        }
        ClassifierDescriptor classifierDescriptorMo1460getDeclarationDescriptor = firstUpperBound.getConstructor().mo1460getDeclarationDescriptor();
        if (classifierDescriptorMo1460getDeclarationDescriptor == null) {
            throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
        }
        while (true) {
            TypeParameterDescriptor current = (TypeParameterDescriptor) classifierDescriptorMo1460getDeclarationDescriptor;
            if (!visitedTypeParameters2.contains(current)) {
                List<KotlinType> upperBounds2 = current.getUpperBounds();
                Intrinsics.checkNotNullExpressionValue(upperBounds2, "current.upperBounds");
                KotlinType nextUpperBound = (KotlinType) CollectionsKt.first((List) upperBounds2);
                if (nextUpperBound.getConstructor().mo1460getDeclarationDescriptor() instanceof ClassDescriptor) {
                    Intrinsics.checkNotNullExpressionValue(nextUpperBound, "nextUpperBound");
                    return TypeUtilsKt.replaceArgumentsWithStarProjectionOrMapped(nextUpperBound, erasedUpperBoundsSubstitutor, destination$iv$iv, Variance.OUT_VARIANCE, typeAttr.getVisitedTypeParameters());
                }
                ClassifierDescriptor classifierDescriptorMo1460getDeclarationDescriptor2 = nextUpperBound.getConstructor().mo1460getDeclarationDescriptor();
                if (classifierDescriptorMo1460getDeclarationDescriptor2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
                }
                classifierDescriptorMo1460getDeclarationDescriptor = classifierDescriptorMo1460getDeclarationDescriptor2;
            } else {
                return getDefaultType(typeAttr);
            }
        }
    }
}
