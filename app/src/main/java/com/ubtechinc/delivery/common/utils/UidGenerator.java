package com.ubtechinc.delivery.common.utils;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UidGenerator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/ubtechinc/delivery/common/utils/UidGenerator;", RobotConst.EMPTY_STR, "()V", "id", "Ljava/util/concurrent/atomic/AtomicLong;", "getId", "()Ljava/util/concurrent/atomic/AtomicLong;", "setId", "(Ljava/util/concurrent/atomic/AtomicLong;)V", "newId", RobotConst.EMPTY_STR, "newTimeId", RobotConst.EMPTY_STR, "uuid", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UidGenerator {
    public static final UidGenerator INSTANCE = new UidGenerator();
    private static AtomicLong id;

    private UidGenerator() {
    }

    public final AtomicLong getId() {
        return id;
    }

    public final void setId(AtomicLong atomicLong) {
        id = atomicLong;
    }

    public final String uuid() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        return string;
    }

    public final String newTimeId() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return new StringBuilder().append(jCurrentTimeMillis).append((int) (((Math.random() * ((double) 9)) + ((double) 1)) * ((double) 1000))).toString();
    }

    public final long newId() {
        if (id == null) {
            synchronized (UidGenerator.class) {
                if (id == null) {
                    id = new AtomicLong((System.currentTimeMillis() & 65535) + ((long) (((Math.random() * ((double) 9)) + ((double) 1)) * ((double) 1000))));
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        AtomicLong atomicLong = id;
        Intrinsics.checkNotNull(atomicLong);
        return atomicLong.getAndIncrement();
    }
}
