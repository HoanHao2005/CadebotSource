package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;

/* JADX INFO: compiled from: SealedClassInheritorsProvider.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class CliSealedClassInheritorsProvider extends SealedClassInheritorsProvider {
    public static final CliSealedClassInheritorsProvider INSTANCE = new CliSealedClassInheritorsProvider();

    private CliSealedClassInheritorsProvider() {
    }

    public Collection<ClassDescriptor> computeSealedSubclasses(ClassDescriptor sealedClass, boolean allowSealedInheritorsInDifferentFilesOfSamePackage) {
        Object element$iv;
        DeclarationDescriptor container;
        Intrinsics.checkNotNullParameter(sealedClass, "sealedClass");
        if (sealedClass.getModality() != Modality.SEALED) {
            return CollectionsKt.emptyList();
        }
        LinkedHashSet result = new LinkedHashSet();
        if (!allowSealedInheritorsInDifferentFilesOfSamePackage) {
            container = sealedClass.getContainingDeclaration();
        } else {
            Iterator<DeclarationDescriptor> it = DescriptorUtilsKt.getParents(sealedClass).iterator();
            while (true) {
                if (it.hasNext()) {
                    element$iv = it.next();
                    DeclarationDescriptor it2 = (DeclarationDescriptor) element$iv;
                    if (it2 instanceof PackageFragmentDescriptor) {
                        break;
                    }
                } else {
                    element$iv = null;
                    break;
                }
            }
            container = (DeclarationDescriptor) element$iv;
        }
        if (container instanceof PackageFragmentDescriptor) {
            computeSealedSubclasses$collectSubclasses(sealedClass, result, ((PackageFragmentDescriptor) container).getMemberScope(), allowSealedInheritorsInDifferentFilesOfSamePackage);
        }
        MemberScope unsubstitutedInnerClassesScope = sealedClass.getUnsubstitutedInnerClassesScope();
        Intrinsics.checkNotNullExpressionValue(unsubstitutedInnerClassesScope, "sealedClass.unsubstitutedInnerClassesScope");
        computeSealedSubclasses$collectSubclasses(sealedClass, result, unsubstitutedInnerClassesScope, true);
        return result;
    }

    private static final void computeSealedSubclasses$collectSubclasses(ClassDescriptor $sealedClass, LinkedHashSet<ClassDescriptor> linkedHashSet, MemberScope scope, boolean collectNested) {
        ClassDescriptor classDescriptor;
        for (DeclarationDescriptor descriptor : ResolutionScope.DefaultImpls.getContributedDescriptors$default(scope, DescriptorKindFilter.CLASSIFIERS, null, 2, null)) {
            if (descriptor instanceof ClassDescriptor) {
                if (((ClassDescriptor) descriptor).isExpect()) {
                    Name name = ((ClassDescriptor) descriptor).getName();
                    Intrinsics.checkNotNullExpressionValue(name, "descriptor.name");
                    ClassifierDescriptor actualDescriptor = scope.mo1462getContributedClassifier(name, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
                    if (actualDescriptor instanceof ClassDescriptor) {
                        classDescriptor = (ClassDescriptor) actualDescriptor;
                    } else {
                        classDescriptor = actualDescriptor instanceof TypeAliasDescriptor ? ((TypeAliasDescriptor) actualDescriptor).getClassDescriptor() : null;
                    }
                } else {
                    classDescriptor = (ClassDescriptor) descriptor;
                }
                if (classDescriptor != null) {
                    ClassDescriptor refinedDescriptor = classDescriptor;
                    if (DescriptorUtils.isDirectSubclass(refinedDescriptor, $sealedClass)) {
                        linkedHashSet.add(refinedDescriptor);
                    }
                    if (collectNested) {
                        MemberScope unsubstitutedInnerClassesScope = refinedDescriptor.getUnsubstitutedInnerClassesScope();
                        Intrinsics.checkNotNullExpressionValue(unsubstitutedInnerClassesScope, "refinedDescriptor.unsubstitutedInnerClassesScope");
                        computeSealedSubclasses$collectSubclasses($sealedClass, linkedHashSet, unsubstitutedInnerClassesScope, collectNested);
                    }
                }
            }
        }
    }
}
