package com.ubtechinc.coreservice.robotcontrolsdk.encoder;

import com.google.gson.Gson;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: JsonEncoder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001J\u0012\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/encoder/JsonEncoder;", RobotConst.EMPTY_STR, "()V", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "gson$delegate", "Lkotlin/Lazy;", "encode", RobotConst.EMPTY_STR, "data", "encodeObj", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class JsonEncoder {
    public static final JsonEncoder INSTANCE = new JsonEncoder();

    /* JADX INFO: renamed from: gson$delegate, reason: from kotlin metadata */
    private static final Lazy gson = LazyKt.lazy(new Function0<Gson>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.encoder.JsonEncoder$gson$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Gson invoke() {
            return new Gson();
        }
    });

    private JsonEncoder() {
    }

    public final Gson getGson() {
        return (Gson) gson.getValue();
    }

    public final String encodeObj(Object data) {
        if (data == null) {
            return null;
        }
        return getGson().toJson(data);
    }

    public final String encode(Object data) {
        if (data == null) {
            return null;
        }
        if (data instanceof String) {
            return (String) data;
        }
        return getGson().toJson(data);
    }
}
