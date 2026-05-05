package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaConstructor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;

/* JADX INFO: compiled from: ReflectJavaConstructor.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class ReflectJavaConstructor extends ReflectJavaMember implements JavaConstructor {
    private final Constructor<?> member;

    public ReflectJavaConstructor(Constructor<?> member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.member = member;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaMember
    public Constructor<?> getMember() {
        return this.member;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaConstructor
    public List<JavaValueParameter> getValueParameters() {
        Annotation[][] realAnnotations;
        Type[] types = getMember().getGenericParameterTypes();
        Intrinsics.checkNotNullExpressionValue(types, "types");
        if (types.length == 0) {
            return CollectionsKt.emptyList();
        }
        Class<?> declaringClass = getMember().getDeclaringClass();
        Type[] realTypes = (declaringClass.getDeclaringClass() == null || Modifier.isStatic(declaringClass.getModifiers())) ? types : (Type[]) ArraysKt.copyOfRange(types, 1, types.length);
        Annotation[][] annotations = getMember().getParameterAnnotations();
        if (annotations.length < realTypes.length) {
            throw new IllegalStateException(Intrinsics.stringPlus("Illegal generic signature: ", getMember()));
        }
        if (annotations.length > realTypes.length) {
            Intrinsics.checkNotNullExpressionValue(annotations, "annotations");
            realAnnotations = (Annotation[][]) ArraysKt.copyOfRange(annotations, annotations.length - realTypes.length, annotations.length);
        } else {
            realAnnotations = annotations;
        }
        Intrinsics.checkNotNullExpressionValue(realTypes, "realTypes");
        Intrinsics.checkNotNullExpressionValue(realAnnotations, "realAnnotations");
        return getValueParameters(realTypes, realAnnotations, getMember().isVarArgs());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner
    public List<ReflectJavaTypeParameter> getTypeParameters() {
        Object[] typeParameters = getMember().getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "member.typeParameters");
        Object[] $this$map$iv = typeParameters;
        Collection destination$iv$iv = new ArrayList($this$map$iv.length);
        int length = $this$map$iv.length;
        int i = 0;
        while (i < length) {
            Object item$iv$iv = $this$map$iv[i];
            i++;
            destination$iv$iv.add(new ReflectJavaTypeParameter((TypeVariable) item$iv$iv));
        }
        return (List) destination$iv$iv;
    }
}
