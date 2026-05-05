package com.ubtechinc.coreservice.robotcontrol.message;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ubtechinc.coreservice.robotcontrol.data.Heartbeat;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.umap.data.MapElementType;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RobotMsg.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0016\u001a\u00020\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/RobotMsg;", RobotConst.EMPTY_STR, FieldConst.TITLE, RobotConst.EMPTY_STR, "sessionid", "content", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getContent", "()Ljava/lang/Object;", "setContent", "(Ljava/lang/Object;)V", "next", "getNext", "()Lcom/ubtechinc/coreservice/robotcontrol/message/RobotMsg;", "setNext", "(Lcom/ubtechinc/coreservice/robotcontrol/message/RobotMsg;)V", "getSessionid", "()Ljava/lang/String;", "setSessionid", "(Ljava/lang/String;)V", "getTitle", "setTitle", MapElementType.POINT_RECYCLE, RobotConst.EMPTY_STR, "Companion", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RobotMsg {
    private static int poolSize;
    private static RobotMsg pools;
    private Object content;
    private transient RobotMsg next;

    @SerializedName("session_id")
    private String sessionid;
    private String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int POOL_SIZE = 50;
    private static final AtomicInteger id = new AtomicInteger((int) (((double) ((int) (System.currentTimeMillis() & 65535))) + (((Math.random() * ((double) 9)) + ((double) 1)) * ((double) 1000))));
    private static final RobotMsg HEARBEAT = new RobotMsg(Heartbeat.MSG_SEND, null, null);

    public RobotMsg(String title, String sessionid, Object content) {
        this.title = title;
        this.sessionid = sessionid;
        this.content = content;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final String getSessionid() {
        return this.sessionid;
    }

    public final void setSessionid(String str) {
        this.sessionid = str;
    }

    public final Object getContent() {
        return this.content;
    }

    public final void setContent(Object obj) {
        this.content = obj;
    }

    public final RobotMsg getNext() {
        return this.next;
    }

    public final void setNext(RobotMsg robotMsg) {
        this.next = robotMsg;
    }

    public final void recycle() {
        this.title = null;
        this.sessionid = null;
        this.content = null;
        synchronized (RobotMsg.class) {
            int i = poolSize;
            if (i < POOL_SIZE) {
                this.next = pools;
                pools = this;
                poolSize = i + 1;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: RobotMsg.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u001aJ$\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001J\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004J&\u0010 \u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0002J$\u0010!\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\n\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/RobotMsg$Companion;", RobotConst.EMPTY_STR, "()V", "HEARBEAT", "Lcom/ubtechinc/coreservice/robotcontrol/message/RobotMsg;", "getHEARBEAT", "()Lcom/ubtechinc/coreservice/robotcontrol/message/RobotMsg;", "POOL_SIZE", RobotConst.EMPTY_STR, "getPOOL_SIZE", "()I", "id", "Ljava/util/concurrent/atomic/AtomicInteger;", "getId", "()Ljava/util/concurrent/atomic/AtomicInteger;", "poolSize", "getPoolSize", "setPoolSize", "(I)V", "pools", "getPools", "setPools", "(Lcom/ubtechinc/coreservice/robotcontrol/message/RobotMsg;)V", "clear", RobotConst.EMPTY_STR, "newSessionId", RobotConst.EMPTY_STR, "obtain", FieldConst.TITLE, "seesionId", "data", "obtainHeartbeat", "obtainInner", "obtainResult", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getPOOL_SIZE() {
            return RobotMsg.POOL_SIZE;
        }

        public final int getPoolSize() {
            return RobotMsg.poolSize;
        }

        public final void setPoolSize(int i) {
            RobotMsg.poolSize = i;
        }

        public final RobotMsg getPools() {
            return RobotMsg.pools;
        }

        public final void setPools(RobotMsg robotMsg) {
            RobotMsg.pools = robotMsg;
        }

        public final AtomicInteger getId() {
            return RobotMsg.id;
        }

        public final RobotMsg getHEARBEAT() {
            return RobotMsg.HEARBEAT;
        }

        public final RobotMsg obtainHeartbeat() {
            return getHEARBEAT();
        }

        public final RobotMsg obtainResult(String title, String seesionId, Object data) {
            Intrinsics.checkNotNullParameter(title, "title");
            return obtainInner(title, seesionId, data);
        }

        public final RobotMsg obtain(String title, String seesionId, Object data) {
            String tempSessionId;
            Intrinsics.checkNotNullParameter(title, "title");
            if (TextUtils.equals(Heartbeat.MSG_SEND, title)) {
                tempSessionId = null;
            } else if (TextUtils.isEmpty(seesionId)) {
                tempSessionId = newSessionId();
            } else {
                tempSessionId = seesionId;
            }
            return obtainInner(title, tempSessionId, data);
        }

        private final RobotMsg obtainInner(String title, String seesionId, Object data) {
            synchronized (RobotMsg.class) {
                if (RobotMsg.INSTANCE.getPools() != null) {
                    RobotMsg msg = RobotMsg.INSTANCE.getPools();
                    Companion companion = RobotMsg.INSTANCE;
                    RobotMsg pools = RobotMsg.INSTANCE.getPools();
                    Intrinsics.checkNotNull(pools);
                    companion.setPools(pools.getNext());
                    Intrinsics.checkNotNull(msg);
                    msg.setNext(null);
                    msg.setTitle(title);
                    msg.setSessionid(seesionId);
                    msg.setContent(data);
                    RobotMsg.INSTANCE.setPoolSize(r3.getPoolSize() - 1);
                    return msg;
                }
                Unit unit = Unit.INSTANCE;
                return new RobotMsg(title, seesionId, data);
            }
        }

        public final void clear() {
            synchronized (RobotMsg.class) {
                while (RobotMsg.INSTANCE.getPools() != null) {
                    RobotMsg tmp = RobotMsg.INSTANCE.getPools();
                    Companion companion = RobotMsg.INSTANCE;
                    RobotMsg pools = RobotMsg.INSTANCE.getPools();
                    Intrinsics.checkNotNull(pools);
                    companion.setPools(pools.getNext());
                    Intrinsics.checkNotNull(tmp);
                    tmp.setContent(null);
                    tmp.setTitle(null);
                    tmp.setSessionid(null);
                    tmp.setNext(null);
                }
                RobotMsg.INSTANCE.setPoolSize(0);
                Unit unit = Unit.INSTANCE;
            }
        }

        public final String newSessionId() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            return string;
        }
    }
}
