package com.ubtechinc.coreservice.robotcontrol.message.map;

import android.os.Parcel;
import android.os.Parcelable;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.IRoboMsg;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapProgress.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0013\b\u0016\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B\u001b\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0012\u001a\u00020\tH\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\tH\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapProgress;", "Lcom/ubtechinc/coreservice/robotcontrol/message/IRoboMsg;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "progress", RobotConst.EMPTY_STR, "(Ljava/lang/String;)V", "responseCode", RobotConst.EMPTY_STR, "(Ljava/lang/String;I)V", "getProgress", "()Ljava/lang/String;", "setProgress", "getResponseCode", "()I", "setResponseCode", "(I)V", "describeContents", "toString", "writeToParcel", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_FLAGS, "CREATOR", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MapProgress implements IRoboMsg {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String PROGRESS_BEGAN = "began";
    public static final String PROGRESS_DOWN_CHARGE_ING = "down_charge_ing";
    public static final String PROGRESS_DOWN_CHARGE_SUCCESS = "down_charge_success";
    public static final String PROGRESS_ENDED = "ended";
    public static final String PROGRESS_LOCATION_CHANGED = "location-changed";
    public static final String PROGRESS_MULTI_NAV_AVOIDING = "multi_nav_avoiding";
    public static final String PROGRESS_MULTI_NAV_CONTINUE = "multi_nav_continue";
    public static final String PROGRESS_MULTI_NAV_FAIL = "multi_nav_fail";
    public static final String PROGRESS_MULTI_NAV_SCHEDULE_FAIL = "multi_nav_schedule_fail";
    public static final String PROGRESS_OBSTACLE = "obstacle";
    public static final String PROGRESS_OBSTACLE_CLEAR = "obstacle-clear";
    public static final String PROGRESS_OTHER = "other";
    public static final String PROGRESS_TCP_UN_CONNECTED = "tcp un connected";
    public static final String PROGRESS_TO_CHARGE = "to_charge";
    public static final String PROGRESS_TO_DOCK = "to_dock";
    public static final String PROGRESS_WAITING_BEGIN = "waiting begin";
    private String progress;
    private int responseCode;

    public MapProgress() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public MapProgress(String progress, int responseCode) {
        this.progress = progress;
        this.responseCode = responseCode;
    }

    public /* synthetic */ MapProgress(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? 0 : i);
    }

    public final String getProgress() {
        return this.progress;
    }

    public final int getResponseCode() {
        return this.responseCode;
    }

    public final void setProgress(String str) {
        this.progress = str;
    }

    public final void setResponseCode(int i) {
        this.responseCode = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapProgress(Parcel parcel) {
        this(parcel.readString(), parcel.readInt());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    public MapProgress(String progress) {
        this(progress, 0);
    }

    public /* synthetic */ MapProgress(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.progress);
        parcel.writeInt(this.responseCode);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "MapProgress(progress=" + this.progress + ", responseCode=" + this.responseCode + ")";
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrol.message.map.MapProgress$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MapProgress.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001d\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapProgress$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapProgress;", "()V", "PROGRESS_BEGAN", RobotConst.EMPTY_STR, "PROGRESS_DOWN_CHARGE_ING", "PROGRESS_DOWN_CHARGE_SUCCESS", "PROGRESS_ENDED", "PROGRESS_LOCATION_CHANGED", "PROGRESS_MULTI_NAV_AVOIDING", "PROGRESS_MULTI_NAV_CONTINUE", "PROGRESS_MULTI_NAV_FAIL", "PROGRESS_MULTI_NAV_SCHEDULE_FAIL", "PROGRESS_OBSTACLE", "PROGRESS_OBSTACLE_CLEAR", "PROGRESS_OTHER", "PROGRESS_TCP_UN_CONNECTED", "PROGRESS_TO_CHARGE", "PROGRESS_TO_DOCK", "PROGRESS_WAITING_BEGIN", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", RobotConst.EMPTY_STR, "size", RobotConst.EMPTY_STR, "(I)[Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapProgress;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<MapProgress> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MapProgress createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MapProgress(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MapProgress[] newArray(int size) {
            return new MapProgress[size];
        }
    }
}
