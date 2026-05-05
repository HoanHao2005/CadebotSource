package com.ubtechinc.coreservice.robotcontrolsdk.conflict;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import kotlin.Metadata;

/* JADX INFO: compiled from: IMapConflictFixer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\n"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/conflict/IMapConflictFixer;", RobotConst.EMPTY_STR, "buildFixConflictTask", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", FieldConst.TITLE, RobotConst.EMPTY_STR, "fixConflict", RobotConst.EMPTY_STR, "isRequestConflict", RobotConst.EMPTY_STR, "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IMapConflictFixer {
    AsyncTask<?, ?> buildFixConflictTask(String title);

    int fixConflict(String title);

    boolean isRequestConflict(String title);
}
