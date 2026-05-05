package com.ubtechinc.coreservice.robotcontrolsdk.wrapper;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.umap.data.MapJsonKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: ListWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000bH\u0016J\u0015\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016R!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/wrapper/ListWrapper;", "T", RobotConst.EMPTY_STR, "()V", MapJsonKey.POINTS.LIST, RobotConst.EMPTY_STR, "getList", "()Ljava/util/List;", "list$delegate", "Lkotlin/Lazy;", "add", RobotConst.EMPTY_STR, "data", "(Ljava/lang/Object;)V", "clear", "get", "index", RobotConst.EMPTY_STR, "(I)Ljava/lang/Object;", "listImpl", "remove", RobotConst.EMPTY_STR, "(Ljava/lang/Object;)Z", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class ListWrapper<T> {

    /* JADX INFO: renamed from: list$delegate, reason: from kotlin metadata */
    private final Lazy list = LazyKt.lazy(new Function0<List<T>>(this) { // from class: com.ubtechinc.coreservice.robotcontrolsdk.wrapper.ListWrapper$list$2
        final /* synthetic */ ListWrapper<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<T> invoke() {
            return this.this$0.listImpl();
        }
    });

    public final List<T> getList() {
        return (List) this.list.getValue();
    }

    public List<T> listImpl() {
        return new ArrayList();
    }

    public T get(int index) {
        return getList().get(index);
    }

    public void add(T data) {
        getList().iterator();
        if (!getList().contains(data)) {
            getList().add(data);
        }
    }

    public boolean remove(T data) {
        return getList().remove(data);
    }

    public void clear() {
        getList().clear();
    }
}
