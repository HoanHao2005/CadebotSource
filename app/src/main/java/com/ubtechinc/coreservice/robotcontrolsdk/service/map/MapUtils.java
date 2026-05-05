package com.ubtechinc.coreservice.robotcontrolsdk.service.map;

import android.text.TextUtils;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.Location;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapInfo;
import com.ubtechinc.coreservice.robotcontrol.message.map.Point;
import com.ubtechinc.umap.data.MapJsonKey;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: MapUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapUtils;", RobotConst.EMPTY_STR, "()V", "Companion", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MapUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MapUtils.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001a\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ(\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010 \u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010!\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\"\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010#\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020%¨\u0006'"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/map/MapUtils$Companion;", RobotConst.EMPTY_STR, "()V", "isASyncSuccess", RobotConst.EMPTY_STR, "code", RobotConst.EMPTY_STR, "isBuildMappCode", "isCancelBuildMap", "isChassisMoveCode", "isCommonCode", "isDiffLocation", "oldLocation", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/Location;", "newLocation", MapJsonKey.POINTS.KEY_X, RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_Y, MapJsonKey.POINTS.KEY_THETA, "isDiffMapInfo", "oldMapInfo", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapInfo;", "newMapInfo", "isFailCode", "isNavigationAutoCancel", "isNavigationCancel", "isNavigationCode", "isNavigationDone", "isNavigationFail", "isNavigationProgress", "isReLocateCode", "isReloacateDone", "isResponseCode", "isResponseSuccess", "isSaveMappSuccess", "isSyncSuccess", "md5", RobotConst.EMPTY_STR, "string", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isResponseSuccess(int code) {
            return code == 1000 || code == 1001 || code == 0;
        }

        public final boolean isSyncSuccess(int code) {
            return code == 1000;
        }

        public final boolean isASyncSuccess(int code) {
            return code == 1001;
        }

        public final boolean isFailCode(int code) {
            switch (code) {
                case 1002:
                case 1003:
                case 1004:
                case 1005:
                    return true;
                default:
                    return false;
            }
        }

        public final boolean isReLocateCode(int code) {
            return 4000 <= code && code < 5000;
        }

        public final boolean isResponseCode(int code) {
            return 1000 <= code && code < 2000;
        }

        public final boolean isCommonCode(int code) {
            return 2000 <= code && code < 3000;
        }

        public final boolean isBuildMappCode(int code) {
            return 3000 <= code && code < 4000;
        }

        public final boolean isSaveMappSuccess(int code) {
            return code == 3000;
        }

        public final boolean isCancelBuildMap(int code) {
            return code == 3001;
        }

        public final boolean isChassisMoveCode(int code) {
            return 5000 <= code && code < 6000;
        }

        public final boolean isNavigationCode(int code) {
            return 6000 <= code && code < 7000;
        }

        public final boolean isNavigationFail(int code) {
            return code == 6002 || code == 6003 || code == 6004 || code == 6005 || code == 6006 || code == 6008 || code == 6010 || code == 6011 || code == 6015 || code == 6025;
        }

        public final boolean isNavigationCancel(int code) {
            return code == 6001;
        }

        public final boolean isNavigationAutoCancel(int code) {
            return code == 6001 || code == 6012 || code == 6013 || code == 6014;
        }

        public final boolean isNavigationProgress(int code) {
            return code == 2007 || code == 6007 || code == 6009 || code == 6101 || code == 6100 || code == 6028;
        }

        public final boolean isNavigationDone(int code) {
            return code == 6000;
        }

        public final boolean isReloacateDone(int code) {
            return code == 4000;
        }

        public final boolean isDiffLocation(Location oldLocation, Location newLocation) {
            if (oldLocation == null) {
                return newLocation != null;
            }
            if (newLocation == null) {
                return true;
            }
            Point point = oldLocation.getPoint();
            Intrinsics.checkNotNull(point);
            float x = point.getX();
            Intrinsics.checkNotNull(newLocation.getPoint());
            if (Math.abs(x - r3.getX()) <= 1.0E-8d) {
                Point point2 = oldLocation.getPoint();
                Intrinsics.checkNotNull(point2);
                float y = point2.getY();
                Intrinsics.checkNotNull(newLocation.getPoint());
                if (Math.abs(y - r3.getY()) <= 1.0E-8d && Math.abs(oldLocation.getRotation() - newLocation.getRotation()) <= 1.0E-8d) {
                    return false;
                }
            }
            return true;
        }

        public final boolean isDiffLocation(Location oldLocation, double x, double y, double theta) {
            if (oldLocation == null) {
                return true;
            }
            Point point = oldLocation.getPoint();
            Intrinsics.checkNotNull(point);
            if (Math.abs(((double) point.getX()) - x) <= 1.0E-8d) {
                Point point2 = oldLocation.getPoint();
                Intrinsics.checkNotNull(point2);
                if (Math.abs(((double) point2.getY()) - y) <= 1.0E-8d && Math.abs(((double) oldLocation.getRotation()) - theta) <= 1.0E-8d) {
                    return false;
                }
            }
            return true;
        }

        public final boolean isDiffMapInfo(MapInfo oldMapInfo, MapInfo newMapInfo) {
            if (oldMapInfo == null) {
                if (newMapInfo != null) {
                    return true;
                }
                return false;
            }
            if (newMapInfo == null) {
                return true;
            }
            return true ^ Intrinsics.areEqual(oldMapInfo, newMapInfo);
        }

        public final String md5(String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            if (TextUtils.isEmpty(string)) {
                return RobotConst.EMPTY_STR;
            }
            try {
                MessageDigest md5 = MessageDigest.getInstance("MD5");
                byte[] bytes = string.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                byte[] bytes2 = md5.digest(bytes);
                Intrinsics.checkNotNullExpressionValue(bytes2, "md5.digest(string.toByteArray())");
                String result = RobotConst.EMPTY_STR;
                for (byte b : bytes2) {
                    String temp = Integer.toHexString((byte) (b & (-1)));
                    if (temp.length() == 1) {
                        temp = "0" + temp;
                    }
                    result = result + temp;
                }
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                String upperCase = result.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
                return upperCase;
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
                return RobotConst.EMPTY_STR;
            } catch (Throwable e2) {
                e2.printStackTrace();
                return RobotConst.EMPTY_STR;
            }
        }
    }
}
