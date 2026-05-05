package com.ubtechinc.delivery.common.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.telephony.TelephonyManager;
import androidx.core.app.ActivityCompat;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/ubtechinc/delivery/common/utils/NetUtils;", RobotConst.EMPTY_STR, "()V", "Companion", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NetUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TYPE_2G = "2g";
    public static final String TYPE_3G = "3g";
    public static final String TYPE_4G = "3g";
    public static final String TYPE_5G = "5g";
    public static final String TYPE_6G = "6g";
    public static final String TYPE_UNKNOW = "unknow";
    public static final String TYPE_WIFI = "wifi";

    /* JADX INFO: compiled from: NetUtils.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0010J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/ubtechinc/delivery/common/utils/NetUtils$Companion;", RobotConst.EMPTY_STR, "()V", "TYPE_2G", RobotConst.EMPTY_STR, "TYPE_3G", "TYPE_4G", "TYPE_5G", "TYPE_6G", "TYPE_UNKNOW", "TYPE_WIFI", "convertMobileTypeStr", "netType", RobotConst.EMPTY_STR, "getMobileType", "context", "Landroid/content/Context;", "getMobileTypeStr", "getNetworkTypeStr", "getNetworkTypeStrM", "connManager", "Landroid/net/ConnectivityManager;", "isNetConnected", RobotConst.EMPTY_STR, "capabilities", "Landroid/net/NetworkCapabilities;", "isWifi", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isNetConnected(NetworkCapabilities capabilities) {
            Intrinsics.checkNotNullParameter(capabilities, "capabilities");
            return capabilities.hasCapability(12);
        }

        public final boolean isWifi(NetworkCapabilities capabilities) {
            Intrinsics.checkNotNullParameter(capabilities, "capabilities");
            return capabilities.hasTransport(1);
        }

        public final String getNetworkTypeStrM(Context context, ConnectivityManager connManager) {
            NetworkCapabilities capabilities;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(connManager, "connManager");
            Network network = connManager.getActiveNetwork();
            if (network == null || (capabilities = connManager.getNetworkCapabilities(network)) == null || !isNetConnected(capabilities)) {
                return NetUtils.TYPE_UNKNOW;
            }
            if (isWifi(capabilities)) {
                return NetUtils.TYPE_WIFI;
            }
            return getMobileTypeStr(context);
        }

        public final String getNetworkTypeStr(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("connectivity");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
            }
            ConnectivityManager connManager = (ConnectivityManager) systemService;
            return getNetworkTypeStrM(context, connManager);
        }

        public final int getMobileType(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("phone");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.telephony.TelephonyManager");
            }
            TelephonyManager teleManager = (TelephonyManager) systemService;
            if (ActivityCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") != 0) {
                return teleManager.getNetworkType();
            }
            return teleManager.getDataNetworkType();
        }

        public final String convertMobileTypeStr(int netType) {
            switch (netType) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    return NetUtils.TYPE_2G;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    return "3g";
                case 13:
                case 18:
                case 19:
                    return "4g";
                case 20:
                    return NetUtils.TYPE_5G;
                default:
                    return "mobile";
            }
        }

        public final String getMobileTypeStr(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return convertMobileTypeStr(getMobileType(context));
        }
    }
}
