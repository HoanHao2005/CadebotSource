package com.ubtechinc.coreservice.headerpower.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BoxObjectStatusEntity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 62\u00020\u0001:\u00016B\u000f\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u00100\u001a\u00020\u0007H\u0016J\b\u00101\u001a\u000202H\u0016J\u0018\u00103\u001a\u0002042\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u0007H\u0017R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001a\u0010!\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001aR\u001a\u0010$\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\t\"\u0004\b&\u0010\u000bR\u001a\u0010'\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\t\"\u0004\b)\u0010\u000bR\u001a\u0010*\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\t\"\u0004\b,\u0010\u000bR\u001a\u0010-\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\t\"\u0004\b/\u0010\u000b¨\u00067"}, d2 = {"Lcom/ubtechinc/coreservice/headerpower/bean/BoxObjectStatusEntity;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "()V", "fault_left_bottom", RobotConst.EMPTY_STR, "getFault_left_bottom", "()I", "setFault_left_bottom", "(I)V", "fault_left_top", "getFault_left_top", "setFault_left_top", "fault_right_bottom", "getFault_right_bottom", "setFault_right_bottom", "fault_right_top", "getFault_right_top", "setFault_right_top", "object_left_bottom", RobotConst.EMPTY_STR, "getObject_left_bottom", "()Z", "setObject_left_bottom", "(Z)V", "object_left_top", "getObject_left_top", "setObject_left_top", "object_right_bottom", "getObject_right_bottom", "setObject_right_bottom", "object_right_top", "getObject_right_top", "setObject_right_top", "voltage_left_bottom", "getVoltage_left_bottom", "setVoltage_left_bottom", "voltage_left_top", "getVoltage_left_top", "setVoltage_left_top", "voltage_right_bottom", "getVoltage_right_bottom", "setVoltage_right_bottom", "voltage_right_top", "getVoltage_right_top", "setVoltage_right_top", "describeContents", "toString", RobotConst.EMPTY_STR, "writeToParcel", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_FLAGS, "CREATOR", "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BoxObjectStatusEntity implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int fault_left_bottom;
    private int fault_left_top;
    private int fault_right_bottom;
    private int fault_right_top;
    private boolean object_left_bottom;
    private boolean object_left_top;
    private boolean object_right_bottom;
    private boolean object_right_top;
    private int voltage_left_bottom;
    private int voltage_left_top;
    private int voltage_right_bottom;
    private int voltage_right_top;

    public BoxObjectStatusEntity() {
    }

    public final int getVoltage_left_top() {
        return this.voltage_left_top;
    }

    public final void setVoltage_left_top(int i) {
        this.voltage_left_top = i;
    }

    public final int getVoltage_right_top() {
        return this.voltage_right_top;
    }

    public final void setVoltage_right_top(int i) {
        this.voltage_right_top = i;
    }

    public final int getVoltage_left_bottom() {
        return this.voltage_left_bottom;
    }

    public final void setVoltage_left_bottom(int i) {
        this.voltage_left_bottom = i;
    }

    public final int getVoltage_right_bottom() {
        return this.voltage_right_bottom;
    }

    public final void setVoltage_right_bottom(int i) {
        this.voltage_right_bottom = i;
    }

    public final boolean getObject_left_top() {
        return this.object_left_top;
    }

    public final void setObject_left_top(boolean z) {
        this.object_left_top = z;
    }

    public final boolean getObject_right_top() {
        return this.object_right_top;
    }

    public final void setObject_right_top(boolean z) {
        this.object_right_top = z;
    }

    public final boolean getObject_left_bottom() {
        return this.object_left_bottom;
    }

    public final void setObject_left_bottom(boolean z) {
        this.object_left_bottom = z;
    }

    public final boolean getObject_right_bottom() {
        return this.object_right_bottom;
    }

    public final void setObject_right_bottom(boolean z) {
        this.object_right_bottom = z;
    }

    public final int getFault_left_top() {
        return this.fault_left_top;
    }

    public final void setFault_left_top(int i) {
        this.fault_left_top = i;
    }

    public final int getFault_right_top() {
        return this.fault_right_top;
    }

    public final void setFault_right_top(int i) {
        this.fault_right_top = i;
    }

    public final int getFault_left_bottom() {
        return this.fault_left_bottom;
    }

    public final void setFault_left_bottom(int i) {
        this.fault_left_bottom = i;
    }

    public final int getFault_right_bottom() {
        return this.fault_right_bottom;
    }

    public final void setFault_right_bottom(int i) {
        this.fault_right_bottom = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BoxObjectStatusEntity(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.voltage_left_top = parcel.readInt();
        this.voltage_right_top = parcel.readInt();
        this.voltage_left_bottom = parcel.readInt();
        this.voltage_right_bottom = parcel.readInt();
        this.object_left_top = parcel.readBoolean();
        this.object_right_top = parcel.readBoolean();
        this.object_left_bottom = parcel.readBoolean();
        this.object_right_bottom = parcel.readBoolean();
        this.fault_left_top = parcel.readInt();
        this.fault_right_top = parcel.readInt();
        this.fault_left_bottom = parcel.readInt();
        this.fault_right_bottom = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.voltage_left_top);
        parcel.writeInt(this.voltage_right_top);
        parcel.writeInt(this.voltage_left_bottom);
        parcel.writeInt(this.voltage_right_bottom);
        parcel.writeBoolean(this.object_left_top);
        parcel.writeBoolean(this.object_right_top);
        parcel.writeBoolean(this.object_left_bottom);
        parcel.writeBoolean(this.object_right_bottom);
        parcel.writeInt(this.fault_left_top);
        parcel.writeInt(this.fault_right_top);
        parcel.writeInt(this.fault_left_bottom);
        parcel.writeInt(this.fault_right_bottom);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.headerpower.bean.BoxObjectStatusEntity$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BoxObjectStatusEntity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0017J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/headerpower/bean/BoxObjectStatusEntity$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/ubtechinc/coreservice/headerpower/bean/BoxObjectStatusEntity;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", RobotConst.EMPTY_STR, "size", RobotConst.EMPTY_STR, "(I)[Lcom/ubtechinc/coreservice/headerpower/bean/BoxObjectStatusEntity;", "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<BoxObjectStatusEntity> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BoxObjectStatusEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BoxObjectStatusEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BoxObjectStatusEntity[] newArray(int size) {
            return new BoxObjectStatusEntity[size];
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("箱内物体状态变化：\nvoltage_left_top: ").append(this.voltage_left_top).append("\nvoltage_right_top: ").append(this.voltage_right_top).append("\nvoltage_left_bottom: ").append(this.voltage_left_bottom).append("\nvoltage_right_bottom: ").append(this.voltage_right_bottom).append("\nobject_left_top: ").append(this.object_left_top).append("\nobject_right_top: ").append(this.object_right_top).append("\nobject_left_bottom: ").append(this.object_left_bottom).append("\nobject_right_bottom: ").append(this.object_right_bottom).append("\nfault_left_top: ").append(this.fault_left_top).append("\nfault_right_top: ").append(this.fault_right_top).append("\nfault_left_bottom: ").append(this.fault_left_bottom).append("\nfault_right_bottom: ");
        sb.append(this.fault_right_bottom).append('\n');
        return sb.toString();
    }
}
