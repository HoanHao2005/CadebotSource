package com.ubtechinc.coreservice.robotcontrolsdk.listener;

import androidx.core.app.NotificationCompat;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapConst;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;

/* JADX INFO: compiled from: OnUslamStatusChangedListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H&¨\u0006\n"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/listener/OnUslamStatusChangedListener;", RobotConst.EMPTY_STR, "onStatusChanged", RobotConst.EMPTY_STR, NotificationCompat.CATEGORY_STATUS, RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_X, RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_Y, MapJsonKey.POINTS.KEY_THETA, "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface OnUslamStatusChangedListener {
    void onStatusChanged(int status, float x, float y, float theta);

    /* JADX INFO: compiled from: OnUslamStatusChangedListener.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void onStatusChanged$default(OnUslamStatusChangedListener onUslamStatusChangedListener, int i, float f, float f2, float f3, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onStatusChanged");
            }
            if ((i2 & 1) != 0) {
                i = MapConst.USLAM_UN_RECEIVE;
            }
            if ((i2 & 2) != 0) {
                f = 0.0f;
            }
            if ((i2 & 4) != 0) {
                f2 = 0.0f;
            }
            if ((i2 & 8) != 0) {
                f3 = 0.0f;
            }
            onUslamStatusChangedListener.onStatusChanged(i, f, f2, f3);
        }
    }
}
