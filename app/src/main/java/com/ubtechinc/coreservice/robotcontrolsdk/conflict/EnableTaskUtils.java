package com.ubtechinc.coreservice.robotcontrolsdk.conflict;

import com.ubtechinc.coreservice.robotcontrol.data.Navigation;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.annotation.FieldConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnableTaskUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u000f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/conflict/EnableTaskUtils;", RobotConst.EMPTY_STR, "()V", "isEnableWhenBuilding", RobotConst.EMPTY_STR, FieldConst.TITLE, RobotConst.EMPTY_STR, "isEnableWhenChassis", "isEnableWhenIdle", "isEnableWhenLostLocate", "isEnableWhenNavigating", "isEnableWhenRelocating", "isEnableWhenSettingMap", "isEnableWhenUnsetMap", "isUslamTitle", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class EnableTaskUtils {
    public static final EnableTaskUtils INSTANCE = new EnableTaskUtils();

    private EnableTaskUtils() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean isEnableWhenChassis(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        switch (title.hashCode()) {
            case -1625402027:
                if (title.equals(Navigation.MSG_IS_INIT)) {
                    return true;
                }
                return false;
            case -679788897:
                if (title.equals(Navigation.MSG_MOVE_CONTROL)) {
                    return true;
                }
                return false;
            case -452281759:
                if (title.equals(Navigation.MSG_MAP_LIST_GET)) {
                    return true;
                }
                return false;
            case -286818866:
                if (title.equals("request_upload_map")) {
                    return true;
                }
                return false;
            case 512844611:
                if (title.equals("request_get_map")) {
                    return true;
                }
                return false;
            case 939243304:
                if (title.equals(Navigation.MSG_VERSION_GET)) {
                    return true;
                }
                return false;
            case 1085073479:
                if (title.equals(Navigation.MSG_GET_QRCODE)) {
                    return true;
                }
                return false;
            case 1705865429:
                if (title.equals("request_download_map")) {
                    return true;
                }
                return false;
            case 1720848504:
                if (title.equals(Navigation.MSG_DELETE_MAP)) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean isEnableWhenNavigating(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        switch (title.hashCode()) {
            case -1625402027:
                if (title.equals(Navigation.MSG_IS_INIT)) {
                    return true;
                }
                return false;
            case -1509795499:
                if (title.equals(Navigation.MSG_MAP_TO_CANCEL)) {
                    return true;
                }
                return false;
            case -679788897:
                if (title.equals(Navigation.MSG_MOVE_CONTROL)) {
                    return true;
                }
                return false;
            case -452281759:
                if (title.equals(Navigation.MSG_MAP_LIST_GET)) {
                    return true;
                }
                return false;
            case -286818866:
                if (title.equals("request_upload_map")) {
                    return true;
                }
                return false;
            case 512844611:
                if (title.equals("request_get_map")) {
                    return true;
                }
                return false;
            case 939243304:
                if (title.equals(Navigation.MSG_VERSION_GET)) {
                    return true;
                }
                return false;
            case 1038999254:
                if (title.equals(Navigation.MSG_MAP_TO)) {
                    return true;
                }
                return false;
            case 1085073479:
                if (title.equals(Navigation.MSG_GET_QRCODE)) {
                    return true;
                }
                return false;
            case 1444786436:
                if (title.equals(Navigation.MSG_NAVIGATING_SERVER)) {
                    return true;
                }
                return false;
            case 1705865429:
                if (title.equals("request_download_map")) {
                    return true;
                }
                return false;
            case 1720848504:
                if (title.equals(Navigation.MSG_DELETE_MAP)) {
                    return true;
                }
                return false;
            case 1818594756:
                if (title.equals(Navigation.MSG_MAP_TO_LIFT)) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean isEnableWhenIdle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        switch (title.hashCode()) {
            case -1722013105:
                if (title.equals(Navigation.MSG_MAP_SET)) {
                    return true;
                }
                return false;
            case -1625402027:
                if (title.equals(Navigation.MSG_IS_INIT)) {
                    return true;
                }
                return false;
            case -1140282233:
                if (title.equals(Navigation.MSG_PATH_PLANNING)) {
                    return true;
                }
                return false;
            case -679788897:
                if (title.equals(Navigation.MSG_MOVE_CONTROL)) {
                    return true;
                }
                return false;
            case -452281759:
                if (title.equals(Navigation.MSG_MAP_LIST_GET)) {
                    return true;
                }
                return false;
            case -286818866:
                if (title.equals("request_upload_map")) {
                    return true;
                }
                return false;
            case 494803701:
                if (title.equals(Navigation.MSG_MAP_RELOCATE)) {
                    return true;
                }
                return false;
            case 512844611:
                if (title.equals("request_get_map")) {
                    return true;
                }
                return false;
            case 734782605:
                if (title.equals(Navigation.MSG_PATH_POINTS)) {
                    return true;
                }
                return false;
            case 939243304:
                if (title.equals(Navigation.MSG_VERSION_GET)) {
                    return true;
                }
                return false;
            case 1038999254:
                if (title.equals(Navigation.MSG_MAP_TO)) {
                    return true;
                }
                return false;
            case 1085073479:
                if (title.equals(Navigation.MSG_GET_QRCODE)) {
                    return true;
                }
                return false;
            case 1425191710:
                if (title.equals(Navigation.MSG_BUILD_MAP)) {
                    return true;
                }
                return false;
            case 1457742725:
                if (title.equals(Navigation.MSG_POINT_REACHABLE)) {
                    return true;
                }
                return false;
            case 1705865429:
                if (title.equals("request_download_map")) {
                    return true;
                }
                return false;
            case 1720848504:
                if (title.equals(Navigation.MSG_DELETE_MAP)) {
                    return true;
                }
                return false;
            case 1818594756:
                if (title.equals(Navigation.MSG_MAP_TO_LIFT)) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean isEnableWhenRelocating(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        switch (title.hashCode()) {
            case -1625402027:
                if (title.equals(Navigation.MSG_IS_INIT)) {
                    return true;
                }
                return false;
            case -452281759:
                if (title.equals(Navigation.MSG_MAP_LIST_GET)) {
                    return true;
                }
                return false;
            case -286818866:
                if (title.equals("request_upload_map")) {
                    return true;
                }
                return false;
            case -239418620:
                if (title.equals(Navigation.MSG_MAP_RELOCATE_CANCEL)) {
                    return true;
                }
                return false;
            case 512844611:
                if (title.equals("request_get_map")) {
                    return true;
                }
                return false;
            case 939243304:
                if (title.equals(Navigation.MSG_VERSION_GET)) {
                    return true;
                }
                return false;
            case 1085073479:
                if (title.equals(Navigation.MSG_GET_QRCODE)) {
                    return true;
                }
                return false;
            case 1705865429:
                if (title.equals("request_download_map")) {
                    return true;
                }
                return false;
            case 1720848504:
                if (title.equals(Navigation.MSG_DELETE_MAP)) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean isEnableWhenLostLocate(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        switch (title.hashCode()) {
            case -1722013105:
                if (title.equals(Navigation.MSG_MAP_SET)) {
                    return true;
                }
                return false;
            case -1625402027:
                if (title.equals(Navigation.MSG_IS_INIT)) {
                    return true;
                }
                return false;
            case -679788897:
                if (title.equals(Navigation.MSG_MOVE_CONTROL)) {
                    return true;
                }
                return false;
            case -452281759:
                if (title.equals(Navigation.MSG_MAP_LIST_GET)) {
                    return true;
                }
                return false;
            case -286818866:
                if (title.equals("request_upload_map")) {
                    return true;
                }
                return false;
            case 494803701:
                if (title.equals(Navigation.MSG_MAP_RELOCATE)) {
                    return true;
                }
                return false;
            case 512844611:
                if (title.equals("request_get_map")) {
                    return true;
                }
                return false;
            case 939243304:
                if (title.equals(Navigation.MSG_VERSION_GET)) {
                    return true;
                }
                return false;
            case 1425191710:
                if (title.equals(Navigation.MSG_BUILD_MAP)) {
                    return true;
                }
                return false;
            case 1705865429:
                if (title.equals("request_download_map")) {
                    return true;
                }
                return false;
            case 1720848504:
                if (title.equals(Navigation.MSG_DELETE_MAP)) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean isEnableWhenUnsetMap(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        switch (title.hashCode()) {
            case -1722013105:
                if (title.equals(Navigation.MSG_MAP_SET)) {
                    return true;
                }
                return false;
            case -1625402027:
                if (title.equals(Navigation.MSG_IS_INIT)) {
                    return true;
                }
                return false;
            case -922808069:
                if (title.equals(Navigation.MSG_MARKER_POINT)) {
                    return true;
                }
                return false;
            case -679788897:
                if (title.equals(Navigation.MSG_MOVE_CONTROL)) {
                    return true;
                }
                return false;
            case -452281759:
                if (title.equals(Navigation.MSG_MAP_LIST_GET)) {
                    return true;
                }
                return false;
            case -286818866:
                if (title.equals("request_upload_map")) {
                    return true;
                }
                return false;
            case 939243304:
                if (title.equals(Navigation.MSG_VERSION_GET)) {
                    return true;
                }
                return false;
            case 1425191710:
                if (title.equals(Navigation.MSG_BUILD_MAP)) {
                    return true;
                }
                return false;
            case 1705865429:
                if (title.equals("request_download_map")) {
                    return true;
                }
                return false;
            case 1720848504:
                if (title.equals(Navigation.MSG_DELETE_MAP)) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean isEnableWhenSettingMap(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        switch (title.hashCode()) {
            case -1625402027:
                if (title.equals(Navigation.MSG_IS_INIT)) {
                    return true;
                }
                return false;
            case -922808069:
                if (title.equals(Navigation.MSG_MARKER_POINT)) {
                    return true;
                }
                return false;
            case -679788897:
                if (title.equals(Navigation.MSG_MOVE_CONTROL)) {
                    return true;
                }
                return false;
            case -452281759:
                if (title.equals(Navigation.MSG_MAP_LIST_GET)) {
                    return true;
                }
                return false;
            case -286818866:
                if (title.equals("request_upload_map")) {
                    return true;
                }
                return false;
            case 939243304:
                if (title.equals(Navigation.MSG_VERSION_GET)) {
                    return true;
                }
                return false;
            case 1425191710:
                if (title.equals(Navigation.MSG_BUILD_MAP)) {
                    return true;
                }
                return false;
            case 1705865429:
                if (title.equals("request_download_map")) {
                    return true;
                }
                return false;
            case 1720848504:
                if (title.equals(Navigation.MSG_DELETE_MAP)) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean isEnableWhenBuilding(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        switch (title.hashCode()) {
            case -1740636863:
                if (title.equals(Navigation.MSG_STOP_BUILD_MAP)) {
                    return true;
                }
                return false;
            case -1625402027:
                if (title.equals(Navigation.MSG_IS_INIT)) {
                    return true;
                }
                return false;
            case -922808069:
                if (title.equals(Navigation.MSG_MARKER_POINT)) {
                    return true;
                }
                return false;
            case -679788897:
                if (title.equals(Navigation.MSG_MOVE_CONTROL)) {
                    return true;
                }
                return false;
            case -452281759:
                if (title.equals(Navigation.MSG_MAP_LIST_GET)) {
                    return true;
                }
                return false;
            case -286818866:
                if (title.equals("request_upload_map")) {
                    return true;
                }
                return false;
            case 939243304:
                if (title.equals(Navigation.MSG_VERSION_GET)) {
                    return true;
                }
                return false;
            case 1705865429:
                if (title.equals("request_download_map")) {
                    return true;
                }
                return false;
            case 1720848504:
                if (title.equals(Navigation.MSG_DELETE_MAP)) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean isUslamTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        switch (title.hashCode()) {
            case -1740636863:
                if (title.equals(Navigation.MSG_STOP_BUILD_MAP)) {
                    return true;
                }
                return false;
            case -1722013105:
                if (title.equals(Navigation.MSG_MAP_SET)) {
                    return true;
                }
                return false;
            case -1625402027:
                if (title.equals(Navigation.MSG_IS_INIT)) {
                    return true;
                }
                return false;
            case -1509795499:
                if (title.equals(Navigation.MSG_MAP_TO_CANCEL)) {
                    return true;
                }
                return false;
            case -1140282233:
                if (title.equals(Navigation.MSG_PATH_PLANNING)) {
                    return true;
                }
                return false;
            case -922808069:
                if (title.equals(Navigation.MSG_MARKER_POINT)) {
                    return true;
                }
                return false;
            case -679788897:
                if (title.equals(Navigation.MSG_MOVE_CONTROL)) {
                    return true;
                }
                return false;
            case -452281759:
                if (title.equals(Navigation.MSG_MAP_LIST_GET)) {
                    return true;
                }
                return false;
            case -286818866:
                if (title.equals("request_upload_map")) {
                    return true;
                }
                return false;
            case -239418620:
                if (title.equals(Navigation.MSG_MAP_RELOCATE_CANCEL)) {
                    return true;
                }
                return false;
            case 494803701:
                if (title.equals(Navigation.MSG_MAP_RELOCATE)) {
                    return true;
                }
                return false;
            case 512844611:
                if (title.equals("request_get_map")) {
                    return true;
                }
                return false;
            case 939243304:
                if (title.equals(Navigation.MSG_VERSION_GET)) {
                    return true;
                }
                return false;
            case 1038999254:
                if (title.equals(Navigation.MSG_MAP_TO)) {
                    return true;
                }
                return false;
            case 1085073479:
                if (title.equals(Navigation.MSG_GET_QRCODE)) {
                    return true;
                }
                return false;
            case 1425191710:
                if (title.equals(Navigation.MSG_BUILD_MAP)) {
                    return true;
                }
                return false;
            case 1444786436:
                if (title.equals(Navigation.MSG_NAVIGATING_SERVER)) {
                    return true;
                }
                return false;
            case 1457742725:
                if (title.equals(Navigation.MSG_POINT_REACHABLE)) {
                    return true;
                }
                return false;
            case 1705865429:
                if (title.equals("request_download_map")) {
                    return true;
                }
                return false;
            case 1720848504:
                if (title.equals(Navigation.MSG_DELETE_MAP)) {
                    return true;
                }
                return false;
            case 1818594756:
                if (title.equals(Navigation.MSG_MAP_TO_LIFT)) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }
}
