package com.ubtechinc.coreservice.robotcontrol.message.map;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.IRoboMsg;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrol.message.map.RequestNavLiftMsg, reason: from toString */
/* JADX INFO: compiled from: RequestNavLiftMsg.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B'\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0015\u001a\u00020\tH\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\tH\u0016R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/RequestNavLiftMsg;", "Lcom/ubtechinc/coreservice/robotcontrol/message/IRoboMsg;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "currentPose", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/LiftPose;", "destPose", "task_type", RobotConst.EMPTY_STR, "(Lcom/ubtechinc/coreservice/robotcontrol/message/map/LiftPose;Lcom/ubtechinc/coreservice/robotcontrol/message/map/LiftPose;I)V", "getCurrentPose", "()Lcom/ubtechinc/coreservice/robotcontrol/message/map/LiftPose;", "setCurrentPose", "(Lcom/ubtechinc/coreservice/robotcontrol/message/map/LiftPose;)V", "getDestPose", "setDestPose", "getTask_type", "()I", "setTask_type", "(I)V", "describeContents", "toString", RobotConst.EMPTY_STR, "writeToParcel", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_FLAGS, "CREATOR", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RequestNavToMsg implements IRoboMsg {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("current_pose")
    private LiftPose currentPose;

    @SerializedName("dest_pose")
    private LiftPose destPose;
    private int task_type;

    public RequestNavToMsg() {
        this(null, null, 0, 7, null);
    }

    public RequestNavToMsg(LiftPose currentPose, LiftPose destPose, int task_type) {
        this.currentPose = currentPose;
        this.destPose = destPose;
        this.task_type = task_type;
    }

    public /* synthetic */ RequestNavToMsg(LiftPose liftPose, LiftPose liftPose2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : liftPose, (i2 & 2) != 0 ? null : liftPose2, (i2 & 4) != 0 ? 4 : i);
    }

    public final LiftPose getCurrentPose() {
        return this.currentPose;
    }

    public final void setCurrentPose(LiftPose liftPose) {
        this.currentPose = liftPose;
    }

    public final LiftPose getDestPose() {
        return this.destPose;
    }

    public final void setDestPose(LiftPose liftPose) {
        this.destPose = liftPose;
    }

    public final int getTask_type() {
        return this.task_type;
    }

    public final void setTask_type(int i) {
        this.task_type = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RequestNavToMsg(Parcel parcel) {
        this((LiftPose) parcel.readParcelable(LiftPose.class.getClassLoader()), (LiftPose) parcel.readParcelable(LiftPose.class.getClassLoader()), parcel.readInt());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(this.currentPose, flags);
        parcel.writeParcelable(this.destPose, flags);
        parcel.writeInt(this.task_type);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "RequestNavToMsg(currentPose=" + this.currentPose + ", destPose=" + this.destPose + ")";
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrol.message.map.RequestNavLiftMsg$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RequestNavLiftMsg.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/RequestNavLiftMsg$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/RequestNavLiftMsg;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", RobotConst.EMPTY_STR, "size", RobotConst.EMPTY_STR, "(I)[Lcom/ubtechinc/coreservice/robotcontrol/message/map/RequestNavLiftMsg;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<RequestNavToMsg> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RequestNavToMsg createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RequestNavToMsg(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RequestNavToMsg[] newArray(int size) {
            return new RequestNavToMsg[size];
        }
    }
}
