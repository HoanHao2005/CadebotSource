package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultQualifiers;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeEnhancementState;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNamesKt;
import kotlin.reflect.jvm.internal.impl.load.java.ReportLevel;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypeWithEnhancement;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: compiled from: signatureEnhancement.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class SignatureEnhancement {
    private final AnnotationTypeQualifierResolver annotationTypeQualifierResolver;
    private final JavaTypeEnhancementState javaTypeEnhancementState;
    private final JavaTypeEnhancement typeEnhancement;

    public SignatureEnhancement(AnnotationTypeQualifierResolver annotationTypeQualifierResolver, JavaTypeEnhancementState javaTypeEnhancementState, JavaTypeEnhancement typeEnhancement) {
        Intrinsics.checkNotNullParameter(annotationTypeQualifierResolver, "annotationTypeQualifierResolver");
        Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
        Intrinsics.checkNotNullParameter(typeEnhancement, "typeEnhancement");
        this.annotationTypeQualifierResolver = annotationTypeQualifierResolver;
        this.javaTypeEnhancementState = javaTypeEnhancementState;
        this.typeEnhancement = typeEnhancement;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final NullabilityQualifierWithMigrationStatus extractNullabilityTypeFromArgument(AnnotationDescriptor $this$extractNullabilityTypeFromArgument, boolean isForWarningOnly) {
        ConstantValue<?> constantValueFirstArgument = DescriptorUtilsKt.firstArgument($this$extractNullabilityTypeFromArgument);
        EnumValue enumValue = constantValueFirstArgument instanceof EnumValue ? (EnumValue) constantValueFirstArgument : null;
        if (enumValue == null) {
            return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, isForWarningOnly);
        }
        String strAsString = enumValue.getEnumEntryName().asString();
        switch (strAsString.hashCode()) {
            case 73135176:
                if (!strAsString.equals("MAYBE")) {
                    return null;
                }
                break;
            case 74175084:
                if (!strAsString.equals("NEVER")) {
                    return null;
                }
                break;
            case 433141802:
                if (strAsString.equals("UNKNOWN")) {
                    return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.FORCE_FLEXIBILITY, isForWarningOnly);
                }
                return null;
            case 1933739535:
                if (strAsString.equals("ALWAYS")) {
                    return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, isForWarningOnly);
                }
                return null;
            default:
                return null;
        }
        return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, isForWarningOnly);
    }

    public final NullabilityQualifierWithMigrationStatus extractNullability(AnnotationDescriptor annotationDescriptor, boolean areImprovementsEnabled, boolean typeParameterBounds) {
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusExtractNullabilityFromKnownAnnotations;
        Intrinsics.checkNotNullParameter(annotationDescriptor, "annotationDescriptor");
        NullabilityQualifierWithMigrationStatus it = extractNullabilityFromKnownAnnotations(annotationDescriptor, areImprovementsEnabled, typeParameterBounds);
        if (it != null) {
            return it;
        }
        AnnotationDescriptor typeQualifierAnnotation = this.annotationTypeQualifierResolver.resolveTypeQualifierAnnotation(annotationDescriptor);
        if (typeQualifierAnnotation == null) {
            return null;
        }
        ReportLevel jsr305State = this.annotationTypeQualifierResolver.resolveJsr305AnnotationState(annotationDescriptor);
        if (jsr305State.isIgnore() || (nullabilityQualifierWithMigrationStatusExtractNullabilityFromKnownAnnotations = extractNullabilityFromKnownAnnotations(typeQualifierAnnotation, areImprovementsEnabled, typeParameterBounds)) == null) {
            return null;
        }
        return NullabilityQualifierWithMigrationStatus.copy$default(nullabilityQualifierWithMigrationStatusExtractNullabilityFromKnownAnnotations, null, jsr305State.isWarning(), 1, null);
    }

    private final NullabilityQualifierWithMigrationStatus extractNullabilityFromKnownAnnotations(AnnotationDescriptor annotationDescriptor, boolean areImprovementsEnabled, boolean typeParameterBounds) {
        FqName annotationFqName = annotationDescriptor.getFqName();
        if (annotationFqName == null) {
            return null;
        }
        boolean isForWarningOnly = (annotationDescriptor instanceof LazyJavaAnnotationDescriptor) && (((LazyJavaAnnotationDescriptor) annotationDescriptor).isFreshlySupportedTypeUseAnnotation() || typeParameterBounds) && !areImprovementsEnabled;
        NullabilityQualifierWithMigrationStatus migrationStatus = commonMigrationStatus(annotationFqName, annotationDescriptor, isForWarningOnly);
        if (migrationStatus == null) {
            return null;
        }
        if (!migrationStatus.isForWarningOnly() && (annotationDescriptor instanceof PossiblyExternalAnnotationDescriptor) && ((PossiblyExternalAnnotationDescriptor) annotationDescriptor).isIdeExternalAnnotation()) {
            return NullabilityQualifierWithMigrationStatus.copy$default(migrationStatus, null, true, 1, null);
        }
        return migrationStatus;
    }

    private final NullabilityQualifierWithMigrationStatus commonMigrationStatus(FqName annotationFqName, AnnotationDescriptor annotationDescriptor, boolean isForWarningOnly) {
        ReportLevel reportLevel = this.javaTypeEnhancementState.getGetReportLevelForAnnotation().invoke(annotationFqName);
        if (reportLevel.isIgnore()) {
            return null;
        }
        boolean isForWarning = reportLevel.isWarning() || isForWarningOnly;
        if (JvmAnnotationNamesKt.getNULLABLE_ANNOTATIONS().contains(annotationFqName)) {
            return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, isForWarning);
        }
        if (JvmAnnotationNamesKt.getNOT_NULL_ANNOTATIONS().contains(annotationFqName)) {
            return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, isForWarning);
        }
        if (Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getJSPECIFY_NULLABLE())) {
            return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, isForWarning);
        }
        if (Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getJSPECIFY_NULLNESS_UNKNOWN())) {
            return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.FORCE_FLEXIBILITY, isForWarning);
        }
        if (Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getJAVAX_NONNULL_ANNOTATION())) {
            return extractNullabilityTypeFromArgument(annotationDescriptor, isForWarning);
        }
        if (Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getCOMPATQUAL_NULLABLE_ANNOTATION())) {
            return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, isForWarning);
        }
        if (Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getCOMPATQUAL_NONNULL_ANNOTATION())) {
            return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, isForWarning);
        }
        if (Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getANDROIDX_RECENTLY_NON_NULL_ANNOTATION())) {
            return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, isForWarning);
        }
        if (Intrinsics.areEqual(annotationFqName, JvmAnnotationNamesKt.getANDROIDX_RECENTLY_NULLABLE_ANNOTATION())) {
            return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, isForWarning);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <D extends CallableMemberDescriptor> Collection<D> enhanceSignatures(LazyJavaResolverContext c, Collection<? extends D> platformSignatures) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(platformSignatures, "platformSignatures");
        Collection<? extends D> $this$map$iv = platformSignatures;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            CallableMemberDescriptor it = (CallableMemberDescriptor) item$iv$iv;
            destination$iv$iv.add(enhanceSignature(it, c));
        }
        return (List) destination$iv$iv;
    }

    private final <D extends CallableMemberDescriptor> Annotations getDefaultAnnotations(D d, LazyJavaResolverContext c) {
        ClassifierDescriptor topLevelClassifier = DescriptorUtilKt.getTopLevelContainingClassifier(d);
        if (topLevelClassifier == null) {
            return d.getAnnotations();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptor = topLevelClassifier instanceof LazyJavaClassDescriptor ? (LazyJavaClassDescriptor) topLevelClassifier : null;
        Iterable moduleAnnotations = lazyJavaClassDescriptor != null ? lazyJavaClassDescriptor.getModuleAnnotations() : null;
        List<JavaAnnotation> list = (Collection) moduleAnnotations;
        if (list == null || list.isEmpty()) {
            return d.getAnnotations();
        }
        Iterable $this$map$iv = moduleAnnotations;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            JavaAnnotation it = (JavaAnnotation) item$iv$iv;
            destination$iv$iv.add(new LazyJavaAnnotationDescriptor(c, it, true));
        }
        List moduleAnnotationDescriptors = (List) destination$iv$iv;
        return Annotations.Companion.create(CollectionsKt.plus((Iterable) d.getAnnotations(), (Iterable) moduleAnnotationDescriptors));
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final <D extends kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor> D enhanceSignature(D r29, kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext r30) {
        /*
            Method dump skipped, instruction units count: 791
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature(kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext):kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor");
    }

    public final List<KotlinType> enhanceTypeParameterBounds(TypeParameterDescriptor typeParameter, List<? extends KotlinType> bounds, LazyJavaResolverContext context) {
        Collection destination$iv$iv;
        TypeParameterDescriptor typeParameter2 = typeParameter;
        Intrinsics.checkNotNullParameter(typeParameter2, "typeParameter");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(context, "context");
        List<? extends KotlinType> $this$map$iv = bounds;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Collection destination$iv$iv3 = destination$iv$iv2;
        for (Object item$iv$iv : $this$map$iv) {
            KotlinType bound = (KotlinType) item$iv$iv;
            if (TypeUtilsKt.contains(bound, new Function1<UnwrappedType, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$enhanceTypeParameterBounds$1$1
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(UnwrappedType it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(it instanceof RawType);
                }
            })) {
                destination$iv$iv = destination$iv$iv3;
            } else {
                destination$iv$iv = destination$iv$iv3;
                bound = SignatureParts.enhance$default(new SignatureParts(typeParameter2, bound, CollectionsKt.emptyList(), false, context, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, true, false, 128, null), null, false, 3, null).getType();
            }
            destination$iv$iv.add(bound);
            destination$iv$iv3 = destination$iv$iv;
            typeParameter2 = typeParameter;
        }
        return (List) destination$iv$iv3;
    }

    public final KotlinType enhanceSuperType(KotlinType type, LazyJavaResolverContext context) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(context, "context");
        return SignatureParts.enhance$default(new SignatureParts(null, type, CollectionsKt.emptyList(), false, context, AnnotationQualifierApplicabilityType.TYPE_USE, false, true, 64, null), null, false, 3, null).getType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: signatureEnhancement.kt */
    final class SignatureParts {
        private final AnnotationQualifierApplicabilityType containerApplicabilityType;
        private final LazyJavaResolverContext containerContext;
        private final Collection<KotlinType> fromOverridden;
        private final KotlinType fromOverride;
        private final boolean isCovariant;
        private final boolean isSuperTypesEnhancement;
        private final Annotated typeContainer;
        private final boolean typeParameterBounds;

        /* JADX WARN: Multi-variable type inference failed */
        public SignatureParts(SignatureEnhancement this$0, Annotated typeContainer, KotlinType fromOverride, Collection<? extends KotlinType> fromOverridden, boolean isCovariant, LazyJavaResolverContext containerContext, AnnotationQualifierApplicabilityType containerApplicabilityType, boolean typeParameterBounds, boolean isSuperTypesEnhancement) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(fromOverride, "fromOverride");
            Intrinsics.checkNotNullParameter(fromOverridden, "fromOverridden");
            Intrinsics.checkNotNullParameter(containerContext, "containerContext");
            Intrinsics.checkNotNullParameter(containerApplicabilityType, "containerApplicabilityType");
            SignatureEnhancement.this = this$0;
            this.typeContainer = typeContainer;
            this.fromOverride = fromOverride;
            this.fromOverridden = fromOverridden;
            this.isCovariant = isCovariant;
            this.containerContext = containerContext;
            this.containerApplicabilityType = containerApplicabilityType;
            this.typeParameterBounds = typeParameterBounds;
            this.isSuperTypesEnhancement = isSuperTypesEnhancement;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ SignatureParts(Annotated annotated, KotlinType kotlinType, Collection collection, boolean z, LazyJavaResolverContext lazyJavaResolverContext, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z4;
            boolean z5;
            if ((i & 64) == 0) {
                z4 = z2;
            } else {
                z4 = false;
            }
            if ((i & 128) == 0) {
                z5 = z3;
            } else {
                z5 = false;
            }
            this(SignatureEnhancement.this, annotated, kotlinType, collection, z, lazyJavaResolverContext, annotationQualifierApplicabilityType, z4, z5);
        }

        private final boolean isForVarargParameter() {
            Object $this$safeAs$iv = this.typeContainer;
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) (!($this$safeAs$iv instanceof ValueParameterDescriptor) ? null : $this$safeAs$iv);
            return (valueParameterDescriptor != null ? valueParameterDescriptor.getVarargElementType() : null) != null;
        }

        public static /* synthetic */ PartEnhancementResult enhance$default(SignatureParts signatureParts, TypeEnhancementInfo typeEnhancementInfo, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                typeEnhancementInfo = null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return signatureParts.enhance(typeEnhancementInfo, z);
        }

        public final PartEnhancementResult enhance(final TypeEnhancementInfo predefined, boolean ignoreDeclarationNullabilityAnnotations) {
            boolean containsFunctionN;
            final Function1<Integer, JavaTypeQualifiers> function1ComputeIndexedQualifiersForOverride = computeIndexedQualifiersForOverride(ignoreDeclarationNullabilityAnnotations);
            Function1<Integer, JavaTypeQualifiers> function1 = predefined == null ? null : new Function1<Integer, JavaTypeQualifiers>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$SignatureParts$enhance$qualifiersWithPredefined$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ JavaTypeQualifiers invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final JavaTypeQualifiers invoke(int index) {
                    JavaTypeQualifiers javaTypeQualifiers = predefined.getMap().get(Integer.valueOf(index));
                    return javaTypeQualifiers == null ? function1ComputeIndexedQualifiersForOverride.invoke(Integer.valueOf(index)) : javaTypeQualifiers;
                }
            };
            if (this.isSuperTypesEnhancement) {
                containsFunctionN = TypeUtils.containsStoppingAt(this.fromOverride, SignatureEnhancement$SignatureParts$enhance$containsFunctionN$1.INSTANCE, new Function1<KotlinType, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$SignatureParts$enhance$containsFunctionN$2
                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(KotlinType it) {
                        return Boolean.valueOf(it instanceof RawType);
                    }
                });
            } else {
                containsFunctionN = TypeUtils.contains(this.fromOverride, SignatureEnhancement$SignatureParts$enhance$containsFunctionN$3.INSTANCE);
            }
            JavaTypeEnhancement $this$enhance_u24lambda_u2d2 = SignatureEnhancement.this.typeEnhancement;
            KotlinType enhanced = $this$enhance_u24lambda_u2d2.enhance(this.fromOverride, function1 == null ? function1ComputeIndexedQualifiersForOverride : function1, this.isSuperTypesEnhancement);
            if (enhanced != null) {
                return new PartEnhancementResult(enhanced, true, containsFunctionN);
            }
            return new PartEnhancementResult(this.fromOverride, false, containsFunctionN);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean enhance$containsFunctionN(UnwrappedType type) {
            ClassifierDescriptor classifier = type.getConstructor().mo1460getDeclarationDescriptor();
            return classifier != null && Intrinsics.areEqual(classifier.getName(), JavaToKotlinClassMap.INSTANCE.getFUNCTION_N_FQ_NAME().shortName()) && Intrinsics.areEqual(DescriptorUtilsKt.fqNameOrNull(classifier), JavaToKotlinClassMap.INSTANCE.getFUNCTION_N_FQ_NAME());
        }

        private final JavaTypeQualifiers extractQualifiers(KotlinType $this$extractQualifiers) {
            Pair pair;
            NullabilityQualifier nullabilityQualifier;
            MutabilityQualifier mutabilityQualifier;
            if (FlexibleTypesKt.isFlexible($this$extractQualifiers)) {
                FlexibleType it = FlexibleTypesKt.asFlexibleType($this$extractQualifiers);
                pair = new Pair(it.getLowerBound(), it.getUpperBound());
            } else {
                pair = new Pair($this$extractQualifiers, $this$extractQualifiers);
            }
            KotlinType lower = (KotlinType) pair.component1();
            KotlinType upper = (KotlinType) pair.component2();
            JavaToKotlinClassMapper mapper = JavaToKotlinClassMapper.INSTANCE;
            if (lower.isMarkedNullable()) {
                nullabilityQualifier = NullabilityQualifier.NULLABLE;
            } else {
                nullabilityQualifier = !upper.isMarkedNullable() ? NullabilityQualifier.NOT_NULL : null;
            }
            if (mapper.isReadOnly(lower)) {
                mutabilityQualifier = MutabilityQualifier.READ_ONLY;
            } else {
                mutabilityQualifier = mapper.isMutable(upper) ? MutabilityQualifier.MUTABLE : null;
            }
            return new JavaTypeQualifiers(nullabilityQualifier, mutabilityQualifier, ($this$extractQualifiers.unwrap() instanceof NotNullTypeParameter) || ($this$extractQualifiers.unwrap() instanceof DefinitelyNotNullType), false, 8, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:67:0x010e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers extractQualifiersFromAnnotations(kotlin.reflect.jvm.internal.impl.types.KotlinType r17, boolean r18, kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultQualifiers r19, kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor r20, boolean r21) {
            /*
                Method dump skipped, instruction units count: 333
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement.SignatureParts.extractQualifiersFromAnnotations(kotlin.reflect.jvm.internal.impl.types.KotlinType, boolean, kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultQualifiers, kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor, boolean):kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers");
        }

        private static final <T> T extractQualifiersFromAnnotations$ifPresent(List<FqName> list, Annotations composedAnnotation, T t) {
            List<FqName> $this$any$iv = list;
            boolean z = false;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator<T> it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object element$iv = it.next();
                    FqName it2 = (FqName) element$iv;
                    if (composedAnnotation.mo1454findAnnotation(it2) != null) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                return t;
            }
            return null;
        }

        private static final <T> T extractQualifiersFromAnnotations$uniqueNotNull(T t, T t2) {
            if (t == null || t2 == null || Intrinsics.areEqual(t, t2)) {
                return t == null ? t2 : t;
            }
            return null;
        }

        private final NullabilityQualifierWithMigrationStatus computeNullabilityInfoInTheAbsenceOfExplicitAnnotation(NullabilityQualifierWithMigrationStatus nullabilityFromBoundsForTypeBasedOnTypeParameter, JavaDefaultQualifiers defaultTypeQualifier, TypeParameterDescriptor typeParameterForArgument) {
            NullabilityQualifierWithMigrationStatus result;
            NullabilityQualifierWithMigrationStatus it;
            NullabilityQualifierWithMigrationStatus boundsFromTypeParameterForArgument = null;
            if (nullabilityFromBoundsForTypeBasedOnTypeParameter != null) {
                result = nullabilityFromBoundsForTypeBasedOnTypeParameter;
            } else {
                result = defaultTypeQualifier == null ? null : defaultTypeQualifier.getNullabilityQualifier();
            }
            if (typeParameterForArgument != null && (it = boundsNullability(typeParameterForArgument)) != null) {
                boundsFromTypeParameterForArgument = it.getQualifier() == NullabilityQualifier.NULLABLE ? NullabilityQualifierWithMigrationStatus.copy$default(it, NullabilityQualifier.FORCE_FLEXIBILITY, false, 2, null) : it;
            }
            return mostSpecific(boundsFromTypeParameterForArgument, result);
        }

        private final NullabilityQualifierWithMigrationStatus mostSpecific(NullabilityQualifierWithMigrationStatus a, NullabilityQualifierWithMigrationStatus b) {
            return a == null ? b : b == null ? a : (!a.isForWarningOnly() || b.isForWarningOnly()) ? (a.isForWarningOnly() || !b.isForWarningOnly()) ? (a.getQualifier().compareTo(b.getQualifier()) >= 0 && a.getQualifier().compareTo(b.getQualifier()) > 0) ? a : b : a : b;
        }

        private final Pair<NullabilityQualifierWithMigrationStatus, Boolean> nullabilityInfoBoundsForTypeParameterUsage(KotlinType $this$nullabilityInfoBoundsForTypeParameterUsage) {
            ClassifierDescriptor classifierDescriptorMo1460getDeclarationDescriptor = $this$nullabilityInfoBoundsForTypeParameterUsage.getConstructor().mo1460getDeclarationDescriptor();
            TypeParameterDescriptor typeParameterDescriptor = classifierDescriptorMo1460getDeclarationDescriptor instanceof TypeParameterDescriptor ? (TypeParameterDescriptor) classifierDescriptorMo1460getDeclarationDescriptor : null;
            NullabilityQualifierWithMigrationStatus typeParameterBoundsNullability = typeParameterDescriptor == null ? null : boundsNullability(typeParameterDescriptor);
            if (typeParameterBoundsNullability == null) {
                return new Pair<>(null, false);
            }
            return new Pair<>(new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, typeParameterBoundsNullability.isForWarningOnly()), Boolean.valueOf(typeParameterBoundsNullability.getQualifier() == NullabilityQualifier.NOT_NULL));
        }

        private final NullabilityQualifierWithMigrationStatus boundsNullability(TypeParameterDescriptor $this$boundsNullability) {
            boolean z;
            boolean z2;
            boolean z3;
            if ($this$boundsNullability instanceof LazyJavaTypeParameterDescriptor) {
                Iterable upperBounds = ((LazyJavaTypeParameterDescriptor) $this$boundsNullability).getUpperBounds();
                Intrinsics.checkNotNullExpressionValue(upperBounds, "upperBounds");
                Iterable $this$all$iv = upperBounds;
                boolean z4 = false;
                boolean z5 = true;
                if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                    Iterator it = $this$all$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = true;
                            break;
                        }
                        Object element$iv = it.next();
                        KotlinType p0 = (KotlinType) element$iv;
                        if (!KotlinTypeKt.isError(p0)) {
                            z = false;
                            break;
                        }
                    }
                } else {
                    z = true;
                }
                if (!z) {
                    Iterable upperBounds2 = ((LazyJavaTypeParameterDescriptor) $this$boundsNullability).getUpperBounds();
                    Intrinsics.checkNotNullExpressionValue(upperBounds2, "upperBounds");
                    Iterable $this$all$iv2 = upperBounds2;
                    if (!($this$all$iv2 instanceof Collection) || !((Collection) $this$all$iv2).isEmpty()) {
                        Iterator it2 = $this$all$iv2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z2 = true;
                                break;
                            }
                            Object element$iv2 = it2.next();
                            KotlinType p02 = (KotlinType) element$iv2;
                            if (!SignatureEnhancementKt.isNullabilityFlexible(p02)) {
                                z2 = false;
                                break;
                            }
                        }
                    } else {
                        z2 = true;
                    }
                    if (!z2) {
                        Iterable upperBounds3 = ((LazyJavaTypeParameterDescriptor) $this$boundsNullability).getUpperBounds();
                        Intrinsics.checkNotNullExpressionValue(upperBounds3, "upperBounds");
                        Iterable $this$any$iv = upperBounds3;
                        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                            Iterator it3 = $this$any$iv.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                Object element$iv3 = it3.next();
                                KotlinType it4 = (KotlinType) element$iv3;
                                Intrinsics.checkNotNullExpressionValue(it4, "it");
                                if (!KotlinTypeKt.isNullable(it4)) {
                                    break;
                                }
                            }
                        } else {
                            z5 = false;
                        }
                        NullabilityQualifier resultingQualifier = z5 ? NullabilityQualifier.NOT_NULL : NullabilityQualifier.NULLABLE;
                        return new NullabilityQualifierWithMigrationStatus(resultingQualifier, false, 2, null);
                    }
                    Iterable upperBounds4 = ((LazyJavaTypeParameterDescriptor) $this$boundsNullability).getUpperBounds();
                    Intrinsics.checkNotNullExpressionValue(upperBounds4, "upperBounds");
                    Iterable $this$any$iv2 = upperBounds4;
                    if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                        Iterator it5 = $this$any$iv2.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                z3 = false;
                                break;
                            }
                            Object element$iv4 = it5.next();
                            KotlinType it6 = (KotlinType) element$iv4;
                            if ((it6 instanceof FlexibleTypeWithEnhancement) && !KotlinTypeKt.isNullable(((FlexibleTypeWithEnhancement) it6).getEnhancement())) {
                                z3 = true;
                                break;
                            }
                        }
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NOT_NULL, true);
                    }
                    Iterable upperBounds5 = ((LazyJavaTypeParameterDescriptor) $this$boundsNullability).getUpperBounds();
                    Intrinsics.checkNotNullExpressionValue(upperBounds5, "upperBounds");
                    Iterable $this$any$iv3 = upperBounds5;
                    if (!($this$any$iv3 instanceof Collection) || !((Collection) $this$any$iv3).isEmpty()) {
                        Iterator it7 = $this$any$iv3.iterator();
                        while (true) {
                            if (!it7.hasNext()) {
                                break;
                            }
                            Object element$iv5 = it7.next();
                            KotlinType it8 = (KotlinType) element$iv5;
                            if ((it8 instanceof FlexibleTypeWithEnhancement) && KotlinTypeKt.isNullable(((FlexibleTypeWithEnhancement) it8).getEnhancement())) {
                                z4 = true;
                                break;
                            }
                        }
                    }
                    if (z4) {
                        return new NullabilityQualifierWithMigrationStatus(NullabilityQualifier.NULLABLE, true);
                    }
                    return null;
                }
            }
            return null;
        }

        private final NullabilityQualifierWithMigrationStatus extractNullability(Annotations $this$extractNullability, boolean areImprovementsEnabled, boolean typeParameterBounds) {
            NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus;
            Annotations $this$fold$iv = $this$extractNullability;
            SignatureEnhancement signatureEnhancement = SignatureEnhancement.this;
            NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus2 = (NullabilityQualifierWithMigrationStatus) null;
            for (Object element$iv : $this$fold$iv) {
                AnnotationDescriptor annotation = (AnnotationDescriptor) element$iv;
                NullabilityQualifierWithMigrationStatus found = nullabilityQualifierWithMigrationStatus2;
                NullabilityQualifierWithMigrationStatus extracted = signatureEnhancement.extractNullability(annotation, areImprovementsEnabled, typeParameterBounds);
                if (found == null) {
                    nullabilityQualifierWithMigrationStatus = extracted;
                } else if (extracted == null || Intrinsics.areEqual(extracted, found) || (extracted.isForWarningOnly() && !found.isForWarningOnly())) {
                    nullabilityQualifierWithMigrationStatus = found;
                } else {
                    if (extracted.isForWarningOnly() || !found.isForWarningOnly()) {
                        return null;
                    }
                    nullabilityQualifierWithMigrationStatus = extracted;
                }
                nullabilityQualifierWithMigrationStatus2 = nullabilityQualifierWithMigrationStatus;
            }
            return nullabilityQualifierWithMigrationStatus2;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers> computeIndexedQualifiersForOverride(boolean r28) {
            /*
                Method dump skipped, instruction units count: 298
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement.SignatureParts.computeIndexedQualifiersForOverride(boolean):kotlin.jvm.functions.Function1");
        }

        private final List<TypeAndDefaultQualifiers> toIndexed(KotlinType $this$toIndexed) {
            ArrayList list = new ArrayList(1);
            toIndexed$add(this, list, $this$toIndexed, this.containerContext, null);
            return list;
        }

        private static final void toIndexed$add(SignatureParts this$0, ArrayList<TypeAndDefaultQualifiers> arrayList, KotlinType type, LazyJavaResolverContext ownerContext, TypeParameterDescriptor typeParameterForArgument) {
            AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType;
            JavaDefaultQualifiers defaultQualifiers;
            LazyJavaResolverContext c = ContextKt.copyWithNewDefaultTypeQualifiers(ownerContext, type.getAnnotations());
            JavaTypeQualifiersByElementType defaultTypeQualifiers = c.getDefaultTypeQualifiers();
            if (defaultTypeQualifiers == null) {
                defaultQualifiers = null;
            } else {
                if (this$0.typeParameterBounds) {
                    annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
                } else {
                    annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.TYPE_USE;
                }
                defaultQualifiers = defaultTypeQualifiers.get(annotationQualifierApplicabilityType);
            }
            arrayList.add(new TypeAndDefaultQualifiers(type, defaultQualifiers, typeParameterForArgument, false));
            if (this$0.isSuperTypesEnhancement && (type instanceof RawType)) {
                return;
            }
            List<TypeProjection> arguments = type.getArguments();
            List<TypeParameterDescriptor> parameters = type.getConstructor().getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "type.constructor.parameters");
            for (Pair pair : CollectionsKt.zip(arguments, parameters)) {
                TypeProjection arg = (TypeProjection) pair.component1();
                TypeParameterDescriptor parameter = (TypeParameterDescriptor) pair.component2();
                if (arg.isStarProjection()) {
                    KotlinType type2 = arg.getType();
                    Intrinsics.checkNotNullExpressionValue(type2, "arg.type");
                    arrayList.add(new TypeAndDefaultQualifiers(type2, defaultQualifiers, parameter, true));
                } else {
                    KotlinType type3 = arg.getType();
                    Intrinsics.checkNotNullExpressionValue(type3, "arg.type");
                    toIndexed$add(this$0, arrayList, type3, c, parameter);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:82:0x01a5  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers computeQualifiersForOverride(kotlin.reflect.jvm.internal.impl.types.KotlinType r21, java.util.Collection<? extends kotlin.reflect.jvm.internal.impl.types.KotlinType> r22, kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultQualifiers r23, boolean r24, kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor r25, boolean r26, boolean r27) {
            /*
                Method dump skipped, instruction units count: 450
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement.SignatureParts.computeQualifiersForOverride(kotlin.reflect.jvm.internal.impl.types.KotlinType, java.util.Collection, kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultQualifiers, boolean, kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor, boolean, boolean):kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers");
        }
    }

    /* JADX INFO: compiled from: signatureEnhancement.kt */
    private static class PartEnhancementResult {
        private final boolean containsFunctionN;
        private final KotlinType type;
        private final boolean wereChanges;

        public PartEnhancementResult(KotlinType type, boolean wereChanges, boolean containsFunctionN) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            this.wereChanges = wereChanges;
            this.containsFunctionN = containsFunctionN;
        }

        public final KotlinType getType() {
            return this.type;
        }

        public final boolean getWereChanges() {
            return this.wereChanges;
        }

        public final boolean getContainsFunctionN() {
            return this.containsFunctionN;
        }
    }

    private final SignatureParts partsForValueParameter(CallableMemberDescriptor $this$partsForValueParameter, ValueParameterDescriptor parameterDescriptor, LazyJavaResolverContext methodContext, Function1<? super CallableMemberDescriptor, ? extends KotlinType> function1) {
        return parts($this$partsForValueParameter, parameterDescriptor, false, parameterDescriptor == null ? methodContext : ContextKt.copyWithNewDefaultTypeQualifiers(methodContext, parameterDescriptor.getAnnotations()), AnnotationQualifierApplicabilityType.VALUE_PARAMETER, function1);
    }

    private final SignatureParts parts(CallableMemberDescriptor $this$parts, Annotated typeContainer, boolean isCovariant, LazyJavaResolverContext containerContext, AnnotationQualifierApplicabilityType containerApplicabilityType, Function1<? super CallableMemberDescriptor, ? extends KotlinType> function1) {
        KotlinType kotlinTypeInvoke = function1.invoke($this$parts);
        Iterable overriddenDescriptors = $this$parts.getOverriddenDescriptors();
        Intrinsics.checkNotNullExpressionValue(overriddenDescriptors, "this.overriddenDescriptors");
        Iterable $this$map$iv = overriddenDescriptors;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            CallableMemberDescriptor it = (CallableMemberDescriptor) item$iv$iv;
            Intrinsics.checkNotNullExpressionValue(it, "it");
            destination$iv$iv.add(function1.invoke(it));
        }
        return new SignatureParts(typeContainer, kotlinTypeInvoke, (List) destination$iv$iv, isCovariant, ContextKt.copyWithNewDefaultTypeQualifiers(containerContext, function1.invoke($this$parts).getAnnotations()), containerApplicabilityType, false, false, 192, null);
    }
}
