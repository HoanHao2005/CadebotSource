package kotlin.reflect.jvm;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KType;
import kotlin.reflect.TypesJVMKt;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KPackageImpl;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;

/* JADX INFO: compiled from: ReflectJvmMapping.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010%\u001a\u0004\u0018\u00010&*\u00020'H\u0002\"/\u0010\u0000\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00038F¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u001b\u0010\b\u001a\u0004\u0018\u00010\t*\u0006\u0012\u0002\b\u00030\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u001b\u0010\r\u001a\u0004\u0018\u00010\u000e*\u0006\u0012\u0002\b\u00030\n8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u0006\u0012\u0002\b\u00030\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u000e*\u0006\u0012\u0002\b\u00030\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u0018\u001a\u00020\u0019*\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"-\u0010\u001d\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0003\"\b\b\u0000\u0010\u0002*\u00020\u001e*\b\u0012\u0004\u0012\u0002H\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u001b\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010!\"\u001b\u0010\"\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n*\u00020\t8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"javaConstructor", "Ljava/lang/reflect/Constructor;", "T", "Lkotlin/reflect/KFunction;", "getJavaConstructor$annotations", "(Lkotlin/reflect/KFunction;)V", "getJavaConstructor", "(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Constructor;", "javaField", "Ljava/lang/reflect/Field;", "Lkotlin/reflect/KProperty;", "getJavaField", "(Lkotlin/reflect/KProperty;)Ljava/lang/reflect/Field;", "javaGetter", "Ljava/lang/reflect/Method;", "getJavaGetter", "(Lkotlin/reflect/KProperty;)Ljava/lang/reflect/Method;", "javaMethod", "getJavaMethod", "(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Method;", "javaSetter", "Lkotlin/reflect/KMutableProperty;", "getJavaSetter", "(Lkotlin/reflect/KMutableProperty;)Ljava/lang/reflect/Method;", "javaType", "Ljava/lang/reflect/Type;", "Lkotlin/reflect/KType;", "getJavaType", "(Lkotlin/reflect/KType;)Ljava/lang/reflect/Type;", "kotlinFunction", RobotConst.EMPTY_STR, "getKotlinFunction", "(Ljava/lang/reflect/Constructor;)Lkotlin/reflect/KFunction;", "(Ljava/lang/reflect/Method;)Lkotlin/reflect/KFunction;", "kotlinProperty", "getKotlinProperty", "(Ljava/lang/reflect/Field;)Lkotlin/reflect/KProperty;", "getKPackage", "Lkotlin/reflect/KDeclarationContainer;", "Ljava/lang/reflect/Member;", "kotlin-reflection"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ReflectJvmMapping {

    /* JADX INFO: compiled from: ReflectJvmMapping.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KotlinClassHeader.Kind.values().length];
            iArr[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 1;
            iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS.ordinal()] = 2;
            iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void getJavaConstructor$annotations(KFunction kFunction) {
    }

    public static final Field getJavaField(KProperty<?> kProperty) {
        Intrinsics.checkNotNullParameter(kProperty, "<this>");
        KPropertyImpl<?> kPropertyImplAsKPropertyImpl = UtilKt.asKPropertyImpl(kProperty);
        if (kPropertyImplAsKPropertyImpl == null) {
            return null;
        }
        return kPropertyImplAsKPropertyImpl.getJavaField();
    }

    public static final Method getJavaGetter(KProperty<?> kProperty) {
        Intrinsics.checkNotNullParameter(kProperty, "<this>");
        return getJavaMethod(kProperty.getGetter());
    }

    public static final Method getJavaSetter(KMutableProperty<?> kMutableProperty) {
        Intrinsics.checkNotNullParameter(kMutableProperty, "<this>");
        return getJavaMethod(kMutableProperty.getSetter());
    }

    public static final Method getJavaMethod(KFunction<?> kFunction) {
        Intrinsics.checkNotNullParameter(kFunction, "<this>");
        KCallableImpl<?> kCallableImplAsKCallableImpl = UtilKt.asKCallableImpl(kFunction);
        Member memberMo1447getMember = kCallableImplAsKCallableImpl == null ? null : kCallableImplAsKCallableImpl.getCaller().mo1447getMember();
        if (memberMo1447getMember instanceof Method) {
            return (Method) memberMo1447getMember;
        }
        return null;
    }

    public static final <T> Constructor<T> getJavaConstructor(KFunction<? extends T> kFunction) {
        Intrinsics.checkNotNullParameter(kFunction, "<this>");
        KCallableImpl<?> kCallableImplAsKCallableImpl = UtilKt.asKCallableImpl(kFunction);
        Member memberMo1447getMember = kCallableImplAsKCallableImpl == null ? null : kCallableImplAsKCallableImpl.getCaller().mo1447getMember();
        if (memberMo1447getMember instanceof Constructor) {
            return (Constructor) memberMo1447getMember;
        }
        return null;
    }

    public static final Type getJavaType(KType $this$javaType) {
        Intrinsics.checkNotNullParameter($this$javaType, "<this>");
        Type javaType = ((KTypeImpl) $this$javaType).getJavaType();
        return javaType == null ? TypesJVMKt.getJavaType($this$javaType) : javaType;
    }

    public static final KProperty<?> getKotlinProperty(Field $this$kotlinProperty) throws InvocationTargetException {
        Intrinsics.checkNotNullParameter($this$kotlinProperty, "<this>");
        Object obj = null;
        if ($this$kotlinProperty.isSynthetic()) {
            return null;
        }
        KDeclarationContainer kotlinPackage = getKPackage($this$kotlinProperty);
        if (kotlinPackage == null) {
            Class<?> declaringClass = $this$kotlinProperty.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "declaringClass");
            Iterable $this$firstOrNull$iv = KClasses.getMemberProperties(JvmClassMappingKt.getKotlinClass(declaringClass));
            Iterator it = $this$firstOrNull$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv = it.next();
                KProperty1 it2 = (KProperty1) element$iv;
                if (Intrinsics.areEqual(getJavaField(it2), $this$kotlinProperty)) {
                    obj = element$iv;
                    break;
                }
            }
            return (KProperty) obj;
        }
        Iterable $this$filterIsInstance$iv = kotlinPackage.getMembers();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof KProperty) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$firstOrNull$iv2 = (List) destination$iv$iv;
        Iterator it3 = $this$firstOrNull$iv2.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object element$iv2 = it3.next();
            KProperty it4 = (KProperty) element$iv2;
            if (Intrinsics.areEqual(getJavaField(it4), $this$kotlinProperty)) {
                obj = element$iv2;
                break;
            }
        }
        return (KProperty) obj;
    }

    private static final KDeclarationContainer getKPackage(Member member) throws InvocationTargetException {
        ReflectKotlinClass.Factory factory = ReflectKotlinClass.Factory;
        Class<?> declaringClass = member.getDeclaringClass();
        Intrinsics.checkNotNullExpressionValue(declaringClass, "declaringClass");
        ReflectKotlinClass reflectKotlinClassCreate = factory.create(declaringClass);
        String str = null;
        byte b = 0;
        KotlinClassHeader.Kind kind = reflectKotlinClassCreate == null ? null : reflectKotlinClassCreate.getClassHeader().getKind();
        switch (kind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
            case 2:
            case 3:
                Class<?> declaringClass2 = member.getDeclaringClass();
                Intrinsics.checkNotNullExpressionValue(declaringClass2, "declaringClass");
                return new KPackageImpl(declaringClass2, str, 2, b == true ? 1 : 0);
            default:
                return null;
        }
    }

    public static final KFunction<?> getKotlinFunction(Method $this$kotlinFunction) throws InvocationTargetException {
        Object element$iv;
        Intrinsics.checkNotNullParameter($this$kotlinFunction, "<this>");
        Object obj = null;
        if (Modifier.isStatic($this$kotlinFunction.getModifiers())) {
            KDeclarationContainer kotlinPackage = getKPackage($this$kotlinFunction);
            if (kotlinPackage != null) {
                Iterable $this$filterIsInstance$iv = kotlinPackage.getMembers();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterIsInstance$iv) {
                    if (element$iv$iv instanceof KFunction) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Iterable $this$firstOrNull$iv = (List) destination$iv$iv;
                Iterator it = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object element$iv2 = it.next();
                    KFunction it2 = (KFunction) element$iv2;
                    if (Intrinsics.areEqual(getJavaMethod(it2), $this$kotlinFunction)) {
                        obj = element$iv2;
                        break;
                    }
                }
                return (KFunction) obj;
            }
            Class<?> declaringClass = $this$kotlinFunction.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(declaringClass, "declaringClass");
            KClass<?> companionObject = KClasses.getCompanionObject(JvmClassMappingKt.getKotlinClass(declaringClass));
            if (companionObject != null) {
                Iterable $this$firstOrNull$iv2 = KClasses.getFunctions(companionObject);
                Iterator it3 = $this$firstOrNull$iv2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it3.next();
                    KFunction it4 = (KFunction) element$iv;
                    Method m = getJavaMethod(it4);
                    if (m != null && Intrinsics.areEqual(m.getName(), $this$kotlinFunction.getName()) && Arrays.equals(m.getParameterTypes(), $this$kotlinFunction.getParameterTypes()) && Intrinsics.areEqual(m.getReturnType(), $this$kotlinFunction.getReturnType())) {
                        break;
                    }
                }
                KFunction<?> kFunction = (KFunction) element$iv;
                if (kFunction != null) {
                    return kFunction;
                }
            }
        }
        Class<?> declaringClass2 = $this$kotlinFunction.getDeclaringClass();
        Intrinsics.checkNotNullExpressionValue(declaringClass2, "declaringClass");
        Iterable $this$firstOrNull$iv3 = KClasses.getFunctions(JvmClassMappingKt.getKotlinClass(declaringClass2));
        Iterator it5 = $this$firstOrNull$iv3.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object element$iv3 = it5.next();
            KFunction it6 = (KFunction) element$iv3;
            if (Intrinsics.areEqual(getJavaMethod(it6), $this$kotlinFunction)) {
                obj = element$iv3;
                break;
            }
        }
        return (KFunction) obj;
    }

    public static final <T> KFunction<T> getKotlinFunction(Constructor<T> constructor) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(constructor, "<this>");
        Class<T> declaringClass = constructor.getDeclaringClass();
        Intrinsics.checkNotNullExpressionValue(declaringClass, "declaringClass");
        Iterable $this$firstOrNull$iv = JvmClassMappingKt.getKotlinClass(declaringClass).getConstructors();
        Iterator<T> it = $this$firstOrNull$iv.iterator();
        while (true) {
            if (it.hasNext()) {
                element$iv = it.next();
                KFunction it2 = (KFunction) element$iv;
                if (Intrinsics.areEqual(getJavaConstructor(it2), constructor)) {
                    break;
                }
            } else {
                element$iv = null;
                break;
            }
        }
        return (KFunction) element$iv;
    }
}
