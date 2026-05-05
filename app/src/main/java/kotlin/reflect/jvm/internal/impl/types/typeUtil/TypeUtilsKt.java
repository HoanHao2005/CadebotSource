package kotlin.reflect.jvm.internal.impl.types.typeUtil;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;

/* JADX INFO: compiled from: TypeUtils.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class TypeUtilsKt {
    public static final boolean hasTypeParameterRecursiveBounds(TypeParameterDescriptor typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        return hasTypeParameterRecursiveBounds$default(typeParameter, null, null, 6, null);
    }

    public static final KotlinBuiltIns getBuiltIns(KotlinType $this$builtIns) {
        Intrinsics.checkNotNullParameter($this$builtIns, "<this>");
        KotlinBuiltIns builtIns = $this$builtIns.getConstructor().getBuiltIns();
        Intrinsics.checkNotNullExpressionValue(builtIns, "constructor.builtIns");
        return builtIns;
    }

    public static final KotlinType makeNullable(KotlinType $this$makeNullable) {
        Intrinsics.checkNotNullParameter($this$makeNullable, "<this>");
        KotlinType kotlinTypeMakeNullable = TypeUtils.makeNullable($this$makeNullable);
        Intrinsics.checkNotNullExpressionValue(kotlinTypeMakeNullable, "makeNullable(this)");
        return kotlinTypeMakeNullable;
    }

    public static final KotlinType makeNotNullable(KotlinType $this$makeNotNullable) {
        Intrinsics.checkNotNullParameter($this$makeNotNullable, "<this>");
        KotlinType kotlinTypeMakeNotNullable = TypeUtils.makeNotNullable($this$makeNotNullable);
        Intrinsics.checkNotNullExpressionValue(kotlinTypeMakeNotNullable, "makeNotNullable(this)");
        return kotlinTypeMakeNotNullable;
    }

    public static final boolean isTypeParameter(KotlinType $this$isTypeParameter) {
        Intrinsics.checkNotNullParameter($this$isTypeParameter, "<this>");
        return TypeUtils.isTypeParameter($this$isTypeParameter);
    }

    public static final boolean isSubtypeOf(KotlinType $this$isSubtypeOf, KotlinType superType) {
        Intrinsics.checkNotNullParameter($this$isSubtypeOf, "<this>");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return KotlinTypeChecker.DEFAULT.isSubtypeOf($this$isSubtypeOf, superType);
    }

    public static final KotlinType replaceAnnotations(KotlinType $this$replaceAnnotations, Annotations newAnnotations) {
        Intrinsics.checkNotNullParameter($this$replaceAnnotations, "<this>");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        return ($this$replaceAnnotations.getAnnotations().isEmpty() && newAnnotations.isEmpty()) ? $this$replaceAnnotations : $this$replaceAnnotations.unwrap().replaceAnnotations(newAnnotations);
    }

    public static final TypeProjection createProjection(KotlinType type, Variance projectionKind, TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(projectionKind, "projectionKind");
        return new TypeProjectionImpl((typeParameterDescriptor == null ? null : typeParameterDescriptor.getVariance()) == projectionKind ? Variance.INVARIANT : projectionKind, type);
    }

    public static final TypeProjection asTypeProjection(KotlinType $this$asTypeProjection) {
        Intrinsics.checkNotNullParameter($this$asTypeProjection, "<this>");
        return new TypeProjectionImpl($this$asTypeProjection);
    }

    public static final boolean contains(KotlinType $this$contains, Function1<? super UnwrappedType, Boolean> predicate) {
        Intrinsics.checkNotNullParameter($this$contains, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return TypeUtils.contains($this$contains, predicate);
    }

    public static final KotlinType replaceArgumentsWithStarProjections(KotlinType $this$replaceArgumentsWithStarProjections) {
        SimpleType simpleTypeFlexibleType;
        Intrinsics.checkNotNullParameter($this$replaceArgumentsWithStarProjections, "<this>");
        UnwrappedType unwrapped$iv = $this$replaceArgumentsWithStarProjections.unwrap();
        if (unwrapped$iv instanceof FlexibleType) {
            SimpleType $this$replaceArgumentsByParametersWith$iv$iv = ((FlexibleType) unwrapped$iv).getLowerBound();
            if (!$this$replaceArgumentsByParametersWith$iv$iv.getConstructor().getParameters().isEmpty() && $this$replaceArgumentsByParametersWith$iv$iv.getConstructor().mo1460getDeclarationDescriptor() != null) {
                Iterable parameters = $this$replaceArgumentsByParametersWith$iv$iv.getConstructor().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters, "constructor.parameters");
                Iterable $this$map$iv$iv$iv = parameters;
                Collection destination$iv$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv$iv, 10));
                for (Object item$iv$iv$iv$iv : $this$map$iv$iv$iv) {
                    TypeParameterDescriptor p0 = (TypeParameterDescriptor) item$iv$iv$iv$iv;
                    destination$iv$iv$iv$iv.add(new StarProjectionImpl(p0));
                }
                List newArguments$iv$iv = (List) destination$iv$iv$iv$iv;
                $this$replaceArgumentsByParametersWith$iv$iv = TypeSubstitutionKt.replace$default($this$replaceArgumentsByParametersWith$iv$iv, newArguments$iv$iv, null, 2, null);
            }
            SimpleType $this$replaceArgumentsByParametersWith$iv$iv2 = ((FlexibleType) unwrapped$iv).getUpperBound();
            if (!$this$replaceArgumentsByParametersWith$iv$iv2.getConstructor().getParameters().isEmpty() && $this$replaceArgumentsByParametersWith$iv$iv2.getConstructor().mo1460getDeclarationDescriptor() != null) {
                Iterable parameters2 = $this$replaceArgumentsByParametersWith$iv$iv2.getConstructor().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters2, "constructor.parameters");
                Iterable $this$map$iv$iv$iv2 = parameters2;
                Collection destination$iv$iv$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv$iv2, 10));
                for (Object item$iv$iv$iv$iv2 : $this$map$iv$iv$iv2) {
                    TypeParameterDescriptor p02 = (TypeParameterDescriptor) item$iv$iv$iv$iv2;
                    destination$iv$iv$iv$iv2.add(new StarProjectionImpl(p02));
                }
                List newArguments$iv$iv2 = (List) destination$iv$iv$iv$iv2;
                $this$replaceArgumentsByParametersWith$iv$iv2 = TypeSubstitutionKt.replace$default($this$replaceArgumentsByParametersWith$iv$iv2, newArguments$iv$iv2, null, 2, null);
            }
            simpleTypeFlexibleType = KotlinTypeFactory.flexibleType($this$replaceArgumentsByParametersWith$iv$iv, $this$replaceArgumentsByParametersWith$iv$iv2);
        } else {
            if (!(unwrapped$iv instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            SimpleType $this$replaceArgumentsByParametersWith$iv$iv3 = (SimpleType) unwrapped$iv;
            if (!$this$replaceArgumentsByParametersWith$iv$iv3.getConstructor().getParameters().isEmpty() && $this$replaceArgumentsByParametersWith$iv$iv3.getConstructor().mo1460getDeclarationDescriptor() != null) {
                Iterable parameters3 = $this$replaceArgumentsByParametersWith$iv$iv3.getConstructor().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters3, "constructor.parameters");
                Iterable $this$map$iv$iv$iv3 = parameters3;
                Collection destination$iv$iv$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv$iv3, 10));
                for (Object item$iv$iv$iv$iv3 : $this$map$iv$iv$iv3) {
                    TypeParameterDescriptor p03 = (TypeParameterDescriptor) item$iv$iv$iv$iv3;
                    destination$iv$iv$iv$iv3.add(new StarProjectionImpl(p03));
                }
                List newArguments$iv$iv3 = (List) destination$iv$iv$iv$iv3;
                $this$replaceArgumentsByParametersWith$iv$iv3 = TypeSubstitutionKt.replace$default($this$replaceArgumentsByParametersWith$iv$iv3, newArguments$iv$iv3, null, 2, null);
            }
            simpleTypeFlexibleType = $this$replaceArgumentsByParametersWith$iv$iv3;
        }
        return TypeWithEnhancementKt.inheritEnhancement(simpleTypeFlexibleType, unwrapped$iv);
    }

    public static final Set<TypeParameterDescriptor> extractTypeParametersFromUpperBounds(KotlinType $this$extractTypeParametersFromUpperBounds, Set<? extends TypeParameterDescriptor> set) {
        Intrinsics.checkNotNullParameter($this$extractTypeParametersFromUpperBounds, "<this>");
        Set it = new LinkedHashSet();
        extractTypeParametersFromUpperBounds($this$extractTypeParametersFromUpperBounds, $this$extractTypeParametersFromUpperBounds, it, set);
        return it;
    }

    private static final void extractTypeParametersFromUpperBounds(KotlinType $this$extractTypeParametersFromUpperBounds, KotlinType baseType, Set<TypeParameterDescriptor> set, Set<? extends TypeParameterDescriptor> set2) {
        ClassifierDescriptor declarationDescriptor = $this$extractTypeParametersFromUpperBounds.getConstructor().mo1460getDeclarationDescriptor();
        if (declarationDescriptor instanceof TypeParameterDescriptor) {
            if (!Intrinsics.areEqual($this$extractTypeParametersFromUpperBounds.getConstructor(), baseType.getConstructor())) {
                set.add(declarationDescriptor);
                return;
            }
            for (KotlinType upperBound : ((TypeParameterDescriptor) declarationDescriptor).getUpperBounds()) {
                Intrinsics.checkNotNullExpressionValue(upperBound, "upperBound");
                extractTypeParametersFromUpperBounds(upperBound, baseType, set, set2);
            }
            return;
        }
        ClassifierDescriptor classifierDescriptorMo1460getDeclarationDescriptor = $this$extractTypeParametersFromUpperBounds.getConstructor().mo1460getDeclarationDescriptor();
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters = classifierDescriptorMo1460getDeclarationDescriptor instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorMo1460getDeclarationDescriptor : null;
        List<TypeParameterDescriptor> declaredTypeParameters = classifierDescriptorWithTypeParameters == null ? null : classifierDescriptorWithTypeParameters.getDeclaredTypeParameters();
        int i = 0;
        for (TypeProjection argument : $this$extractTypeParametersFromUpperBounds.getArguments()) {
            int i2 = i;
            i++;
            TypeParameterDescriptor typeParameter = declaredTypeParameters == null ? null : (TypeParameterDescriptor) CollectionsKt.getOrNull(declaredTypeParameters, i2);
            boolean isTypeParameterVisited = (typeParameter == null || set2 == null || !set2.contains(typeParameter)) ? false : true;
            if (!isTypeParameterVisited && !argument.isStarProjection() && !CollectionsKt.contains(set, argument.getType().getConstructor().mo1460getDeclarationDescriptor()) && !Intrinsics.areEqual(argument.getType().getConstructor(), baseType.getConstructor())) {
                KotlinType type = argument.getType();
                Intrinsics.checkNotNullExpressionValue(type, "argument.type");
                extractTypeParametersFromUpperBounds(type, baseType, set, set2);
            }
        }
    }

    public static /* synthetic */ boolean hasTypeParameterRecursiveBounds$default(TypeParameterDescriptor typeParameterDescriptor, TypeConstructor typeConstructor, Set set, int i, Object obj) {
        if ((i & 2) != 0) {
            typeConstructor = null;
        }
        if ((i & 4) != 0) {
            set = null;
        }
        return hasTypeParameterRecursiveBounds(typeParameterDescriptor, typeConstructor, set);
    }

    public static final boolean hasTypeParameterRecursiveBounds(TypeParameterDescriptor typeParameter, TypeConstructor selfConstructor, Set<? extends TypeParameterDescriptor> set) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Iterable upperBounds = typeParameter.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "typeParameter.upperBounds");
        Iterable $this$any$iv = upperBounds;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            KotlinType upperBound = (KotlinType) element$iv;
            Intrinsics.checkNotNullExpressionValue(upperBound, "upperBound");
            if (containsSelfTypeParameter(upperBound, typeParameter.getDefaultType().getConstructor(), set) && (selfConstructor == null || Intrinsics.areEqual(upperBound.getConstructor(), selfConstructor))) {
                return true;
            }
        }
        return false;
    }

    private static final boolean containsSelfTypeParameter(KotlinType $this$containsSelfTypeParameter, TypeConstructor baseConstructor, Set<? extends TypeParameterDescriptor> set) {
        boolean zContainsSelfTypeParameter;
        boolean z = true;
        if (Intrinsics.areEqual($this$containsSelfTypeParameter.getConstructor(), baseConstructor)) {
            return true;
        }
        ClassifierDescriptor classifierDescriptorMo1460getDeclarationDescriptor = $this$containsSelfTypeParameter.getConstructor().mo1460getDeclarationDescriptor();
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters = classifierDescriptorMo1460getDeclarationDescriptor instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorMo1460getDeclarationDescriptor : null;
        List<TypeParameterDescriptor> declaredTypeParameters = classifierDescriptorWithTypeParameters == null ? null : classifierDescriptorWithTypeParameters.getDeclaredTypeParameters();
        Iterable $this$any$iv = CollectionsKt.withIndex($this$containsSelfTypeParameter.getArguments());
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            IndexedValue $dstr$i$argument = (IndexedValue) element$iv;
            int i = $dstr$i$argument.getIndex();
            TypeProjection argument = (TypeProjection) $dstr$i$argument.component2();
            TypeParameterDescriptor typeParameter = declaredTypeParameters == null ? null : (TypeParameterDescriptor) CollectionsKt.getOrNull(declaredTypeParameters, i);
            boolean isTypeParameterVisited = (typeParameter == null || set == null || !set.contains(typeParameter)) ? false : z;
            if (isTypeParameterVisited || argument.isStarProjection()) {
                zContainsSelfTypeParameter = false;
            } else {
                KotlinType type = argument.getType();
                Intrinsics.checkNotNullExpressionValue(type, "argument.type");
                zContainsSelfTypeParameter = containsSelfTypeParameter(type, baseConstructor, set);
            }
            if (zContainsSelfTypeParameter) {
                return true;
            }
            z = true;
        }
        return false;
    }

    public static final KotlinType replaceArgumentsWithStarProjectionOrMapped(KotlinType $this$replaceArgumentsWithStarProjectionOrMapped, TypeSubstitutor substitutor, Map<TypeConstructor, ? extends TypeProjection> substitutionMap, Variance variance, Set<? extends TypeParameterDescriptor> set) {
        SimpleType simpleTypeFlexibleType;
        StarProjectionImpl starProjectionImpl;
        StarProjectionImpl starProjectionImpl2;
        Set<? extends TypeParameterDescriptor> set2 = set;
        Intrinsics.checkNotNullParameter($this$replaceArgumentsWithStarProjectionOrMapped, "<this>");
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        Intrinsics.checkNotNullParameter(substitutionMap, "substitutionMap");
        Intrinsics.checkNotNullParameter(variance, "variance");
        KotlinType $this$replaceArgumentsByParametersWith$iv = $this$replaceArgumentsWithStarProjectionOrMapped;
        int $i$f$replaceArgumentsByParametersWith = 0;
        UnwrappedType unwrapped$iv = $this$replaceArgumentsByParametersWith$iv.unwrap();
        if (unwrapped$iv instanceof FlexibleType) {
            SimpleType $this$replaceArgumentsByParametersWith$iv$iv = ((FlexibleType) unwrapped$iv).getLowerBound();
            if (!$this$replaceArgumentsByParametersWith$iv$iv.getConstructor().getParameters().isEmpty() && $this$replaceArgumentsByParametersWith$iv$iv.getConstructor().mo1460getDeclarationDescriptor() != null) {
                Iterable parameters = $this$replaceArgumentsByParametersWith$iv$iv.getConstructor().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters, "constructor.parameters");
                Iterable $this$map$iv$iv$iv = parameters;
                Collection destination$iv$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv$iv, 10));
                for (Object item$iv$iv$iv$iv : $this$map$iv$iv$iv) {
                    TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) item$iv$iv$iv$iv;
                    KotlinType $this$replaceArgumentsByParametersWith$iv2 = $this$replaceArgumentsByParametersWith$iv;
                    TypeProjection argument = (TypeProjection) CollectionsKt.getOrNull($this$replaceArgumentsWithStarProjectionOrMapped.getArguments(), typeParameterDescriptor.getIndex());
                    boolean isTypeParameterVisited = set2 != null && set2.contains(typeParameterDescriptor);
                    if (!isTypeParameterVisited && argument != null) {
                        if (substitutionMap.containsKey(argument.getType().getConstructor())) {
                            starProjectionImpl2 = argument;
                        }
                        destination$iv$iv$iv$iv.add(starProjectionImpl2);
                        $this$replaceArgumentsByParametersWith$iv = $this$replaceArgumentsByParametersWith$iv2;
                    }
                    starProjectionImpl2 = new StarProjectionImpl(typeParameterDescriptor);
                    destination$iv$iv$iv$iv.add(starProjectionImpl2);
                    $this$replaceArgumentsByParametersWith$iv = $this$replaceArgumentsByParametersWith$iv2;
                }
                List newArguments$iv$iv = (List) destination$iv$iv$iv$iv;
                $this$replaceArgumentsByParametersWith$iv$iv = TypeSubstitutionKt.replace$default($this$replaceArgumentsByParametersWith$iv$iv, newArguments$iv$iv, null, 2, null);
            }
            SimpleType $this$replaceArgumentsByParametersWith$iv$iv2 = ((FlexibleType) unwrapped$iv).getUpperBound();
            int $i$f$replaceArgumentsByParametersWith2 = 0;
            if (!$this$replaceArgumentsByParametersWith$iv$iv2.getConstructor().getParameters().isEmpty() && $this$replaceArgumentsByParametersWith$iv$iv2.getConstructor().mo1460getDeclarationDescriptor() != null) {
                Iterable parameters2 = $this$replaceArgumentsByParametersWith$iv$iv2.getConstructor().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters2, "constructor.parameters");
                Iterable $this$map$iv$iv$iv2 = parameters2;
                Collection destination$iv$iv$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv$iv2, 10));
                for (Object item$iv$iv$iv$iv2 : $this$map$iv$iv$iv2) {
                    TypeParameterDescriptor typeParameterDescriptor2 = (TypeParameterDescriptor) item$iv$iv$iv$iv2;
                    int $i$f$replaceArgumentsByParametersWith3 = $i$f$replaceArgumentsByParametersWith;
                    List<TypeProjection> arguments = $this$replaceArgumentsWithStarProjectionOrMapped.getArguments();
                    int $i$f$replaceArgumentsByParametersWith4 = $i$f$replaceArgumentsByParametersWith2;
                    int $i$f$replaceArgumentsByParametersWith5 = typeParameterDescriptor2.getIndex();
                    TypeProjection argument2 = (TypeProjection) CollectionsKt.getOrNull(arguments, $i$f$replaceArgumentsByParametersWith5);
                    boolean isTypeParameterVisited2 = set2 != null && set2.contains(typeParameterDescriptor2);
                    if (!isTypeParameterVisited2 && argument2 != null) {
                        if (substitutionMap.containsKey(argument2.getType().getConstructor())) {
                            starProjectionImpl = argument2;
                        }
                        destination$iv$iv$iv$iv2.add(starProjectionImpl);
                        $i$f$replaceArgumentsByParametersWith = $i$f$replaceArgumentsByParametersWith3;
                        $i$f$replaceArgumentsByParametersWith2 = $i$f$replaceArgumentsByParametersWith4;
                    }
                    starProjectionImpl = new StarProjectionImpl(typeParameterDescriptor2);
                    destination$iv$iv$iv$iv2.add(starProjectionImpl);
                    $i$f$replaceArgumentsByParametersWith = $i$f$replaceArgumentsByParametersWith3;
                    $i$f$replaceArgumentsByParametersWith2 = $i$f$replaceArgumentsByParametersWith4;
                }
                List newArguments$iv$iv2 = (List) destination$iv$iv$iv$iv2;
                $this$replaceArgumentsByParametersWith$iv$iv2 = TypeSubstitutionKt.replace$default($this$replaceArgumentsByParametersWith$iv$iv2, newArguments$iv$iv2, null, 2, null);
            }
            simpleTypeFlexibleType = KotlinTypeFactory.flexibleType($this$replaceArgumentsByParametersWith$iv$iv, $this$replaceArgumentsByParametersWith$iv$iv2);
        } else {
            if (!(unwrapped$iv instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            SimpleType $this$replaceArgumentsByParametersWith$iv$iv3 = (SimpleType) unwrapped$iv;
            int $i$f$replaceArgumentsByParametersWith6 = 0;
            if (!$this$replaceArgumentsByParametersWith$iv$iv3.getConstructor().getParameters().isEmpty() && $this$replaceArgumentsByParametersWith$iv$iv3.getConstructor().mo1460getDeclarationDescriptor() != null) {
                Iterable parameters3 = $this$replaceArgumentsByParametersWith$iv$iv3.getConstructor().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters3, "constructor.parameters");
                Iterable $this$map$iv$iv$iv3 = parameters3;
                Collection destination$iv$iv$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv$iv$iv3, 10));
                for (Object item$iv$iv$iv$iv3 : $this$map$iv$iv$iv3) {
                    TypeParameterDescriptor typeParameterDescriptor3 = (TypeParameterDescriptor) item$iv$iv$iv$iv3;
                    int $i$f$replaceArgumentsByParametersWith7 = $i$f$replaceArgumentsByParametersWith6;
                    Iterable $this$map$iv$iv$iv4 = $this$map$iv$iv$iv3;
                    TypeProjection argument3 = (TypeProjection) CollectionsKt.getOrNull($this$replaceArgumentsWithStarProjectionOrMapped.getArguments(), typeParameterDescriptor3.getIndex());
                    boolean isTypeParameterVisited3 = set2 != null && set2.contains(typeParameterDescriptor3);
                    destination$iv$iv$iv$iv3.add((isTypeParameterVisited3 || argument3 == null || !substitutionMap.containsKey(argument3.getType().getConstructor())) ? new StarProjectionImpl(typeParameterDescriptor3) : argument3);
                    set2 = set;
                    $i$f$replaceArgumentsByParametersWith6 = $i$f$replaceArgumentsByParametersWith7;
                    $this$map$iv$iv$iv3 = $this$map$iv$iv$iv4;
                }
                List newArguments$iv$iv3 = (List) destination$iv$iv$iv$iv3;
                $this$replaceArgumentsByParametersWith$iv$iv3 = TypeSubstitutionKt.replace$default($this$replaceArgumentsByParametersWith$iv$iv3, newArguments$iv$iv3, null, 2, null);
            }
            simpleTypeFlexibleType = $this$replaceArgumentsByParametersWith$iv$iv3;
        }
        KotlinType it = substitutor.safeSubstitute(TypeWithEnhancementKt.inheritEnhancement(simpleTypeFlexibleType, unwrapped$iv), variance);
        Intrinsics.checkNotNullExpressionValue(it, "replaceArgumentsByParame…ubstitute(it, variance) }");
        return it;
    }

    public static final boolean containsTypeAliasParameters(KotlinType $this$containsTypeAliasParameters) {
        Intrinsics.checkNotNullParameter($this$containsTypeAliasParameters, "<this>");
        return contains($this$containsTypeAliasParameters, new Function1<UnwrappedType, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.containsTypeAliasParameters.1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(UnwrappedType it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ClassifierDescriptor classifierDescriptorMo1460getDeclarationDescriptor = it.getConstructor().mo1460getDeclarationDescriptor();
                return Boolean.valueOf(classifierDescriptorMo1460getDeclarationDescriptor == null ? false : TypeUtilsKt.isTypeAliasParameter(classifierDescriptorMo1460getDeclarationDescriptor));
            }
        });
    }

    public static final boolean isTypeAliasParameter(ClassifierDescriptor $this$isTypeAliasParameter) {
        Intrinsics.checkNotNullParameter($this$isTypeAliasParameter, "<this>");
        return ($this$isTypeAliasParameter instanceof TypeParameterDescriptor) && (((TypeParameterDescriptor) $this$isTypeAliasParameter).getContainingDeclaration() instanceof TypeAliasDescriptor);
    }

    public static final boolean requiresTypeAliasExpansion(KotlinType $this$requiresTypeAliasExpansion) {
        Intrinsics.checkNotNullParameter($this$requiresTypeAliasExpansion, "<this>");
        return contains($this$requiresTypeAliasExpansion, new Function1<UnwrappedType, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.requiresTypeAliasExpansion.1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(UnwrappedType it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ClassifierDescriptor it2 = it.getConstructor().mo1460getDeclarationDescriptor();
                boolean z = false;
                if (it2 != null && ((it2 instanceof TypeAliasDescriptor) || (it2 instanceof TypeParameterDescriptor))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    public static final KotlinType getRepresentativeUpperBound(TypeParameterDescriptor typeParameterDescriptor) {
        Object obj;
        Intrinsics.checkNotNullParameter(typeParameterDescriptor, "<this>");
        List<KotlinType> upperBounds = typeParameterDescriptor.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "upperBounds");
        if (!(!upperBounds.isEmpty())) {
            throw new AssertionError(Intrinsics.stringPlus("Upper bounds should not be empty: ", typeParameterDescriptor));
        }
        List<KotlinType> upperBounds2 = typeParameterDescriptor.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds2, "upperBounds");
        Iterator<T> it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ClassifierDescriptor classifierDescriptorMo1460getDeclarationDescriptor = ((KotlinType) next).getConstructor().mo1460getDeclarationDescriptor();
            ClassDescriptor classDescriptor = classifierDescriptorMo1460getDeclarationDescriptor instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1460getDeclarationDescriptor : null;
            boolean z = false;
            if (classDescriptor != null && classDescriptor.getKind() != ClassKind.INTERFACE && classDescriptor.getKind() != ClassKind.ANNOTATION_CLASS) {
                z = true;
            }
            if (z) {
                obj = next;
                break;
            }
        }
        KotlinType kotlinType = (KotlinType) obj;
        if (kotlinType != null) {
            return kotlinType;
        }
        List<KotlinType> upperBounds3 = typeParameterDescriptor.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds3, "upperBounds");
        Object objFirst = CollectionsKt.first((List<? extends Object>) upperBounds3);
        Intrinsics.checkNotNullExpressionValue(objFirst, "upperBounds.first()");
        return (KotlinType) objFirst;
    }

    public static final boolean shouldBeUpdated(KotlinType $this$shouldBeUpdated) {
        return $this$shouldBeUpdated == null || contains($this$shouldBeUpdated, new Function1<UnwrappedType, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.shouldBeUpdated.1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(UnwrappedType it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf((it instanceof StubTypeForBuilderInference) || (it.getConstructor() instanceof TypeVariableTypeConstructorMarker) || KotlinTypeKt.isError(it));
            }
        });
    }
}
