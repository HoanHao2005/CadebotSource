package com.ubtechinc.coreservice.robotcontrol.message;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import com.ubtechinc.coreservice.robotcontrol.data.Property;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapProgress;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModuleVersionMsg.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b8\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 I2\u00020\u0001:\u0001IB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B¡\u0001\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0013J\u000b\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003J¥\u0001\u0010=\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\b\u0010>\u001a\u00020?H\u0016J\u0013\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010CHÖ\u0003J\t\u0010D\u001a\u00020?HÖ\u0001J\b\u0010E\u001a\u00020\u0006H\u0016J\u0018\u0010F\u001a\u00020G2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010H\u001a\u00020?H\u0016R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017¨\u0006J"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/ModuleVersionMsg;", "Lcom/ubtechinc/coreservice/robotcontrol/message/IRoboMsg;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "bottom_power_board", RobotConst.EMPTY_STR, "bottom_power_board_hw", "lidar", "rgbd_bottom", "rgbd_waist", "imu", NotificationCompat.CATEGORY_NAVIGATION, "bms_version", Property.KEY_LINUX_VERSION, "linux_image", "esp32_mac", "esp32_version", "multiplanner", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBms_version", "()Ljava/lang/String;", "setBms_version", "(Ljava/lang/String;)V", "getBottom_power_board", "setBottom_power_board", "getBottom_power_board_hw", "setBottom_power_board_hw", "getEsp32_mac", "setEsp32_mac", "getEsp32_version", "setEsp32_version", "getImu", "setImu", "getLidar", "setLidar", "getLinux_image", "setLinux_image", "getLinux_version", "setLinux_version", "getMultiplanner", "setMultiplanner", "getNavigation", "setNavigation", "getRgbd_bottom", "setRgbd_bottom", "getRgbd_waist", "setRgbd_waist", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", RobotConst.EMPTY_STR, "equals", RobotConst.EMPTY_STR, MapProgress.PROGRESS_OTHER, RobotConst.EMPTY_STR, "hashCode", "toString", "writeToParcel", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_FLAGS, "CREATOR", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class ModuleVersionMsg implements IRoboMsg {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String bms_version;
    private String bottom_power_board;
    private String bottom_power_board_hw;
    private String esp32_mac;
    private String esp32_version;
    private String imu;
    private String lidar;
    private String linux_image;
    private String linux_version;
    private String multiplanner;
    private String navigation;
    private String rgbd_bottom;
    private String rgbd_waist;

    public ModuleVersionMsg() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBottom_power_board() {
        return this.bottom_power_board;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLinux_image() {
        return this.linux_image;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getEsp32_mac() {
        return this.esp32_mac;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEsp32_version() {
        return this.esp32_version;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getMultiplanner() {
        return this.multiplanner;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBottom_power_board_hw() {
        return this.bottom_power_board_hw;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLidar() {
        return this.lidar;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRgbd_bottom() {
        return this.rgbd_bottom;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRgbd_waist() {
        return this.rgbd_waist;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImu() {
        return this.imu;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNavigation() {
        return this.navigation;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBms_version() {
        return this.bms_version;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLinux_version() {
        return this.linux_version;
    }

    public final ModuleVersionMsg copy(String bottom_power_board, String bottom_power_board_hw, String lidar, String rgbd_bottom, String rgbd_waist, String imu, String navigation, String bms_version, String linux_version, String linux_image, String esp32_mac, String esp32_version, String multiplanner) {
        return new ModuleVersionMsg(bottom_power_board, bottom_power_board_hw, lidar, rgbd_bottom, rgbd_waist, imu, navigation, bms_version, linux_version, linux_image, esp32_mac, esp32_version, multiplanner);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleVersionMsg)) {
            return false;
        }
        ModuleVersionMsg moduleVersionMsg = (ModuleVersionMsg) other;
        return Intrinsics.areEqual(this.bottom_power_board, moduleVersionMsg.bottom_power_board) && Intrinsics.areEqual(this.bottom_power_board_hw, moduleVersionMsg.bottom_power_board_hw) && Intrinsics.areEqual(this.lidar, moduleVersionMsg.lidar) && Intrinsics.areEqual(this.rgbd_bottom, moduleVersionMsg.rgbd_bottom) && Intrinsics.areEqual(this.rgbd_waist, moduleVersionMsg.rgbd_waist) && Intrinsics.areEqual(this.imu, moduleVersionMsg.imu) && Intrinsics.areEqual(this.navigation, moduleVersionMsg.navigation) && Intrinsics.areEqual(this.bms_version, moduleVersionMsg.bms_version) && Intrinsics.areEqual(this.linux_version, moduleVersionMsg.linux_version) && Intrinsics.areEqual(this.linux_image, moduleVersionMsg.linux_image) && Intrinsics.areEqual(this.esp32_mac, moduleVersionMsg.esp32_mac) && Intrinsics.areEqual(this.esp32_version, moduleVersionMsg.esp32_version) && Intrinsics.areEqual(this.multiplanner, moduleVersionMsg.multiplanner);
    }

    public int hashCode() {
        String str = this.bottom_power_board;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bottom_power_board_hw;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lidar;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rgbd_bottom;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.rgbd_waist;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.imu;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.navigation;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.bms_version;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.linux_version;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.linux_image;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.esp32_mac;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.esp32_version;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.multiplanner;
        return iHashCode12 + (str13 != null ? str13.hashCode() : 0);
    }

    public ModuleVersionMsg(String bottom_power_board, String bottom_power_board_hw, String lidar, String rgbd_bottom, String rgbd_waist, String imu, String navigation, String bms_version, String linux_version, String linux_image, String esp32_mac, String esp32_version, String multiplanner) {
        this.bottom_power_board = bottom_power_board;
        this.bottom_power_board_hw = bottom_power_board_hw;
        this.lidar = lidar;
        this.rgbd_bottom = rgbd_bottom;
        this.rgbd_waist = rgbd_waist;
        this.imu = imu;
        this.navigation = navigation;
        this.bms_version = bms_version;
        this.linux_version = linux_version;
        this.linux_image = linux_image;
        this.esp32_mac = esp32_mac;
        this.esp32_version = esp32_version;
        this.multiplanner = multiplanner;
    }

    public /* synthetic */ ModuleVersionMsg(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9, (i & 512) != 0 ? null : str10, (i & 1024) != 0 ? null : str11, (i & 2048) != 0 ? null : str12, (i & 4096) == 0 ? str13 : null);
    }

    public final String getBottom_power_board() {
        return this.bottom_power_board;
    }

    public final void setBottom_power_board(String str) {
        this.bottom_power_board = str;
    }

    public final String getBottom_power_board_hw() {
        return this.bottom_power_board_hw;
    }

    public final void setBottom_power_board_hw(String str) {
        this.bottom_power_board_hw = str;
    }

    public final String getLidar() {
        return this.lidar;
    }

    public final void setLidar(String str) {
        this.lidar = str;
    }

    public final String getRgbd_bottom() {
        return this.rgbd_bottom;
    }

    public final void setRgbd_bottom(String str) {
        this.rgbd_bottom = str;
    }

    public final String getRgbd_waist() {
        return this.rgbd_waist;
    }

    public final void setRgbd_waist(String str) {
        this.rgbd_waist = str;
    }

    public final String getImu() {
        return this.imu;
    }

    public final void setImu(String str) {
        this.imu = str;
    }

    public final String getNavigation() {
        return this.navigation;
    }

    public final void setNavigation(String str) {
        this.navigation = str;
    }

    public final String getBms_version() {
        return this.bms_version;
    }

    public final void setBms_version(String str) {
        this.bms_version = str;
    }

    public final String getLinux_version() {
        return this.linux_version;
    }

    public final void setLinux_version(String str) {
        this.linux_version = str;
    }

    public final String getLinux_image() {
        return this.linux_image;
    }

    public final void setLinux_image(String str) {
        this.linux_image = str;
    }

    public final String getEsp32_mac() {
        return this.esp32_mac;
    }

    public final void setEsp32_mac(String str) {
        this.esp32_mac = str;
    }

    public final String getEsp32_version() {
        return this.esp32_version;
    }

    public final void setEsp32_version(String str) {
        this.esp32_version = str;
    }

    public final String getMultiplanner() {
        return this.multiplanner;
    }

    public final void setMultiplanner(String str) {
        this.multiplanner = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModuleVersionMsg(Parcel parcel) {
        this(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.bottom_power_board);
        parcel.writeString(this.bottom_power_board_hw);
        parcel.writeString(this.lidar);
        parcel.writeString(this.rgbd_bottom);
        parcel.writeString(this.rgbd_waist);
        parcel.writeString(this.imu);
        parcel.writeString(this.navigation);
        parcel.writeString(this.bms_version);
        parcel.writeString(this.linux_version);
        parcel.writeString(this.linux_image);
        parcel.writeString(this.esp32_mac);
        parcel.writeString(this.esp32_version);
        parcel.writeString(this.multiplanner);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrol.message.ModuleVersionMsg$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ModuleVersionMsg.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/ModuleVersionMsg$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/ubtechinc/coreservice/robotcontrol/message/ModuleVersionMsg;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", RobotConst.EMPTY_STR, "size", RobotConst.EMPTY_STR, "(I)[Lcom/ubtechinc/coreservice/robotcontrol/message/ModuleVersionMsg;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ModuleVersionMsg> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ModuleVersionMsg createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ModuleVersionMsg(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ModuleVersionMsg[] newArray(int size) {
            return new ModuleVersionMsg[size];
        }
    }

    public String toString() {
        return "bottom_power_board: " + this.bottom_power_board + "\nbottom_power_board_hw: " + this.bottom_power_board_hw + "\nlidar: " + this.lidar + "\nrgbd_bottom: " + this.rgbd_bottom + "\nrgbd_waist: " + this.rgbd_waist + "\nimu: " + this.imu + "\nnavigation: " + this.navigation + "\nbms_version: " + this.bms_version + "\nlinux_version: " + this.linux_version + "\nlinux_image: " + this.linux_image + "\nesp32_mac: " + this.esp32_mac + "\nesp32_mac: " + this.esp32_version + "\nesp32_mac: " + this.multiplanner + "\n";
    }
}
