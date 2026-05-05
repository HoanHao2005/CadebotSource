package com.ubtechinc.coreservice.headerpower.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BoxDoorEntity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b(\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 :2\u00020\u0001:\u0001:B\u000f\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u00100\u001a\u00020\u0007H\u0016J\u0006\u00101\u001a\u00020\rJ\u0006\u00102\u001a\u00020\rJ\u0006\u00103\u001a\u00020\rJ\u0006\u00104\u001a\u00020\rJ\b\u00105\u001a\u000206H\u0016J\u0018\u00107\u001a\u0002082\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u0007H\u0017R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR\u001a\u0010\u0018\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\u001a\u0010\u001b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u000bR\u001a\u0010\u001e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u000bR\u001a\u0010!\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011R\u001a\u0010$\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\t\"\u0004\b&\u0010\u000bR\u001a\u0010'\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\t\"\u0004\b)\u0010\u000bR\u001a\u0010*\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010\u0011R\u001a\u0010-\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\t\"\u0004\b/\u0010\u000b¨\u0006;"}, d2 = {"Lcom/ubtechinc/coreservice/headerpower/bean/BoxDoorEntity;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "()V", "left_bottom_fault", RobotConst.EMPTY_STR, "getLeft_bottom_fault", "()I", "setLeft_bottom_fault", "(I)V", "left_bottom_open", RobotConst.EMPTY_STR, "getLeft_bottom_open", "()Z", "setLeft_bottom_open", "(Z)V", "left_bottom_status", "getLeft_bottom_status", "setLeft_bottom_status", "left_top_fault", "getLeft_top_fault", "setLeft_top_fault", "left_top_open", "getLeft_top_open", "setLeft_top_open", "left_top_status", "getLeft_top_status", "setLeft_top_status", "right_bottom_fault", "getRight_bottom_fault", "setRight_bottom_fault", "right_bottom_open", "getRight_bottom_open", "setRight_bottom_open", "right_bottom_status", "getRight_bottom_status", "setRight_bottom_status", "right_top_fault", "getRight_top_fault", "setRight_top_fault", "right_top_open", "getRight_top_open", "setRight_top_open", "right_top_status", "getRight_top_status", "setRight_top_status", "describeContents", "isLeftBottomFault", "isLeftTopFault", "isRightBottomFault", "isRightTopFault", "toString", RobotConst.EMPTY_STR, "writeToParcel", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_FLAGS, "CREATOR", "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BoxDoorEntity implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int left_bottom_fault;
    private boolean left_bottom_open;
    private int left_bottom_status;
    private int left_top_fault;
    private boolean left_top_open;
    private int left_top_status;
    private int right_bottom_fault;
    private boolean right_bottom_open;
    private int right_bottom_status;
    private int right_top_fault;
    private boolean right_top_open;
    private int right_top_status;

    public BoxDoorEntity() {
    }

    public final boolean getLeft_top_open() {
        return this.left_top_open;
    }

    public final void setLeft_top_open(boolean z) {
        this.left_top_open = z;
    }

    public final boolean getRight_top_open() {
        return this.right_top_open;
    }

    public final void setRight_top_open(boolean z) {
        this.right_top_open = z;
    }

    public final boolean getLeft_bottom_open() {
        return this.left_bottom_open;
    }

    public final void setLeft_bottom_open(boolean z) {
        this.left_bottom_open = z;
    }

    public final boolean getRight_bottom_open() {
        return this.right_bottom_open;
    }

    public final void setRight_bottom_open(boolean z) {
        this.right_bottom_open = z;
    }

    public final int getLeft_top_status() {
        return this.left_top_status;
    }

    public final void setLeft_top_status(int i) {
        this.left_top_status = i;
    }

    public final int getRight_top_status() {
        return this.right_top_status;
    }

    public final void setRight_top_status(int i) {
        this.right_top_status = i;
    }

    public final int getLeft_bottom_status() {
        return this.left_bottom_status;
    }

    public final void setLeft_bottom_status(int i) {
        this.left_bottom_status = i;
    }

    public final int getRight_bottom_status() {
        return this.right_bottom_status;
    }

    public final void setRight_bottom_status(int i) {
        this.right_bottom_status = i;
    }

    public final int getLeft_top_fault() {
        return this.left_top_fault;
    }

    public final void setLeft_top_fault(int i) {
        this.left_top_fault = i;
    }

    public final int getRight_top_fault() {
        return this.right_top_fault;
    }

    public final void setRight_top_fault(int i) {
        this.right_top_fault = i;
    }

    public final int getLeft_bottom_fault() {
        return this.left_bottom_fault;
    }

    public final void setLeft_bottom_fault(int i) {
        this.left_bottom_fault = i;
    }

    public final int getRight_bottom_fault() {
        return this.right_bottom_fault;
    }

    public final void setRight_bottom_fault(int i) {
        this.right_bottom_fault = i;
    }

    public final boolean isLeftTopFault() {
        return this.left_top_fault != 0;
    }

    public final boolean isRightTopFault() {
        return this.right_top_fault != 0;
    }

    public final boolean isLeftBottomFault() {
        return this.left_bottom_fault != 0;
    }

    public final boolean isRightBottomFault() {
        return this.right_bottom_fault != 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BoxDoorEntity(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.left_top_open = parcel.readBoolean();
        this.right_top_open = parcel.readBoolean();
        this.left_bottom_open = parcel.readBoolean();
        this.right_bottom_open = parcel.readBoolean();
        this.left_top_status = parcel.readInt();
        this.right_top_status = parcel.readInt();
        this.left_bottom_status = parcel.readInt();
        this.right_bottom_status = parcel.readInt();
        this.left_top_fault = parcel.readInt();
        this.right_top_fault = parcel.readInt();
        this.left_bottom_fault = parcel.readInt();
        this.right_bottom_fault = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeBoolean(this.left_top_open);
        parcel.writeBoolean(this.right_top_open);
        parcel.writeBoolean(this.left_bottom_open);
        parcel.writeBoolean(this.right_bottom_open);
        parcel.writeInt(this.left_top_status);
        parcel.writeInt(this.right_top_status);
        parcel.writeInt(this.left_bottom_status);
        parcel.writeInt(this.right_bottom_status);
        parcel.writeInt(this.left_top_fault);
        parcel.writeInt(this.right_top_fault);
        parcel.writeInt(this.left_bottom_fault);
        parcel.writeInt(this.right_bottom_fault);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.headerpower.bean.BoxDoorEntity$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BoxDoorEntity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0017J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/headerpower/bean/BoxDoorEntity$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/ubtechinc/coreservice/headerpower/bean/BoxDoorEntity;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", RobotConst.EMPTY_STR, "size", RobotConst.EMPTY_STR, "(I)[Lcom/ubtechinc/coreservice/headerpower/bean/BoxDoorEntity;", "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<BoxDoorEntity> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BoxDoorEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BoxDoorEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BoxDoorEntity[] newArray(int size) {
            return new BoxDoorEntity[size];
        }
    }

    public String toString() {
        return "左上箱门：" + (this.left_top_open ? (char) 24320 : (char) 20851) + "\n右上箱门：" + (this.right_top_open ? (char) 24320 : (char) 20851) + "\n左下箱门：" + (this.left_bottom_open ? (char) 24320 : (char) 20851) + "\n右下箱门：" + (this.right_bottom_open ? (char) 24320 : (char) 20851);
    }
}
