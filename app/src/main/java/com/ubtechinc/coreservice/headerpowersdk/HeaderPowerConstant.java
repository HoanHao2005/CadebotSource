package com.ubtechinc.coreservice.headerpowersdk;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: HeaderPowerConstant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/ubtechinc/coreservice/headerpowersdk/HeaderPowerConstant;", RobotConst.EMPTY_STR, "()V", "Companion", "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HeaderPowerConstant {
    private static final int ID_SYSTEM_POWER = 0;
    private static final int MODE_LAMP_PURE = 0;
    private static final int MODE_UPGRADE_NOW = 0;
    private static final int TYPE_LAMP_IC = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int ID_PK_PANEL_POWER = 1;
    private static final int ID_LED_UV_LAMP_POWER = 2;
    private static final int ID_IC_POWER = 3;
    private static final int ID_NFC_POWER = 4;
    private static final int ID_LED1_POWER = 5;
    private static final int ID_LED2_POWER = 6;
    private static final int ID_LED3_POWER = 7;
    private static final int ID_LED4_POWER = 8;
    private static final int ID_UVLED1_POWER = 9;
    private static final int ID_UVLED2_POWER = 10;
    private static final int ID_UVLED3_POWER = 11;
    private static final int ID_UVLED4_POWER = 12;
    private static final int ID_HEADER_IR_POWER = 13;
    private static final int ID_ADVERT_SCREEN = 17;
    private static final int TYPE_LAMP_PWM = 1;
    private static final int MODE_LAMP_FLASH = 1;
    private static final int MODE_LAMP_BREATH = 2;
    private static final int MODE_LAMP_WATER = 3;
    private static final int MODE_UPGRADE_NEXT_RESTART = 1;
    private static final String BOX_DOOR_LEFT_TOP = "left_top";
    private static final String BOX_DOOR_RIGHT_TOP = "right_top";
    private static final String BOX_DOOR_LEFT_BOTTOM = "left_bottom";
    private static final String BOX_DOOR_RIGHT_BOTTOM = "right_bottom";
    private static final String OBJECT_LEFT_TOP = "left_top_object";
    private static final String OBJECT_RIGHT_TOP = "right_top_object";
    private static final String OBJECT_LEFT_BOTTOM = "left_bottom_object";
    private static final String OBJECT_RIGHT_BOTTOM = "right_bottom_object";
    private static final String WATER_BOX = "water_box";
    private static final String FOG_BOX_1 = "fog_box_1";
    private static final String FOG_BOX_2 = "fog_box_2";
    private static final String HARDWARE_VERSION_NAME = "hardware_version_name";
    private static final String BOOT_VERSION_NAME = "boot_version_name";
    private static final String APP_VERSION_NAME = "app_version_name";
    private static final String VOLTAGE_LEFT_TOP = "voltage_left_top";
    private static final String VOLTAGE_RIGHT_TOP = "voltage_right_top";
    private static final String VOLTAGE_LEFT_BOTTOM = "voltage_left_bottom";
    private static final String VOLTAGE_RIGHT_BOTTOM = "voltage_right_bottom";
    private static final String LEFT_TOP_OBJECT = "object_left_top";
    private static final String RIGHT_TOP_OBJECT = "object_right_top";
    private static final String LEFT_BOTTOM_OBJECT = "object_left_bottom";
    private static final String RIGHT_BOTTOM_OBJECT = "object_right_bottom";
    private static final String FAULT_LEFT_TOP = "fault_left_top";
    private static final String FAULT_RIGHT_TOP = "fault_right_top";
    private static final String FAULT_LEFT_BOTTOM = "fault_left_bottom";
    private static final String FAULT_RIGHT_BOTTOM = "fault_right_bottom";
    private static final String TOUCH_AREA_LEFT = "touch_area_left";
    private static final String TOUCH_AREA_RIGHT = "touch_area_right";
    private static final String STATUS_BOX_DOOR_LEFT_TOP = "status_left_top";
    private static final String STATUS_BOX_DOOR_RIGHT_TOP = "status_right_top";
    private static final String STATUS_BOX_DOOR_LEFT_BOTTOM = "status_left_bottom";
    private static final String STATUS_BOX_DOOR_RIGHT_BOTTOM = "status_right_bottom";
    private static final String FAULT_BOX_DOOR_LEFT_TOP = "fault_left_top";
    private static final String FAULT_BOX_DOOR_RIGHT_TOP = "fault_right_top";
    private static final String FAULT_BOX_DOOR_LEFT_BOTTOM = "fault_left_bottom";
    private static final String FAULT_BOX_DOOR_RIGHT_BOTTOM = "fault_right_bottom";
    private static final String KEY_DEVICE_ID = "key_device_id";
    private static final String KEY_DEVICE_SWITCH_STATUS = "key_device_switch_status";
    private static final String KEY_DEVICE_SWITCH_SAVE_STATUS = "key_device_switch_save_status";

    /* JADX INFO: compiled from: HeaderPowerConstant.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\b\n\u0002\b[\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0006R\u0014\u0010\u001d\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0006R\u0014\u0010\u001f\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0006R\u0014\u0010!\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0006R\u0014\u0010#\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0006R\u0014\u0010%\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0006R\u0014\u0010'\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0014\u0010-\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b.\u0010*R\u0014\u0010/\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b0\u0010*R\u0014\u00101\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b2\u0010*R\u0014\u00103\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b4\u0010*R\u0014\u00105\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b6\u0010*R\u0014\u00107\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b8\u0010*R\u0014\u00109\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b:\u0010*R\u0014\u0010;\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b<\u0010*R\u0014\u0010=\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b>\u0010*R\u0014\u0010?\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b@\u0010*R\u0014\u0010A\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bB\u0010*R\u0014\u0010C\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bD\u0010*R\u0014\u0010E\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bF\u0010*R\u0014\u0010G\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bH\u0010\u0006R\u0014\u0010I\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u0006R\u0014\u0010K\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bL\u0010\u0006R\u0014\u0010M\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bN\u0010\u0006R\u0014\u0010O\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bP\u0010\u0006R\u0014\u0010Q\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bR\u0010*R\u0014\u0010S\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bT\u0010*R\u0014\u0010U\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bV\u0010*R\u0014\u0010W\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bX\u0010*R\u0014\u0010Y\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010*R\u0014\u0010[\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010*R\u0014\u0010]\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b^\u0010\u0006R\u0014\u0010_\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b`\u0010\u0006R\u0014\u0010a\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bb\u0010\u0006R\u0014\u0010c\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bd\u0010\u0006R\u0014\u0010e\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bf\u0010\u0006R\u0014\u0010g\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bh\u0010\u0006R\u0014\u0010i\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bj\u0010\u0006R\u0014\u0010k\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bl\u0010\u0006R\u0014\u0010m\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bn\u0010\u0006R\u0014\u0010o\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bp\u0010\u0006R\u0014\u0010q\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\br\u0010\u0006R\u0014\u0010s\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bt\u0010\u0006R\u0014\u0010u\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bv\u0010*R\u0014\u0010w\u001a\u00020(X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bx\u0010*R\u0014\u0010y\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bz\u0010\u0006R\u0014\u0010{\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b|\u0010\u0006R\u0014\u0010}\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b~\u0010\u0006R\u0015\u0010\u007f\u001a\u00020\u0004X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0001\u0010\u0006R\u0016\u0010\u0081\u0001\u001a\u00020\u0004X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010\u0006¨\u0006\u0083\u0001"}, d2 = {"Lcom/ubtechinc/coreservice/headerpowersdk/HeaderPowerConstant$Companion;", RobotConst.EMPTY_STR, "()V", "APP_VERSION_NAME", RobotConst.EMPTY_STR, "getAPP_VERSION_NAME", "()Ljava/lang/String;", "BOOT_VERSION_NAME", "getBOOT_VERSION_NAME", "BOX_DOOR_LEFT_BOTTOM", "getBOX_DOOR_LEFT_BOTTOM", "BOX_DOOR_LEFT_TOP", "getBOX_DOOR_LEFT_TOP", "BOX_DOOR_RIGHT_BOTTOM", "getBOX_DOOR_RIGHT_BOTTOM", "BOX_DOOR_RIGHT_TOP", "getBOX_DOOR_RIGHT_TOP", "FAULT_BOX_DOOR_LEFT_BOTTOM", "getFAULT_BOX_DOOR_LEFT_BOTTOM", "FAULT_BOX_DOOR_LEFT_TOP", "getFAULT_BOX_DOOR_LEFT_TOP", "FAULT_BOX_DOOR_RIGHT_BOTTOM", "getFAULT_BOX_DOOR_RIGHT_BOTTOM", "FAULT_BOX_DOOR_RIGHT_TOP", "getFAULT_BOX_DOOR_RIGHT_TOP", "FAULT_LEFT_BOTTOM", "getFAULT_LEFT_BOTTOM", "FAULT_LEFT_TOP", "getFAULT_LEFT_TOP", "FAULT_RIGHT_BOTTOM", "getFAULT_RIGHT_BOTTOM", "FAULT_RIGHT_TOP", "getFAULT_RIGHT_TOP", "FOG_BOX_1", "getFOG_BOX_1", "FOG_BOX_2", "getFOG_BOX_2", "HARDWARE_VERSION_NAME", "getHARDWARE_VERSION_NAME", "ID_ADVERT_SCREEN", RobotConst.EMPTY_STR, "getID_ADVERT_SCREEN", "()I", "ID_HEADER_IR_POWER", "getID_HEADER_IR_POWER", "ID_IC_POWER", "getID_IC_POWER", "ID_LED1_POWER", "getID_LED1_POWER", "ID_LED2_POWER", "getID_LED2_POWER", "ID_LED3_POWER", "getID_LED3_POWER", "ID_LED4_POWER", "getID_LED4_POWER", "ID_LED_UV_LAMP_POWER", "getID_LED_UV_LAMP_POWER", "ID_NFC_POWER", "getID_NFC_POWER", "ID_PK_PANEL_POWER", "getID_PK_PANEL_POWER", "ID_SYSTEM_POWER", "getID_SYSTEM_POWER", "ID_UVLED1_POWER", "getID_UVLED1_POWER", "ID_UVLED2_POWER", "getID_UVLED2_POWER", "ID_UVLED3_POWER", "getID_UVLED3_POWER", "ID_UVLED4_POWER", "getID_UVLED4_POWER", "KEY_DEVICE_ID", "getKEY_DEVICE_ID", "KEY_DEVICE_SWITCH_SAVE_STATUS", "getKEY_DEVICE_SWITCH_SAVE_STATUS", "KEY_DEVICE_SWITCH_STATUS", "getKEY_DEVICE_SWITCH_STATUS", "LEFT_BOTTOM_OBJECT", "getLEFT_BOTTOM_OBJECT", "LEFT_TOP_OBJECT", "getLEFT_TOP_OBJECT", "MODE_LAMP_BREATH", "getMODE_LAMP_BREATH", "MODE_LAMP_FLASH", "getMODE_LAMP_FLASH", "MODE_LAMP_PURE", "getMODE_LAMP_PURE", "MODE_LAMP_WATER", "getMODE_LAMP_WATER", "MODE_UPGRADE_NEXT_RESTART", "getMODE_UPGRADE_NEXT_RESTART", "MODE_UPGRADE_NOW", "getMODE_UPGRADE_NOW", "OBJECT_LEFT_BOTTOM", "getOBJECT_LEFT_BOTTOM", "OBJECT_LEFT_TOP", "getOBJECT_LEFT_TOP", "OBJECT_RIGHT_BOTTOM", "getOBJECT_RIGHT_BOTTOM", "OBJECT_RIGHT_TOP", "getOBJECT_RIGHT_TOP", "RIGHT_BOTTOM_OBJECT", "getRIGHT_BOTTOM_OBJECT", "RIGHT_TOP_OBJECT", "getRIGHT_TOP_OBJECT", "STATUS_BOX_DOOR_LEFT_BOTTOM", "getSTATUS_BOX_DOOR_LEFT_BOTTOM", "STATUS_BOX_DOOR_LEFT_TOP", "getSTATUS_BOX_DOOR_LEFT_TOP", "STATUS_BOX_DOOR_RIGHT_BOTTOM", "getSTATUS_BOX_DOOR_RIGHT_BOTTOM", "STATUS_BOX_DOOR_RIGHT_TOP", "getSTATUS_BOX_DOOR_RIGHT_TOP", "TOUCH_AREA_LEFT", "getTOUCH_AREA_LEFT", "TOUCH_AREA_RIGHT", "getTOUCH_AREA_RIGHT", "TYPE_LAMP_IC", "getTYPE_LAMP_IC", "TYPE_LAMP_PWM", "getTYPE_LAMP_PWM", "VOLTAGE_LEFT_BOTTOM", "getVOLTAGE_LEFT_BOTTOM", "VOLTAGE_LEFT_TOP", "getVOLTAGE_LEFT_TOP", "VOLTAGE_RIGHT_BOTTOM", "getVOLTAGE_RIGHT_BOTTOM", "VOLTAGE_RIGHT_TOP", "getVOLTAGE_RIGHT_TOP", "WATER_BOX", "getWATER_BOX", "headerpowersdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getID_SYSTEM_POWER() {
            return HeaderPowerConstant.ID_SYSTEM_POWER;
        }

        public final int getID_PK_PANEL_POWER() {
            return HeaderPowerConstant.ID_PK_PANEL_POWER;
        }

        public final int getID_LED_UV_LAMP_POWER() {
            return HeaderPowerConstant.ID_LED_UV_LAMP_POWER;
        }

        public final int getID_IC_POWER() {
            return HeaderPowerConstant.ID_IC_POWER;
        }

        public final int getID_NFC_POWER() {
            return HeaderPowerConstant.ID_NFC_POWER;
        }

        public final int getID_LED1_POWER() {
            return HeaderPowerConstant.ID_LED1_POWER;
        }

        public final int getID_LED2_POWER() {
            return HeaderPowerConstant.ID_LED2_POWER;
        }

        public final int getID_LED3_POWER() {
            return HeaderPowerConstant.ID_LED3_POWER;
        }

        public final int getID_LED4_POWER() {
            return HeaderPowerConstant.ID_LED4_POWER;
        }

        public final int getID_UVLED1_POWER() {
            return HeaderPowerConstant.ID_UVLED1_POWER;
        }

        public final int getID_UVLED2_POWER() {
            return HeaderPowerConstant.ID_UVLED2_POWER;
        }

        public final int getID_UVLED3_POWER() {
            return HeaderPowerConstant.ID_UVLED3_POWER;
        }

        public final int getID_UVLED4_POWER() {
            return HeaderPowerConstant.ID_UVLED4_POWER;
        }

        public final int getID_HEADER_IR_POWER() {
            return HeaderPowerConstant.ID_HEADER_IR_POWER;
        }

        public final int getID_ADVERT_SCREEN() {
            return HeaderPowerConstant.ID_ADVERT_SCREEN;
        }

        public final int getTYPE_LAMP_IC() {
            return HeaderPowerConstant.TYPE_LAMP_IC;
        }

        public final int getTYPE_LAMP_PWM() {
            return HeaderPowerConstant.TYPE_LAMP_PWM;
        }

        public final int getMODE_LAMP_PURE() {
            return HeaderPowerConstant.MODE_LAMP_PURE;
        }

        public final int getMODE_LAMP_FLASH() {
            return HeaderPowerConstant.MODE_LAMP_FLASH;
        }

        public final int getMODE_LAMP_BREATH() {
            return HeaderPowerConstant.MODE_LAMP_BREATH;
        }

        public final int getMODE_LAMP_WATER() {
            return HeaderPowerConstant.MODE_LAMP_WATER;
        }

        public final int getMODE_UPGRADE_NOW() {
            return HeaderPowerConstant.MODE_UPGRADE_NOW;
        }

        public final int getMODE_UPGRADE_NEXT_RESTART() {
            return HeaderPowerConstant.MODE_UPGRADE_NEXT_RESTART;
        }

        public final String getBOX_DOOR_LEFT_TOP() {
            return HeaderPowerConstant.BOX_DOOR_LEFT_TOP;
        }

        public final String getBOX_DOOR_RIGHT_TOP() {
            return HeaderPowerConstant.BOX_DOOR_RIGHT_TOP;
        }

        public final String getBOX_DOOR_LEFT_BOTTOM() {
            return HeaderPowerConstant.BOX_DOOR_LEFT_BOTTOM;
        }

        public final String getBOX_DOOR_RIGHT_BOTTOM() {
            return HeaderPowerConstant.BOX_DOOR_RIGHT_BOTTOM;
        }

        public final String getOBJECT_LEFT_TOP() {
            return HeaderPowerConstant.OBJECT_LEFT_TOP;
        }

        public final String getOBJECT_RIGHT_TOP() {
            return HeaderPowerConstant.OBJECT_RIGHT_TOP;
        }

        public final String getOBJECT_LEFT_BOTTOM() {
            return HeaderPowerConstant.OBJECT_LEFT_BOTTOM;
        }

        public final String getOBJECT_RIGHT_BOTTOM() {
            return HeaderPowerConstant.OBJECT_RIGHT_BOTTOM;
        }

        public final String getWATER_BOX() {
            return HeaderPowerConstant.WATER_BOX;
        }

        public final String getFOG_BOX_1() {
            return HeaderPowerConstant.FOG_BOX_1;
        }

        public final String getFOG_BOX_2() {
            return HeaderPowerConstant.FOG_BOX_2;
        }

        public final String getHARDWARE_VERSION_NAME() {
            return HeaderPowerConstant.HARDWARE_VERSION_NAME;
        }

        public final String getBOOT_VERSION_NAME() {
            return HeaderPowerConstant.BOOT_VERSION_NAME;
        }

        public final String getAPP_VERSION_NAME() {
            return HeaderPowerConstant.APP_VERSION_NAME;
        }

        public final String getVOLTAGE_LEFT_TOP() {
            return HeaderPowerConstant.VOLTAGE_LEFT_TOP;
        }

        public final String getVOLTAGE_RIGHT_TOP() {
            return HeaderPowerConstant.VOLTAGE_RIGHT_TOP;
        }

        public final String getVOLTAGE_LEFT_BOTTOM() {
            return HeaderPowerConstant.VOLTAGE_LEFT_BOTTOM;
        }

        public final String getVOLTAGE_RIGHT_BOTTOM() {
            return HeaderPowerConstant.VOLTAGE_RIGHT_BOTTOM;
        }

        public final String getLEFT_TOP_OBJECT() {
            return HeaderPowerConstant.LEFT_TOP_OBJECT;
        }

        public final String getRIGHT_TOP_OBJECT() {
            return HeaderPowerConstant.RIGHT_TOP_OBJECT;
        }

        public final String getLEFT_BOTTOM_OBJECT() {
            return HeaderPowerConstant.LEFT_BOTTOM_OBJECT;
        }

        public final String getRIGHT_BOTTOM_OBJECT() {
            return HeaderPowerConstant.RIGHT_BOTTOM_OBJECT;
        }

        public final String getFAULT_LEFT_TOP() {
            return HeaderPowerConstant.FAULT_LEFT_TOP;
        }

        public final String getFAULT_RIGHT_TOP() {
            return HeaderPowerConstant.FAULT_RIGHT_TOP;
        }

        public final String getFAULT_LEFT_BOTTOM() {
            return HeaderPowerConstant.FAULT_LEFT_BOTTOM;
        }

        public final String getFAULT_RIGHT_BOTTOM() {
            return HeaderPowerConstant.FAULT_RIGHT_BOTTOM;
        }

        public final String getTOUCH_AREA_LEFT() {
            return HeaderPowerConstant.TOUCH_AREA_LEFT;
        }

        public final String getTOUCH_AREA_RIGHT() {
            return HeaderPowerConstant.TOUCH_AREA_RIGHT;
        }

        public final String getSTATUS_BOX_DOOR_LEFT_TOP() {
            return HeaderPowerConstant.STATUS_BOX_DOOR_LEFT_TOP;
        }

        public final String getSTATUS_BOX_DOOR_RIGHT_TOP() {
            return HeaderPowerConstant.STATUS_BOX_DOOR_RIGHT_TOP;
        }

        public final String getSTATUS_BOX_DOOR_LEFT_BOTTOM() {
            return HeaderPowerConstant.STATUS_BOX_DOOR_LEFT_BOTTOM;
        }

        public final String getSTATUS_BOX_DOOR_RIGHT_BOTTOM() {
            return HeaderPowerConstant.STATUS_BOX_DOOR_RIGHT_BOTTOM;
        }

        public final String getFAULT_BOX_DOOR_LEFT_TOP() {
            return HeaderPowerConstant.FAULT_BOX_DOOR_LEFT_TOP;
        }

        public final String getFAULT_BOX_DOOR_RIGHT_TOP() {
            return HeaderPowerConstant.FAULT_BOX_DOOR_RIGHT_TOP;
        }

        public final String getFAULT_BOX_DOOR_LEFT_BOTTOM() {
            return HeaderPowerConstant.FAULT_BOX_DOOR_LEFT_BOTTOM;
        }

        public final String getFAULT_BOX_DOOR_RIGHT_BOTTOM() {
            return HeaderPowerConstant.FAULT_BOX_DOOR_RIGHT_BOTTOM;
        }

        public final String getKEY_DEVICE_ID() {
            return HeaderPowerConstant.KEY_DEVICE_ID;
        }

        public final String getKEY_DEVICE_SWITCH_STATUS() {
            return HeaderPowerConstant.KEY_DEVICE_SWITCH_STATUS;
        }

        public final String getKEY_DEVICE_SWITCH_SAVE_STATUS() {
            return HeaderPowerConstant.KEY_DEVICE_SWITCH_SAVE_STATUS;
        }
    }
}
