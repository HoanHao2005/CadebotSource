package com.ubtechinc.coreservice.robotcontrol.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapProgress;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LampRgbPresetMsg.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0006H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/LampRgbPresetMsg;", "Lcom/ubtechinc/coreservice/robotcontrol/message/IRoboMsg;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "deviceType", RobotConst.EMPTY_STR, "presetMode", "(II)V", "getDeviceType", "()I", "setDeviceType", "(I)V", "getPresetMode", "setPresetMode", "component1", "component2", "copy", "describeContents", "equals", RobotConst.EMPTY_STR, MapProgress.PROGRESS_OTHER, RobotConst.EMPTY_STR, "hashCode", "toString", RobotConst.EMPTY_STR, "writeToParcel", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_FLAGS, "CREATOR", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class LampRgbPresetMsg implements IRoboMsg {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: deviceType, reason: from kotlin metadata and from toString */
    @SerializedName("device_type")
    private int device_type;

    /* JADX INFO: renamed from: presetMode, reason: from kotlin metadata and from toString */
    @SerializedName("preset_mode")
    private int preset_mode;

    /* JADX WARN: Illegal instructions before constructor call */
    public LampRgbPresetMsg() {
        int i = 0;
        this(i, i, 3, null);
    }

    public static /* synthetic */ LampRgbPresetMsg copy$default(LampRgbPresetMsg lampRgbPresetMsg, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = lampRgbPresetMsg.device_type;
        }
        if ((i3 & 2) != 0) {
            i2 = lampRgbPresetMsg.preset_mode;
        }
        return lampRgbPresetMsg.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDevice_type() {
        return this.device_type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPreset_mode() {
        return this.preset_mode;
    }

    public final LampRgbPresetMsg copy(int deviceType, int presetMode) {
        return new LampRgbPresetMsg(deviceType, presetMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LampRgbPresetMsg)) {
            return false;
        }
        LampRgbPresetMsg lampRgbPresetMsg = (LampRgbPresetMsg) other;
        return this.device_type == lampRgbPresetMsg.device_type && this.preset_mode == lampRgbPresetMsg.preset_mode;
    }

    public int hashCode() {
        return (Integer.hashCode(this.device_type) * 31) + Integer.hashCode(this.preset_mode);
    }

    public LampRgbPresetMsg(int deviceType, int presetMode) {
        this.device_type = deviceType;
        this.preset_mode = presetMode;
    }

    public /* synthetic */ LampRgbPresetMsg(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public final int getDeviceType() {
        return this.device_type;
    }

    public final void setDeviceType(int i) {
        this.device_type = i;
    }

    public final int getPresetMode() {
        return this.preset_mode;
    }

    public final void setPresetMode(int i) {
        this.preset_mode = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LampRgbPresetMsg(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.device_type);
        parcel.writeInt(this.preset_mode);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrol.message.LampRgbPresetMsg$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LampRgbPresetMsg.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/LampRgbPresetMsg$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/ubtechinc/coreservice/robotcontrol/message/LampRgbPresetMsg;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", RobotConst.EMPTY_STR, "size", RobotConst.EMPTY_STR, "(I)[Lcom/ubtechinc/coreservice/robotcontrol/message/LampRgbPresetMsg;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<LampRgbPresetMsg> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LampRgbPresetMsg createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LampRgbPresetMsg(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LampRgbPresetMsg[] newArray(int size) {
            return new LampRgbPresetMsg[size];
        }
    }

    public String toString() {
        return "LampRgbPresetMsg(device_type=" + this.device_type + ", preset_mode=" + this.preset_mode + ")";
    }
}
