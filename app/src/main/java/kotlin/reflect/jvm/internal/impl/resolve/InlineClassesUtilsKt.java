package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: compiled from: inlineClassesUtils.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class InlineClassesUtilsKt {
    private static final FqName JVM_INLINE_ANNOTATION_FQ_NAME = new FqName("kotlin.jvm.JvmInline");

    public static final boolean isInlineClass(DeclarationDescriptor $this$isInlineClass) {
        Intrinsics.checkNotNullParameter($this$isInlineClass, "<this>");
        return ($this$isInlineClass instanceof ClassDescriptor) && (((ClassDescriptor) $this$isInlineClass).isInline() || ((ClassDescriptor) $this$isInlineClass).isValue());
    }

    public static final KotlinType unsubstitutedUnderlyingType(KotlinType $this$unsubstitutedUnderlyingType) {
        InlineClassRepresentation<SimpleType> inlineClassRepresentation;
        Intrinsics.checkNotNullParameter($this$unsubstitutedUnderlyingType, "<this>");
        Object $this$safeAs$iv = $this$unsubstitutedUnderlyingType.getConstructor().mo1460getDeclarationDescriptor();
        SimpleType simpleType = null;
        ClassDescriptor classDescriptor = (ClassDescriptor) (!($this$safeAs$iv instanceof ClassDescriptor) ? null : $this$safeAs$iv);
        if (classDescriptor != null && (inlineClassRepresentation = classDescriptor.getInlineClassRepresentation()) != null) {
            simpleType = (SimpleType) inlineClassRepresentation.getUnderlyingType();
        }
        return simpleType;
    }

    public static final boolean isInlineClassType(KotlinType $this$isInlineClassType) {
        Intrinsics.checkNotNullParameter($this$isInlineClassType, "<this>");
        ClassifierDescriptor classifierDescriptorMo1460getDeclarationDescriptor = $this$isInlineClassType.getConstructor().mo1460getDeclarationDescriptor();
        if (classifierDescriptorMo1460getDeclarationDescriptor == null) {
            return false;
        }
        return isInlineClass(classifierDescriptorMo1460getDeclarationDescriptor);
    }

    public static final KotlinType substitutedUnderlyingType(KotlinType $this$substitutedUnderlyingType) {
        Intrinsics.checkNotNullParameter($this$substitutedUnderlyingType, "<this>");
        KotlinType it = unsubstitutedUnderlyingType($this$substitutedUnderlyingType);
        if (it == null) {
            return null;
        }
        return TypeSubstitutor.create($this$substitutedUnderlyingType).substitute(it, Variance.INVARIANT);
    }

    public static final boolean isGetterOfUnderlyingPropertyOfInlineClass(CallableDescriptor $this$isGetterOfUnderlyingPropertyOfInlineClass) {
        Intrinsics.checkNotNullParameter($this$isGetterOfUnderlyingPropertyOfInlineClass, "<this>");
        if ($this$isGetterOfUnderlyingPropertyOfInlineClass instanceof PropertyGetterDescriptor) {
            PropertyDescriptor correspondingProperty = ((PropertyGetterDescriptor) $this$isGetterOfUnderlyingPropertyOfInlineClass).getCorrespondingProperty();
            Intrinsics.checkNotNullExpressionValue(correspondingProperty, "correspondingProperty");
            if (isUnderlyingPropertyOfInlineClass(correspondingProperty)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean isUnderlyingPropertyOfInlineClass(VariableDescriptor $this$isUnderlyingPropertyOfInlineClass) {
        InlineClassRepresentation<SimpleType> inlineClassRepresentation;
        Intrinsics.checkNotNullParameter($this$isUnderlyingPropertyOfInlineClass, "<this>");
        if ($this$isUnderlyingPropertyOfInlineClass.getExtensionReceiverParameter() == null) {
            DeclarationDescriptor containingDeclaration = $this$isUnderlyingPropertyOfInlineClass.getContainingDeclaration();
            Name underlyingPropertyName = null;
            ClassDescriptor classDescriptor = containingDeclaration instanceof ClassDescriptor ? (ClassDescriptor) containingDeclaration : null;
            if (classDescriptor != null && (inlineClassRepresentation = classDescriptor.getInlineClassRepresentation()) != null) {
                underlyingPropertyName = inlineClassRepresentation.getUnderlyingPropertyName();
            }
            if (Intrinsics.areEqual(underlyingPropertyName, $this$isUnderlyingPropertyOfInlineClass.getName())) {
                return true;
            }
        }
        return false;
    }
}
