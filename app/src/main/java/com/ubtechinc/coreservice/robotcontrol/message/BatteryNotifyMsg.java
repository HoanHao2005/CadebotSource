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

/* JADX INFO: compiled from: BatteryNotifyMsg.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b/\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 I2\u00020\u0001:\u0001IB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B¹\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0006¢\u0006\u0002\u0010\u0018J\b\u0010@\u001a\u00020\u0006H\u0016J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010DH\u0096\u0002J\b\u0010E\u001a\u00020\u0006H\u0016J\u0018\u0010F\u001a\u00020G2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010H\u001a\u00020\u0006H\u0016R\u001e\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010\u0017\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u001e\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001e\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR\u001e\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010\u001cR\u001e\u0010\u000f\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001a\"\u0004\b,\u0010\u001cR \u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001e\"\u0004\b.\u0010 R \u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001e\"\u0004\b0\u0010 R \u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001e\"\u0004\b2\u0010 R \u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001e\"\u0004\b4\u0010 R\u001e\u0010\u000e\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u0010\u001cR\u001e\u00107\u001a\u00020\u00068F@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001a\"\u0004\b9\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001a\"\u0004\b;\u0010\u001cR\u001a\u0010\f\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001a\"\u0004\b=\u0010\u001cR\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u001a\"\u0004\b?\u0010\u001c¨\u0006J"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/BatteryNotifyMsg;", "Lcom/ubtechinc/coreservice/robotcontrol/message/IRoboMsg;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "_soc", RobotConst.EMPTY_STR, "soh", "voltage", "current", "chargeVol", "chargeCurrent", "temperature", "batteryStatus", "operateState", "errorInfo", "connectStatus", "firmwareVer", RobotConst.EMPTY_STR, "mainVersion", "minorVersion", "hwVersion", "batteryType", "calibrateFlag", "(IIIIIIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getBatteryStatus", "()I", "setBatteryStatus", "(I)V", "getBatteryType", "()Ljava/lang/String;", "setBatteryType", "(Ljava/lang/String;)V", "getCalibrateFlag", "setCalibrateFlag", "getChargeCurrent", "setChargeCurrent", "getChargeVol", "setChargeVol", "getConnectStatus", "setConnectStatus", "getCurrent", "setCurrent", "getErrorInfo", "setErrorInfo", "getFirmwareVer", "setFirmwareVer", "getHwVersion", "setHwVersion", "getMainVersion", "setMainVersion", "getMinorVersion", "setMinorVersion", "getOperateState", "setOperateState", "soc", "getSoc", "setSoc", "getSoh", "setSoh", "getTemperature", "setTemperature", "getVoltage", "setVoltage", "describeContents", "equals", RobotConst.EMPTY_STR, MapProgress.PROGRESS_OTHER, RobotConst.EMPTY_STR, "hashCode", "writeToParcel", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_FLAGS, "CREATOR", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BatteryNotifyMsg implements IRoboMsg {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("battery_status")
    private int batteryStatus;

    @SerializedName("battery_type")
    private String batteryType;

    @SerializedName("calibrate_flag")
    private int calibrateFlag;

    @SerializedName("charge_current")
    private int chargeCurrent;

    @SerializedName("charge_vol")
    private int chargeVol;

    @SerializedName("connect_status")
    private int connectStatus;
    private int current;

    @SerializedName("error_info")
    private int errorInfo;

    @SerializedName("firmware_ver")
    private String firmwareVer;

    @SerializedName("hw_version")
    private String hwVersion;

    @SerializedName("main_version")
    private String mainVersion;

    @SerializedName("minor_version")
    private String minorVersion;

    @SerializedName("operate_state")
    private int operateState;

    @SerializedName("soc")
    private int soc;
    private int soh;
    private int temperature;
    private int voltage;

    public BatteryNotifyMsg() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, 0, 131071, null);
    }

    public BatteryNotifyMsg(int _soc, int soh, int voltage, int current, int chargeVol, int chargeCurrent, int temperature, int batteryStatus, int operateState, int errorInfo, int connectStatus, String firmwareVer, String mainVersion, String minorVersion, String hwVersion, String batteryType, int calibrateFlag) {
        this.soh = soh;
        this.voltage = voltage;
        this.current = current;
        this.chargeVol = chargeVol;
        this.chargeCurrent = chargeCurrent;
        this.temperature = temperature;
        this.batteryStatus = batteryStatus;
        this.operateState = operateState;
        this.errorInfo = errorInfo;
        this.connectStatus = connectStatus;
        this.firmwareVer = firmwareVer;
        this.mainVersion = mainVersion;
        this.minorVersion = minorVersion;
        this.hwVersion = hwVersion;
        this.batteryType = batteryType;
        this.calibrateFlag = calibrateFlag;
        this.soc = _soc;
    }

    public /* synthetic */ BatteryNotifyMsg(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, String str, String str2, String str3, String str4, String str5, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i, (i13 & 2) != 0 ? 0 : i2, (i13 & 4) != 0 ? 0 : i3, (i13 & 8) != 0 ? 0 : i4, (i13 & 16) != 0 ? 0 : i5, (i13 & 32) != 0 ? 0 : i6, (i13 & 64) != 0 ? 0 : i7, (i13 & 128) != 0 ? 0 : i8, (i13 & 256) != 0 ? 0 : i9, (i13 & 512) != 0 ? 0 : i10, (i13 & 1024) != 0 ? 0 : i11, (i13 & 2048) != 0 ? null : str, (i13 & 4096) != 0 ? null : str2, (i13 & 8192) != 0 ? null : str3, (i13 & 16384) != 0 ? null : str4, (i13 & 32768) != 0 ? null : str5, (i13 & 65536) != 0 ? 0 : i12);
    }

    public final int getSoh() {
        return this.soh;
    }

    public final void setSoh(int i) {
        this.soh = i;
    }

    public final int getVoltage() {
        return this.voltage;
    }

    public final void setVoltage(int i) {
        this.voltage = i;
    }

    public final int getCurrent() {
        return this.current;
    }

    public final void setCurrent(int i) {
        this.current = i;
    }

    public final int getChargeVol() {
        return this.chargeVol;
    }

    public final void setChargeVol(int i) {
        this.chargeVol = i;
    }

    public final int getChargeCurrent() {
        return this.chargeCurrent;
    }

    public final void setChargeCurrent(int i) {
        this.chargeCurrent = i;
    }

    public final int getTemperature() {
        return this.temperature;
    }

    public final void setTemperature(int i) {
        this.temperature = i;
    }

    public final int getBatteryStatus() {
        return this.batteryStatus;
    }

    public final void setBatteryStatus(int i) {
        this.batteryStatus = i;
    }

    public final int getOperateState() {
        return this.operateState;
    }

    public final void setOperateState(int i) {
        this.operateState = i;
    }

    public final int getErrorInfo() {
        return this.errorInfo;
    }

    public final void setErrorInfo(int i) {
        this.errorInfo = i;
    }

    public final int getConnectStatus() {
        return this.connectStatus;
    }

    public final void setConnectStatus(int i) {
        this.connectStatus = i;
    }

    public final String getFirmwareVer() {
        return this.firmwareVer;
    }

    public final void setFirmwareVer(String str) {
        this.firmwareVer = str;
    }

    public final String getMainVersion() {
        return this.mainVersion;
    }

    public final void setMainVersion(String str) {
        this.mainVersion = str;
    }

    public final String getMinorVersion() {
        return this.minorVersion;
    }

    public final void setMinorVersion(String str) {
        this.minorVersion = str;
    }

    public final String getHwVersion() {
        return this.hwVersion;
    }

    public final void setHwVersion(String str) {
        this.hwVersion = str;
    }

    public final String getBatteryType() {
        return this.batteryType;
    }

    public final void setBatteryType(String str) {
        this.batteryType = str;
    }

    public final int getCalibrateFlag() {
        return this.calibrateFlag;
    }

    public final void setCalibrateFlag(int i) {
        this.calibrateFlag = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BatteryNotifyMsg(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    public final void setSoc(int i) {
        this.soc = i;
    }

    public final int getSoc() {
        int i = this.soc;
        if (100 <= i && i <= Integer.MAX_VALUE) {
            return 100;
        }
        if (Integer.MIN_VALUE <= i && i < 11) {
            return 0;
        }
        if (i == 11 || i == 12) {
            return 1;
        }
        return (int) (((double) (i - 11)) * 1.127d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(getSoc());
        parcel.writeInt(this.soh);
        parcel.writeInt(this.voltage);
        parcel.writeInt(this.current);
        parcel.writeInt(this.chargeVol);
        parcel.writeInt(this.chargeCurrent);
        parcel.writeInt(this.temperature);
        parcel.writeInt(this.batteryStatus);
        parcel.writeInt(this.operateState);
        parcel.writeInt(this.errorInfo);
        parcel.writeInt(this.connectStatus);
        parcel.writeString(this.firmwareVer);
        parcel.writeString(this.mainVersion);
        parcel.writeString(this.minorVersion);
        parcel.writeString(this.hwVersion);
        parcel.writeString(this.batteryType);
        parcel.writeInt(this.calibrateFlag);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.ubtechinc.coreservice.robotcontrol.message.BatteryNotifyMsg");
        }
        return getSoc() == ((BatteryNotifyMsg) other).getSoc() && this.batteryStatus == ((BatteryNotifyMsg) other).batteryStatus && this.operateState == ((BatteryNotifyMsg) other).operateState && this.connectStatus == ((BatteryNotifyMsg) other).connectStatus && this.calibrateFlag == ((BatteryNotifyMsg) other).calibrateFlag;
    }

    public int hashCode() {
        int result = getSoc();
        int result2 = ((((((((((((((result * 31) + this.soh) * 31) + this.current) * 31) + this.temperature) * 31) + this.batteryStatus) * 31) + this.operateState) * 31) + this.errorInfo) * 31) + this.connectStatus) * 31;
        String str = this.firmwareVer;
        return result2 + (str != null ? str.hashCode() : 0);
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrol.message.BatteryNotifyMsg$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BatteryNotifyMsg.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/BatteryNotifyMsg$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/ubtechinc/coreservice/robotcontrol/message/BatteryNotifyMsg;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", RobotConst.EMPTY_STR, "size", RobotConst.EMPTY_STR, "(I)[Lcom/ubtechinc/coreservice/robotcontrol/message/BatteryNotifyMsg;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<BatteryNotifyMsg> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BatteryNotifyMsg createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BatteryNotifyMsg(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BatteryNotifyMsg[] newArray(int size) {
            return new BatteryNotifyMsg[size];
        }
    }
}
