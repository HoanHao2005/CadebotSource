package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class AbstractNullabilityChecker {
    public static final AbstractNullabilityChecker INSTANCE = new AbstractNullabilityChecker();

    private AbstractNullabilityChecker() {
    }

    public final boolean isPossibleSubtype(TypeCheckerState state, SimpleTypeMarker subType, SimpleTypeMarker superType) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return runIsPossibleSubtype(state, subType, superType);
    }

    private final boolean runIsPossibleSubtype(TypeCheckerState state, SimpleTypeMarker subType, SimpleTypeMarker superType) {
        TypeSystemContext $this$runIsPossibleSubtype_u24lambda_u2d3 = state.getTypeSystemContext();
        if (AbstractTypeChecker.RUN_SLOW_ASSERTIONS) {
            if (!($this$runIsPossibleSubtype_u24lambda_u2d3.isSingleClassifierType(subType) || $this$runIsPossibleSubtype_u24lambda_u2d3.isIntersection($this$runIsPossibleSubtype_u24lambda_u2d3.typeConstructor(subType)) || state.isAllowedTypeVariable(subType))) {
                throw new AssertionError(Intrinsics.stringPlus("Not singleClassifierType and not intersection subType: ", subType));
            }
            if (!($this$runIsPossibleSubtype_u24lambda_u2d3.isSingleClassifierType(superType) || state.isAllowedTypeVariable(superType))) {
                throw new AssertionError(Intrinsics.stringPlus("Not singleClassifierType superType: ", superType));
            }
        }
        if ($this$runIsPossibleSubtype_u24lambda_u2d3.isMarkedNullable(superType) || $this$runIsPossibleSubtype_u24lambda_u2d3.isDefinitelyNotNullType(subType)) {
            return true;
        }
        if ((subType instanceof CapturedTypeMarker) && $this$runIsPossibleSubtype_u24lambda_u2d3.isProjectionNotNull((CapturedTypeMarker) subType)) {
            return true;
        }
        AbstractNullabilityChecker abstractNullabilityChecker = INSTANCE;
        if (abstractNullabilityChecker.hasNotNullSupertype(state, subType, TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE)) {
            return true;
        }
        if ($this$runIsPossibleSubtype_u24lambda_u2d3.isDefinitelyNotNullType(superType) || abstractNullabilityChecker.hasNotNullSupertype(state, superType, TypeCheckerState.SupertypesPolicy.UpperIfFlexible.INSTANCE) || $this$runIsPossibleSubtype_u24lambda_u2d3.isClassType(subType)) {
            return false;
        }
        return abstractNullabilityChecker.hasPathByNotMarkedNullableNodes(state, subType, $this$runIsPossibleSubtype_u24lambda_u2d3.typeConstructor(superType));
    }

    public final boolean hasNotNullSupertype(TypeCheckerState $this$hasNotNullSupertype, SimpleTypeMarker type, TypeCheckerState.SupertypesPolicy supertypesPolicy) {
        Intrinsics.checkNotNullParameter($this$hasNotNullSupertype, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(supertypesPolicy, "supertypesPolicy");
        TypeSystemContext $this$hasNotNullSupertype_u24lambda_u2d6 = $this$hasNotNullSupertype.getTypeSystemContext();
        boolean z = true;
        if (($this$hasNotNullSupertype_u24lambda_u2d6.isClassType(type) && !$this$hasNotNullSupertype_u24lambda_u2d6.isMarkedNullable(type)) || $this$hasNotNullSupertype_u24lambda_u2d6.isDefinitelyNotNullType(type)) {
            return true;
        }
        $this$hasNotNullSupertype.initialize();
        ArrayDeque<SimpleTypeMarker> supertypesDeque = $this$hasNotNullSupertype.getSupertypesDeque();
        Intrinsics.checkNotNull(supertypesDeque);
        Set<SimpleTypeMarker> supertypesSet = $this$hasNotNullSupertype.getSupertypesSet();
        Intrinsics.checkNotNull(supertypesSet);
        supertypesDeque.push(type);
        while (supertypesDeque.isEmpty() ^ z) {
            if (supertypesSet.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + CollectionsKt.joinToString$default(supertypesSet, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker current = supertypesDeque.pop();
            Intrinsics.checkNotNullExpressionValue(current, "current");
            if (supertypesSet.add(current)) {
                TypeCheckerState.SupertypesPolicy.None none = $this$hasNotNullSupertype_u24lambda_u2d6.isMarkedNullable(current) ? TypeCheckerState.SupertypesPolicy.None.INSTANCE : supertypesPolicy;
                TypeCheckerState.SupertypesPolicy it$iv = none;
                if (!(!Intrinsics.areEqual(it$iv, TypeCheckerState.SupertypesPolicy.None.INSTANCE))) {
                    none = null;
                }
                if (none == null) {
                    continue;
                } else {
                    TypeCheckerState.SupertypesPolicy policy$iv = none;
                    TypeSystemContext $this$anySupertype_u24lambda_u2d2$iv = $this$hasNotNullSupertype.getTypeSystemContext();
                    for (KotlinTypeMarker supertype$iv : $this$anySupertype_u24lambda_u2d2$iv.supertypes($this$anySupertype_u24lambda_u2d2$iv.typeConstructor(current))) {
                        SimpleTypeMarker newType$iv = policy$iv.mo1466transformType($this$hasNotNullSupertype, supertype$iv);
                        if (($this$hasNotNullSupertype_u24lambda_u2d6.isClassType(newType$iv) && !$this$hasNotNullSupertype_u24lambda_u2d6.isMarkedNullable(newType$iv)) || $this$hasNotNullSupertype_u24lambda_u2d6.isDefinitelyNotNullType(newType$iv)) {
                            $this$hasNotNullSupertype.clear();
                            return true;
                        }
                        supertypesDeque.add(newType$iv);
                    }
                    z = true;
                }
            }
        }
        $this$hasNotNullSupertype.clear();
        return false;
    }

    public final boolean hasPathByNotMarkedNullableNodes(TypeCheckerState state, SimpleTypeMarker start, TypeConstructorMarker end) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        TypeSystemContext $this$hasPathByNotMarkedNullableNodes_u24lambda_u2d9 = state.getTypeSystemContext();
        boolean z = true;
        if (INSTANCE.isApplicableAsEndNode(state, start, end)) {
            return true;
        }
        state.initialize();
        ArrayDeque<SimpleTypeMarker> supertypesDeque = state.getSupertypesDeque();
        Intrinsics.checkNotNull(supertypesDeque);
        Set<SimpleTypeMarker> supertypesSet = state.getSupertypesSet();
        Intrinsics.checkNotNull(supertypesSet);
        supertypesDeque.push(start);
        while (supertypesDeque.isEmpty() ^ z) {
            if (supertypesSet.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + start + ". Supertypes = " + CollectionsKt.joinToString$default(supertypesSet, null, null, null, 0, null, null, 63, null)).toString());
            }
            SimpleTypeMarker current = supertypesDeque.pop();
            Intrinsics.checkNotNullExpressionValue(current, "current");
            if (supertypesSet.add(current)) {
                TypeCheckerState.SupertypesPolicy it$iv = $this$hasPathByNotMarkedNullableNodes_u24lambda_u2d9.isMarkedNullable(current) ? TypeCheckerState.SupertypesPolicy.None.INSTANCE : TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE;
                if (!(!Intrinsics.areEqual(it$iv, TypeCheckerState.SupertypesPolicy.None.INSTANCE))) {
                    it$iv = null;
                }
                if (it$iv == null) {
                    continue;
                } else {
                    TypeCheckerState.SupertypesPolicy policy$iv = it$iv;
                    TypeSystemContext $this$anySupertype_u24lambda_u2d2$iv = state.getTypeSystemContext();
                    for (KotlinTypeMarker supertype$iv : $this$anySupertype_u24lambda_u2d2$iv.supertypes($this$anySupertype_u24lambda_u2d2$iv.typeConstructor(current))) {
                        SimpleTypeMarker newType$iv = policy$iv.mo1466transformType(state, supertype$iv);
                        TypeSystemContext $this$hasPathByNotMarkedNullableNodes_u24lambda_u2d92 = $this$hasPathByNotMarkedNullableNodes_u24lambda_u2d9;
                        if (INSTANCE.isApplicableAsEndNode(state, newType$iv, end)) {
                            state.clear();
                            return true;
                        }
                        supertypesDeque.add(newType$iv);
                        $this$hasPathByNotMarkedNullableNodes_u24lambda_u2d9 = $this$hasPathByNotMarkedNullableNodes_u24lambda_u2d92;
                    }
                    z = true;
                }
            }
        }
        state.clear();
        return false;
    }

    private final boolean isApplicableAsEndNode(TypeCheckerState state, SimpleTypeMarker type, TypeConstructorMarker end) {
        TypeSystemContext $this$isApplicableAsEndNode_u24lambda_u2d10 = state.getTypeSystemContext();
        if ($this$isApplicableAsEndNode_u24lambda_u2d10.isNothing(type)) {
            return true;
        }
        if ($this$isApplicableAsEndNode_u24lambda_u2d10.isMarkedNullable(type)) {
            return false;
        }
        if (state.isStubTypeEqualsToAnything() && $this$isApplicableAsEndNode_u24lambda_u2d10.isStubType(type)) {
            return true;
        }
        return $this$isApplicableAsEndNode_u24lambda_u2d10.areEqualTypeConstructors($this$isApplicableAsEndNode_u24lambda_u2d10.typeConstructor(type), end);
    }
}
