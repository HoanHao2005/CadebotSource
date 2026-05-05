package kotlin.reflect.jvm.internal.impl.load.java.structure;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: compiled from: javaLoading.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class JavaLoadingKt {
    public static final boolean isObjectMethodInInterface(JavaMember $this$isObjectMethodInInterface) {
        Intrinsics.checkNotNullParameter($this$isObjectMethodInInterface, "<this>");
        return $this$isObjectMethodInInterface.getContainingClass().isInterface() && ($this$isObjectMethodInInterface instanceof JavaMethod) && isObjectMethod((JavaMethod) $this$isObjectMethodInInterface);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (r0.equals("toString") == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return r2.getValueParameters().isEmpty();
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r0.equals("hashCode") == false) goto L16;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final boolean isObjectMethod(kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod r2) {
        /*
            kotlin.reflect.jvm.internal.impl.name.Name r0 = r2.getName()
            java.lang.String r0 = r0.asString()
            int r1 = r0.hashCode()
            switch(r1) {
                case -1776922004: goto L27;
                case -1295482945: goto L19;
                case 147696667: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L39
        L10:
            java.lang.String r1 = "hashCode"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L30
            goto Lf
        L19:
            java.lang.String r1 = "equals"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto Lf
        L22:
            boolean r0 = isMethodWithOneObjectParameter(r2)
            goto L3a
        L27:
            java.lang.String r1 = "toString"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L30
            goto Lf
        L30:
            java.util.List r0 = r2.getValueParameters()
            boolean r0 = r0.isEmpty()
            goto L3a
        L39:
            r0 = 0
        L3a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.structure.JavaLoadingKt.isObjectMethod(kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod):boolean");
    }

    private static final boolean isMethodWithOneObjectParameter(JavaMethod method) {
        FqName classFqName;
        JavaValueParameter javaValueParameter = (JavaValueParameter) CollectionsKt.singleOrNull((List) method.getValueParameters());
        JavaType type = javaValueParameter == null ? null : javaValueParameter.getType();
        JavaClassifierType type2 = type instanceof JavaClassifierType ? (JavaClassifierType) type : null;
        if (type2 == null) {
            return false;
        }
        JavaClassifier classifier = type2.getClassifier();
        return (classifier instanceof JavaClass) && (classFqName = ((JavaClass) classifier).getFqName()) != null && Intrinsics.areEqual(classFqName.asString(), "java.lang.Object");
    }
}
