package kotlin.reflect.jvm;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.calls.Caller;

/* JADX INFO: compiled from: KCallablesJvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\",\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0002\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"value", RobotConst.EMPTY_STR, "isAccessible", "Lkotlin/reflect/KCallable;", "(Lkotlin/reflect/KCallable;)Z", "setAccessible", "(Lkotlin/reflect/KCallable;Z)V", "kotlin-reflection"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class KCallablesJvm {
    public static final boolean isAccessible(KCallable<?> kCallable) {
        Caller<?> defaultCaller;
        Intrinsics.checkNotNullParameter(kCallable, "<this>");
        if (kCallable instanceof KMutableProperty) {
            Field javaField = ReflectJvmMapping.getJavaField((KProperty) kCallable);
            if (!(javaField == null ? true : javaField.isAccessible())) {
                return false;
            }
            Method javaGetter = ReflectJvmMapping.getJavaGetter((KProperty) kCallable);
            if (!(javaGetter == null ? true : javaGetter.isAccessible())) {
                return false;
            }
            Method javaSetter = ReflectJvmMapping.getJavaSetter((KMutableProperty) kCallable);
            return javaSetter == null ? true : javaSetter.isAccessible();
        }
        if (kCallable instanceof KProperty) {
            Field javaField2 = ReflectJvmMapping.getJavaField((KProperty) kCallable);
            if (!(javaField2 == null ? true : javaField2.isAccessible())) {
                return false;
            }
            Method javaGetter2 = ReflectJvmMapping.getJavaGetter((KProperty) kCallable);
            return javaGetter2 == null ? true : javaGetter2.isAccessible();
        }
        if (kCallable instanceof KProperty.Getter) {
            Field javaField3 = ReflectJvmMapping.getJavaField(((KProperty.Getter) kCallable).getProperty());
            if (!(javaField3 == null ? true : javaField3.isAccessible())) {
                return false;
            }
            Method javaMethod = ReflectJvmMapping.getJavaMethod((KFunction) kCallable);
            return javaMethod == null ? true : javaMethod.isAccessible();
        }
        if (kCallable instanceof KMutableProperty.Setter) {
            Field javaField4 = ReflectJvmMapping.getJavaField(((KMutableProperty.Setter) kCallable).getProperty());
            if (!(javaField4 == null ? true : javaField4.isAccessible())) {
                return false;
            }
            Method javaMethod2 = ReflectJvmMapping.getJavaMethod((KFunction) kCallable);
            return javaMethod2 == null ? true : javaMethod2.isAccessible();
        }
        if (kCallable instanceof KFunction) {
            Method javaMethod3 = ReflectJvmMapping.getJavaMethod((KFunction) kCallable);
            if (!(javaMethod3 == null ? true : javaMethod3.isAccessible())) {
                return false;
            }
            KCallableImpl<?> kCallableImplAsKCallableImpl = UtilKt.asKCallableImpl(kCallable);
            Member memberMo1447getMember = (kCallableImplAsKCallableImpl == null || (defaultCaller = kCallableImplAsKCallableImpl.getDefaultCaller()) == null) ? null : defaultCaller.mo1447getMember();
            AccessibleObject accessibleObject = memberMo1447getMember instanceof AccessibleObject ? (AccessibleObject) memberMo1447getMember : null;
            if (!(accessibleObject == null ? true : accessibleObject.isAccessible())) {
                return false;
            }
            Constructor javaConstructor = ReflectJvmMapping.getJavaConstructor((KFunction) kCallable);
            return javaConstructor == null ? true : javaConstructor.isAccessible();
        }
        throw new UnsupportedOperationException("Unknown callable: " + kCallable + " (" + kCallable.getClass() + ')');
    }

    public static final void setAccessible(KCallable<?> kCallable, boolean value) {
        Caller<?> defaultCaller;
        Intrinsics.checkNotNullParameter(kCallable, "<this>");
        if (kCallable instanceof KMutableProperty) {
            Field javaField = ReflectJvmMapping.getJavaField((KProperty) kCallable);
            if (javaField != null) {
                javaField.setAccessible(value);
            }
            Method javaGetter = ReflectJvmMapping.getJavaGetter((KProperty) kCallable);
            if (javaGetter != null) {
                javaGetter.setAccessible(value);
            }
            Method javaSetter = ReflectJvmMapping.getJavaSetter((KMutableProperty) kCallable);
            if (javaSetter == null) {
                return;
            }
            javaSetter.setAccessible(value);
            return;
        }
        if (kCallable instanceof KProperty) {
            Field javaField2 = ReflectJvmMapping.getJavaField((KProperty) kCallable);
            if (javaField2 != null) {
                javaField2.setAccessible(value);
            }
            Method javaGetter2 = ReflectJvmMapping.getJavaGetter((KProperty) kCallable);
            if (javaGetter2 == null) {
                return;
            }
            javaGetter2.setAccessible(value);
            return;
        }
        if (kCallable instanceof KProperty.Getter) {
            Field javaField3 = ReflectJvmMapping.getJavaField(((KProperty.Getter) kCallable).getProperty());
            if (javaField3 != null) {
                javaField3.setAccessible(value);
            }
            Method javaMethod = ReflectJvmMapping.getJavaMethod((KFunction) kCallable);
            if (javaMethod == null) {
                return;
            }
            javaMethod.setAccessible(value);
            return;
        }
        if (kCallable instanceof KMutableProperty.Setter) {
            Field javaField4 = ReflectJvmMapping.getJavaField(((KMutableProperty.Setter) kCallable).getProperty());
            if (javaField4 != null) {
                javaField4.setAccessible(value);
            }
            Method javaMethod2 = ReflectJvmMapping.getJavaMethod((KFunction) kCallable);
            if (javaMethod2 == null) {
                return;
            }
            javaMethod2.setAccessible(value);
            return;
        }
        if (kCallable instanceof KFunction) {
            Method javaMethod3 = ReflectJvmMapping.getJavaMethod((KFunction) kCallable);
            if (javaMethod3 != null) {
                javaMethod3.setAccessible(value);
            }
            KCallableImpl<?> kCallableImplAsKCallableImpl = UtilKt.asKCallableImpl(kCallable);
            Member memberMo1447getMember = (kCallableImplAsKCallableImpl == null || (defaultCaller = kCallableImplAsKCallableImpl.getDefaultCaller()) == null) ? null : defaultCaller.mo1447getMember();
            AccessibleObject accessibleObject = memberMo1447getMember instanceof AccessibleObject ? (AccessibleObject) memberMo1447getMember : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(true);
            }
            Constructor javaConstructor = ReflectJvmMapping.getJavaConstructor((KFunction) kCallable);
            if (javaConstructor == null) {
                return;
            }
            javaConstructor.setAccessible(value);
            return;
        }
        throw new UnsupportedOperationException("Unknown callable: " + kCallable + " (" + kCallable.getClass() + ')');
    }
}
