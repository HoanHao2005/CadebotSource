package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaClassFinder.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class ReflectJavaClassFinderKt {
    public static final Class<?> tryLoadClass(ClassLoader $this$tryLoadClass, String fqName) {
        Intrinsics.checkNotNullParameter($this$tryLoadClass, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        try {
            return Class.forName(fqName, false, $this$tryLoadClass);
        } catch (ClassNotFoundException e) {
            return null;
        }
    }
}
