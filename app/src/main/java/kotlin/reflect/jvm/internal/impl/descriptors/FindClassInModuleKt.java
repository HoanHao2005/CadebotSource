package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ResolutionAnchorProviderKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: findClassInModule.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class FindClassInModuleKt {
    public static final ClassifierDescriptor findClassifierAcrossModuleDependencies(ModuleDescriptor $this$findClassifierAcrossModuleDependencies, ClassId classId) {
        ClassifierDescriptor result;
        Intrinsics.checkNotNullParameter($this$findClassifierAcrossModuleDependencies, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        ModuleDescriptor anchor$iv = ResolutionAnchorProviderKt.getResolutionAnchorIfAny($this$findClassifierAcrossModuleDependencies);
        if (anchor$iv == null) {
            FqName packageFqName = classId.getPackageFqName();
            Intrinsics.checkNotNullExpressionValue(packageFqName, "classId.packageFqName");
            PackageViewDescriptor packageViewDescriptor = $this$findClassifierAcrossModuleDependencies.getPackage(packageFqName);
            List<Name> listPathSegments = classId.getRelativeClassName().pathSegments();
            Intrinsics.checkNotNullExpressionValue(listPathSegments, "classId.relativeClassName.pathSegments()");
            MemberScope memberScope = packageViewDescriptor.getMemberScope();
            Object objFirst = CollectionsKt.first((List<? extends Object>) listPathSegments);
            Intrinsics.checkNotNullExpressionValue(objFirst, "segments.first()");
            ClassifierDescriptor topLevelClass = memberScope.mo1462getContributedClassifier((Name) objFirst, NoLookupLocation.FROM_DESERIALIZATION);
            if (topLevelClass == null) {
                return null;
            }
            ClassifierDescriptor result2 = topLevelClass;
            for (Name name : listPathSegments.subList(1, listPathSegments.size())) {
                if (!(result2 instanceof ClassDescriptor)) {
                    return null;
                }
                MemberScope unsubstitutedInnerClassesScope = ((ClassDescriptor) result2).getUnsubstitutedInnerClassesScope();
                Intrinsics.checkNotNullExpressionValue(name, "name");
                ClassifierDescriptor contributedClassifier = unsubstitutedInnerClassesScope.mo1462getContributedClassifier(name, NoLookupLocation.FROM_DESERIALIZATION);
                ClassifierDescriptor classifierDescriptor = contributedClassifier instanceof ClassDescriptor ? (ClassDescriptor) contributedClassifier : null;
                if (classifierDescriptor == null) {
                    return null;
                }
                ClassifierDescriptor result3 = classifierDescriptor;
                result2 = result3;
            }
            return result2;
        }
        FqName packageFqName2 = classId.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName2, "classId.packageFqName");
        PackageViewDescriptor packageViewDescriptor2 = anchor$iv.getPackage(packageFqName2);
        List<Name> listPathSegments2 = classId.getRelativeClassName().pathSegments();
        Intrinsics.checkNotNullExpressionValue(listPathSegments2, "classId.relativeClassName.pathSegments()");
        MemberScope memberScope2 = packageViewDescriptor2.getMemberScope();
        Object objFirst2 = CollectionsKt.first((List<? extends Object>) listPathSegments2);
        Intrinsics.checkNotNullExpressionValue(objFirst2, "segments.first()");
        ClassifierDescriptor topLevelClass2 = memberScope2.mo1462getContributedClassifier((Name) objFirst2, NoLookupLocation.FROM_DESERIALIZATION);
        if (topLevelClass2 != null) {
            result = topLevelClass2;
            Iterator<Name> it = listPathSegments2.subList(1, listPathSegments2.size()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Name name2 = it.next();
                Iterator<Name> it2 = it;
                if (!(result instanceof ClassDescriptor)) {
                    result = null;
                    break;
                }
                MemberScope unsubstitutedInnerClassesScope2 = ((ClassDescriptor) result).getUnsubstitutedInnerClassesScope();
                Intrinsics.checkNotNullExpressionValue(name2, "name");
                ClassifierDescriptor contributedClassifier2 = unsubstitutedInnerClassesScope2.mo1462getContributedClassifier(name2, NoLookupLocation.FROM_DESERIALIZATION);
                ClassifierDescriptor classifierDescriptor2 = contributedClassifier2 instanceof ClassDescriptor ? (ClassDescriptor) contributedClassifier2 : null;
                if (classifierDescriptor2 == null) {
                    result = null;
                    break;
                }
                ClassifierDescriptor result4 = classifierDescriptor2;
                result = result4;
                it = it2;
            }
        } else {
            result = null;
        }
        if (result != null) {
            return result;
        }
        FqName packageFqName3 = classId.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName3, "classId.packageFqName");
        PackageViewDescriptor packageViewDescriptor3 = $this$findClassifierAcrossModuleDependencies.getPackage(packageFqName3);
        List<Name> listPathSegments3 = classId.getRelativeClassName().pathSegments();
        Intrinsics.checkNotNullExpressionValue(listPathSegments3, "classId.relativeClassName.pathSegments()");
        MemberScope memberScope3 = packageViewDescriptor3.getMemberScope();
        Object objFirst3 = CollectionsKt.first((List<? extends Object>) listPathSegments3);
        Intrinsics.checkNotNullExpressionValue(objFirst3, "segments.first()");
        ClassifierDescriptor topLevelClass3 = memberScope3.mo1462getContributedClassifier((Name) objFirst3, NoLookupLocation.FROM_DESERIALIZATION);
        if (topLevelClass3 == null) {
            return null;
        }
        ClassifierDescriptor result5 = topLevelClass3;
        for (Name name3 : listPathSegments3.subList(1, listPathSegments3.size())) {
            if (!(result5 instanceof ClassDescriptor)) {
                return null;
            }
            MemberScope unsubstitutedInnerClassesScope3 = ((ClassDescriptor) result5).getUnsubstitutedInnerClassesScope();
            Intrinsics.checkNotNullExpressionValue(name3, "name");
            ClassifierDescriptor contributedClassifier3 = unsubstitutedInnerClassesScope3.mo1462getContributedClassifier(name3, NoLookupLocation.FROM_DESERIALIZATION);
            ClassifierDescriptor classifierDescriptor3 = contributedClassifier3 instanceof ClassDescriptor ? (ClassDescriptor) contributedClassifier3 : null;
            if (classifierDescriptor3 == null) {
                return null;
            }
            ClassifierDescriptor result6 = classifierDescriptor3;
            result5 = result6;
        }
        return result5;
    }

    public static final ClassDescriptor findClassAcrossModuleDependencies(ModuleDescriptor $this$findClassAcrossModuleDependencies, ClassId classId) {
        Intrinsics.checkNotNullParameter($this$findClassAcrossModuleDependencies, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        ClassifierDescriptor classifierDescriptorFindClassifierAcrossModuleDependencies = findClassifierAcrossModuleDependencies($this$findClassAcrossModuleDependencies, classId);
        if (classifierDescriptorFindClassifierAcrossModuleDependencies instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorFindClassifierAcrossModuleDependencies;
        }
        return null;
    }

    public static final ClassDescriptor findNonGenericClassAcrossDependencies(ModuleDescriptor $this$findNonGenericClassAcrossDependencies, ClassId classId, NotFoundClasses notFoundClasses) {
        Intrinsics.checkNotNullParameter($this$findNonGenericClassAcrossDependencies, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        ClassDescriptor existingClass = findClassAcrossModuleDependencies($this$findNonGenericClassAcrossDependencies, classId);
        return existingClass != null ? existingClass : notFoundClasses.getClass(classId, SequencesKt.toList(SequencesKt.map(SequencesKt.generateSequence(classId, FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount$1.INSTANCE), new Function1<ClassId, Integer>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount$2
            @Override // kotlin.jvm.functions.Function1
            public final Integer invoke(ClassId it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return 0;
            }
        })));
    }

    public static final TypeAliasDescriptor findTypeAliasAcrossModuleDependencies(ModuleDescriptor $this$findTypeAliasAcrossModuleDependencies, ClassId classId) {
        Intrinsics.checkNotNullParameter($this$findTypeAliasAcrossModuleDependencies, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        ClassifierDescriptor classifierDescriptorFindClassifierAcrossModuleDependencies = findClassifierAcrossModuleDependencies($this$findTypeAliasAcrossModuleDependencies, classId);
        if (classifierDescriptorFindClassifierAcrossModuleDependencies instanceof TypeAliasDescriptor) {
            return (TypeAliasDescriptor) classifierDescriptorFindClassifierAcrossModuleDependencies;
        }
        return null;
    }
}
