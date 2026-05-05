package com.ubtechinc.coreservice.robotcontrol.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapProgress;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadarMsg.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B\u000f\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0016HÖ\u0001J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0016H\u0017R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006!"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/RadarMsg;", "Lcom/ubtechinc/coreservice/robotcontrol/message/IRoboMsg;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "min_distance", RobotConst.EMPTY_STR, "data_validity", RobotConst.EMPTY_STR, "(FZ)V", "getData_validity", "()Z", "setData_validity", "(Z)V", "getMin_distance", "()F", "setMin_distance", "(F)V", "component1", "component2", "copy", "describeContents", RobotConst.EMPTY_STR, "equals", MapProgress.PROGRESS_OTHER, RobotConst.EMPTY_STR, "hashCode", "toString", RobotConst.EMPTY_STR, "writeToParcel", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_FLAGS, "CREATOR", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class RadarMsg implements IRoboMsg {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean data_validity;
    private float min_distance;

    public static /* synthetic */ RadarMsg copy$default(RadarMsg radarMsg, float f, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            f = radarMsg.min_distance;
        }
        if ((i & 2) != 0) {
            z = radarMsg.data_validity;
        }
        return radarMsg.copy(f, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getMin_distance() {
        return this.min_distance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getData_validity() {
        return this.data_validity;
    }

    public final RadarMsg copy(float min_distance, boolean data_validity) {
        return new RadarMsg(min_distance, data_validity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadarMsg)) {
            return false;
        }
        RadarMsg radarMsg = (RadarMsg) other;
        return Intrinsics.areEqual((Object) Float.valueOf(this.min_distance), (Object) Float.valueOf(radarMsg.min_distance)) && this.data_validity == radarMsg.data_validity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    public int hashCode() {
        int iHashCode = Float.hashCode(this.min_distance) * 31;
        boolean z = this.data_validity;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    public RadarMsg(float min_distance, boolean data_validity) {
        this.min_distance = min_distance;
        this.data_validity = data_validity;
    }

    public final float getMin_distance() {
        return this.min_distance;
    }

    public final void setMin_distance(float f) {
        this.min_distance = f;
    }

    public final boolean getData_validity() {
        return this.data_validity;
    }

    public final void setData_validity(boolean z) {
        this.data_validity = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RadarMsg(Parcel parcel) {
        this(parcel.readFloat(), parcel.readBoolean());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeFloat(this.min_distance);
        parcel.writeBoolean(this.data_validity);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "RadarMsg(min_distance=" + this.min_distance + ", data_validity =" + this.data_validity + ")";
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrol.message.RadarMsg$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RadarMsg.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0017J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/RadarMsg$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/ubtechinc/coreservice/robotcontrol/message/RadarMsg;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", RobotConst.EMPTY_STR, "size", RobotConst.EMPTY_STR, "(I)[Lcom/ubtechinc/coreservice/robotcontrol/message/RadarMsg;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<RadarMsg> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadarMsg createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RadarMsg(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadarMsg[] newArray(int size) {
            return new RadarMsg[size];
        }
    }
}
