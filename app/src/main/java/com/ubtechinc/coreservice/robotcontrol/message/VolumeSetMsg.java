package com.ubtechinc.coreservice.robotcontrol.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VolumeSetMsg.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001b\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\bH\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/VolumeSetMsg;", "Lcom/ubtechinc/coreservice/robotcontrol/message/IRoboMsg;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "mode", RobotConst.EMPTY_STR, "value", RobotConst.EMPTY_STR, "(Ljava/lang/String;I)V", "getMode", "()Ljava/lang/String;", "setMode", "(Ljava/lang/String;)V", "getValue", "()I", "setValue", "(I)V", "describeContents", "toString", "writeToParcel", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_FLAGS, "CREATOR", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class VolumeSetMsg implements IRoboMsg {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String mode;
    private int value;

    public VolumeSetMsg() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public VolumeSetMsg(String mode, int value) {
        this.mode = mode;
        this.value = value;
    }

    public /* synthetic */ VolumeSetMsg(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "day" : str, (i2 & 2) != 0 ? 80 : i);
    }

    public final String getMode() {
        return this.mode;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setMode(String str) {
        this.mode = str;
    }

    public final void setValue(int i) {
        this.value = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VolumeSetMsg(Parcel parcel) {
        this(parcel.readString(), parcel.readInt());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.mode);
        parcel.writeInt(this.value);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "VolumeSetMsg(mode=" + this.mode + ", value=" + this.value + ")";
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrol.message.VolumeSetMsg$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VolumeSetMsg.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/VolumeSetMsg$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/ubtechinc/coreservice/robotcontrol/message/VolumeSetMsg;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", RobotConst.EMPTY_STR, "size", RobotConst.EMPTY_STR, "(I)[Lcom/ubtechinc/coreservice/robotcontrol/message/VolumeSetMsg;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<VolumeSetMsg> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VolumeSetMsg createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VolumeSetMsg(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VolumeSetMsg[] newArray(int size) {
            return new VolumeSetMsg[size];
        }
    }
}
