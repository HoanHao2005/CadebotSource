package com.ubtechinc.coreservice.headerpower.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateEntity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 12\u00020\u0001:\u00011B\u000f\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020-H\u0016J\u0018\u0010.\u001a\u00020/2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00100\u001a\u00020+H\u0017R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR\u001a\u0010\u0018\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000bR\u001a\u0010\u001b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u000bR\u001a\u0010\u001e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u000bR\u001a\u0010!\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000bR\u001a\u0010$\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\t\"\u0004\b&\u0010\u000bR\u001a\u0010'\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\t\"\u0004\b)\u0010\u000b¨\u00062"}, d2 = {"Lcom/ubtechinc/coreservice/headerpower/bean/StateEntity;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "()V", "fog_box_1", RobotConst.EMPTY_STR, "getFog_box_1", "()Z", "setFog_box_1", "(Z)V", "fog_box_2", "getFog_box_2", "setFog_box_2", "left_bottom_door", "getLeft_bottom_door", "setLeft_bottom_door", "left_bottom_object", "getLeft_bottom_object", "setLeft_bottom_object", "left_top_door", "getLeft_top_door", "setLeft_top_door", "left_top_object", "getLeft_top_object", "setLeft_top_object", "right_bottom_door", "getRight_bottom_door", "setRight_bottom_door", "right_bottom_object", "getRight_bottom_object", "setRight_bottom_object", "right_top_door", "getRight_top_door", "setRight_top_door", "right_top_object", "getRight_top_object", "setRight_top_object", "water_box", "getWater_box", "setWater_box", "describeContents", RobotConst.EMPTY_STR, "toString", RobotConst.EMPTY_STR, "writeToParcel", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_FLAGS, "CREATOR", "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StateEntity implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean fog_box_1;
    private boolean fog_box_2;
    private boolean left_bottom_door;
    private boolean left_bottom_object;
    private boolean left_top_door;
    private boolean left_top_object;
    private boolean right_bottom_door;
    private boolean right_bottom_object;
    private boolean right_top_door;
    private boolean right_top_object;
    private boolean water_box;

    public StateEntity() {
    }

    public final boolean getLeft_top_door() {
        return this.left_top_door;
    }

    public final void setLeft_top_door(boolean z) {
        this.left_top_door = z;
    }

    public final boolean getRight_top_door() {
        return this.right_top_door;
    }

    public final void setRight_top_door(boolean z) {
        this.right_top_door = z;
    }

    public final boolean getLeft_bottom_door() {
        return this.left_bottom_door;
    }

    public final void setLeft_bottom_door(boolean z) {
        this.left_bottom_door = z;
    }

    public final boolean getRight_bottom_door() {
        return this.right_bottom_door;
    }

    public final void setRight_bottom_door(boolean z) {
        this.right_bottom_door = z;
    }

    public final boolean getLeft_top_object() {
        return this.left_top_object;
    }

    public final void setLeft_top_object(boolean z) {
        this.left_top_object = z;
    }

    public final boolean getRight_top_object() {
        return this.right_top_object;
    }

    public final void setRight_top_object(boolean z) {
        this.right_top_object = z;
    }

    public final boolean getLeft_bottom_object() {
        return this.left_bottom_object;
    }

    public final void setLeft_bottom_object(boolean z) {
        this.left_bottom_object = z;
    }

    public final boolean getRight_bottom_object() {
        return this.right_bottom_object;
    }

    public final void setRight_bottom_object(boolean z) {
        this.right_bottom_object = z;
    }

    public final boolean getWater_box() {
        return this.water_box;
    }

    public final void setWater_box(boolean z) {
        this.water_box = z;
    }

    public final boolean getFog_box_1() {
        return this.fog_box_1;
    }

    public final void setFog_box_1(boolean z) {
        this.fog_box_1 = z;
    }

    public final boolean getFog_box_2() {
        return this.fog_box_2;
    }

    public final void setFog_box_2(boolean z) {
        this.fog_box_2 = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StateEntity(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.left_top_door = parcel.readBoolean();
        this.right_top_door = parcel.readBoolean();
        this.left_bottom_door = parcel.readBoolean();
        this.right_bottom_door = parcel.readBoolean();
        this.left_top_object = parcel.readBoolean();
        this.right_top_object = parcel.readBoolean();
        this.left_bottom_object = parcel.readBoolean();
        this.right_bottom_object = parcel.readBoolean();
        this.water_box = parcel.readBoolean();
        this.fog_box_1 = parcel.readBoolean();
        this.fog_box_2 = parcel.readBoolean();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeBoolean(this.left_top_door);
        parcel.writeBoolean(this.right_top_door);
        parcel.writeBoolean(this.left_bottom_door);
        parcel.writeBoolean(this.right_bottom_door);
        parcel.writeBoolean(this.left_top_object);
        parcel.writeBoolean(this.right_top_object);
        parcel.writeBoolean(this.left_bottom_object);
        parcel.writeBoolean(this.right_bottom_object);
        parcel.writeBoolean(this.water_box);
        parcel.writeBoolean(this.fog_box_1);
        parcel.writeBoolean(this.fog_box_2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.headerpower.bean.StateEntity$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: StateEntity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0017J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/headerpower/bean/StateEntity$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/ubtechinc/coreservice/headerpower/bean/StateEntity;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", RobotConst.EMPTY_STR, "size", RobotConst.EMPTY_STR, "(I)[Lcom/ubtechinc/coreservice/headerpower/bean/StateEntity;", "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<StateEntity> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StateEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StateEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StateEntity[] newArray(int size) {
            return new StateEntity[size];
        }
    }

    public String toString() {
        return "左上箱门：" + (this.left_top_door ? (char) 24320 : (char) 20851) + "\n右上箱门：" + (this.right_top_door ? (char) 24320 : (char) 20851) + "\n左下箱门：" + (this.left_bottom_door ? (char) 24320 : (char) 20851) + "\n右下箱门：" + (this.right_bottom_door ? (char) 24320 : (char) 20851) + "\n箱内物体1：" + (this.left_top_object ? "在位" : "不在位") + "\n箱内物体2：" + (this.right_top_object ? "在位" : "不在位") + "\n箱内物体3：" + (this.left_bottom_object ? "在位" : "不在位") + "\n箱内物体4：" + (this.right_bottom_object ? "在位" : "不在位") + "\n水箱：" + (this.water_box ? "液位警告" : "液位正常") + "\n雾化箱1：" + (this.fog_box_1 ? "液位警告" : "液位正常") + "\n雾化箱2：" + (this.fog_box_2 ? "液位警告" : "液位正常");
    }
}
