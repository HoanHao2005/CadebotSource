package com.ubtech.carbot.devconfigsdk.configs;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.ubtech.carbot.devconfigsdk.data.ConfigItemKey;
import com.ubtech.carbot.devconfigsdk.utils.SPHelper;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FaceRecDevConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0006H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\b\u0010\u0018\u001a\u00020\u0015H\u0007R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/ubtech/carbot/devconfigsdk/configs/FaceRecDevConfig;", RobotConst.EMPTY_STR, "()V", "configs", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "getConfigs", "()Ljava/util/Map;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "observer", "Landroid/database/ContentObserver;", "getObserver", "()Landroid/database/ContentObserver;", "setObserver", "(Landroid/database/ContentObserver;)V", "enableRotate180", "init", RobotConst.EMPTY_STR, "context", "Landroid/content/Context;", "unInit", "devconfigsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FaceRecDevConfig {
    public static final FaceRecDevConfig INSTANCE = new FaceRecDevConfig();
    private static final Map<String, Boolean> configs = new ConcurrentHashMap();
    private static final Handler handler = new Handler(Looper.getMainLooper());
    private static ContentObserver observer;

    private FaceRecDevConfig() {
    }

    public final Map<String, Boolean> getConfigs() {
        return configs;
    }

    public final ContentObserver getObserver() {
        return observer;
    }

    public final void setObserver(ContentObserver contentObserver) {
        observer = contentObserver;
    }

    public final Handler getHandler() {
        return handler;
    }

    @JvmStatic
    public static final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        configs.put(ConfigItemKey.KEY_FACE_REC_ROTATE_180, Boolean.valueOf(SPHelper.getBoolean(ConfigItemKey.KEY_FACE_REC_ROTATE_180, false)));
        ContentObserver it = observer;
        if (it != null) {
            SPHelper.removeListener(it);
        }
        observer = null;
        ContentObserver contentObserver = new ContentObserver(handler) { // from class: com.ubtech.carbot.devconfigsdk.configs.FaceRecDevConfig.init.2
            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange, Uri uri) {
                int index;
                super.onChange(selfChange, uri);
                Log.d("FaceRecDevConfig", "onChange key: " + uri);
                if (uri != null) {
                    String uriStr = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(uriStr, "uri.toString()");
                    if (!TextUtils.isEmpty(uriStr) && (index = StringsKt.lastIndexOf$default((CharSequence) uriStr, "/", 0, false, 6, (Object) null)) >= 0) {
                        String key = uriStr.substring(index + 1);
                        Intrinsics.checkNotNullExpressionValue(key, "this as java.lang.String).substring(startIndex)");
                        Log.d("FaceRecDevConfig", "onChange key: " + key);
                        if (!TextUtils.isEmpty(key) && FaceRecDevConfig.INSTANCE.getConfigs().containsKey(key)) {
                            Map<String, Boolean> configs2 = FaceRecDevConfig.INSTANCE.getConfigs();
                            Boolean bool = FaceRecDevConfig.INSTANCE.getConfigs().get(key);
                            configs2.put(key, Boolean.valueOf(SPHelper.getBoolean(key, bool != null ? bool.booleanValue() : false)));
                        }
                    }
                }
            }
        };
        observer = contentObserver;
        SPHelper.addListener(contentObserver);
    }

    @JvmStatic
    public static final void unInit() {
        ContentObserver it = observer;
        if (it != null) {
            SPHelper.removeListener(it);
        }
        observer = null;
    }

    @JvmStatic
    public static final boolean enableRotate180() {
        Boolean bool = configs.get(ConfigItemKey.KEY_FACE_REC_ROTATE_180);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
