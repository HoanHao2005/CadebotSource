package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: ClassMapperLite.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class ClassMapperLite {
    public static final ClassMapperLite INSTANCE = new ClassMapperLite();

    /* JADX INFO: renamed from: kotlin, reason: collision with root package name */
    private static final String f4kotlin = CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new Character[]{'k', 'o', 't', 'l', 'i', 'n'}), RobotConst.EMPTY_STR, null, null, 0, null, null, 62, null);
    private static final Map<String, String> map;

    private ClassMapperLite() {
    }

    static {
        int i;
        int i2 = 0;
        Map $this$map_u24lambda_u2d0 = new LinkedHashMap();
        List primitives = CollectionsKt.listOf((Object[]) new String[]{"Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D"});
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, primitives.size() - 1, 2);
        if (progressionLastElement >= 0) {
            int i3 = 0;
            do {
                i = i3;
                i3 += 2;
                StringBuilder sb = new StringBuilder();
                String str = f4kotlin;
                $this$map_u24lambda_u2d0.put(sb.append(str).append('/').append((String) primitives.get(i)).toString(), primitives.get(i + 1));
                $this$map_u24lambda_u2d0.put(str + '/' + ((String) primitives.get(i)) + "Array", Intrinsics.stringPlus("[", primitives.get(i + 1)));
            } while (i != progressionLastElement);
        }
        $this$map_u24lambda_u2d0.put(Intrinsics.stringPlus(f4kotlin, "/Unit"), "V");
        m1458map$lambda0$add($this$map_u24lambda_u2d0, "Any", "java/lang/Object");
        m1458map$lambda0$add($this$map_u24lambda_u2d0, "Nothing", "java/lang/Void");
        m1458map$lambda0$add($this$map_u24lambda_u2d0, "Annotation", "java/lang/annotation/Annotation");
        for (String klass : CollectionsKt.listOf((Object[]) new String[]{"String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum"})) {
            m1458map$lambda0$add($this$map_u24lambda_u2d0, klass, Intrinsics.stringPlus("java/lang/", klass));
        }
        for (String klass2 : CollectionsKt.listOf((Object[]) new String[]{"Iterator", "Collection", "List", "Set", "Map", "ListIterator"})) {
            m1458map$lambda0$add($this$map_u24lambda_u2d0, Intrinsics.stringPlus("collections/", klass2), Intrinsics.stringPlus("java/util/", klass2));
            m1458map$lambda0$add($this$map_u24lambda_u2d0, Intrinsics.stringPlus("collections/Mutable", klass2), Intrinsics.stringPlus("java/util/", klass2));
        }
        m1458map$lambda0$add($this$map_u24lambda_u2d0, "collections/Iterable", "java/lang/Iterable");
        m1458map$lambda0$add($this$map_u24lambda_u2d0, "collections/MutableIterable", "java/lang/Iterable");
        m1458map$lambda0$add($this$map_u24lambda_u2d0, "collections/Map.Entry", "java/util/Map$Entry");
        m1458map$lambda0$add($this$map_u24lambda_u2d0, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        while (i2 < 23) {
            int i4 = i2;
            i2++;
            String strStringPlus = Intrinsics.stringPlus("Function", Integer.valueOf(i4));
            StringBuilder sb2 = new StringBuilder();
            String str2 = f4kotlin;
            m1458map$lambda0$add($this$map_u24lambda_u2d0, strStringPlus, sb2.append(str2).append("/jvm/functions/Function").append(i4).toString());
            m1458map$lambda0$add($this$map_u24lambda_u2d0, Intrinsics.stringPlus("reflect/KFunction", Integer.valueOf(i4)), Intrinsics.stringPlus(str2, "/reflect/KFunction"));
        }
        for (String klass3 : CollectionsKt.listOf((Object[]) new String[]{"Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum"})) {
            m1458map$lambda0$add($this$map_u24lambda_u2d0, Intrinsics.stringPlus(klass3, ".Companion"), f4kotlin + "/jvm/internal/" + klass3 + "CompanionObject");
        }
        map = $this$map_u24lambda_u2d0;
    }

    /* JADX INFO: renamed from: map$lambda-0$add, reason: not valid java name */
    private static final void m1458map$lambda0$add(Map<String, String> map2, String kotlinSimpleName, String javaInternalName) {
        map2.put(f4kotlin + '/' + kotlinSimpleName, 'L' + javaInternalName + ';');
    }

    @JvmStatic
    public static final String mapClass(String classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        String str = map.get(classId);
        return str == null ? 'L' + StringsKt.replace$default(classId, '.', Typography.dollar, false, 4, (Object) null) + ';' : str;
    }
}
