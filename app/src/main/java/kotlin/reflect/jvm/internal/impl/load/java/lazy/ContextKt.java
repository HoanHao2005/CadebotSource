package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassOrPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultQualifiers;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.load.java.ReportLevel;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;

/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class ContextKt {
    public static final LazyJavaResolverContext child(LazyJavaResolverContext $this$child, TypeParameterResolver typeParameterResolver) {
        Intrinsics.checkNotNullParameter($this$child, "<this>");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        return new LazyJavaResolverContext($this$child.getComponents(), typeParameterResolver, $this$child.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
    }

    public static final JavaTypeQualifiersByElementType computeNewDefaultTypeQualifiers(LazyJavaResolverContext $this$computeNewDefaultTypeQualifiers, Annotations additionalAnnotations) {
        EnumMap p0;
        Intrinsics.checkNotNullParameter($this$computeNewDefaultTypeQualifiers, "<this>");
        Intrinsics.checkNotNullParameter(additionalAnnotations, "additionalAnnotations");
        if ($this$computeNewDefaultTypeQualifiers.getComponents().getJavaTypeEnhancementState().getDisabledDefaultAnnotations()) {
            return $this$computeNewDefaultTypeQualifiers.getDefaultTypeQualifiers();
        }
        Annotations $this$mapNotNull$iv = additionalAnnotations;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            AnnotationDescriptor p02 = (AnnotationDescriptor) element$iv$iv$iv;
            JavaDefaultQualifiers javaDefaultQualifiersExtractDefaultNullabilityQualifier = extractDefaultNullabilityQualifier($this$computeNewDefaultTypeQualifiers, p02);
            if (javaDefaultQualifiersExtractDefaultNullabilityQualifier != null) {
                destination$iv$iv.add(javaDefaultQualifiersExtractDefaultNullabilityQualifier);
            }
        }
        List<JavaDefaultQualifiers> defaultQualifiers = (List) destination$iv$iv;
        if (defaultQualifiers.isEmpty()) {
            return $this$computeNewDefaultTypeQualifiers.getDefaultTypeQualifiers();
        }
        JavaTypeQualifiersByElementType defaultTypeQualifiers = $this$computeNewDefaultTypeQualifiers.getDefaultTypeQualifiers();
        if (defaultTypeQualifiers != null) {
            p0 = new EnumMap((EnumMap) defaultTypeQualifiers.getDefaultQualifiers());
        } else {
            p0 = new EnumMap(AnnotationQualifierApplicabilityType.class);
        }
        boolean wasUpdate = false;
        for (JavaDefaultQualifiers qualifier : defaultQualifiers) {
            for (AnnotationQualifierApplicabilityType applicabilityType : qualifier.getQualifierApplicabilityTypes()) {
                p0.put(applicabilityType, qualifier);
                wasUpdate = true;
            }
        }
        return !wasUpdate ? $this$computeNewDefaultTypeQualifiers.getDefaultTypeQualifiers() : new JavaTypeQualifiersByElementType(p0);
    }

    private static final JavaDefaultQualifiers extractDefaultNullabilityQualifier(LazyJavaResolverContext $this$extractDefaultNullabilityQualifier, AnnotationDescriptor annotationDescriptor) {
        AnnotationTypeQualifierResolver typeQualifierResolver = $this$extractDefaultNullabilityQualifier.getComponents().getAnnotationTypeQualifierResolver();
        JavaDefaultQualifiers it = typeQualifierResolver.resolveQualifierBuiltInDefaultAnnotation(annotationDescriptor);
        if (it != null) {
            return it;
        }
        AnnotationTypeQualifierResolver.TypeQualifierWithApplicability typeQualifierWithApplicabilityResolveTypeQualifierDefaultAnnotation = typeQualifierResolver.resolveTypeQualifierDefaultAnnotation(annotationDescriptor);
        if (typeQualifierWithApplicabilityResolveTypeQualifierDefaultAnnotation == null) {
            return null;
        }
        AnnotationDescriptor typeQualifier = typeQualifierWithApplicabilityResolveTypeQualifierDefaultAnnotation.component1();
        List<AnnotationQualifierApplicabilityType> listComponent2 = typeQualifierWithApplicabilityResolveTypeQualifierDefaultAnnotation.component2();
        ReportLevel jsr305State = typeQualifierResolver.resolveJsr305CustomState(annotationDescriptor);
        if (jsr305State == null) {
            jsr305State = typeQualifierResolver.resolveJsr305AnnotationState(typeQualifier);
        }
        if (jsr305State.isIgnore()) {
            return null;
        }
        boolean areImprovementsInStrictMode = $this$extractDefaultNullabilityQualifier.getComponents().getSettings().getTypeEnhancementImprovementsInStrictMode();
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusExtractNullability = $this$extractDefaultNullabilityQualifier.getComponents().getSignatureEnhancement().extractNullability(typeQualifier, areImprovementsInStrictMode, false);
        if (nullabilityQualifierWithMigrationStatusExtractNullability == null) {
            return null;
        }
        NullabilityQualifierWithMigrationStatus nullabilityQualifier = NullabilityQualifierWithMigrationStatus.copy$default(nullabilityQualifierWithMigrationStatusExtractNullability, null, jsr305State.isWarning(), 1, null);
        return new JavaDefaultQualifiers(nullabilityQualifier, listComponent2, false, 4, null);
    }

    public static final LazyJavaResolverContext replaceComponents(LazyJavaResolverContext $this$replaceComponents, JavaResolverComponents components) {
        Intrinsics.checkNotNullParameter($this$replaceComponents, "<this>");
        Intrinsics.checkNotNullParameter(components, "components");
        return new LazyJavaResolverContext(components, $this$replaceComponents.getTypeParameterResolver(), $this$replaceComponents.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
    }

    private static final LazyJavaResolverContext child(LazyJavaResolverContext $this$child, DeclarationDescriptor containingDeclaration, JavaTypeParameterListOwner typeParameterOwner, int typeParametersIndexOffset, Lazy<JavaTypeQualifiersByElementType> lazy) {
        LazyJavaTypeParameterResolver lazyJavaTypeParameterResolver;
        JavaResolverComponents components = $this$child.getComponents();
        if (typeParameterOwner != null) {
            lazyJavaTypeParameterResolver = new LazyJavaTypeParameterResolver($this$child, containingDeclaration, typeParameterOwner, typeParametersIndexOffset);
        } else {
            lazyJavaTypeParameterResolver = $this$child.getTypeParameterResolver();
        }
        return new LazyJavaResolverContext(components, lazyJavaTypeParameterResolver, lazy);
    }

    public static /* synthetic */ LazyJavaResolverContext childForMethod$default(LazyJavaResolverContext lazyJavaResolverContext, DeclarationDescriptor declarationDescriptor, JavaTypeParameterListOwner javaTypeParameterListOwner, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return childForMethod(lazyJavaResolverContext, declarationDescriptor, javaTypeParameterListOwner, i);
    }

    public static final LazyJavaResolverContext childForMethod(LazyJavaResolverContext $this$childForMethod, DeclarationDescriptor containingDeclaration, JavaTypeParameterListOwner typeParameterOwner, int typeParametersIndexOffset) {
        Intrinsics.checkNotNullParameter($this$childForMethod, "<this>");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(typeParameterOwner, "typeParameterOwner");
        return child($this$childForMethod, containingDeclaration, typeParameterOwner, typeParametersIndexOffset, $this$childForMethod.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
    }

    public static /* synthetic */ LazyJavaResolverContext childForClassOrPackage$default(LazyJavaResolverContext lazyJavaResolverContext, ClassOrPackageFragmentDescriptor classOrPackageFragmentDescriptor, JavaTypeParameterListOwner javaTypeParameterListOwner, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            javaTypeParameterListOwner = null;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return childForClassOrPackage(lazyJavaResolverContext, classOrPackageFragmentDescriptor, javaTypeParameterListOwner, i);
    }

    public static final LazyJavaResolverContext childForClassOrPackage(final LazyJavaResolverContext $this$childForClassOrPackage, final ClassOrPackageFragmentDescriptor containingDeclaration, JavaTypeParameterListOwner typeParameterOwner, int typeParametersIndexOffset) {
        Intrinsics.checkNotNullParameter($this$childForClassOrPackage, "<this>");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        return child($this$childForClassOrPackage, containingDeclaration, typeParameterOwner, typeParametersIndexOffset, LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<JavaTypeQualifiersByElementType>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt.childForClassOrPackage.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final JavaTypeQualifiersByElementType invoke() {
                return ContextKt.computeNewDefaultTypeQualifiers($this$childForClassOrPackage, containingDeclaration.getAnnotations());
            }
        }));
    }

    public static final LazyJavaResolverContext copyWithNewDefaultTypeQualifiers(final LazyJavaResolverContext $this$copyWithNewDefaultTypeQualifiers, final Annotations additionalAnnotations) {
        Intrinsics.checkNotNullParameter($this$copyWithNewDefaultTypeQualifiers, "<this>");
        Intrinsics.checkNotNullParameter(additionalAnnotations, "additionalAnnotations");
        return additionalAnnotations.isEmpty() ? $this$copyWithNewDefaultTypeQualifiers : new LazyJavaResolverContext($this$copyWithNewDefaultTypeQualifiers.getComponents(), $this$copyWithNewDefaultTypeQualifiers.getTypeParameterResolver(), LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<JavaTypeQualifiersByElementType>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt.copyWithNewDefaultTypeQualifiers.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final JavaTypeQualifiersByElementType invoke() {
                return ContextKt.computeNewDefaultTypeQualifiers($this$copyWithNewDefaultTypeQualifiers, additionalAnnotations);
            }
        }));
    }
}
