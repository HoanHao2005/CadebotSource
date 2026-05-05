package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationTargetMapper;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: compiled from: AnnotationTypeQualifierResolver.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class AnnotationTypeQualifierResolver {
    private final JavaTypeEnhancementState javaTypeEnhancementState;
    private final MemoizedFunctionToNullable<ClassDescriptor, AnnotationDescriptor> resolvedNicknames;

    /* JADX INFO: compiled from: AnnotationTypeQualifierResolver.kt */
    public static final class TypeQualifierWithApplicability {
        private final int applicability;
        private final AnnotationDescriptor typeQualifier;

        public TypeQualifierWithApplicability(AnnotationDescriptor typeQualifier, int applicability) {
            Intrinsics.checkNotNullParameter(typeQualifier, "typeQualifier");
            this.typeQualifier = typeQualifier;
            this.applicability = applicability;
        }

        public final AnnotationDescriptor component1() {
            return this.typeQualifier;
        }

        public final List<AnnotationQualifierApplicabilityType> component2() {
            AnnotationQualifierApplicabilityType[] annotationQualifierApplicabilityTypeArrValues = AnnotationQualifierApplicabilityType.values();
            Collection destination$iv$iv = new ArrayList();
            int length = annotationQualifierApplicabilityTypeArrValues.length;
            int i = 0;
            while (i < length) {
                AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = annotationQualifierApplicabilityTypeArrValues[i];
                i++;
                if (isApplicableTo(annotationQualifierApplicabilityType)) {
                    destination$iv$iv.add(annotationQualifierApplicabilityType);
                }
            }
            return (List) destination$iv$iv;
        }

        private final boolean isApplicableTo(AnnotationQualifierApplicabilityType elementType) {
            if (isApplicableConsideringMask(elementType)) {
                return true;
            }
            return isApplicableConsideringMask(AnnotationQualifierApplicabilityType.TYPE_USE) && elementType != AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
        }

        private final boolean isApplicableConsideringMask(AnnotationQualifierApplicabilityType elementType) {
            return (this.applicability & (1 << elementType.ordinal())) != 0;
        }
    }

    public AnnotationTypeQualifierResolver(StorageManager storageManager, JavaTypeEnhancementState javaTypeEnhancementState) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.javaTypeEnhancementState = javaTypeEnhancementState;
        this.resolvedNicknames = storageManager.createMemoizedFunctionWithNullableValues(new AnnotationTypeQualifierResolver$resolvedNicknames$1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AnnotationDescriptor computeTypeQualifierNickname(ClassDescriptor classDescriptor) {
        if (!classDescriptor.getAnnotations().hasAnnotation(AnnotationQualifiersFqNamesKt.getTYPE_QUALIFIER_NICKNAME_FQNAME())) {
            return null;
        }
        Iterator<AnnotationDescriptor> it = classDescriptor.getAnnotations().iterator();
        while (it.hasNext()) {
            AnnotationDescriptor p0 = resolveTypeQualifierAnnotation(it.next());
            if (p0 != null) {
                return p0;
            }
        }
        return null;
    }

    private final AnnotationDescriptor resolveTypeQualifierNickname(ClassDescriptor classDescriptor) {
        if (classDescriptor.getKind() != ClassKind.ANNOTATION_CLASS) {
            return null;
        }
        return this.resolvedNicknames.invoke(classDescriptor);
    }

    public final AnnotationDescriptor resolveTypeQualifierAnnotation(AnnotationDescriptor annotationDescriptor) {
        ClassDescriptor annotationClass;
        Intrinsics.checkNotNullParameter(annotationDescriptor, "annotationDescriptor");
        if (this.javaTypeEnhancementState.getJsr305().isDisabled() || (annotationClass = DescriptorUtilsKt.getAnnotationClass(annotationDescriptor)) == null) {
            return null;
        }
        return AnnotationTypeQualifierResolverKt.isAnnotatedWithTypeQualifier(annotationClass) ? annotationDescriptor : resolveTypeQualifierNickname(annotationClass);
    }

    public final JavaDefaultQualifiers resolveQualifierBuiltInDefaultAnnotation(AnnotationDescriptor annotationDescriptor) {
        JavaDefaultQualifiers qualifierForDefaultingAnnotation;
        Intrinsics.checkNotNullParameter(annotationDescriptor, "annotationDescriptor");
        if (this.javaTypeEnhancementState.getDisabledDefaultAnnotations() || (qualifierForDefaultingAnnotation = AnnotationQualifiersFqNamesKt.getBUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS().get(annotationDescriptor.getFqName())) == null) {
            return null;
        }
        ReportLevel it = resolveDefaultAnnotationState(annotationDescriptor);
        if (!(it != ReportLevel.IGNORE)) {
            it = null;
        }
        if (it == null) {
            return null;
        }
        ReportLevel state = it;
        return JavaDefaultQualifiers.copy$default(qualifierForDefaultingAnnotation, NullabilityQualifierWithMigrationStatus.copy$default(qualifierForDefaultingAnnotation.getNullabilityQualifier(), null, state.isWarning(), 1, null), null, false, 6, null);
    }

    private final ReportLevel resolveDefaultAnnotationState(AnnotationDescriptor annotationDescriptor) {
        FqName annotationFqname = annotationDescriptor.getFqName();
        if (annotationFqname != null && AnnotationQualifiersFqNamesKt.getJSPECIFY_DEFAULT_ANNOTATIONS().containsKey(annotationFqname)) {
            return this.javaTypeEnhancementState.getGetReportLevelForAnnotation().invoke(annotationFqname);
        }
        return resolveJsr305AnnotationState(annotationDescriptor);
    }

    public final TypeQualifierWithApplicability resolveTypeQualifierDefaultAnnotation(AnnotationDescriptor annotationDescriptor) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(annotationDescriptor, "annotationDescriptor");
        if (this.javaTypeEnhancementState.getJsr305().isDisabled()) {
            return null;
        }
        ClassDescriptor typeQualifierDefaultAnnotatedClass = DescriptorUtilsKt.getAnnotationClass(annotationDescriptor);
        if (typeQualifierDefaultAnnotatedClass == null || !typeQualifierDefaultAnnotatedClass.getAnnotations().hasAnnotation(AnnotationQualifiersFqNamesKt.getTYPE_QUALIFIER_DEFAULT_FQNAME())) {
            typeQualifierDefaultAnnotatedClass = null;
        }
        if (typeQualifierDefaultAnnotatedClass == null) {
            return null;
        }
        ClassDescriptor annotationClass = DescriptorUtilsKt.getAnnotationClass(annotationDescriptor);
        Intrinsics.checkNotNull(annotationClass);
        AnnotationDescriptor annotationDescriptorMo1454findAnnotation = annotationClass.getAnnotations().mo1454findAnnotation(AnnotationQualifiersFqNamesKt.getTYPE_QUALIFIER_DEFAULT_FQNAME());
        Intrinsics.checkNotNull(annotationDescriptorMo1454findAnnotation);
        Map<Name, ConstantValue<?>> allValueArguments = annotationDescriptorMo1454findAnnotation.getAllValueArguments();
        Collection destination$iv$iv = new ArrayList();
        for (Map.Entry<Name, ConstantValue<?>> entry : allValueArguments.entrySet()) {
            Name parameter = entry.getKey();
            Iterable list$iv$iv = Intrinsics.areEqual(parameter, JvmAnnotationNames.DEFAULT_ANNOTATION_MEMBER_NAME) ? mapJavaConstantToQualifierApplicabilityTypes(entry.getValue()) : CollectionsKt.emptyList();
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        Iterable $this$fold$iv = (List) destination$iv$iv;
        int accumulator$iv = 0;
        for (Object element$iv2 : $this$fold$iv) {
            AnnotationQualifierApplicabilityType applicabilityType = (AnnotationQualifierApplicabilityType) element$iv2;
            int acc = accumulator$iv;
            accumulator$iv = acc | (1 << applicabilityType.ordinal());
        }
        int initial$iv = accumulator$iv;
        Iterable $this$firstOrNull$iv = typeQualifierDefaultAnnotatedClass.getAnnotations();
        Iterator<AnnotationDescriptor> it = $this$firstOrNull$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
            AnnotationDescriptor it2 = (AnnotationDescriptor) element$iv;
            if (resolveTypeQualifierAnnotation(it2) != null) {
                break;
            }
        }
        AnnotationDescriptor typeQualifier = (AnnotationDescriptor) element$iv;
        if (typeQualifier == null) {
            return null;
        }
        return new TypeQualifierWithApplicability(typeQualifier, initial$iv);
    }

    public final TypeQualifierWithApplicability resolveAnnotation(AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkNotNullParameter(annotationDescriptor, "annotationDescriptor");
        ClassDescriptor annotatedClass = DescriptorUtilsKt.getAnnotationClass(annotationDescriptor);
        if (annotatedClass == null) {
            return null;
        }
        Annotations annotations = annotatedClass.getAnnotations();
        FqName TARGET_ANNOTATION = JvmAnnotationNames.TARGET_ANNOTATION;
        Intrinsics.checkNotNullExpressionValue(TARGET_ANNOTATION, "TARGET_ANNOTATION");
        AnnotationDescriptor target = annotations.mo1454findAnnotation(TARGET_ANNOTATION);
        if (target == null) {
            return null;
        }
        Map<Name, ConstantValue<?>> allValueArguments = target.getAllValueArguments();
        Collection destination$iv$iv = new ArrayList();
        Iterator<Map.Entry<Name, ConstantValue<?>>> it = allValueArguments.entrySet().iterator();
        while (it.hasNext()) {
            Iterable list$iv$iv = mapKotlinConstantToQualifierApplicabilityTypes(it.next().getValue());
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        Iterable $this$fold$iv = (List) destination$iv$iv;
        int accumulator$iv = 0;
        for (Object element$iv : $this$fold$iv) {
            AnnotationQualifierApplicabilityType applicabilityType = (AnnotationQualifierApplicabilityType) element$iv;
            int acc = accumulator$iv;
            accumulator$iv = acc | (1 << applicabilityType.ordinal());
        }
        int initial$iv = accumulator$iv;
        return new TypeQualifierWithApplicability(annotationDescriptor, initial$iv);
    }

    public final ReportLevel resolveJsr305AnnotationState(AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkNotNullParameter(annotationDescriptor, "annotationDescriptor");
        ReportLevel it = resolveJsr305CustomState(annotationDescriptor);
        if (it != null) {
            return it;
        }
        return this.javaTypeEnhancementState.getJsr305().getGlobalLevel();
    }

    public final ReportLevel resolveJsr305CustomState(AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkNotNullParameter(annotationDescriptor, "annotationDescriptor");
        ReportLevel it = this.javaTypeEnhancementState.getJsr305().getUserDefinedLevelForSpecificAnnotation().get(annotationDescriptor.getFqName());
        if (it != null) {
            return it;
        }
        ClassDescriptor annotationClass = DescriptorUtilsKt.getAnnotationClass(annotationDescriptor);
        if (annotationClass == null) {
            return null;
        }
        return migrationAnnotationStatus(annotationClass);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final ReportLevel migrationAnnotationStatus(ClassDescriptor $this$migrationAnnotationStatus) {
        AnnotationDescriptor annotationDescriptorMo1454findAnnotation = $this$migrationAnnotationStatus.getAnnotations().mo1454findAnnotation(AnnotationQualifiersFqNamesKt.getMIGRATION_ANNOTATION_FQNAME());
        ConstantValue<?> constantValueFirstArgument = annotationDescriptorMo1454findAnnotation == null ? null : DescriptorUtilsKt.firstArgument(annotationDescriptorMo1454findAnnotation);
        EnumValue enumValue = constantValueFirstArgument instanceof EnumValue ? (EnumValue) constantValueFirstArgument : null;
        if (enumValue == null) {
            return null;
        }
        ReportLevel it = this.javaTypeEnhancementState.getJsr305().getMigrationLevel();
        if (it != null) {
            return it;
        }
        String strAsString = enumValue.getEnumEntryName().asString();
        switch (strAsString.hashCode()) {
            case -2137067054:
                if (strAsString.equals("IGNORE")) {
                    return ReportLevel.IGNORE;
                }
                return null;
            case -1838656823:
                if (strAsString.equals("STRICT")) {
                    return ReportLevel.STRICT;
                }
                return null;
            case 2656902:
                if (strAsString.equals("WARN")) {
                    return ReportLevel.WARN;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> toKotlinTargetNames(String $this$toKotlinTargetNames) {
        Iterable $this$map$iv = JavaAnnotationTargetMapper.INSTANCE.mapJavaTargetArgumentByName($this$toKotlinTargetNames);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            KotlinTarget it = (KotlinTarget) item$iv$iv;
            destination$iv$iv.add(it.name());
        }
        return (List) destination$iv$iv;
    }

    private final List<AnnotationQualifierApplicabilityType> mapConstantToQualifierApplicabilityTypes(ConstantValue<?> constantValue, Function2<? super EnumValue, ? super AnnotationQualifierApplicabilityType, Boolean> function2) {
        AnnotationQualifierApplicabilityType it;
        if (!(constantValue instanceof ArrayValue)) {
            if (!(constantValue instanceof EnumValue)) {
                return CollectionsKt.emptyList();
            }
            AnnotationQualifierApplicabilityType[] annotationQualifierApplicabilityTypeArrValues = AnnotationQualifierApplicabilityType.values();
            int length = annotationQualifierApplicabilityTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    it = null;
                    break;
                }
                it = annotationQualifierApplicabilityTypeArrValues[i];
                i++;
                if (function2.invoke(constantValue, it).booleanValue()) {
                    break;
                }
            }
            return CollectionsKt.listOfNotNull(it);
        }
        Iterable $this$flatMap$iv = ((ArrayValue) constantValue).getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$flatMap$iv) {
            Iterable list$iv$iv = mapConstantToQualifierApplicabilityTypes((ConstantValue) element$iv$iv, function2);
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        return (List) destination$iv$iv;
    }

    private final List<AnnotationQualifierApplicabilityType> mapJavaConstantToQualifierApplicabilityTypes(ConstantValue<?> constantValue) {
        return mapConstantToQualifierApplicabilityTypes(constantValue, new Function2<EnumValue, AnnotationQualifierApplicabilityType, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver.mapJavaConstantToQualifierApplicabilityTypes.1
            @Override // kotlin.jvm.functions.Function2
            public final Boolean invoke(EnumValue mapConstantToQualifierApplicabilityTypes, AnnotationQualifierApplicabilityType it) {
                Intrinsics.checkNotNullParameter(mapConstantToQualifierApplicabilityTypes, "$this$mapConstantToQualifierApplicabilityTypes");
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(Intrinsics.areEqual(mapConstantToQualifierApplicabilityTypes.getEnumEntryName().getIdentifier(), it.getJavaTarget()));
            }
        });
    }

    private final List<AnnotationQualifierApplicabilityType> mapKotlinConstantToQualifierApplicabilityTypes(ConstantValue<?> constantValue) {
        return mapConstantToQualifierApplicabilityTypes(constantValue, new Function2<EnumValue, AnnotationQualifierApplicabilityType, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver.mapKotlinConstantToQualifierApplicabilityTypes.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Boolean invoke(EnumValue mapConstantToQualifierApplicabilityTypes, AnnotationQualifierApplicabilityType it) {
                Intrinsics.checkNotNullParameter(mapConstantToQualifierApplicabilityTypes, "$this$mapConstantToQualifierApplicabilityTypes");
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(AnnotationTypeQualifierResolver.this.toKotlinTargetNames(it.getJavaTarget()).contains(mapConstantToQualifierApplicabilityTypes.getEnumEntryName().getIdentifier()));
            }
        });
    }
}
