package com.ubtechinc.coreservice.robotcontrol.message;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtraParams.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004J\u0010\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001e\u001a\u00020\u0018J\u0010\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u0011J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\u0018R \u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R)\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001a¨\u0006\""}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/ExtraParams;", RobotConst.EMPTY_STR, "()V", "conflictStategy", RobotConst.EMPTY_STR, "getConflictStategy$annotations", "getConflictStategy", "()I", "setConflictStategy", "(I)V", "fixConflictTimeout", RobotConst.EMPTY_STR, "getFixConflictTimeout", "()J", "setFixConflictTimeout", "(J)V", "ignoreConflictFail", RobotConst.EMPTY_STR, "getIgnoreConflictFail", "()Z", "setIgnoreConflictFail", "(Z)V", "others", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "getOthers", "()Ljava/util/Map;", "others$delegate", "Lkotlin/Lazy;", "get", "key", "push", RobotConst.EMPTY_STR, "value", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ExtraParams {
    private int conflictStategy;
    private boolean ignoreConflictFail;
    private long fixConflictTimeout = -2;

    /* JADX INFO: renamed from: others$delegate, reason: from kotlin metadata */
    private final Lazy others = LazyKt.lazy(new Function0<Map<String, String>>() { // from class: com.ubtechinc.coreservice.robotcontrol.message.ExtraParams$others$2
        @Override // kotlin.jvm.functions.Function0
        public final Map<String, String> invoke() {
            return new LinkedHashMap();
        }
    });

    public static /* synthetic */ void getConflictStategy$annotations() {
    }

    public final int getConflictStategy() {
        return this.conflictStategy;
    }

    public final void setConflictStategy(int i) {
        this.conflictStategy = i;
    }

    public final long getFixConflictTimeout() {
        return this.fixConflictTimeout;
    }

    public final void setFixConflictTimeout(long j) {
        this.fixConflictTimeout = j;
    }

    public final boolean getIgnoreConflictFail() {
        return this.ignoreConflictFail;
    }

    public final void setIgnoreConflictFail(boolean z) {
        this.ignoreConflictFail = z;
    }

    public static /* synthetic */ ExtraParams conflictStategy$default(ExtraParams extraParams, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return extraParams.conflictStategy(i);
    }

    public final ExtraParams conflictStategy(int conflictStategy) {
        this.conflictStategy = conflictStategy;
        return this;
    }

    public static /* synthetic */ ExtraParams fixConflictTimeout$default(ExtraParams extraParams, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = -2;
        }
        return extraParams.fixConflictTimeout(j);
    }

    public final ExtraParams fixConflictTimeout(long fixConflictTimeout) {
        this.fixConflictTimeout = fixConflictTimeout;
        return this;
    }

    public static /* synthetic */ ExtraParams ignoreConflictFail$default(ExtraParams extraParams, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return extraParams.ignoreConflictFail(z);
    }

    public final ExtraParams ignoreConflictFail(boolean ignoreConflictFail) {
        this.ignoreConflictFail = ignoreConflictFail;
        return this;
    }

    public final Map<String, String> getOthers() {
        return (Map) this.others.getValue();
    }

    public final void push(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        getOthers().put(key, value);
    }

    public final String get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getOthers().get(key);
    }
}
