package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class AbstractTypeChecker {
    public static final AbstractTypeChecker INSTANCE = new AbstractTypeChecker();
    public static boolean RUN_SLOW_ASSERTIONS;

    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TypeVariance.values().length];
            iArr[TypeVariance.INV.ordinal()] = 1;
            iArr[TypeVariance.OUT.ordinal()] = 2;
            iArr[TypeVariance.IN.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TypeCheckerState.LowerCapturedTypePolicy.values().length];
            iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_ONLY_LOWER.ordinal()] = 1;
            iArr2[TypeCheckerState.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            iArr2[TypeCheckerState.LowerCapturedTypePolicy.SKIP_LOWER.ordinal()] = 3;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private AbstractTypeChecker() {
    }

    public static /* synthetic */ boolean isSubtypeOf$default(AbstractTypeChecker abstractTypeChecker, TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return abstractTypeChecker.isSubtypeOf(typeCheckerState, kotlinTypeMarker, kotlinTypeMarker2, z);
    }

    public final boolean isSubtypeOf(TypeCheckerState state, KotlinTypeMarker subType, KotlinTypeMarker superType, boolean isFromNullabilityConstraint) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        if (subType == superType) {
            return true;
        }
        if (state.customIsSubtypeOf(subType, superType)) {
            return completeIsSubTypeOf(state, subType, superType, isFromNullabilityConstraint);
        }
        return false;
    }

    public final boolean equalTypes(TypeCheckerState state, KotlinTypeMarker a, KotlinTypeMarker b) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        TypeSystemContext $this$equalTypes_u24lambda_u2d1 = state.getTypeSystemContext();
        if (a == b) {
            return true;
        }
        AbstractTypeChecker abstractTypeChecker = INSTANCE;
        if (abstractTypeChecker.isCommonDenotableType($this$equalTypes_u24lambda_u2d1, a) && abstractTypeChecker.isCommonDenotableType($this$equalTypes_u24lambda_u2d1, b)) {
            KotlinTypeMarker refinedA = state.prepareType(state.refineType(a));
            KotlinTypeMarker refinedB = state.prepareType(state.refineType(b));
            SimpleTypeMarker simpleA = $this$equalTypes_u24lambda_u2d1.lowerBoundIfFlexible(refinedA);
            if (!$this$equalTypes_u24lambda_u2d1.areEqualTypeConstructors($this$equalTypes_u24lambda_u2d1.typeConstructor(refinedA), $this$equalTypes_u24lambda_u2d1.typeConstructor(refinedB))) {
                return false;
            }
            if ($this$equalTypes_u24lambda_u2d1.argumentsCount(simpleA) == 0) {
                return $this$equalTypes_u24lambda_u2d1.hasFlexibleNullability(refinedA) || $this$equalTypes_u24lambda_u2d1.hasFlexibleNullability(refinedB) || $this$equalTypes_u24lambda_u2d1.isMarkedNullable(simpleA) == $this$equalTypes_u24lambda_u2d1.isMarkedNullable($this$equalTypes_u24lambda_u2d1.lowerBoundIfFlexible(refinedB));
            }
        }
        return isSubtypeOf$default(abstractTypeChecker, state, a, b, false, 8, null) && isSubtypeOf$default(abstractTypeChecker, state, b, a, false, 8, null);
    }

    private final boolean completeIsSubTypeOf(TypeCheckerState state, KotlinTypeMarker subType, KotlinTypeMarker superType, boolean isFromNullabilityConstraint) {
        TypeSystemContext $this$completeIsSubTypeOf_u24lambda_u2d4 = state.getTypeSystemContext();
        KotlinTypeMarker preparedSubType = state.prepareType(state.refineType(subType));
        KotlinTypeMarker preparedSuperType = state.prepareType(state.refineType(superType));
        AbstractTypeChecker abstractTypeChecker = INSTANCE;
        Boolean boolCheckSubtypeForSpecialCases = abstractTypeChecker.checkSubtypeForSpecialCases(state, $this$completeIsSubTypeOf_u24lambda_u2d4.lowerBoundIfFlexible(preparedSubType), $this$completeIsSubTypeOf_u24lambda_u2d4.upperBoundIfFlexible(preparedSuperType));
        if (boolCheckSubtypeForSpecialCases != null) {
            boolean it = boolCheckSubtypeForSpecialCases.booleanValue();
            state.addSubtypeConstraint(preparedSubType, preparedSuperType, isFromNullabilityConstraint);
            return it;
        }
        Boolean boolAddSubtypeConstraint = state.addSubtypeConstraint(preparedSubType, preparedSuperType, isFromNullabilityConstraint);
        if (boolAddSubtypeConstraint != null) {
            boolean it2 = boolAddSubtypeConstraint.booleanValue();
            return it2;
        }
        return abstractTypeChecker.isSubtypeOfForSingleClassifierType(state, $this$completeIsSubTypeOf_u24lambda_u2d4.lowerBoundIfFlexible(preparedSubType), $this$completeIsSubTypeOf_u24lambda_u2d4.upperBoundIfFlexible(preparedSuperType));
    }

    private final Boolean checkSubtypeForIntegerLiteralType(TypeCheckerState state, SimpleTypeMarker subType, SimpleTypeMarker superType) {
        TypeSystemContext $this$checkSubtypeForIntegerLiteralType_u24lambda_u2d7 = state.getTypeSystemContext();
        if (!$this$checkSubtypeForIntegerLiteralType_u24lambda_u2d7.isIntegerLiteralType(subType) && !$this$checkSubtypeForIntegerLiteralType_u24lambda_u2d7.isIntegerLiteralType(superType)) {
            return null;
        }
        if ($this$checkSubtypeForIntegerLiteralType_u24lambda_u2d7.isIntegerLiteralType(subType) && $this$checkSubtypeForIntegerLiteralType_u24lambda_u2d7.isIntegerLiteralType(superType)) {
            return true;
        }
        if ($this$checkSubtypeForIntegerLiteralType_u24lambda_u2d7.isIntegerLiteralType(subType)) {
            if (m1465xd35c7e25($this$checkSubtypeForIntegerLiteralType_u24lambda_u2d7, state, subType, superType, false)) {
                return true;
            }
        } else if ($this$checkSubtypeForIntegerLiteralType_u24lambda_u2d7.isIntegerLiteralType(superType) && (m1464xabd2962a($this$checkSubtypeForIntegerLiteralType_u24lambda_u2d7, subType) || m1465xd35c7e25($this$checkSubtypeForIntegerLiteralType_u24lambda_u2d7, state, superType, subType, true))) {
            return true;
        }
        return null;
    }

    /* JADX INFO: renamed from: checkSubtypeForIntegerLiteralType$lambda-7$isTypeInIntegerLiteralType, reason: not valid java name */
    private static final boolean m1465xd35c7e25(TypeSystemContext $this_with, TypeCheckerState $state, SimpleTypeMarker integerLiteralType, SimpleTypeMarker type, boolean checkSupertypes) {
        Iterable $this$any$iv = $this_with.possibleIntegerTypes(integerLiteralType);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            KotlinTypeMarker possibleType = (KotlinTypeMarker) element$iv;
            if (Intrinsics.areEqual($this_with.typeConstructor(possibleType), $this_with.typeConstructor(type)) || (checkSupertypes && isSubtypeOf$default(INSTANCE, $state, type, possibleType, false, 8, null))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: checkSubtypeForIntegerLiteralType$lambda-7$isIntegerLiteralTypeInIntersectionComponents, reason: not valid java name */
    private static final boolean m1464xabd2962a(TypeSystemContext $this_with, SimpleTypeMarker type) {
        boolean z;
        TypeConstructorMarker typeConstructor = $this_with.typeConstructor(type);
        if (!(typeConstructor instanceof IntersectionTypeConstructorMarker)) {
            return false;
        }
        Iterable $this$any$iv = $this_with.supertypes(typeConstructor);
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    KotlinTypeMarker it2 = (KotlinTypeMarker) element$iv;
                    SimpleTypeMarker simpleTypeMarkerAsSimpleType = $this_with.asSimpleType(it2);
                    if (simpleTypeMarkerAsSimpleType != null && $this_with.isIntegerLiteralType(simpleTypeMarkerAsSimpleType)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        return z;
    }

    private final boolean hasNothingSupertype(TypeCheckerState state, SimpleTypeMarker type) {
        TypeSystemContext $this$hasNothingSupertype_u24lambda_u2d10 = state.getTypeSystemContext();
        TypeConstructorMarker typeConstructor = $this$hasNothingSupertype_u24lambda_u2d10.typeConstructor(type);
        if ($this$hasNothingSupertype_u24lambda_u2d10.isClassTypeConstructor(typeConstructor)) {
            return $this$hasNothingSupertype_u24lambda_u2d10.isNothingConstructor(typeConstructor);
        }
        boolean z = true;
        if ($this$hasNothingSupertype_u24lambda_u2d10.isNothingConstructor($this$hasNothingSupertype_u24lambda_u2d10.typeConstructor(type))) {
            return true;
        }
        state.initialize();
        ArrayDeque<SimpleTypeMarker> supertypesDeque = state.getSupertypesDeque();
        Intrinsics.checkNotNull(supertypesDeque);
        Set<SimpleTypeMarker> supertypesSet = state.getSupertypesSet();
        Intrinsics.checkNotNull(supertypesSet);
        supertypesDeque.push(type);
        while (supertypesDeque.isEmpty() ^ z) {
            if (supertypesSet.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + CollectionsKt.joinToString$default(supertypesSet, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker current = supertypesDeque.pop();
            Intrinsics.checkNotNullExpressionValue(current, "current");
            if (supertypesSet.add(current)) {
                TypeCheckerState.SupertypesPolicy.LowerIfFlexible lowerIfFlexible = $this$hasNothingSupertype_u24lambda_u2d10.isClassType(current) ? TypeCheckerState.SupertypesPolicy.None.INSTANCE : TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE;
                TypeCheckerState.SupertypesPolicy it$iv = lowerIfFlexible;
                if (!(!Intrinsics.areEqual(it$iv, TypeCheckerState.SupertypesPolicy.None.INSTANCE))) {
                    lowerIfFlexible = null;
                }
                if (lowerIfFlexible == null) {
                    continue;
                } else {
                    TypeCheckerState.SupertypesPolicy policy$iv = lowerIfFlexible;
                    TypeSystemContext $this$anySupertype_u24lambda_u2d2$iv = state.getTypeSystemContext();
                    for (KotlinTypeMarker supertype$iv : $this$anySupertype_u24lambda_u2d2$iv.supertypes($this$anySupertype_u24lambda_u2d2$iv.typeConstructor(current))) {
                        SimpleTypeMarker newType$iv = policy$iv.mo1466transformType(state, supertype$iv);
                        if ($this$hasNothingSupertype_u24lambda_u2d10.isNothingConstructor($this$hasNothingSupertype_u24lambda_u2d10.typeConstructor(newType$iv))) {
                            state.clear();
                            return true;
                        }
                        supertypesDeque.add(newType$iv);
                    }
                    z = true;
                }
            }
        }
        state.clear();
        return false;
    }

    private final boolean isSubtypeOfForSingleClassifierType(TypeCheckerState state, SimpleTypeMarker subType, SimpleTypeMarker superType) {
        TypeConstructorMarker superConstructor;
        boolean anyNonOutParameter;
        Iterable $this$mapTo$iv$iv;
        boolean anyNonOutParameter2;
        TypeArgumentMarker typeArgumentMarker;
        TypeSystemContext $this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18 = state.getTypeSystemContext();
        boolean z = true;
        if (RUN_SLOW_ASSERTIONS) {
            if (!($this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.isSingleClassifierType(subType) || $this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.isIntersection($this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.typeConstructor(subType)) || state.isAllowedTypeVariable(subType))) {
                throw new AssertionError(Intrinsics.stringPlus("Not singleClassifierType and not intersection subType: ", subType));
            }
            if (!($this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.isSingleClassifierType(superType) || state.isAllowedTypeVariable(superType))) {
                throw new AssertionError(Intrinsics.stringPlus("Not singleClassifierType superType: ", superType));
            }
        }
        if (!AbstractNullabilityChecker.INSTANCE.isPossibleSubtype(state, subType, superType)) {
            return false;
        }
        AbstractTypeChecker abstractTypeChecker = INSTANCE;
        Boolean boolCheckSubtypeForIntegerLiteralType = abstractTypeChecker.checkSubtypeForIntegerLiteralType(state, $this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.lowerBoundIfFlexible(subType), $this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.upperBoundIfFlexible(superType));
        if (boolCheckSubtypeForIntegerLiteralType != null) {
            boolean it = boolCheckSubtypeForIntegerLiteralType.booleanValue();
            TypeCheckerState.addSubtypeConstraint$default(state, subType, superType, false, 4, null);
            return it;
        }
        TypeConstructorMarker superConstructor2 = $this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.typeConstructor(superType);
        if (($this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.areEqualTypeConstructors($this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.typeConstructor(subType), superConstructor2) && $this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.parametersCount(superConstructor2) == 0) || $this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.isAnyConstructor($this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.typeConstructor(superType))) {
            return true;
        }
        Iterable $this$map$iv = abstractTypeChecker.findCorrespondingSupertypes(state, subType, superConstructor2);
        int i = 10;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            SimpleTypeMarker it2 = (SimpleTypeMarker) item$iv$iv;
            SimpleTypeMarker simpleTypeMarkerAsSimpleType = $this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.asSimpleType(state.prepareType(it2));
            if (simpleTypeMarkerAsSimpleType == null) {
                simpleTypeMarkerAsSimpleType = it2;
            }
            destination$iv$iv.add(simpleTypeMarkerAsSimpleType);
        }
        List supertypesWithSameConstructor = (List) destination$iv$iv;
        switch (supertypesWithSameConstructor.size()) {
            case 0:
                return INSTANCE.hasNothingSupertype(state, subType);
            case 1:
                return INSTANCE.isSubtypeForSameConstructor(state, $this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.asArgumentList((SimpleTypeMarker) CollectionsKt.first(supertypesWithSameConstructor)), superType);
            default:
                ArgumentList newArguments = new ArgumentList($this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.parametersCount(superConstructor2));
                boolean anyNonOutParameter3 = false;
                int iParametersCount = $this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.parametersCount(superConstructor2);
                int i2 = 0;
                while (i2 < iParametersCount) {
                    int index = i2;
                    i2++;
                    boolean anyNonOutParameter4 = (anyNonOutParameter3 || $this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.getVariance($this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.getParameter(superConstructor2, index)) != TypeVariance.OUT) ? z : false;
                    if (anyNonOutParameter4) {
                        superConstructor = superConstructor2;
                        anyNonOutParameter = anyNonOutParameter4;
                    } else {
                        List $this$map$iv2 = supertypesWithSameConstructor;
                        superConstructor = superConstructor2;
                        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, i));
                        Iterable $this$mapTo$iv$iv2 = $this$map$iv2;
                        for (Object item$iv$iv2 : $this$mapTo$iv$iv2) {
                            SimpleTypeMarker it3 = (SimpleTypeMarker) item$iv$iv2;
                            TypeArgumentMarker it4 = $this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.getArgumentOrNull(it3, index);
                            if (it4 == null) {
                                $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                                anyNonOutParameter2 = anyNonOutParameter4;
                                typeArgumentMarker = null;
                            } else {
                                $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
                                anyNonOutParameter2 = anyNonOutParameter4;
                                typeArgumentMarker = $this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.getVariance(it4) == TypeVariance.INV ? it4 : null;
                            }
                            if (typeArgumentMarker == null) {
                                throw new IllegalStateException(("Incorrect type: " + it3 + ", subType: " + subType + ", superType: " + superType).toString());
                            }
                            destination$iv$iv2.add($this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.getType(typeArgumentMarker));
                            anyNonOutParameter4 = anyNonOutParameter2;
                            $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
                        }
                        anyNonOutParameter = anyNonOutParameter4;
                        List allProjections = (List) destination$iv$iv2;
                        TypeArgumentMarker intersection = $this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.asTypeArgument($this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.intersectTypes(allProjections));
                        newArguments.add(intersection);
                    }
                    superConstructor2 = superConstructor;
                    anyNonOutParameter3 = anyNonOutParameter;
                    z = true;
                    i = 10;
                }
                if (!anyNonOutParameter3 && INSTANCE.isSubtypeForSameConstructor(state, newArguments, superType)) {
                    return true;
                }
                List $this$any$iv = supertypesWithSameConstructor;
                if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                    return false;
                }
                for (Object element$iv : $this$any$iv) {
                    SimpleTypeMarker it5 = (SimpleTypeMarker) element$iv;
                    if (INSTANCE.isSubtypeForSameConstructor(state, $this$isSubtypeOfForSingleClassifierType_u24lambda_u2d18.asArgumentList(it5), superType)) {
                        return true;
                    }
                }
                return false;
        }
    }

    private final boolean isTypeVariableAgainstStarProjectionForSelfType(TypeSystemContext $this$isTypeVariableAgainstStarProjectionForSelfType, KotlinTypeMarker subArgumentType, KotlinTypeMarker superArgumentType, TypeConstructorMarker selfConstructor) {
        TypeParameterMarker typeParameter;
        SimpleTypeMarker simpleSubArgumentType = $this$isTypeVariableAgainstStarProjectionForSelfType.asSimpleType(subArgumentType);
        if (!(simpleSubArgumentType instanceof CapturedTypeMarker) || $this$isTypeVariableAgainstStarProjectionForSelfType.isOldCapturedType((CapturedTypeMarker) simpleSubArgumentType) || !$this$isTypeVariableAgainstStarProjectionForSelfType.isStarProjection($this$isTypeVariableAgainstStarProjectionForSelfType.projection($this$isTypeVariableAgainstStarProjectionForSelfType.typeConstructor((CapturedTypeMarker) simpleSubArgumentType))) || $this$isTypeVariableAgainstStarProjectionForSelfType.captureStatus((CapturedTypeMarker) simpleSubArgumentType) != CaptureStatus.FOR_SUBTYPING) {
            return false;
        }
        TypeConstructorMarker typeConstructorMarkerTypeConstructor = $this$isTypeVariableAgainstStarProjectionForSelfType.typeConstructor(superArgumentType);
        TypeVariableTypeConstructorMarker typeVariableConstructor = typeConstructorMarkerTypeConstructor instanceof TypeVariableTypeConstructorMarker ? (TypeVariableTypeConstructorMarker) typeConstructorMarkerTypeConstructor : null;
        return (typeVariableConstructor == null || (typeParameter = $this$isTypeVariableAgainstStarProjectionForSelfType.getTypeParameter(typeVariableConstructor)) == null || !$this$isTypeVariableAgainstStarProjectionForSelfType.hasRecursiveBounds(typeParameter, selfConstructor)) ? false : true;
    }

    public final boolean isSubtypeForSameConstructor(TypeCheckerState $this$isSubtypeForSameConstructor, TypeArgumentListMarker capturedSubArguments, SimpleTypeMarker superType) {
        boolean z;
        TypeCheckerState this_$iv;
        boolean zEqualTypes;
        TypeArgumentListMarker capturedSubArguments2 = capturedSubArguments;
        SimpleTypeMarker superType2 = superType;
        Intrinsics.checkNotNullParameter($this$isSubtypeForSameConstructor, "<this>");
        Intrinsics.checkNotNullParameter(capturedSubArguments2, "capturedSubArguments");
        Intrinsics.checkNotNullParameter(superType2, "superType");
        TypeSystemContext $this$isSubtypeForSameConstructor_u24lambda_u2d22 = $this$isSubtypeForSameConstructor.getTypeSystemContext();
        TypeConstructorMarker superTypeConstructor = $this$isSubtypeForSameConstructor_u24lambda_u2d22.typeConstructor(superType2);
        int argumentsCount = $this$isSubtypeForSameConstructor_u24lambda_u2d22.size(capturedSubArguments2);
        int parametersCount = $this$isSubtypeForSameConstructor_u24lambda_u2d22.parametersCount(superTypeConstructor);
        if (argumentsCount != parametersCount || argumentsCount != $this$isSubtypeForSameConstructor_u24lambda_u2d22.argumentsCount(superType2)) {
            return false;
        }
        int i = 0;
        while (i < parametersCount) {
            int index = i;
            i++;
            TypeArgumentMarker superProjection = $this$isSubtypeForSameConstructor_u24lambda_u2d22.getArgument(superType2, index);
            if (!$this$isSubtypeForSameConstructor_u24lambda_u2d22.isStarProjection(superProjection)) {
                KotlinTypeMarker superArgumentType = $this$isSubtypeForSameConstructor_u24lambda_u2d22.getType(superProjection);
                TypeArgumentMarker it = $this$isSubtypeForSameConstructor_u24lambda_u2d22.get(capturedSubArguments2, index);
                if (!($this$isSubtypeForSameConstructor_u24lambda_u2d22.getVariance(it) == TypeVariance.INV)) {
                    throw new AssertionError(Intrinsics.stringPlus("Incorrect sub argument: ", it));
                }
                KotlinTypeMarker subArgumentType = $this$isSubtypeForSameConstructor_u24lambda_u2d22.getType(it);
                AbstractTypeChecker abstractTypeChecker = INSTANCE;
                TypeVariance variance = abstractTypeChecker.effectiveVariance($this$isSubtypeForSameConstructor_u24lambda_u2d22.getVariance($this$isSubtypeForSameConstructor_u24lambda_u2d22.getParameter(superTypeConstructor, index)), $this$isSubtypeForSameConstructor_u24lambda_u2d22.getVariance(superProjection));
                if (variance == null) {
                    return $this$isSubtypeForSameConstructor.isErrorTypeEqualsToAnything();
                }
                if (variance == TypeVariance.INV) {
                    z = abstractTypeChecker.isTypeVariableAgainstStarProjectionForSelfType($this$isSubtypeForSameConstructor_u24lambda_u2d22, subArgumentType, superArgumentType, superTypeConstructor) || abstractTypeChecker.isTypeVariableAgainstStarProjectionForSelfType($this$isSubtypeForSameConstructor_u24lambda_u2d22, superArgumentType, subArgumentType, superTypeConstructor);
                } else {
                    z = false;
                }
                boolean isTypeVariableAgainstStarProjectionForSelfType = z;
                if (isTypeVariableAgainstStarProjectionForSelfType) {
                    continue;
                } else if ($this$isSubtypeForSameConstructor.argumentsDepth <= 100) {
                    $this$isSubtypeForSameConstructor.argumentsDepth++;
                    switch (WhenMappings.$EnumSwitchMapping$0[variance.ordinal()]) {
                        case 1:
                            this_$iv = $this$isSubtypeForSameConstructor;
                            zEqualTypes = abstractTypeChecker.equalTypes($this$isSubtypeForSameConstructor, subArgumentType, superArgumentType);
                            break;
                        case 2:
                            this_$iv = $this$isSubtypeForSameConstructor;
                            zEqualTypes = isSubtypeOf$default(abstractTypeChecker, $this$isSubtypeForSameConstructor, subArgumentType, superArgumentType, false, 8, null);
                            break;
                        case 3:
                            this_$iv = $this$isSubtypeForSameConstructor;
                            zEqualTypes = isSubtypeOf$default(abstractTypeChecker, $this$isSubtypeForSameConstructor, superArgumentType, subArgumentType, false, 8, null);
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    boolean correctArgument = zEqualTypes;
                    this_$iv.argumentsDepth--;
                    if (!correctArgument) {
                        return false;
                    }
                } else {
                    throw new IllegalStateException(Intrinsics.stringPlus("Arguments depth is too high. Some related argument: ", subArgumentType).toString());
                }
            }
            capturedSubArguments2 = capturedSubArguments;
            superType2 = superType;
        }
        return true;
    }

    private final boolean isCommonDenotableType(TypeSystemContext $this$isCommonDenotableType, KotlinTypeMarker type) {
        return $this$isCommonDenotableType.isDenotable($this$isCommonDenotableType.typeConstructor(type)) && !$this$isCommonDenotableType.isDynamic(type) && !$this$isCommonDenotableType.isDefinitelyNotNullType(type) && Intrinsics.areEqual($this$isCommonDenotableType.typeConstructor($this$isCommonDenotableType.lowerBoundIfFlexible(type)), $this$isCommonDenotableType.typeConstructor($this$isCommonDenotableType.upperBoundIfFlexible(type)));
    }

    public final TypeVariance effectiveVariance(TypeVariance declared, TypeVariance useSite) {
        Intrinsics.checkNotNullParameter(declared, "declared");
        Intrinsics.checkNotNullParameter(useSite, "useSite");
        if (declared == TypeVariance.INV) {
            return useSite;
        }
        if (useSite == TypeVariance.INV || declared == useSite) {
            return declared;
        }
        return null;
    }

    private final boolean isStubTypeSubtypeOfAnother(TypeSystemContext $this$isStubTypeSubtypeOfAnother, SimpleTypeMarker a, SimpleTypeMarker b) {
        DefinitelyNotNullTypeMarker definitelyNotNullTypeMarkerAsDefinitelyNotNullType = $this$isStubTypeSubtypeOfAnother.asDefinitelyNotNullType(a);
        SimpleTypeMarker originalA = definitelyNotNullTypeMarkerAsDefinitelyNotNullType == null ? a : $this$isStubTypeSubtypeOfAnother.original(definitelyNotNullTypeMarkerAsDefinitelyNotNullType);
        DefinitelyNotNullTypeMarker definitelyNotNullTypeMarkerAsDefinitelyNotNullType2 = $this$isStubTypeSubtypeOfAnother.asDefinitelyNotNullType(b);
        SimpleTypeMarker originalB = definitelyNotNullTypeMarkerAsDefinitelyNotNullType2 == null ? b : $this$isStubTypeSubtypeOfAnother.original(definitelyNotNullTypeMarkerAsDefinitelyNotNullType2);
        if ($this$isStubTypeSubtypeOfAnother.typeConstructor(originalA) != $this$isStubTypeSubtypeOfAnother.typeConstructor(originalB)) {
            return false;
        }
        if ($this$isStubTypeSubtypeOfAnother.isDefinitelyNotNullType(a) || !$this$isStubTypeSubtypeOfAnother.isDefinitelyNotNullType(b)) {
            return !$this$isStubTypeSubtypeOfAnother.isMarkedNullable(a) || $this$isStubTypeSubtypeOfAnother.isMarkedNullable(b);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Boolean checkSubtypeForSpecialCases(kotlin.reflect.jvm.internal.impl.types.TypeCheckerState r25, kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker r26, kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker r27) {
        /*
            Method dump skipped, instruction units count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker.checkSubtypeForSpecialCases(kotlin.reflect.jvm.internal.impl.types.TypeCheckerState, kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker, kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker):java.lang.Boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
    
        return r10.getParameter(r10.typeConstructor(r11), r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker getTypeParameterForArgumentInBaseIfItEqualToTarget(kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext r10, kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker r11, kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker r12) {
        /*
            r9 = this;
            int r0 = r10.argumentsCount(r11)
            r1 = 0
            r2 = r1
        L6:
            r3 = 0
            if (r2 >= r0) goto L68
            r4 = r2
            int r2 = r2 + 1
            kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker r5 = r10.getArgument(r11, r4)
            r6 = r5
            r7 = 0
            boolean r8 = r10.isStarProjection(r6)
            r6 = 1
            r7 = r8 ^ 1
            if (r7 == 0) goto L1c
            r3 = r5
        L1c:
            if (r3 != 0) goto L1f
            goto L6
        L1f:
            kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker r3 = r10.getType(r3)
            kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker r5 = r10.lowerBoundIfFlexible(r3)
            kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker r5 = (kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker) r5
            boolean r5 = r10.isCapturedType(r5)
            if (r5 == 0) goto L3c
            kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker r5 = r10.lowerBoundIfFlexible(r12)
            kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker r5 = (kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker) r5
            boolean r5 = r10.isCapturedType(r5)
            if (r5 == 0) goto L3c
            goto L3d
        L3c:
            r6 = r1
        L3d:
            r5 = r6
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r12)
            if (r6 != 0) goto L5f
            if (r5 == 0) goto L55
            kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker r6 = r10.typeConstructor(r3)
            kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker r7 = r10.typeConstructor(r12)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L55
            goto L5f
        L55:
            kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker r6 = r9.getTypeParameterForArgumentInBaseIfItEqualToTarget(r10, r3, r12)
            if (r6 != 0) goto L5c
            goto L6
        L5c:
            r0 = r6
            r1 = 0
            return r0
        L5f:
            kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker r0 = r10.typeConstructor(r11)
            kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker r0 = r10.getParameter(r0, r4)
            return r0
        L68:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker.getTypeParameterForArgumentInBaseIfItEqualToTarget(kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext, kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker, kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker):kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker");
    }

    private final List<SimpleTypeMarker> collectAllSupertypesWithGivenTypeConstructor(TypeCheckerState state, SimpleTypeMarker subType, TypeConstructorMarker superConstructor) {
        TypeCheckerState.SupertypesPolicy.LowerIfFlexible lowerIfFlexibleSubstitutionSupertypePolicy;
        TypeSystemContext $this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2d32 = state.getTypeSystemContext();
        List<SimpleTypeMarker> listFastCorrespondingSupertypes = $this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2d32.fastCorrespondingSupertypes(subType, superConstructor);
        if (listFastCorrespondingSupertypes != null) {
            return listFastCorrespondingSupertypes;
        }
        if (!$this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2d32.isClassTypeConstructor(superConstructor) && $this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2d32.isClassType(subType)) {
            return CollectionsKt.emptyList();
        }
        if ($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2d32.isCommonFinalClassConstructor(superConstructor)) {
            if ($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2d32.areEqualTypeConstructors($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2d32.typeConstructor(subType), superConstructor)) {
                SimpleTypeMarker simpleTypeMarkerCaptureFromArguments = $this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2d32.captureFromArguments(subType, CaptureStatus.FOR_SUBTYPING);
                if (simpleTypeMarkerCaptureFromArguments == null) {
                    simpleTypeMarkerCaptureFromArguments = subType;
                }
                return CollectionsKt.listOf(simpleTypeMarkerCaptureFromArguments);
            }
            return CollectionsKt.emptyList();
        }
        List result = new SmartList();
        state.initialize();
        ArrayDeque<SimpleTypeMarker> supertypesDeque = state.getSupertypesDeque();
        Intrinsics.checkNotNull(supertypesDeque);
        Set<SimpleTypeMarker> supertypesSet = state.getSupertypesSet();
        Intrinsics.checkNotNull(supertypesSet);
        supertypesDeque.push(subType);
        while (!supertypesDeque.isEmpty()) {
            if (supertypesSet.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + subType + ". Supertypes = " + CollectionsKt.joinToString$default(supertypesSet, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker current = supertypesDeque.pop();
            Intrinsics.checkNotNullExpressionValue(current, "current");
            if (supertypesSet.add(current)) {
                SimpleTypeMarker current2 = $this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2d32.captureFromArguments(current, CaptureStatus.FOR_SUBTYPING);
                if (current2 == null) {
                    current2 = current;
                }
                if ($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2d32.areEqualTypeConstructors($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2d32.typeConstructor(current2), superConstructor)) {
                    result.add(current2);
                    lowerIfFlexibleSubstitutionSupertypePolicy = TypeCheckerState.SupertypesPolicy.None.INSTANCE;
                } else if ($this$collectAllSupertypesWithGivenTypeConstructor_u24lambda_u2d32.argumentsCount(current2) == 0) {
                    lowerIfFlexibleSubstitutionSupertypePolicy = TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE;
                } else {
                    lowerIfFlexibleSubstitutionSupertypePolicy = state.getTypeSystemContext().substitutionSupertypePolicy(current2);
                }
                TypeCheckerState.SupertypesPolicy it$iv = lowerIfFlexibleSubstitutionSupertypePolicy;
                if (!(!Intrinsics.areEqual(it$iv, TypeCheckerState.SupertypesPolicy.None.INSTANCE))) {
                    lowerIfFlexibleSubstitutionSupertypePolicy = null;
                }
                if (lowerIfFlexibleSubstitutionSupertypePolicy != null) {
                    TypeCheckerState.SupertypesPolicy policy$iv = lowerIfFlexibleSubstitutionSupertypePolicy;
                    TypeSystemContext $this$anySupertype_u24lambda_u2d2$iv = state.getTypeSystemContext();
                    for (KotlinTypeMarker supertype$iv : $this$anySupertype_u24lambda_u2d2$iv.supertypes($this$anySupertype_u24lambda_u2d2$iv.typeConstructor(current))) {
                        SimpleTypeMarker newType$iv = policy$iv.mo1466transformType(state, supertype$iv);
                        supertypesDeque.add(newType$iv);
                    }
                }
            }
        }
        state.clear();
        return result;
    }

    private final List<SimpleTypeMarker> collectAndFilter(TypeCheckerState state, SimpleTypeMarker classType, TypeConstructorMarker constructor) {
        return selectOnlyPureKotlinSupertypes(state, collectAllSupertypesWithGivenTypeConstructor(state, classType, constructor));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<SimpleTypeMarker> selectOnlyPureKotlinSupertypes(TypeCheckerState state, List<? extends SimpleTypeMarker> list) {
        Iterable $this$filter$iv;
        boolean z;
        TypeSystemContext $this$selectOnlyPureKotlinSupertypes_u24lambda_u2d35 = state.getTypeSystemContext();
        int i = 0;
        if (list.size() < 2) {
            return list;
        }
        List<? extends SimpleTypeMarker> $this$filter$iv2 = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv2) {
            SimpleTypeMarker it = (SimpleTypeMarker) element$iv$iv;
            TypeArgumentListMarker $this$all$iv = $this$selectOnlyPureKotlinSupertypes_u24lambda_u2d35.asArgumentList(it);
            int size = $this$selectOnlyPureKotlinSupertypes_u24lambda_u2d35.size($this$all$iv);
            int i2 = i;
            int i3 = 0;
            while (true) {
                if (i3 < size) {
                    int i4 = i3 + 1;
                    $this$filter$iv = $this$filter$iv2;
                    TypeArgumentMarker it2 = $this$selectOnlyPureKotlinSupertypes_u24lambda_u2d35.get($this$all$iv, i3);
                    if (!($this$selectOnlyPureKotlinSupertypes_u24lambda_u2d35.asFlexibleType($this$selectOnlyPureKotlinSupertypes_u24lambda_u2d35.getType(it2)) == null)) {
                        z = false;
                        break;
                    }
                    i3 = i4;
                    $this$filter$iv2 = $this$filter$iv;
                } else {
                    $this$filter$iv = $this$filter$iv2;
                    z = true;
                    break;
                }
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
            i = i2;
            $this$filter$iv2 = $this$filter$iv;
        }
        List allPureSupertypes = (List) destination$iv$iv;
        return allPureSupertypes.isEmpty() ^ true ? allPureSupertypes : list;
    }

    public final List<SimpleTypeMarker> findCorrespondingSupertypes(TypeCheckerState state, SimpleTypeMarker subType, TypeConstructorMarker superConstructor) {
        TypeCheckerState.SupertypesPolicy.LowerIfFlexible lowerIfFlexible;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superConstructor, "superConstructor");
        TypeSystemContext $this$findCorrespondingSupertypes_u24lambda_u2d39 = state.getTypeSystemContext();
        if ($this$findCorrespondingSupertypes_u24lambda_u2d39.isClassType(subType)) {
            return INSTANCE.collectAndFilter(state, subType, superConstructor);
        }
        if (!$this$findCorrespondingSupertypes_u24lambda_u2d39.isClassTypeConstructor(superConstructor) && !$this$findCorrespondingSupertypes_u24lambda_u2d39.isIntegerLiteralTypeConstructor(superConstructor)) {
            return INSTANCE.collectAllSupertypesWithGivenTypeConstructor(state, subType, superConstructor);
        }
        SmartList classTypeSupertypes = new SmartList();
        state.initialize();
        ArrayDeque<SimpleTypeMarker> supertypesDeque = state.getSupertypesDeque();
        Intrinsics.checkNotNull(supertypesDeque);
        Set<SimpleTypeMarker> supertypesSet = state.getSupertypesSet();
        Intrinsics.checkNotNull(supertypesSet);
        supertypesDeque.push(subType);
        while (!supertypesDeque.isEmpty()) {
            if (supertypesSet.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + subType + ". Supertypes = " + CollectionsKt.joinToString$default(supertypesSet, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker current = supertypesDeque.pop();
            Intrinsics.checkNotNullExpressionValue(current, "current");
            if (supertypesSet.add(current)) {
                if ($this$findCorrespondingSupertypes_u24lambda_u2d39.isClassType(current)) {
                    classTypeSupertypes.add(current);
                    lowerIfFlexible = TypeCheckerState.SupertypesPolicy.None.INSTANCE;
                } else {
                    lowerIfFlexible = TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE;
                }
                TypeCheckerState.SupertypesPolicy it$iv = lowerIfFlexible;
                if (!(!Intrinsics.areEqual(it$iv, TypeCheckerState.SupertypesPolicy.None.INSTANCE))) {
                    lowerIfFlexible = null;
                }
                if (lowerIfFlexible != null) {
                    TypeCheckerState.SupertypesPolicy policy$iv = lowerIfFlexible;
                    TypeSystemContext $this$anySupertype_u24lambda_u2d2$iv = state.getTypeSystemContext();
                    for (KotlinTypeMarker supertype$iv : $this$anySupertype_u24lambda_u2d2$iv.supertypes($this$anySupertype_u24lambda_u2d2$iv.typeConstructor(current))) {
                        SimpleTypeMarker newType$iv = policy$iv.mo1466transformType(state, supertype$iv);
                        supertypesDeque.add(newType$iv);
                    }
                }
            }
        }
        state.clear();
        SmartList $this$flatMap$iv = classTypeSupertypes;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$flatMap$iv) {
            SimpleTypeMarker it = (SimpleTypeMarker) element$iv$iv;
            AbstractTypeChecker abstractTypeChecker = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(it, "it");
            Iterable list$iv$iv = abstractTypeChecker.collectAndFilter(state, it, superConstructor);
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        return (List) destination$iv$iv;
    }
}
