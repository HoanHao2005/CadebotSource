package com.ubtechinc.coreservice.robotcontrolsdk.wrapper;

import com.ubtech.carbot.devconfigsdk.configs.LogConfig;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.data.MapJsonKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RobotListenerMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J!\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0002\u0010\u0012J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0007J\u001e\u0010\u0014\u001a\u00020\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\u0015\u001a\u00020\u000eJ\"\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b2\u0006\u0010\u0013\u001a\u00020\u0005JH\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007J8\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\u001f\u001a\u00020\u000eJ\u000e\u0010 \u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0007J\u000e\u0010!\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0007R7\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\""}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotListenerMap;", RobotConst.EMPTY_STR, "()V", MapJsonKey.KEY_MAP_INFO, RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "Ljava/util/ArrayList;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotMsgListener;", "Lkotlin/collections/ArrayList;", "getMap", "()Ljava/util/Map;", "map$delegate", "Lkotlin/Lazy;", "add", RobotConst.EMPTY_STR, "titles", RobotConst.EMPTY_STR, "listener", "([Ljava/lang/String;Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotMsgListener;)V", FieldConst.TITLE, "addInner", "clearListener", "get", "notify", "statusCode", RobotConst.EMPTY_STR, "responseCode", FieldConst.SESSION_ID, "errMsg", "msg", "notifyFail", "onServiceDisconnectd", "remove", "removeInner", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RobotListenerMap {

    /* JADX INFO: renamed from: map$delegate, reason: from kotlin metadata */
    private final Lazy map = LazyKt.lazy(new Function0<ConcurrentHashMap<String, ArrayList<RobotMsgListener>>>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.wrapper.RobotListenerMap$map$2
        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, ArrayList<RobotMsgListener>> invoke() {
            return new ConcurrentHashMap<>();
        }
    });

    public final Map<String, ArrayList<RobotMsgListener>> getMap() {
        return (Map) this.map.getValue();
    }

    public final ArrayList<RobotMsgListener> get(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        return getMap().get(title);
    }

    public final void onServiceDisconnectd() {
    }

    public static /* synthetic */ void notifyFail$default(RobotListenerMap robotListenerMap, int i, String str, String str2, String str3, RobotMsgListener robotMsgListener, int i2, Object obj) {
        String str4;
        RobotMsgListener robotMsgListener2;
        if ((i2 & 8) == 0) {
            str4 = str3;
        } else {
            str4 = null;
        }
        if ((i2 & 16) == 0) {
            robotMsgListener2 = robotMsgListener;
        } else {
            robotMsgListener2 = null;
        }
        robotListenerMap.notifyFail(i, str, str2, str4, robotMsgListener2);
    }

    public final void notifyFail(int statusCode, String title, String sessionId, String errMsg, RobotMsgListener listener) {
        Intrinsics.checkNotNullParameter(title, "title");
        notify(statusCode, title, -1, sessionId, errMsg, null, listener);
    }

    public static /* synthetic */ void notify$default(RobotListenerMap robotListenerMap, int i, String str, int i2, String str2, String str3, Object obj, RobotMsgListener robotMsgListener, int i3, Object obj2) {
        RobotMsgListener robotMsgListener2;
        if ((i3 & 64) == 0) {
            robotMsgListener2 = robotMsgListener;
        } else {
            robotMsgListener2 = null;
        }
        robotListenerMap.notify(i, str, i2, str2, str3, obj, robotMsgListener2);
    }

    public final void notify(int statusCode, String title, int responseCode, String sessionId, String errMsg, Object msg, RobotMsgListener listener) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (listener != null) {
            listener.onReceiveMsg(statusCode, title, responseCode, sessionId, errMsg, msg);
            return;
        }
        synchronized (RobotListenerMap.class) {
            ArrayList<RobotMsgListener> arrayList = get(title);
            if (arrayList == null) {
                return;
            }
            Iterator<RobotMsgListener> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "list.iterator()");
            while (it.hasNext()) {
                RobotMsgListener next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "it.next()");
                RobotMsgListener item = next;
                if (item == null) {
                    it.remove();
                } else {
                    try {
                        item.onReceiveMsg(statusCode, title, responseCode, sessionId, errMsg, msg);
                    } catch (Throwable e) {
                        e.printStackTrace();
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void add(String title, RobotMsgListener listener) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(listener, "listener");
        addInner(title, listener);
    }

    public final void add(String[] titles, RobotMsgListener listener) {
        Intrinsics.checkNotNullParameter(titles, "titles");
        Intrinsics.checkNotNullParameter(listener, "listener");
        for (String item : titles) {
            addInner(item, listener);
        }
    }

    public final void remove(RobotMsgListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        removeInner(listener);
    }

    public static /* synthetic */ void addInner$default(RobotListenerMap robotListenerMap, String str, RobotMsgListener robotMsgListener, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            robotMsgListener = null;
        }
        robotListenerMap.addInner(str, robotMsgListener);
    }

    public final void addInner(String title, RobotMsgListener listener) {
        if (LogConfig.enableTcpRw()) {
            LogUtils.d("RobotListenerMap addListener addInner title: " + title + ", listener: " + listener);
        }
        if (listener == null || title == null) {
            return;
        }
        synchronized (RobotListenerMap.class) {
            if (LogConfig.enableTcpRw()) {
                LogUtils.d("RobotListenerMap addListener addInner 222 title: " + title + ", listener: " + listener);
            }
            if (LogConfig.enableTcpRw()) {
                LogUtils.d("RobotListenerMap addListener addInner 333 title: " + title + ", listener: " + listener);
            }
            ArrayList<RobotMsgListener> arrayList = getMap().get(title);
            if (arrayList == null) {
                ArrayList<RobotMsgListener> arrayList2 = new ArrayList<>();
                arrayList2.add(listener);
                getMap().put(title, arrayList2);
            } else if (arrayList.contains(listener)) {
                Unit unit = Unit.INSTANCE;
            } else {
                Boolean.valueOf(arrayList.add(listener));
            }
        }
    }

    public final void removeInner(RobotMsgListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (RobotListenerMap.class) {
            Iterator<Map.Entry<String, ArrayList<RobotMsgListener>>> it = getMap().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, ArrayList<RobotMsgListener>> next = it.next();
                if (next == null) {
                    it.remove();
                } else {
                    ArrayList<RobotMsgListener> value = next.getValue();
                    if (value == null || value.isEmpty()) {
                        it.remove();
                    } else {
                        Iterator<RobotMsgListener> it2 = value.iterator();
                        while (it2.hasNext()) {
                            RobotMsgListener listItem = it2.next();
                            if (listItem == null) {
                                it2.remove();
                            } else if (Intrinsics.areEqual(listItem, listener)) {
                                it2.remove();
                            }
                        }
                        if (value.isEmpty()) {
                            it.remove();
                        }
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void clearListener() {
        synchronized (RobotListenerMap.class) {
            Iterator<Map.Entry<String, ArrayList<RobotMsgListener>>> it = getMap().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, ArrayList<RobotMsgListener>> next = it.next();
                if (next == null) {
                    it.remove();
                } else {
                    ArrayList<RobotMsgListener> value = next.getValue();
                    if (value == null || value.isEmpty()) {
                        it.remove();
                    } else {
                        Iterator<RobotMsgListener> it2 = value.iterator();
                        while (it2.hasNext()) {
                            RobotMsgListener listItem = it2.next();
                            if (listItem == null) {
                                it2.remove();
                            } else {
                                it2.remove();
                            }
                        }
                        it.remove();
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
