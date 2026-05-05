package com.ubtechinc.coreservice.headerpower.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DevicesStateEntity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b,\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 :2\u00020\u0001:\u0001:B\u000f\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u00103\u001a\u000204H\u0016J\b\u00105\u001a\u000206H\u0016J\u0018\u00107\u001a\u0002082\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00109\u001a\u000204H\u0017R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR\u001a\u0010\u0018\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000bR\u001a\u0010\u001b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u000bR\u001a\u0010\u001e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u000bR\u001a\u0010!\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000bR\u001a\u0010$\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\t\"\u0004\b&\u0010\u000bR\u001a\u0010'\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\t\"\u0004\b)\u0010\u000bR\u001a\u0010*\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\t\"\u0004\b,\u0010\u000bR\u001a\u0010-\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\t\"\u0004\b/\u0010\u000bR\u001a\u00100\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\t\"\u0004\b2\u0010\u000b¨\u0006;"}, d2 = {"Lcom/ubtechinc/coreservice/headerpower/bean/DevicesStateEntity;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "()V", "head_ir_power", RobotConst.EMPTY_STR, "getHead_ir_power", "()Z", "setHead_ir_power", "(Z)V", "led1_power", "getLed1_power", "setLed1_power", "led2_power", "getLed2_power", "setLed2_power", "led3_power", "getLed3_power", "setLed3_power", "led4_power", "getLed4_power", "setLed4_power", "led_uv_lamp_power", "getLed_uv_lamp_power", "setLed_uv_lamp_power", "motor_and_drive_power", "getMotor_and_drive_power", "setMotor_and_drive_power", "nfc_power", "getNfc_power", "setNfc_power", "pk_panel_power", "getPk_panel_power", "setPk_panel_power", "system_power", "getSystem_power", "setSystem_power", "uv_lea1_power", "getUv_lea1_power", "setUv_lea1_power", "uv_led2_power", "getUv_led2_power", "setUv_led2_power", "uv_led3_power", "getUv_led3_power", "setUv_led3_power", "uv_led4_power", "getUv_led4_power", "setUv_led4_power", "describeContents", RobotConst.EMPTY_STR, "toString", RobotConst.EMPTY_STR, "writeToParcel", RobotConst.EMPTY_STR, "p1", "CREATOR", "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DevicesStateEntity implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean head_ir_power;
    private boolean led1_power;
    private boolean led2_power;
    private boolean led3_power;
    private boolean led4_power;
    private boolean led_uv_lamp_power;
    private boolean motor_and_drive_power;
    private boolean nfc_power;
    private boolean pk_panel_power;
    private boolean system_power;
    private boolean uv_lea1_power;
    private boolean uv_led2_power;
    private boolean uv_led3_power;
    private boolean uv_led4_power;

    public DevicesStateEntity() {
    }

    public final boolean getSystem_power() {
        return this.system_power;
    }

    public final void setSystem_power(boolean z) {
        this.system_power = z;
    }

    public final boolean getPk_panel_power() {
        return this.pk_panel_power;
    }

    public final void setPk_panel_power(boolean z) {
        this.pk_panel_power = z;
    }

    public final boolean getLed_uv_lamp_power() {
        return this.led_uv_lamp_power;
    }

    public final void setLed_uv_lamp_power(boolean z) {
        this.led_uv_lamp_power = z;
    }

    public final boolean getMotor_and_drive_power() {
        return this.motor_and_drive_power;
    }

    public final void setMotor_and_drive_power(boolean z) {
        this.motor_and_drive_power = z;
    }

    public final boolean getNfc_power() {
        return this.nfc_power;
    }

    public final void setNfc_power(boolean z) {
        this.nfc_power = z;
    }

    public final boolean getLed1_power() {
        return this.led1_power;
    }

    public final void setLed1_power(boolean z) {
        this.led1_power = z;
    }

    public final boolean getLed2_power() {
        return this.led2_power;
    }

    public final void setLed2_power(boolean z) {
        this.led2_power = z;
    }

    public final boolean getLed3_power() {
        return this.led3_power;
    }

    public final void setLed3_power(boolean z) {
        this.led3_power = z;
    }

    public final boolean getLed4_power() {
        return this.led4_power;
    }

    public final void setLed4_power(boolean z) {
        this.led4_power = z;
    }

    public final boolean getUv_lea1_power() {
        return this.uv_lea1_power;
    }

    public final void setUv_lea1_power(boolean z) {
        this.uv_lea1_power = z;
    }

    public final boolean getUv_led2_power() {
        return this.uv_led2_power;
    }

    public final void setUv_led2_power(boolean z) {
        this.uv_led2_power = z;
    }

    public final boolean getUv_led3_power() {
        return this.uv_led3_power;
    }

    public final void setUv_led3_power(boolean z) {
        this.uv_led3_power = z;
    }

    public final boolean getUv_led4_power() {
        return this.uv_led4_power;
    }

    public final void setUv_led4_power(boolean z) {
        this.uv_led4_power = z;
    }

    public final boolean getHead_ir_power() {
        return this.head_ir_power;
    }

    public final void setHead_ir_power(boolean z) {
        this.head_ir_power = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DevicesStateEntity(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.system_power = parcel.readBoolean();
        this.pk_panel_power = parcel.readBoolean();
        this.led_uv_lamp_power = parcel.readBoolean();
        this.motor_and_drive_power = parcel.readBoolean();
        this.nfc_power = parcel.readBoolean();
        this.led1_power = parcel.readBoolean();
        this.led2_power = parcel.readBoolean();
        this.led3_power = parcel.readBoolean();
        this.led4_power = parcel.readBoolean();
        this.uv_lea1_power = parcel.readBoolean();
        this.uv_led2_power = parcel.readBoolean();
        this.uv_led3_power = parcel.readBoolean();
        this.uv_led4_power = parcel.readBoolean();
        this.head_ir_power = parcel.readBoolean();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int p1) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeBoolean(this.system_power);
        parcel.writeBoolean(this.pk_panel_power);
        parcel.writeBoolean(this.led_uv_lamp_power);
        parcel.writeBoolean(this.motor_and_drive_power);
        parcel.writeBoolean(this.nfc_power);
        parcel.writeBoolean(this.led1_power);
        parcel.writeBoolean(this.led2_power);
        parcel.writeBoolean(this.led3_power);
        parcel.writeBoolean(this.led4_power);
        parcel.writeBoolean(this.uv_lea1_power);
        parcel.writeBoolean(this.uv_led2_power);
        parcel.writeBoolean(this.uv_led3_power);
        parcel.writeBoolean(this.uv_led4_power);
        parcel.writeBoolean(this.head_ir_power);
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.headerpower.bean.DevicesStateEntity$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DevicesStateEntity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0017J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/headerpower/bean/DevicesStateEntity$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/ubtechinc/coreservice/headerpower/bean/DevicesStateEntity;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", RobotConst.EMPTY_STR, "size", RobotConst.EMPTY_STR, "(I)[Lcom/ubtechinc/coreservice/headerpower/bean/DevicesStateEntity;", "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<DevicesStateEntity> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DevicesStateEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DevicesStateEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DevicesStateEntity[] newArray(int size) {
            return new DevicesStateEntity[size];
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("system_power开关状态：").append(this.system_power ? (char) 24320 : (char) 20851).append("\npk_panel_power开关状态：").append(this.pk_panel_power ? (char) 24320 : (char) 20851).append("\nled_uv_lamp_power开关状态：").append(this.led_uv_lamp_power ? (char) 24320 : (char) 20851).append("\nmotor_and_drive_power开关状态：").append(this.motor_and_drive_power ? (char) 24320 : (char) 20851).append("\nnfc_power开关状态：").append(this.nfc_power ? (char) 24320 : (char) 20851).append("\nled1_power开关状态：").append(this.led1_power ? (char) 24320 : (char) 20851).append("\nled2_power开关状态：").append(this.led2_power ? (char) 24320 : (char) 20851).append("\nled3_power开关状态：").append(this.led3_power ? (char) 24320 : (char) 20851).append("\nled4_power开关状态：").append(this.led4_power ? (char) 24320 : (char) 20851).append("\nuv_lea1_power开关状态：").append(this.uv_lea1_power ? (char) 24320 : (char) 20851).append("\nuv_led2_power开关状态：").append(this.uv_led2_power ? (char) 24320 : (char) 20851).append("\nuv_led3_power开关状态：");
        sb.append(this.uv_led3_power ? (char) 24320 : (char) 20851).append("\nuv_led4_power开关状态：").append(this.uv_led4_power ? (char) 24320 : (char) 20851).append("\nhead_ir_power开关状态：").append(this.head_ir_power ? (char) 24320 : (char) 20851).append('\n');
        return sb.toString();
    }
}
