package kotlin.reflect.jvm.internal.calls;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.Typography;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* JADX INFO: compiled from: AnnotationConstructorCaller.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001aI\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00010\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0000¢\u0006\u0002\u0010\u000b\u001a$\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002\u001a\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u00022\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¨\u0006\u0014²\u0006\u0014\u0010\u0015\u001a\u00020\u000f\"\b\b\u0000\u0010\u0001*\u00020\u0002X\u008a\u0084\u0002²\u0006\u0014\u0010\u0016\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0002X\u008a\u0084\u0002"}, d2 = {"createAnnotationInstance", "T", RobotConst.EMPTY_STR, "annotationClass", "Ljava/lang/Class;", "values", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "methods", RobotConst.EMPTY_STR, "Ljava/lang/reflect/Method;", "(Ljava/lang/Class;Ljava/util/Map;Ljava/util/List;)Ljava/lang/Object;", "throwIllegalArgumentType", RobotConst.EMPTY_STR, "index", RobotConst.EMPTY_STR, "name", "expectedJvmType", "transformKotlinToJvm", "expectedType", "kotlin-reflection", "hashCode", "toString"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class AnnotationConstructorCallerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Object transformKotlinToJvm(Object $this$transformKotlinToJvm, Class<?> cls) {
        Object result;
        if ($this$transformKotlinToJvm instanceof Class) {
            return null;
        }
        if ($this$transformKotlinToJvm instanceof KClass) {
            result = JvmClassMappingKt.getJavaClass((KClass) $this$transformKotlinToJvm);
        } else if (!($this$transformKotlinToJvm instanceof Object[])) {
            result = $this$transformKotlinToJvm;
        } else {
            if (((Object[]) $this$transformKotlinToJvm) instanceof Class[]) {
                return null;
            }
            if (!(((Object[]) $this$transformKotlinToJvm) instanceof KClass[])) {
                result = (Object[]) $this$transformKotlinToJvm;
            } else {
                if ($this$transformKotlinToJvm == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>");
                }
                KClass[] kClassArr = (KClass[]) $this$transformKotlinToJvm;
                Collection destination$iv$iv = new ArrayList(kClassArr.length);
                int length = kClassArr.length;
                int i = 0;
                while (i < length) {
                    KClass kClass = kClassArr[i];
                    i++;
                    destination$iv$iv.add(JvmClassMappingKt.getJavaClass(kClass));
                }
                Collection thisCollection$iv = (List) destination$iv$iv;
                Object[] array = thisCollection$iv.toArray(new Class[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                result = array;
            }
        }
        if (cls.isInstance(result)) {
            return result;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void throwIllegalArgumentType(int index, String name, Class<?> cls) {
        KClass kotlinClass;
        String typeString;
        if (Intrinsics.areEqual(cls, Class.class)) {
            kotlinClass = Reflection.getOrCreateKotlinClass(KClass.class);
        } else {
            kotlinClass = (cls.isArray() && Intrinsics.areEqual(cls.getComponentType(), Class.class)) ? Reflection.getOrCreateKotlinClass(KClass[].class) : JvmClassMappingKt.getKotlinClass(cls);
        }
        if (Intrinsics.areEqual(kotlinClass.getQualifiedName(), Reflection.getOrCreateKotlinClass(Object[].class).getQualifiedName())) {
            StringBuilder sbAppend = new StringBuilder().append((Object) kotlinClass.getQualifiedName()).append(Typography.less);
            Class<?> componentType = JvmClassMappingKt.getJavaClass(kotlinClass).getComponentType();
            Intrinsics.checkNotNullExpressionValue(componentType, "kotlinClass.java.componentType");
            typeString = sbAppend.append((Object) JvmClassMappingKt.getKotlinClass(componentType).getQualifiedName()).append(Typography.greater).toString();
        } else {
            typeString = kotlinClass.getQualifiedName();
        }
        throw new IllegalArgumentException("Argument #" + index + ' ' + name + " is not of the required type " + ((Object) typeString));
    }

    public static /* synthetic */ Object createAnnotationInstance$default(Class cls, Map map, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            Iterable $this$map$iv = map.keySet();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String name = (String) item$iv$iv;
                destination$iv$iv.add(cls.getDeclaredMethod(name, new Class[0]));
            }
            list = (List) destination$iv$iv;
        }
        return createAnnotationInstance(cls, map, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> boolean createAnnotationInstance$equals(Class<T> cls, List<Method> list, Map<String, ? extends Object> map, Object other) throws IllegalAccessException, InvocationTargetException {
        boolean z;
        boolean zAreEqual;
        Annotation annotation = other instanceof Annotation ? (Annotation) other : null;
        if (!Intrinsics.areEqual(annotation != null ? JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(annotation)) : null, cls)) {
            return false;
        }
        List<Method> $this$all$iv = list;
        if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
            Iterator<T> it = $this$all$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    Method method = (Method) element$iv;
                    Object ours = map.get(method.getName());
                    Object theirs = method.invoke(other, new Object[0]);
                    if (ours instanceof boolean[]) {
                        boolean[] zArr = (boolean[]) ours;
                        if (theirs == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.BooleanArray");
                        }
                        zAreEqual = Arrays.equals(zArr, (boolean[]) theirs);
                    } else if (ours instanceof char[]) {
                        char[] cArr = (char[]) ours;
                        if (theirs == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharArray");
                        }
                        zAreEqual = Arrays.equals(cArr, (char[]) theirs);
                    } else if (ours instanceof byte[]) {
                        byte[] bArr = (byte[]) ours;
                        if (theirs == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.ByteArray");
                        }
                        zAreEqual = Arrays.equals(bArr, (byte[]) theirs);
                    } else if (ours instanceof short[]) {
                        short[] sArr = (short[]) ours;
                        if (theirs == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.ShortArray");
                        }
                        zAreEqual = Arrays.equals(sArr, (short[]) theirs);
                    } else if (ours instanceof int[]) {
                        int[] iArr = (int[]) ours;
                        if (theirs == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.IntArray");
                        }
                        zAreEqual = Arrays.equals(iArr, (int[]) theirs);
                    } else if (ours instanceof float[]) {
                        float[] fArr = (float[]) ours;
                        if (theirs == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.FloatArray");
                        }
                        zAreEqual = Arrays.equals(fArr, (float[]) theirs);
                    } else if (ours instanceof long[]) {
                        long[] jArr = (long[]) ours;
                        if (theirs == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.LongArray");
                        }
                        zAreEqual = Arrays.equals(jArr, (long[]) theirs);
                    } else if (ours instanceof double[]) {
                        double[] dArr = (double[]) ours;
                        if (theirs == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.DoubleArray");
                        }
                        zAreEqual = Arrays.equals(dArr, (double[]) theirs);
                    } else if (ours instanceof Object[]) {
                        Object[] objArr = (Object[]) ours;
                        if (theirs == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<*>");
                        }
                        zAreEqual = Arrays.equals(objArr, (Object[]) theirs);
                    } else {
                        zAreEqual = Intrinsics.areEqual(ours, theirs);
                    }
                    if (!zAreEqual) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
        }
        return z;
    }

    public static final <T> T createAnnotationInstance(final Class<T> annotationClass, final Map<String, ? extends Object> values, final List<Method> methods) {
        Intrinsics.checkNotNullParameter(annotationClass, "annotationClass");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(methods, "methods");
        final Lazy lazy = LazyKt.lazy(new Function0<Integer>() { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$createAnnotationInstance$hashCode$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                int valueHash;
                Iterator<T> it = values.entrySet().iterator();
                int iHashCode = 0;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String key = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof boolean[]) {
                        valueHash = Arrays.hashCode((boolean[]) value);
                    } else if (value instanceof char[]) {
                        valueHash = Arrays.hashCode((char[]) value);
                    } else if (value instanceof byte[]) {
                        valueHash = Arrays.hashCode((byte[]) value);
                    } else if (value instanceof short[]) {
                        valueHash = Arrays.hashCode((short[]) value);
                    } else if (value instanceof int[]) {
                        valueHash = Arrays.hashCode((int[]) value);
                    } else if (value instanceof float[]) {
                        valueHash = Arrays.hashCode((float[]) value);
                    } else if (value instanceof long[]) {
                        valueHash = Arrays.hashCode((long[]) value);
                    } else if (value instanceof double[]) {
                        valueHash = Arrays.hashCode((double[]) value);
                    } else {
                        valueHash = value instanceof Object[] ? Arrays.hashCode((Object[]) value) : value.hashCode();
                    }
                    iHashCode += (key.hashCode() * WorkQueueKt.MASK) ^ valueHash;
                }
                return Integer.valueOf(iHashCode);
            }
        });
        final Lazy lazy2 = LazyKt.lazy(new Function0<String>() { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$createAnnotationInstance$toString$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                Class<T> cls = annotationClass;
                Map<String, Object> map = values;
                StringBuilder $this$invoke_u24lambda_u2d0 = new StringBuilder();
                $this$invoke_u24lambda_u2d0.append('@');
                $this$invoke_u24lambda_u2d0.append(cls.getCanonicalName());
                CollectionsKt.joinTo$default(map.entrySet(), $this$invoke_u24lambda_u2d0, ", ", "(", ")", 0, null, new Function1<Map.Entry<? extends String, ? extends Object>, CharSequence>() { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$createAnnotationInstance$toString$2$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<? extends String, ? extends Object> entry) {
                        return invoke2((Map.Entry<String, ? extends Object>) entry);
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final CharSequence invoke2(Map.Entry<String, ? extends Object> entry) {
                        String valueString;
                        Intrinsics.checkNotNullParameter(entry, "entry");
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof boolean[]) {
                            valueString = Arrays.toString((boolean[]) value);
                            Intrinsics.checkNotNullExpressionValue(valueString, "toString(this)");
                        } else if (value instanceof char[]) {
                            valueString = Arrays.toString((char[]) value);
                            Intrinsics.checkNotNullExpressionValue(valueString, "toString(this)");
                        } else if (value instanceof byte[]) {
                            valueString = Arrays.toString((byte[]) value);
                            Intrinsics.checkNotNullExpressionValue(valueString, "toString(this)");
                        } else if (value instanceof short[]) {
                            valueString = Arrays.toString((short[]) value);
                            Intrinsics.checkNotNullExpressionValue(valueString, "toString(this)");
                        } else if (value instanceof int[]) {
                            valueString = Arrays.toString((int[]) value);
                            Intrinsics.checkNotNullExpressionValue(valueString, "toString(this)");
                        } else if (value instanceof float[]) {
                            valueString = Arrays.toString((float[]) value);
                            Intrinsics.checkNotNullExpressionValue(valueString, "toString(this)");
                        } else if (value instanceof long[]) {
                            valueString = Arrays.toString((long[]) value);
                            Intrinsics.checkNotNullExpressionValue(valueString, "toString(this)");
                        } else if (value instanceof double[]) {
                            valueString = Arrays.toString((double[]) value);
                            Intrinsics.checkNotNullExpressionValue(valueString, "toString(this)");
                        } else if (value instanceof Object[]) {
                            valueString = Arrays.toString((Object[]) value);
                            Intrinsics.checkNotNullExpressionValue(valueString, "toString(this)");
                        } else {
                            valueString = value.toString();
                        }
                        return key + '=' + valueString;
                    }
                }, 48, null);
                String string = $this$invoke_u24lambda_u2d0.toString();
                Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
        });
        T t = (T) Proxy.newProxyInstance(annotationClass.getClassLoader(), new Class[]{annotationClass}, new InvocationHandler() { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$createAnnotationInstance$result$1
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
            @Override // java.lang.reflect.InvocationHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invoke(java.lang.Object r8, java.lang.reflect.Method r9, java.lang.Object[] r10) {
                /*
                    r7 = this;
                    java.lang.String r0 = r9.getName()
                    if (r0 == 0) goto L3e
                    int r1 = r0.hashCode()
                    switch(r1) {
                        case -1776922004: goto L2e;
                        case 147696667: goto L1a;
                        case 1444986633: goto Le;
                        default: goto Ld;
                    }
                Ld:
                    goto L3e
                Le:
                    java.lang.String r1 = "annotationType"
                    boolean r1 = r0.equals(r1)
                    if (r1 != 0) goto L17
                    goto L3e
                L17:
                    java.lang.Class<T> r1 = r1
                    goto L78
                L1a:
                    java.lang.String r1 = "hashCode"
                    boolean r1 = r0.equals(r1)
                    if (r1 != 0) goto L23
                    goto L3e
                L23:
                    kotlin.Lazy<java.lang.Integer> r1 = r4
                    int r1 = kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.m1448access$createAnnotationInstance$lambda2(r1)
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                    goto L78
                L2e:
                    java.lang.String r1 = "toString"
                    boolean r1 = r0.equals(r1)
                    if (r1 != 0) goto L37
                    goto L3e
                L37:
                    kotlin.Lazy<java.lang.String> r1 = r3
                    java.lang.String r1 = kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.m1449access$createAnnotationInstance$lambda3(r1)
                    goto L78
                L3e:
                    java.lang.String r1 = "equals"
                    boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    r2 = 0
                    if (r1 == 0) goto L6a
                    if (r10 != 0) goto L4c
                L4a:
                    r3 = r2
                    goto L50
                L4c:
                    int r1 = r10.length
                    r3 = 1
                    if (r1 != r3) goto L4a
                L50:
                    if (r3 == 0) goto L6a
                    java.lang.Class<T> r1 = r1
                    java.util.List<java.lang.reflect.Method> r2 = r5
                    java.util.Map<java.lang.String, java.lang.Object> r3 = r2
                    java.lang.String r4 = "args"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r4)
                    java.lang.Object r4 = kotlin.collections.ArraysKt.single(r10)
                    boolean r1 = kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.access$createAnnotationInstance$equals(r1, r2, r3, r4)
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                    goto L78
                L6a:
                    java.util.Map<java.lang.String, java.lang.Object> r1 = r2
                    boolean r1 = r1.containsKey(r0)
                    if (r1 == 0) goto L79
                    java.util.Map<java.lang.String, java.lang.Object> r1 = r2
                    java.lang.Object r1 = r1.get(r0)
                L78:
                    return r1
                L79:
                    kotlin.reflect.jvm.internal.KotlinReflectionInternalError r1 = new kotlin.reflect.jvm.internal.KotlinReflectionInternalError
                    java.lang.StringBuilder r3 = new java.lang.StringBuilder
                    r3.<init>()
                    java.lang.String r4 = "Method is not supported: "
                    java.lang.StringBuilder r3 = r3.append(r4)
                    java.lang.StringBuilder r3 = r3.append(r9)
                    java.lang.String r4 = " (args: "
                    java.lang.StringBuilder r3 = r3.append(r4)
                    r4 = r10
                    r5 = 0
                    if (r4 != 0) goto L98
                    r6 = 0
                    java.lang.Object[] r2 = new java.lang.Object[r2]
                    r4 = r2
                L98:
                    java.util.List r2 = kotlin.collections.ArraysKt.toList(r4)
                    java.lang.StringBuilder r2 = r3.append(r2)
                    r3 = 41
                    java.lang.StringBuilder r2 = r2.append(r3)
                    java.lang.String r2 = r2.toString()
                    r1.<init>(r2)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$createAnnotationInstance$result$1.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
            }
        });
        if (t != null) {
            return t;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createAnnotationInstance$lambda-2, reason: not valid java name */
    public static final int m1450createAnnotationInstance$lambda2(Lazy<Integer> lazy) {
        return lazy.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createAnnotationInstance$lambda-3, reason: not valid java name */
    public static final String m1451createAnnotationInstance$lambda3(Lazy<String> lazy) {
        return lazy.getValue();
    }
}
