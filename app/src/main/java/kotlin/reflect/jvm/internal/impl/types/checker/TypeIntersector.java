package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

/* JADX INFO: compiled from: IntersectionType.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class TypeIntersector {
    public static final TypeIntersector INSTANCE = new TypeIntersector();

    private TypeIntersector() {
    }

    public final SimpleType intersectTypes$descriptors(List<? extends SimpleType> types) {
        SimpleType simpleTypeMakeSimpleTypeDefinitelyNotNullOrNotNull$default;
        Intrinsics.checkNotNullParameter(types, "types");
        if (!(types.size() > 1)) {
            throw new AssertionError(Intrinsics.stringPlus("Size should be at least 2, but it is ", Integer.valueOf(types.size())));
        }
        ArrayList inputTypes = new ArrayList();
        for (SimpleType type : types) {
            if (type.getConstructor() instanceof IntersectionTypeConstructor) {
                Iterable iterableMo1461getSupertypes = type.getConstructor().mo1461getSupertypes();
                Intrinsics.checkNotNullExpressionValue(iterableMo1461getSupertypes, "type.constructor.supertypes");
                Iterable $this$map$iv = iterableMo1461getSupertypes;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    KotlinType it = (KotlinType) item$iv$iv;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    SimpleType it2 = FlexibleTypesKt.upperIfFlexible(it);
                    if (type.isMarkedNullable()) {
                        it2 = it2.makeNullableAsSpecified(true);
                    }
                    destination$iv$iv.add(it2);
                }
                inputTypes.addAll((List) destination$iv$iv);
            } else {
                inputTypes.add(type);
            }
        }
        ArrayList $this$fold$iv = inputTypes;
        ResultNullability resultNullabilityCombine = ResultNullability.START;
        for (Object element$iv : $this$fold$iv) {
            UnwrappedType p1 = (UnwrappedType) element$iv;
            ResultNullability p0 = resultNullabilityCombine;
            resultNullabilityCombine = p0.combine(p1);
        }
        ResultNullability resultNullability = resultNullabilityCombine;
        ArrayList $this$mapTo$iv = inputTypes;
        Collection destination$iv = new LinkedHashSet();
        for (Object item$iv : $this$mapTo$iv) {
            SimpleType it3 = (SimpleType) item$iv;
            if (resultNullability == ResultNullability.NOT_NULL) {
                simpleTypeMakeSimpleTypeDefinitelyNotNullOrNotNull$default = SpecialTypesKt.makeSimpleTypeDefinitelyNotNullOrNotNull$default(it3 instanceof NewCapturedType ? SpecialTypesKt.withNotNullProjection((NewCapturedType) it3) : it3, false, 1, null);
            } else {
                simpleTypeMakeSimpleTypeDefinitelyNotNullOrNotNull$default = it3;
            }
            destination$iv.add(simpleTypeMakeSimpleTypeDefinitelyNotNullOrNotNull$default);
        }
        LinkedHashSet correctNullability = (LinkedHashSet) destination$iv;
        return intersectTypesWithoutIntersectionType(correctNullability);
    }

    private final SimpleType intersectTypesWithoutIntersectionType(final Set<? extends SimpleType> set) {
        if (set.size() == 1) {
            return (SimpleType) CollectionsKt.single(set);
        }
        Function0<String> function0 = new Function0<String>() { // from class: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$intersectTypesWithoutIntersectionType$errorMessage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return Intrinsics.stringPlus("This collections cannot be empty! input types: ", CollectionsKt.joinToString$default(set, null, null, null, 0, null, null, 63, null));
            }
        };
        Collection<SimpleType> collectionFilterTypes = filterTypes(set, new TypeIntersector$intersectTypesWithoutIntersectionType$filteredEqualTypes$1(this));
        if (!(!collectionFilterTypes.isEmpty())) {
            throw new AssertionError(function0.invoke());
        }
        SimpleType simpleTypeFindIntersectionType = IntegerLiteralTypeConstructor.Companion.findIntersectionType(collectionFilterTypes);
        if (simpleTypeFindIntersectionType != null) {
            return simpleTypeFindIntersectionType;
        }
        Collection<SimpleType> collectionFilterTypes2 = filterTypes(collectionFilterTypes, new TypeIntersector$intersectTypesWithoutIntersectionType$filteredSuperAndEqualTypes$1(NewKotlinTypeChecker.Companion.getDefault()));
        if (true ^ collectionFilterTypes2.isEmpty()) {
            return collectionFilterTypes2.size() < 2 ? (SimpleType) CollectionsKt.single(collectionFilterTypes2) : new IntersectionTypeConstructor(set).createType();
        }
        throw new AssertionError(function0.invoke());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.util.Collection<kotlin.reflect.jvm.internal.impl.types.SimpleType> filterTypes(java.util.Collection<? extends kotlin.reflect.jvm.internal.impl.types.SimpleType> r13, kotlin.jvm.functions.Function2<? super kotlin.reflect.jvm.internal.impl.types.SimpleType, ? super kotlin.reflect.jvm.internal.impl.types.SimpleType, java.lang.Boolean> r14) {
        /*
            r12 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r13)
            java.util.Iterator r1 = r0.iterator()
            java.lang.String r2 = "filteredTypes.iterator()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
        Le:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L67
            java.lang.Object r2 = r1.next()
            kotlin.reflect.jvm.internal.impl.types.SimpleType r2 = (kotlin.reflect.jvm.internal.impl.types.SimpleType) r2
            r3 = r0
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r4 = 0
            boolean r5 = r3 instanceof java.util.Collection
            r6 = 0
            if (r5 == 0) goto L2d
            r5 = r3
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L2d
            goto L60
        L2d:
            java.util.Iterator r5 = r3.iterator()
        L31:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L5f
            java.lang.Object r7 = r5.next()
            r8 = r7
            kotlin.reflect.jvm.internal.impl.types.SimpleType r8 = (kotlin.reflect.jvm.internal.impl.types.SimpleType) r8
            r9 = 0
            r10 = 1
            if (r8 == r2) goto L5a
            java.lang.String r11 = "lower"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r11)
            java.lang.String r11 = "upper"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r11)
            java.lang.Object r11 = r14.invoke(r8, r2)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L5a
            r8 = r10
            goto L5b
        L5a:
            r8 = r6
        L5b:
            if (r8 == 0) goto L31
            r6 = r10
            goto L60
        L5f:
        L60:
            r3 = r6
            if (r3 == 0) goto Le
            r1.remove()
            goto Le
        L67:
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.filterTypes(java.util.Collection, kotlin.jvm.functions.Function2):java.util.Collection");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isStrictSupertype(KotlinType subtype, KotlinType supertype) {
        NewKotlinTypeCheckerImpl $this$isStrictSupertype_u24lambda_u2d6 = NewKotlinTypeChecker.Companion.getDefault();
        return $this$isStrictSupertype_u24lambda_u2d6.isSubtypeOf(subtype, supertype) && !$this$isStrictSupertype_u24lambda_u2d6.isSubtypeOf(supertype, subtype);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: IntersectionType.kt */
    private static final class ResultNullability {
        public static final ResultNullability START = new START("START", 0);
        public static final ResultNullability ACCEPT_NULL = new ACCEPT_NULL("ACCEPT_NULL", 1);
        public static final ResultNullability UNKNOWN = new UNKNOWN("UNKNOWN", 2);
        public static final ResultNullability NOT_NULL = new NOT_NULL("NOT_NULL", 3);
        private static final /* synthetic */ ResultNullability[] $VALUES = $values();

        private static final /* synthetic */ ResultNullability[] $values() {
            return new ResultNullability[]{START, ACCEPT_NULL, UNKNOWN, NOT_NULL};
        }

        public /* synthetic */ ResultNullability(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i);
        }

        public static ResultNullability valueOf(String str) {
            return (ResultNullability) Enum.valueOf(ResultNullability.class, str);
        }

        public static ResultNullability[] values() {
            return (ResultNullability[]) $VALUES.clone();
        }

        public abstract ResultNullability combine(UnwrappedType unwrappedType);

        /* JADX INFO: compiled from: IntersectionType.kt */
        static final class START extends ResultNullability {
            START(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            public ResultNullability combine(UnwrappedType nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                return getResultNullability(nextType);
            }
        }

        private ResultNullability(String $enum$name, int $enum$ordinal) {
        }

        /* JADX INFO: compiled from: IntersectionType.kt */
        static final class ACCEPT_NULL extends ResultNullability {
            ACCEPT_NULL(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            public ResultNullability combine(UnwrappedType nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                return getResultNullability(nextType);
            }
        }

        /* JADX INFO: compiled from: IntersectionType.kt */
        static final class UNKNOWN extends ResultNullability {
            UNKNOWN(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            public ResultNullability combine(UnwrappedType nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                ResultNullability it = getResultNullability(nextType);
                return it == ResultNullability.ACCEPT_NULL ? this : it;
            }
        }

        /* JADX INFO: compiled from: IntersectionType.kt */
        static final class NOT_NULL extends ResultNullability {
            NOT_NULL(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.ResultNullability
            public NOT_NULL combine(UnwrappedType nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                return this;
            }
        }

        protected final ResultNullability getResultNullability(UnwrappedType $this$resultNullability) {
            Intrinsics.checkNotNullParameter($this$resultNullability, "<this>");
            return $this$resultNullability.isMarkedNullable() ? ACCEPT_NULL : (($this$resultNullability instanceof DefinitelyNotNullType) && (((DefinitelyNotNullType) $this$resultNullability).getOriginal() instanceof StubTypeForBuilderInference)) ? NOT_NULL : $this$resultNullability instanceof StubTypeForBuilderInference ? UNKNOWN : NullabilityChecker.INSTANCE.isSubtypeOfAny($this$resultNullability) ? NOT_NULL : UNKNOWN;
        }
    }
}
