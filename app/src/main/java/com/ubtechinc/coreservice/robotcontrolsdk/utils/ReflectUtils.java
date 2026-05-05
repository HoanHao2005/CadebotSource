package com.ubtechinc.coreservice.robotcontrolsdk.utils;

import com.google.gson.reflect.TypeToken;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ReflectUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004\"\u0006\b\u0000\u0010\u0006\u0018\u0001H\u0086\bJ$\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00060\b\"\u0006\b\u0000\u0010\u0006\u0018\u00012\u0006\u0010\t\u001a\u0002H\u0006H\u0086\b¢\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010\r\u001a\u00020\u000eJ!\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u0013\"\u0006\b\u0000\u0010\u0006\u0018\u00012\u0006\u0010\t\u001a\u0002H\u0006H\u0086\b¢\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\u00020\u0013\"\u0006\b\u0000\u0010\u0006\u0018\u00012\u0006\u0010\t\u001a\u0002H\u0006H\u0086\b¢\u0006\u0002\u0010\u0014J\u001e\u0010\u0016\u001a\u00020\u0013\"\u0006\b\u0000\u0010\u0006\u0018\u00012\u0006\u0010\t\u001a\u0002H\u0006H\u0086\b¢\u0006\u0002\u0010\u0014J\u001e\u0010\u0017\u001a\u00020\u0013\"\u0006\b\u0000\u0010\u0006\u0018\u00012\u0006\u0010\t\u001a\u0002H\u0006H\u0086\b¢\u0006\u0002\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/utils/ReflectUtils;", RobotConst.EMPTY_STR, "()V", "genericType", "Ljava/lang/reflect/Type;", "kotlin.jvm.PlatformType", "T", "getClass", "Ljava/lang/Class;", "t", "(Ljava/lang/Object;)Ljava/lang/Class;", "getType", "clasz", "index", RobotConst.EMPTY_STR, "getTypes", RobotConst.EMPTY_STR, "(Ljava/lang/Class;)[Ljava/lang/reflect/Type;", "isBasicType", RobotConst.EMPTY_STR, "(Ljava/lang/Object;)Z", "isJSONArray", "isJSONObject", "isStringType", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ReflectUtils {
    public static final ReflectUtils INSTANCE = new ReflectUtils();

    private ReflectUtils() {
    }

    public final Type[] getTypes(Class<Object> clasz) {
        Intrinsics.checkNotNullParameter(clasz, "clasz");
        Type genericSuperclass = clasz.getGenericSuperclass();
        if (genericSuperclass != null) {
            return ((ParameterizedType) genericSuperclass).getActualTypeArguments();
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
    }

    public final Type getType(Class<Object> clasz, int index) {
        Intrinsics.checkNotNullParameter(clasz, "clasz");
        Type[] types = getTypes(clasz);
        if (types == null) {
            return null;
        }
        if (!(types.length == 0)) {
            return types[index];
        }
        return null;
    }

    public final /* synthetic */ <T> Class<T> getClass(T t) {
        Intrinsics.reifiedOperationMarker(4, "T");
        return Object.class;
    }

    public final /* synthetic */ <T> Type genericType() {
        Intrinsics.needClassReification();
        return new TypeToken<T>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.utils.ReflectUtils.genericType.1
        }.getType();
    }

    public final /* synthetic */ <T> boolean isBasicType(T t) {
        Intrinsics.reifiedOperationMarker(4, "T");
        return Intrinsics.areEqual(Object.class, Byte.class) ? true : Intrinsics.areEqual(Object.class, Character.class) ? true : Intrinsics.areEqual(Object.class, Short.class) ? true : Intrinsics.areEqual(Object.class, Integer.class) ? true : Intrinsics.areEqual(Object.class, Long.class) ? true : Intrinsics.areEqual(Object.class, Integer.class) ? true : Intrinsics.areEqual(Object.class, Float.class) ? true : Intrinsics.areEqual(Object.class, Double.class);
    }

    public final /* synthetic */ <T> boolean isJSONObject(T t) {
        Intrinsics.reifiedOperationMarker(4, "T");
        if (Intrinsics.areEqual(Object.class, JSONObject.class)) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ <T> boolean isJSONArray(T t) {
        Intrinsics.reifiedOperationMarker(4, "T");
        if (Intrinsics.areEqual(Object.class, JSONArray.class)) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ <T> boolean isStringType(T t) {
        Intrinsics.reifiedOperationMarker(4, "T");
        return Intrinsics.areEqual(Object.class, String.class);
    }
}
