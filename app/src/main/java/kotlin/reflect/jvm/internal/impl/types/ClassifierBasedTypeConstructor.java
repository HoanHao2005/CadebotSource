package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;

/* JADX INFO: compiled from: ClassifierBasedTypeConstructor.kt */
/* JADX INFO: loaded from: classes15.dex */
public abstract class ClassifierBasedTypeConstructor implements TypeConstructor {
    private int hashCode;

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: getDeclarationDescriptor */
    public abstract ClassifierDescriptor mo1460getDeclarationDescriptor();

    protected abstract boolean isSameClassifier(ClassifierDescriptor classifierDescriptor);

    public int hashCode() {
        int computedHashCode;
        int cachedHashCode = this.hashCode;
        if (cachedHashCode != 0) {
            return cachedHashCode;
        }
        ClassifierDescriptor descriptor = mo1460getDeclarationDescriptor();
        if (hasMeaningfulFqName(descriptor)) {
            computedHashCode = DescriptorUtils.getFqName(descriptor).hashCode();
        } else {
            computedHashCode = System.identityHashCode(this);
        }
        int it = computedHashCode;
        this.hashCode = it;
        return computedHashCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeConstructor) || other.hashCode() != hashCode() || ((TypeConstructor) other).getParameters().size() != getParameters().size()) {
            return false;
        }
        ClassifierDescriptor myDescriptor = mo1460getDeclarationDescriptor();
        ClassifierDescriptor otherDescriptor = ((TypeConstructor) other).mo1460getDeclarationDescriptor();
        if (otherDescriptor != null && hasMeaningfulFqName(myDescriptor) && hasMeaningfulFqName(otherDescriptor)) {
            return isSameClassifier(otherDescriptor);
        }
        return false;
    }

    protected final boolean areFqNamesEqual(ClassifierDescriptor first, ClassifierDescriptor second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (!Intrinsics.areEqual(first.getName(), second.getName())) {
            return false;
        }
        DeclarationDescriptor a = first.getContainingDeclaration();
        for (DeclarationDescriptor b = second.getContainingDeclaration(); a != null && b != null; b = b.getContainingDeclaration()) {
            if (a instanceof ModuleDescriptor) {
                return b instanceof ModuleDescriptor;
            }
            if (b instanceof ModuleDescriptor) {
                return false;
            }
            if (a instanceof PackageFragmentDescriptor) {
                return (b instanceof PackageFragmentDescriptor) && Intrinsics.areEqual(((PackageFragmentDescriptor) a).getFqName(), ((PackageFragmentDescriptor) b).getFqName());
            }
            if ((b instanceof PackageFragmentDescriptor) || !Intrinsics.areEqual(a.getName(), b.getName())) {
                return false;
            }
            a = a.getContainingDeclaration();
        }
        return true;
    }

    private final boolean hasMeaningfulFqName(ClassifierDescriptor descriptor) {
        return (ErrorUtils.isError(descriptor) || DescriptorUtils.isLocal(descriptor)) ? false : true;
    }
}
