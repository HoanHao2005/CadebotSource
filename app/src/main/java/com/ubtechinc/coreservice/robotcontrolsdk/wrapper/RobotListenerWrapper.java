package com.ubtechinc.coreservice.robotcontrolsdk.wrapper;

import android.text.TextUtils;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapProgress;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.umap.data.MapElementType;
import java.util.Comparator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RobotListenerWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001-BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\fJ\u0011\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u0000H\u0096\u0002J\u0013\u0010(\u001a\u00020)2\b\u0010'\u001a\u0004\u0018\u00010\u0006H\u0096\u0002J\u0006\u0010*\u001a\u00020)J\u0006\u0010+\u001a\u00020,R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#¨\u0006."}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotListenerWrapper;", RobotConst.EMPTY_STR, FieldConst.TITLE, RobotConst.EMPTY_STR, FieldConst.SESSION_ID, "listener", RobotConst.EMPTY_STR, FieldConst.PRIORITY, RobotConst.EMPTY_STR, FieldConst.WAIT_TIME, RobotConst.EMPTY_STR, "waitStartTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;IJJ)V", "getListener", "()Ljava/lang/Object;", "setListener", "(Ljava/lang/Object;)V", "next", "getNext", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotListenerWrapper;", "setNext", "(Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotListenerWrapper;)V", "getPriority", "()I", "setPriority", "(I)V", "getSessionId", "()Ljava/lang/String;", "setSessionId", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getWaitStartTime", "()J", "setWaitStartTime", "(J)V", "getWaitTime", "setWaitTime", "compareTo", MapProgress.PROGRESS_OTHER, "equals", RobotConst.EMPTY_STR, "isTimeout", MapElementType.POINT_RECYCLE, RobotConst.EMPTY_STR, "Companion", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RobotListenerWrapper implements Comparable<RobotListenerWrapper> {
    private static int poolSize;
    private static RobotListenerWrapper pools;
    private Object listener;
    private RobotListenerWrapper next;
    private int priority;
    private String sessionId;
    private String title;
    private long waitStartTime;
    private long waitTime;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int POOL_SIZE = 50;
    private static final Lazy<Comparator<RobotListenerWrapper>> wrapComapretor$delegate = LazyKt.lazy(RobotListenerWrapper$Companion$wrapComapretor$2.INSTANCE);

    public RobotListenerWrapper(String title, String sessionId, Object listener, int priority, long waitTime, long waitStartTime) {
        this.title = title;
        this.sessionId = sessionId;
        this.listener = listener;
        this.priority = priority;
        this.waitTime = waitTime;
        this.waitStartTime = waitStartTime;
    }

    public /* synthetic */ RobotListenerWrapper(String str, String str2, Object obj, int i, long j, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, obj, (i2 & 8) != 0 ? 10 : i, (i2 & 16) != 0 ? -1L : j, (i2 & 32) != 0 ? 0L : j2);
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public final Object getListener() {
        return this.listener;
    }

    public final void setListener(Object obj) {
        this.listener = obj;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final long getWaitTime() {
        return this.waitTime;
    }

    public final void setWaitTime(long j) {
        this.waitTime = j;
    }

    public final long getWaitStartTime() {
        return this.waitStartTime;
    }

    public final void setWaitStartTime(long j) {
        this.waitStartTime = j;
    }

    public final RobotListenerWrapper getNext() {
        return this.next;
    }

    public final void setNext(RobotListenerWrapper robotListenerWrapper) {
        this.next = robotListenerWrapper;
    }

    public final boolean isTimeout() {
        if (this.waitTime == -1) {
            return false;
        }
        boolean res = System.currentTimeMillis() - this.waitStartTime >= this.waitTime;
        return res;
    }

    public final void recycle() {
        this.title = null;
        this.sessionId = null;
        this.listener = null;
        this.waitTime = -1L;
        this.priority = 10;
        synchronized (RobotListenerWrapper.class) {
            int i = poolSize;
            if (i < POOL_SIZE) {
                this.next = pools;
                pools = this;
                poolSize = i + 1;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: RobotListenerWrapper.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004J6\u0010\u001b\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u00012\b\b\u0002\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010 \u001a\u00020!R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0006\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotListenerWrapper$Companion;", RobotConst.EMPTY_STR, "()V", "POOL_SIZE", RobotConst.EMPTY_STR, "getPOOL_SIZE", "()I", "poolSize", "getPoolSize", "setPoolSize", "(I)V", "pools", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotListenerWrapper;", "getPools", "()Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotListenerWrapper;", "setPools", "(Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/RobotListenerWrapper;)V", "wrapComapretor", "Ljava/util/Comparator;", "getWrapComapretor", "()Ljava/util/Comparator;", "wrapComapretor$delegate", "Lkotlin/Lazy;", "clear", RobotConst.EMPTY_STR, "correctPriority", FieldConst.PRIORITY, "obtain", FieldConst.TITLE, RobotConst.EMPTY_STR, FieldConst.SESSION_ID, "listener", FieldConst.WAIT_TIME, RobotConst.EMPTY_STR, "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RobotListenerWrapper getPools() {
            return RobotListenerWrapper.pools;
        }

        public final void setPools(RobotListenerWrapper robotListenerWrapper) {
            RobotListenerWrapper.pools = robotListenerWrapper;
        }

        public final int getPoolSize() {
            return RobotListenerWrapper.poolSize;
        }

        public final void setPoolSize(int i) {
            RobotListenerWrapper.poolSize = i;
        }

        public final int getPOOL_SIZE() {
            return RobotListenerWrapper.POOL_SIZE;
        }

        public final Comparator<RobotListenerWrapper> getWrapComapretor() {
            return (Comparator) RobotListenerWrapper.wrapComapretor$delegate.getValue();
        }

        public final int correctPriority(int priority) {
            if (priority < 0) {
                return 0;
            }
            if (priority > 0) {
                return 100;
            }
            return priority;
        }

        public static /* synthetic */ RobotListenerWrapper obtain$default(Companion companion, String str, String str2, Object obj, int i, long j, int i2, Object obj2) {
            int i3;
            long j2;
            if ((i2 & 8) == 0) {
                i3 = i;
            } else {
                i3 = 10;
            }
            if ((i2 & 16) == 0) {
                j2 = j;
            } else {
                j2 = -1;
            }
            return companion.obtain(str, str2, obj, i3, j2);
        }

        public final RobotListenerWrapper obtain(String title, String sessionId, Object listener, int priority, long waitTime) throws Throwable {
            RobotListenerWrapper obj;
            Intrinsics.checkNotNullParameter(listener, "listener");
            synchronized (RobotListenerWrapper.class) {
                try {
                    try {
                        if (RobotListenerWrapper.INSTANCE.getPools() != null) {
                            try {
                                obj = RobotListenerWrapper.INSTANCE.getPools();
                                Companion companion = RobotListenerWrapper.INSTANCE;
                                RobotListenerWrapper pools = RobotListenerWrapper.INSTANCE.getPools();
                                Intrinsics.checkNotNull(pools);
                                companion.setPools(pools.getNext());
                                Intrinsics.checkNotNull(obj);
                                obj.setNext(null);
                            } catch (Throwable th) {
                                th = th;
                            }
                            try {
                                obj.setTitle(title);
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                            try {
                                obj.setSessionId(sessionId);
                                obj.setListener(listener);
                                obj.setPriority(RobotListenerWrapper.INSTANCE.correctPriority(priority));
                                obj.setWaitTime(waitTime);
                                obj.setWaitStartTime(System.currentTimeMillis());
                                RobotListenerWrapper.INSTANCE.setPoolSize(r2.getPoolSize() - 1);
                                return obj;
                            } catch (Throwable th3) {
                                th = th3;
                                throw th;
                            }
                        }
                        return new RobotListenerWrapper(title, sessionId, listener, RobotListenerWrapper.INSTANCE.correctPriority(priority), waitTime, System.currentTimeMillis());
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        }

        public final void clear() {
            synchronized (RobotListenerWrapper.class) {
                while (RobotListenerWrapper.INSTANCE.getPools() != null) {
                    RobotListenerWrapper tmp = RobotListenerWrapper.INSTANCE.getPools();
                    Companion companion = RobotListenerWrapper.INSTANCE;
                    RobotListenerWrapper pools = RobotListenerWrapper.INSTANCE.getPools();
                    Intrinsics.checkNotNull(pools);
                    companion.setPools(pools.getNext());
                    Intrinsics.checkNotNull(tmp);
                    tmp.setListener(null);
                    tmp.setTitle(null);
                    tmp.setSessionId(null);
                    tmp.setNext(null);
                }
                RobotListenerWrapper.INSTANCE.setPoolSize(0);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public boolean equals(Object other) {
        Object obj;
        if (other == null || !(other instanceof RobotListenerWrapper) || !TextUtils.equals(this.title, ((RobotListenerWrapper) other).title) || (obj = this.listener) == null) {
            return false;
        }
        Intrinsics.checkNotNull(obj);
        if (!obj.equals(((RobotListenerWrapper) other).listener)) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Comparable
    public int compareTo(RobotListenerWrapper other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int i = this.priority;
        int i2 = other.priority;
        if (i > i2) {
            return -1;
        }
        return i < i2 ? 1 : 0;
    }
}
