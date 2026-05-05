package com.ubtechinc.coreservice.robotcontrolsdk.utils;

import android.os.Bundle;
import android.os.Parcelable;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.encoder.JsonEncoder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MsgUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001¨\u0006\b"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/utils/MsgUtils;", RobotConst.EMPTY_STR, "()V", "appendContent", RobotConst.EMPTY_STR, "data", "Landroid/os/Bundle;", "msg", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MsgUtils {
    public static final MsgUtils INSTANCE = new MsgUtils();

    private MsgUtils() {
    }

    public final void appendContent(Bundle data, Object msg) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (msg != null) {
            if (msg instanceof Parcelable) {
                data.putInt("messageType", 27);
                data.putString("message", JsonEncoder.INSTANCE.encodeObj(msg));
                return;
            }
            if (msg instanceof String) {
                data.putInt("messageType", 1);
                data.putString("message", (String) msg);
                return;
            }
            if (msg instanceof Integer) {
                data.putInt("messageType", 2);
                data.putInt("message", ((Number) msg).intValue());
                return;
            }
            if (msg instanceof Boolean) {
                data.putInt("messageType", 3);
                data.putBoolean("message", ((Boolean) msg).booleanValue());
                return;
            }
            if (msg instanceof Long) {
                data.putInt("messageType", 4);
                data.putLong("message", ((Number) msg).longValue());
                return;
            }
            if (msg instanceof Float) {
                data.putInt("messageType", 5);
                data.putFloat("message", ((Number) msg).floatValue());
                return;
            }
            if (msg instanceof Double) {
                data.putInt("messageType", 6);
                data.putDouble("message", ((Number) msg).doubleValue());
                return;
            }
            if (msg instanceof Byte) {
                data.putInt("messageType", 7);
                data.putByte("message", ((Number) msg).byteValue());
                return;
            }
            if (msg instanceof Short) {
                data.putInt("messageType", 8);
                data.putShort("message", ((Number) msg).shortValue());
                return;
            }
            if (msg instanceof Object[]) {
                data.putInt("messageType", 28);
                data.putString("message", JsonEncoder.INSTANCE.encodeObj(msg));
                return;
            }
            if (msg instanceof int[]) {
                data.putInt("messageType", 11);
                data.putIntArray("message", (int[]) msg);
                return;
            }
            if (msg instanceof boolean[]) {
                data.putInt("messageType", 12);
                data.putBooleanArray("message", (boolean[]) msg);
                return;
            }
            if (msg instanceof long[]) {
                data.putInt("messageType", 13);
                data.putLongArray("message", (long[]) msg);
                return;
            }
            if (msg instanceof byte[]) {
                data.putInt("messageType", 16);
                data.putByteArray("message", (byte[]) msg);
                return;
            }
            if (msg instanceof float[]) {
                data.putInt("messageType", 14);
                data.putFloatArray("message", (float[]) msg);
                return;
            }
            if (msg instanceof double[]) {
                data.putInt("messageType", 15);
                data.putDoubleArray("message", (double[]) msg);
                return;
            }
            if (msg instanceof short[]) {
                data.putInt("messageType", 17);
                data.putShortArray("message", (short[]) msg);
                return;
            }
            if (msg instanceof List) {
                data.putInt("messageType", 28);
                data.putString("message", JsonEncoder.INSTANCE.encodeObj(msg));
            } else if (msg instanceof JSONObject) {
                data.putInt("messageType", 27);
                data.putString("message", ((JSONObject) msg).toString());
            } else if (msg instanceof JSONArray) {
                data.putInt("messageType", 28);
                data.putString("message", ((JSONArray) msg).toString());
            }
        }
    }
}
