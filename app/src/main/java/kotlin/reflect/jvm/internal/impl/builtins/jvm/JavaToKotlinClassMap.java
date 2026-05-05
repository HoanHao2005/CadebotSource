package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: JavaToKotlinClassMap.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class JavaToKotlinClassMap {
    private static final ClassId CLASS_CLASS_ID;
    private static final ClassId FUNCTION_N_CLASS_ID;
    private static final FqName FUNCTION_N_FQ_NAME;
    public static final JavaToKotlinClassMap INSTANCE;
    private static final ClassId K_CLASS_CLASS_ID;
    private static final ClassId K_FUNCTION_CLASS_ID;
    private static final String NUMBERED_FUNCTION_PREFIX;
    private static final String NUMBERED_K_FUNCTION_PREFIX;
    private static final String NUMBERED_K_SUSPEND_FUNCTION_PREFIX;
    private static final String NUMBERED_SUSPEND_FUNCTION_PREFIX;
    private static final HashMap<FqNameUnsafe, ClassId> javaToKotlin;
    private static final HashMap<FqNameUnsafe, ClassId> kotlinToJava;
    private static final List<PlatformMutabilityMapping> mutabilityMappings;
    private static final HashMap<FqNameUnsafe, FqName> mutableToReadOnly;
    private static final HashMap<FqNameUnsafe, FqName> readOnlyToMutable;

    private JavaToKotlinClassMap() {
    }

    static {
        JavaToKotlinClassMap this_$iv = new JavaToKotlinClassMap();
        INSTANCE = this_$iv;
        NUMBERED_FUNCTION_PREFIX = FunctionClassKind.Function.getPackageFqName().toString() + '.' + FunctionClassKind.Function.getClassNamePrefix();
        NUMBERED_K_FUNCTION_PREFIX = FunctionClassKind.KFunction.getPackageFqName().toString() + '.' + FunctionClassKind.KFunction.getClassNamePrefix();
        NUMBERED_SUSPEND_FUNCTION_PREFIX = FunctionClassKind.SuspendFunction.getPackageFqName().toString() + '.' + FunctionClassKind.SuspendFunction.getClassNamePrefix();
        NUMBERED_K_SUSPEND_FUNCTION_PREFIX = FunctionClassKind.KSuspendFunction.getPackageFqName().toString() + '.' + FunctionClassKind.KSuspendFunction.getClassNamePrefix();
        ClassId classId = ClassId.topLevel(new FqName("kotlin.jvm.functions.FunctionN"));
        Intrinsics.checkNotNullExpressionValue(classId, "topLevel(FqName(\"kotlin.jvm.functions.FunctionN\"))");
        FUNCTION_N_CLASS_ID = classId;
        FqName fqNameAsSingleFqName = classId.asSingleFqName();
        Intrinsics.checkNotNullExpressionValue(fqNameAsSingleFqName, "FUNCTION_N_CLASS_ID.asSingleFqName()");
        FUNCTION_N_FQ_NAME = fqNameAsSingleFqName;
        ClassId classId2 = ClassId.topLevel(new FqName("kotlin.reflect.KFunction"));
        Intrinsics.checkNotNullExpressionValue(classId2, "topLevel(FqName(\"kotlin.reflect.KFunction\"))");
        K_FUNCTION_CLASS_ID = classId2;
        ClassId classId3 = ClassId.topLevel(new FqName("kotlin.reflect.KClass"));
        Intrinsics.checkNotNullExpressionValue(classId3, "topLevel(FqName(\"kotlin.reflect.KClass\"))");
        K_CLASS_CLASS_ID = classId3;
        CLASS_CLASS_ID = this_$iv.classId(Class.class);
        javaToKotlin = new HashMap<>();
        kotlinToJava = new HashMap<>();
        mutableToReadOnly = new HashMap<>();
        readOnlyToMutable = new HashMap<>();
        JavaToKotlinClassMap this_$iv2 = INSTANCE;
        ClassId kotlinReadOnly$iv = ClassId.topLevel(StandardNames.FqNames.iterable);
        Intrinsics.checkNotNullExpressionValue(kotlinReadOnly$iv, "topLevel(FqNames.iterable)");
        FqName kotlinMutable$iv = StandardNames.FqNames.mutableIterable;
        FqName packageFqName = kotlinReadOnly$iv.getPackageFqName();
        FqName packageFqName2 = kotlinReadOnly$iv.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName2, "kotlinReadOnly.packageFqName");
        int i = 0;
        ClassId mutableClassId$iv = new ClassId(packageFqName, FqNamesUtilKt.tail(kotlinMutable$iv, packageFqName2), false);
        JavaToKotlinClassMap this_$iv3 = INSTANCE;
        ClassId kotlinReadOnly$iv2 = ClassId.topLevel(StandardNames.FqNames.iterator);
        Intrinsics.checkNotNullExpressionValue(kotlinReadOnly$iv2, "topLevel(FqNames.iterator)");
        FqName kotlinMutable$iv2 = StandardNames.FqNames.mutableIterator;
        FqName packageFqName3 = kotlinReadOnly$iv2.getPackageFqName();
        FqName packageFqName4 = kotlinReadOnly$iv2.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName4, "kotlinReadOnly.packageFqName");
        ClassId mutableClassId$iv2 = new ClassId(packageFqName3, FqNamesUtilKt.tail(kotlinMutable$iv2, packageFqName4), false);
        JavaToKotlinClassMap this_$iv4 = INSTANCE;
        ClassId kotlinReadOnly$iv3 = ClassId.topLevel(StandardNames.FqNames.collection);
        Intrinsics.checkNotNullExpressionValue(kotlinReadOnly$iv3, "topLevel(FqNames.collection)");
        FqName kotlinMutable$iv3 = StandardNames.FqNames.mutableCollection;
        FqName packageFqName5 = kotlinReadOnly$iv3.getPackageFqName();
        FqName packageFqName6 = kotlinReadOnly$iv3.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName6, "kotlinReadOnly.packageFqName");
        ClassId mutableClassId$iv3 = new ClassId(packageFqName5, FqNamesUtilKt.tail(kotlinMutable$iv3, packageFqName6), false);
        JavaToKotlinClassMap this_$iv5 = INSTANCE;
        ClassId kotlinReadOnly$iv4 = ClassId.topLevel(StandardNames.FqNames.list);
        Intrinsics.checkNotNullExpressionValue(kotlinReadOnly$iv4, "topLevel(FqNames.list)");
        FqName kotlinMutable$iv4 = StandardNames.FqNames.mutableList;
        FqName packageFqName7 = kotlinReadOnly$iv4.getPackageFqName();
        FqName packageFqName8 = kotlinReadOnly$iv4.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName8, "kotlinReadOnly.packageFqName");
        ClassId mutableClassId$iv4 = new ClassId(packageFqName7, FqNamesUtilKt.tail(kotlinMutable$iv4, packageFqName8), false);
        JavaToKotlinClassMap this_$iv6 = INSTANCE;
        ClassId kotlinReadOnly$iv5 = ClassId.topLevel(StandardNames.FqNames.set);
        Intrinsics.checkNotNullExpressionValue(kotlinReadOnly$iv5, "topLevel(FqNames.set)");
        FqName kotlinMutable$iv5 = StandardNames.FqNames.mutableSet;
        FqName packageFqName9 = kotlinReadOnly$iv5.getPackageFqName();
        FqName packageFqName10 = kotlinReadOnly$iv5.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName10, "kotlinReadOnly.packageFqName");
        ClassId mutableClassId$iv5 = new ClassId(packageFqName9, FqNamesUtilKt.tail(kotlinMutable$iv5, packageFqName10), false);
        JavaToKotlinClassMap this_$iv7 = INSTANCE;
        ClassId kotlinReadOnly$iv6 = ClassId.topLevel(StandardNames.FqNames.listIterator);
        Intrinsics.checkNotNullExpressionValue(kotlinReadOnly$iv6, "topLevel(FqNames.listIterator)");
        FqName kotlinMutable$iv6 = StandardNames.FqNames.mutableListIterator;
        FqName packageFqName11 = kotlinReadOnly$iv6.getPackageFqName();
        FqName packageFqName12 = kotlinReadOnly$iv6.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName12, "kotlinReadOnly.packageFqName");
        ClassId mutableClassId$iv6 = new ClassId(packageFqName11, FqNamesUtilKt.tail(kotlinMutable$iv6, packageFqName12), false);
        JavaToKotlinClassMap this_$iv8 = INSTANCE;
        ClassId kotlinReadOnly$iv7 = ClassId.topLevel(StandardNames.FqNames.map);
        Intrinsics.checkNotNullExpressionValue(kotlinReadOnly$iv7, "topLevel(FqNames.map)");
        FqName kotlinMutable$iv7 = StandardNames.FqNames.mutableMap;
        FqName packageFqName13 = kotlinReadOnly$iv7.getPackageFqName();
        FqName packageFqName14 = kotlinReadOnly$iv7.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName14, "kotlinReadOnly.packageFqName");
        ClassId mutableClassId$iv7 = new ClassId(packageFqName13, FqNamesUtilKt.tail(kotlinMutable$iv7, packageFqName14), false);
        ClassId kotlinReadOnly$iv8 = ClassId.topLevel(StandardNames.FqNames.map).createNestedClassId(StandardNames.FqNames.mapEntry.shortName());
        Intrinsics.checkNotNullExpressionValue(kotlinReadOnly$iv8, "topLevel(FqNames.map).cr…mes.mapEntry.shortName())");
        FqName kotlinMutable$iv8 = StandardNames.FqNames.mutableMapEntry;
        FqName packageFqName15 = kotlinReadOnly$iv8.getPackageFqName();
        FqName packageFqName16 = kotlinReadOnly$iv8.getPackageFqName();
        Intrinsics.checkNotNullExpressionValue(packageFqName16, "kotlinReadOnly.packageFqName");
        ClassId mutableClassId$iv8 = new ClassId(packageFqName15, FqNamesUtilKt.tail(kotlinMutable$iv8, packageFqName16), false);
        List<PlatformMutabilityMapping> listListOf = CollectionsKt.listOf((Object[]) new PlatformMutabilityMapping[]{new PlatformMutabilityMapping(this_$iv2.classId(Iterable.class), kotlinReadOnly$iv, mutableClassId$iv), new PlatformMutabilityMapping(this_$iv3.classId(Iterator.class), kotlinReadOnly$iv2, mutableClassId$iv2), new PlatformMutabilityMapping(this_$iv4.classId(Collection.class), kotlinReadOnly$iv3, mutableClassId$iv3), new PlatformMutabilityMapping(this_$iv5.classId(List.class), kotlinReadOnly$iv4, mutableClassId$iv4), new PlatformMutabilityMapping(this_$iv6.classId(Set.class), kotlinReadOnly$iv5, mutableClassId$iv5), new PlatformMutabilityMapping(this_$iv7.classId(ListIterator.class), kotlinReadOnly$iv6, mutableClassId$iv6), new PlatformMutabilityMapping(this_$iv8.classId(Map.class), kotlinReadOnly$iv7, mutableClassId$iv7), new PlatformMutabilityMapping(this_$iv.classId(Map.Entry.class), kotlinReadOnly$iv8, mutableClassId$iv8)});
        mutabilityMappings = listListOf;
        this_$iv.addTopLevel(Object.class, StandardNames.FqNames.any);
        this_$iv.addTopLevel(String.class, StandardNames.FqNames.string);
        this_$iv.addTopLevel(CharSequence.class, StandardNames.FqNames.charSequence);
        this_$iv.addTopLevel(Throwable.class, StandardNames.FqNames.throwable);
        this_$iv.addTopLevel(Cloneable.class, StandardNames.FqNames.cloneable);
        this_$iv.addTopLevel(Number.class, StandardNames.FqNames.number);
        this_$iv.addTopLevel(Comparable.class, StandardNames.FqNames.comparable);
        this_$iv.addTopLevel(Enum.class, StandardNames.FqNames._enum);
        this_$iv.addTopLevel(Annotation.class, StandardNames.FqNames.annotation);
        for (PlatformMutabilityMapping platformCollection : listListOf) {
            INSTANCE.addMapping(platformCollection);
        }
        JvmPrimitiveType[] jvmPrimitiveTypeArrValues = JvmPrimitiveType.values();
        int length = jvmPrimitiveTypeArrValues.length;
        int i2 = 0;
        while (i2 < length) {
            JvmPrimitiveType jvmType = jvmPrimitiveTypeArrValues[i2];
            i2++;
            JavaToKotlinClassMap javaToKotlinClassMap = INSTANCE;
            ClassId classId4 = ClassId.topLevel(jvmType.getWrapperFqName());
            Intrinsics.checkNotNullExpressionValue(classId4, "topLevel(jvmType.wrapperFqName)");
            PrimitiveType primitiveType = jvmType.getPrimitiveType();
            Intrinsics.checkNotNullExpressionValue(primitiveType, "jvmType.primitiveType");
            ClassId classId5 = ClassId.topLevel(StandardNames.getPrimitiveFqName(primitiveType));
            Intrinsics.checkNotNullExpressionValue(classId5, "topLevel(StandardNames.g…e(jvmType.primitiveType))");
            javaToKotlinClassMap.add(classId4, classId5);
        }
        for (ClassId classId6 : CompanionObjectMapping.INSTANCE.allClassesWithIntrinsicCompanions()) {
            JavaToKotlinClassMap javaToKotlinClassMap2 = INSTANCE;
            ClassId classId7 = ClassId.topLevel(new FqName("kotlin.jvm.internal." + classId6.getShortClassName().asString() + "CompanionObject"));
            Intrinsics.checkNotNullExpressionValue(classId7, "topLevel(FqName(\"kotlin.…g() + \"CompanionObject\"))");
            ClassId classIdCreateNestedClassId = classId6.createNestedClassId(SpecialNames.DEFAULT_NAME_FOR_COMPANION_OBJECT);
            Intrinsics.checkNotNullExpressionValue(classIdCreateNestedClassId, "classId.createNestedClas…AME_FOR_COMPANION_OBJECT)");
            javaToKotlinClassMap2.add(classId7, classIdCreateNestedClassId);
        }
        int i3 = 0;
        while (i3 < 23) {
            int i4 = i3;
            i3++;
            JavaToKotlinClassMap javaToKotlinClassMap3 = INSTANCE;
            ClassId classId8 = ClassId.topLevel(new FqName(Intrinsics.stringPlus("kotlin.jvm.functions.Function", Integer.valueOf(i4))));
            Intrinsics.checkNotNullExpressionValue(classId8, "topLevel(FqName(\"kotlin.…m.functions.Function$i\"))");
            javaToKotlinClassMap3.add(classId8, StandardNames.getFunctionClassId(i4));
            javaToKotlinClassMap3.addKotlinToJava(new FqName(Intrinsics.stringPlus(NUMBERED_K_FUNCTION_PREFIX, Integer.valueOf(i4))), K_FUNCTION_CLASS_ID);
        }
        while (i < 22) {
            int i5 = i;
            i++;
            FunctionClassKind kSuspendFunction = FunctionClassKind.KSuspendFunction;
            String kSuspendFun = kSuspendFunction.getPackageFqName().toString() + '.' + kSuspendFunction.getClassNamePrefix();
            INSTANCE.addKotlinToJava(new FqName(Intrinsics.stringPlus(kSuspendFun, Integer.valueOf(i5))), K_FUNCTION_CLASS_ID);
        }
        JavaToKotlinClassMap javaToKotlinClassMap4 = INSTANCE;
        FqName safe = StandardNames.FqNames.nothing.toSafe();
        Intrinsics.checkNotNullExpressionValue(safe, "nothing.toSafe()");
        javaToKotlinClassMap4.addKotlinToJava(safe, javaToKotlinClassMap4.classId(Void.class));
    }

    public final FqName getFUNCTION_N_FQ_NAME() {
        return FUNCTION_N_FQ_NAME;
    }

    /* JADX INFO: compiled from: JavaToKotlinClassMap.kt */
    public static final class PlatformMutabilityMapping {
        private final ClassId javaClass;
        private final ClassId kotlinMutable;
        private final ClassId kotlinReadOnly;

        public final ClassId component1() {
            return this.javaClass;
        }

        public final ClassId component2() {
            return this.kotlinReadOnly;
        }

        public final ClassId component3() {
            return this.kotlinMutable;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlatformMutabilityMapping)) {
                return false;
            }
            PlatformMutabilityMapping platformMutabilityMapping = (PlatformMutabilityMapping) obj;
            return Intrinsics.areEqual(this.javaClass, platformMutabilityMapping.javaClass) && Intrinsics.areEqual(this.kotlinReadOnly, platformMutabilityMapping.kotlinReadOnly) && Intrinsics.areEqual(this.kotlinMutable, platformMutabilityMapping.kotlinMutable);
        }

        public int hashCode() {
            return (((this.javaClass.hashCode() * 31) + this.kotlinReadOnly.hashCode()) * 31) + this.kotlinMutable.hashCode();
        }

        public String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.javaClass + ", kotlinReadOnly=" + this.kotlinReadOnly + ", kotlinMutable=" + this.kotlinMutable + ')';
        }

        public PlatformMutabilityMapping(ClassId javaClass, ClassId kotlinReadOnly, ClassId kotlinMutable) {
            Intrinsics.checkNotNullParameter(javaClass, "javaClass");
            Intrinsics.checkNotNullParameter(kotlinReadOnly, "kotlinReadOnly");
            Intrinsics.checkNotNullParameter(kotlinMutable, "kotlinMutable");
            this.javaClass = javaClass;
            this.kotlinReadOnly = kotlinReadOnly;
            this.kotlinMutable = kotlinMutable;
        }

        public final ClassId getJavaClass() {
            return this.javaClass;
        }
    }

    public final List<PlatformMutabilityMapping> getMutabilityMappings() {
        return mutabilityMappings;
    }

    public final ClassId mapJavaToKotlin(FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return javaToKotlin.get(fqName.toUnsafe());
    }

    public final ClassId mapKotlinToJava(FqNameUnsafe kotlinFqName) {
        Intrinsics.checkNotNullParameter(kotlinFqName, "kotlinFqName");
        if (!isKotlinFunctionWithBigArity(kotlinFqName, NUMBERED_FUNCTION_PREFIX) && !isKotlinFunctionWithBigArity(kotlinFqName, NUMBERED_SUSPEND_FUNCTION_PREFIX)) {
            if (!isKotlinFunctionWithBigArity(kotlinFqName, NUMBERED_K_FUNCTION_PREFIX) && !isKotlinFunctionWithBigArity(kotlinFqName, NUMBERED_K_SUSPEND_FUNCTION_PREFIX)) {
                return kotlinToJava.get(kotlinFqName);
            }
            return K_FUNCTION_CLASS_ID;
        }
        return FUNCTION_N_CLASS_ID;
    }

    private final boolean isKotlinFunctionWithBigArity(FqNameUnsafe kotlinFqName, String prefix) {
        String strAsString = kotlinFqName.asString();
        Intrinsics.checkNotNullExpressionValue(strAsString, "kotlinFqName.asString()");
        String arityString = StringsKt.substringAfter(strAsString, prefix, RobotConst.EMPTY_STR);
        if (!(arityString.length() > 0) || StringsKt.startsWith$default((CharSequence) arityString, '0', false, 2, (Object) null)) {
            return false;
        }
        Integer arity = StringsKt.toIntOrNull(arityString);
        return arity != null && arity.intValue() >= 23;
    }

    private final void addMapping(PlatformMutabilityMapping platformMutabilityMapping) {
        ClassId javaClassId = platformMutabilityMapping.component1();
        ClassId readOnlyClassId = platformMutabilityMapping.component2();
        ClassId mutableClassId = platformMutabilityMapping.component3();
        add(javaClassId, readOnlyClassId);
        FqName fqNameAsSingleFqName = mutableClassId.asSingleFqName();
        Intrinsics.checkNotNullExpressionValue(fqNameAsSingleFqName, "mutableClassId.asSingleFqName()");
        addKotlinToJava(fqNameAsSingleFqName, javaClassId);
        FqName readOnlyFqName = readOnlyClassId.asSingleFqName();
        Intrinsics.checkNotNullExpressionValue(readOnlyFqName, "readOnlyClassId.asSingleFqName()");
        FqName mutableFqName = mutableClassId.asSingleFqName();
        Intrinsics.checkNotNullExpressionValue(mutableFqName, "mutableClassId.asSingleFqName()");
        HashMap<FqNameUnsafe, FqName> map = mutableToReadOnly;
        FqNameUnsafe unsafe = mutableClassId.asSingleFqName().toUnsafe();
        Intrinsics.checkNotNullExpressionValue(unsafe, "mutableClassId.asSingleFqName().toUnsafe()");
        map.put(unsafe, readOnlyFqName);
        HashMap<FqNameUnsafe, FqName> map2 = readOnlyToMutable;
        FqNameUnsafe unsafe2 = readOnlyFqName.toUnsafe();
        Intrinsics.checkNotNullExpressionValue(unsafe2, "readOnlyFqName.toUnsafe()");
        map2.put(unsafe2, mutableFqName);
    }

    private final void add(ClassId javaClassId, ClassId kotlinClassId) {
        addJavaToKotlin(javaClassId, kotlinClassId);
        FqName fqNameAsSingleFqName = kotlinClassId.asSingleFqName();
        Intrinsics.checkNotNullExpressionValue(fqNameAsSingleFqName, "kotlinClassId.asSingleFqName()");
        addKotlinToJava(fqNameAsSingleFqName, javaClassId);
    }

    private final void addTopLevel(Class<?> cls, FqNameUnsafe kotlinFqName) {
        FqName safe = kotlinFqName.toSafe();
        Intrinsics.checkNotNullExpressionValue(safe, "kotlinFqName.toSafe()");
        addTopLevel(cls, safe);
    }

    private final void addTopLevel(Class<?> cls, FqName kotlinFqName) {
        ClassId classId = classId(cls);
        ClassId classId2 = ClassId.topLevel(kotlinFqName);
        Intrinsics.checkNotNullExpressionValue(classId2, "topLevel(kotlinFqName)");
        add(classId, classId2);
    }

    private final void addJavaToKotlin(ClassId javaClassId, ClassId kotlinClassId) {
        HashMap<FqNameUnsafe, ClassId> map = javaToKotlin;
        FqNameUnsafe unsafe = javaClassId.asSingleFqName().toUnsafe();
        Intrinsics.checkNotNullExpressionValue(unsafe, "javaClassId.asSingleFqName().toUnsafe()");
        map.put(unsafe, kotlinClassId);
    }

    private final void addKotlinToJava(FqName kotlinFqNameUnsafe, ClassId javaClassId) {
        HashMap<FqNameUnsafe, ClassId> map = kotlinToJava;
        FqNameUnsafe unsafe = kotlinFqNameUnsafe.toUnsafe();
        Intrinsics.checkNotNullExpressionValue(unsafe, "kotlinFqNameUnsafe.toUnsafe()");
        map.put(unsafe, javaClassId);
    }

    public final FqName mutableToReadOnly(FqNameUnsafe fqNameUnsafe) {
        return mutableToReadOnly.get(fqNameUnsafe);
    }

    public final FqName readOnlyToMutable(FqNameUnsafe fqNameUnsafe) {
        return readOnlyToMutable.get(fqNameUnsafe);
    }

    public final boolean isMutable(FqNameUnsafe fqNameUnsafe) {
        return mutableToReadOnly.containsKey(fqNameUnsafe);
    }

    public final boolean isReadOnly(FqNameUnsafe fqNameUnsafe) {
        return readOnlyToMutable.containsKey(fqNameUnsafe);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ClassId classId(Class<?> cls) {
        if (!((cls.isPrimitive() || cls.isArray()) ? false : true)) {
            throw new AssertionError(Intrinsics.stringPlus("Invalid class: ", cls));
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ClassId classId = ClassId.topLevel(new FqName(cls.getCanonicalName()));
            Intrinsics.checkNotNullExpressionValue(classId, "topLevel(FqName(clazz.canonicalName))");
            return classId;
        }
        ClassId classIdCreateNestedClassId = classId(declaringClass).createNestedClassId(Name.identifier(cls.getSimpleName()));
        Intrinsics.checkNotNullExpressionValue(classIdCreateNestedClassId, "classId(outer).createNes…tifier(clazz.simpleName))");
        return classIdCreateNestedClassId;
    }
}
