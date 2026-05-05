package com.ubtechinc.coreservice.robotcontrolsdk.wrapper;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: SyncListWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0015\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\fJ\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/SyncListWrapper;", "T", "Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/ListWrapper;", "()V", "add", RobotConst.EMPTY_STR, "data", "(Ljava/lang/Object;)V", "clear", "get", "index", RobotConst.EMPTY_STR, "(I)Ljava/lang/Object;", "remove", RobotConst.EMPTY_STR, "(Ljava/lang/Object;)Z", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SyncListWrapper<T> extends ListWrapper<T> {
    @Override // com.ubtechinc.coreservice.robotcontrolsdk.wrapper.ListWrapper
    public T get(int index) {
        T t;
        synchronized (this) {
            t = getList().get(index);
        }
        return t;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.wrapper.ListWrapper
    public void add(T data) {
        synchronized (this) {
            super.add(data);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.wrapper.ListWrapper
    public boolean remove(T data) {
        boolean zRemove;
        synchronized (this) {
            zRemove = super.remove(data);
        }
        return zRemove;
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.wrapper.ListWrapper
    public void clear() {
        synchronized (this) {
            super.clear();
            Unit unit = Unit.INSTANCE;
        }
    }
}
