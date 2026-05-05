package com.ubtechinc.coreservice.robotcontrolsdk.service.adverscreen;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.exception.AdverScreenException;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IAdverScreenService;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AdverScreenService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J*\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0016\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0016J\u0014\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00120\u0010H\u0016J\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¨\u0006\u0018"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/adverscreen/AdverScreenService;", "Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IAdverScreenService;", "()V", "execShellCmd", RobotConst.EMPTY_STR, "cmd", RobotConst.EMPTY_STR, "suc", RobotConst.EMPTY_STR, "execShellCmdInternal", "timeoutMillis", RobotConst.EMPTY_STR, NotificationCompat.CATEGORY_ERROR, "errCount", RobotConst.EMPTY_STR, "getAdverScreenSwitch", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrolsdk/exception/AdverScreenException;", "getDeviceVersion", RobotConst.EMPTY_STR, "setAdverScreenSwitch", "open", "Companion", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AdverScreenService implements IAdverScreenService {
    private static final String CMD_SWITCH_GET = "i2ctransfer -f -y 3 w5@0x37 0x51 0x82 0x01 0xD6 0x6A r11";
    private static final int CMD_SWITCH_GET_IDX = 7;
    private static final int CMD_SWITCH_GET_SIZE = 11;
    private static final String CMD_SWITCH_OFF = "i2cset -f -y 3 0x37 0x51 0x84 0x03 0xD6 0x00 0x04 0x6A i";
    private static final String CMD_SWITCH_ON = "i2cset -f -y 3 0x37 0x51 0x84 0x03 0xD6 0x00 0x01 0x6F i";
    private static final String CMD_VERSION_REQUEST = "i2ctransfer -f -y 3 w5@0x37 0x51 0x82 0x01 0xC9 0x75 r11";
    private static final int CMD_VERSION_RESPONSE_IDX = 9;
    private static final int CMD_VERSION_RESPONSE_SIZE = 11;
    private static final long INTERVAL_MILLIS = 1000;
    private static final int RETRY_TIME = 3;
    private static final int SWITCH_FLAG_OFF = 4;
    private static final int SWITCH_FLAG_ON = 1;
    private static final String TAG = "AdverScreenService";
    private static final long TIMEOUT_MILLIS = 1000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AdverScreenService instance = new AdverScreenService();

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IAdverScreenService
    public AsyncTask<Integer, AdverScreenException> getDeviceVersion() {
        return new AsyncTask<Integer, AdverScreenException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.adverscreen.AdverScreenService$getDeviceVersion$asyncTask$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws IOException {
                Log.i("AdverScreenService", "getDeviceVersion()");
                boolean[] suc = new boolean[1];
                for (int retry = 0; retry < 3; retry++) {
                    byte[] resBytes = this.this$0.execShellCmd("i2ctransfer -f -y 3 w5@0x37 0x51 0x82 0x01 0xC9 0x75 r11", suc);
                    if (suc[0] && resBytes != null && resBytes.length == 11) {
                        int version = resBytes[9] & UByte.MAX_VALUE;
                        resolve(Integer.valueOf(version));
                        return;
                    }
                }
                resolve(-1);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IAdverScreenService
    public AsyncTask<Boolean, AdverScreenException> setAdverScreenSwitch(final boolean open) {
        return new AsyncTask<Boolean, AdverScreenException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.adverscreen.AdverScreenService$setAdverScreenSwitch$asyncTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws IOException {
                Log.i("AdverScreenService", "setAdverScreenSwitch() open: " + open);
                boolean[] suc = new boolean[1];
                for (int retry = 0; retry < 3; retry++) {
                    this.execShellCmd(open ? "i2cset -f -y 3 0x37 0x51 0x84 0x03 0xD6 0x00 0x01 0x6F i" : "i2cset -f -y 3 0x37 0x51 0x84 0x03 0xD6 0x00 0x04 0x6A i", suc);
                    if (suc[0]) {
                        resolve(true);
                        return;
                    }
                }
                resolve(false);
            }
        };
    }

    @Override // com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IAdverScreenService
    public AsyncTask<Boolean, AdverScreenException> getAdverScreenSwitch() {
        return new AsyncTask<Boolean, AdverScreenException>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.adverscreen.AdverScreenService$getAdverScreenSwitch$asyncTask$1
            {
                super(null, null, null, null, 15, null);
            }

            @Override // com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask
            public void onStart() throws IOException {
                Log.i("AdverScreenService", "getAdverScreenSwitch()");
                boolean[] suc = new boolean[1];
                for (int retry = 0; retry < 3; retry++) {
                    byte[] resBytes = this.this$0.execShellCmd("i2ctransfer -f -y 3 w5@0x37 0x51 0x82 0x01 0xD6 0x6A r11", suc);
                    if (suc[0] && resBytes != null && resBytes.length == 11) {
                        int switchFlag = resBytes[7] & 255;
                        switch (switchFlag) {
                            case 1:
                                resolve(true);
                                return;
                            case 4:
                                resolve(false);
                                return;
                        }
                    }
                }
                resolve(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] execShellCmd(String cmd, boolean[] suc) throws IOException {
        boolean z;
        byte[] errorBytes = new byte[128];
        int[] errorCount = new int[1];
        suc[0] = false;
        byte[] res = execShellCmdInternal(cmd, 1000L, errorBytes, errorCount);
        if (errorCount[0] > 0) {
            String errorMsg = new String(errorBytes, 0, errorCount[0], Charsets.UTF_8);
            Log.e(TAG, "execShellCmd() cmd: " + cmd + ", errorMsg: " + errorMsg);
            return null;
        }
        if (res != null) {
            if (res.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                String resStr = new String(res, Charsets.UTF_8);
                String $this$filterTo$iv$iv = resStr;
                Appendable destination$iv$iv = new StringBuilder();
                int index$iv$iv = 0;
                int length = $this$filterTo$iv$iv.length();
                while (index$iv$iv < length) {
                    char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
                    byte[] res2 = res;
                    if (element$iv$iv != '\n') {
                        destination$iv$iv.append(element$iv$iv);
                    }
                    index$iv$iv++;
                    res = res2;
                }
                String string = ((StringBuilder) destination$iv$iv).toString();
                Intrinsics.checkNotNullExpressionValue(string, "filterTo(StringBuilder(), predicate).toString()");
                List resArray = StringsKt.split$default((CharSequence) string, new String[]{" "}, false, 0, 6, (Object) null);
                byte[] resByteArray = new byte[resArray.size()];
                if (!resArray.isEmpty()) {
                    int checkSum = 80;
                    int idx = 0;
                    int size = resArray.size();
                    while (idx < size) {
                        String resHexStr = (String) resArray.get(idx);
                        byte[] errorBytes2 = errorBytes;
                        if (!StringsKt.startsWith$default(resHexStr, "0x", false, 2, (Object) null)) {
                            Log.e(TAG, "execShellCmd() fail for invalid resStr: " + resStr);
                            return null;
                        }
                        String strSubstring = resHexStr.substring("0x".length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                        int value = Integer.parseInt(strSubstring, 16);
                        resByteArray[idx] = (byte) value;
                        if (idx != resArray.size() - 1) {
                            checkSum ^= value;
                            idx++;
                            errorBytes = errorBytes2;
                        } else {
                            if (checkSum != value) {
                                Log.e(TAG, "execShellCmd() fail for checkSum fail, resStr: " + resStr);
                                try {
                                    Thread.sleep(1000L);
                                    return null;
                                } catch (InterruptedException e) {
                                    return null;
                                }
                            }
                            suc[0] = true;
                            String hexByteArray = ArraysKt.joinToString$default(resByteArray, (CharSequence) " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) new Function1<Byte, CharSequence>() { // from class: com.ubtechinc.coreservice.robotcontrolsdk.service.adverscreen.AdverScreenService$execShellCmd$hexByteArray$1
                                public final CharSequence invoke(byte it) {
                                    String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
                                    return str;
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ CharSequence invoke(Byte b) {
                                    return invoke(b.byteValue());
                                }
                            }, 30, (Object) null);
                            Log.i(TAG, "execShellCmd() cmd: " + cmd + ", res: " + hexByteArray);
                            return resByteArray;
                        }
                    }
                }
                Log.e(TAG, "execShellCmd() fail for default, resStr: " + resStr);
                return null;
            }
        }
        Log.i(TAG, "execShellCmd() suc cmd: " + cmd);
        suc[0] = true;
        return null;
    }

    private final byte[] execShellCmdInternal(String cmd, long timeoutMillis, byte[] err, int[] errCount) {
        Process process;
        boolean suc;
        Log.i(TAG, "execShellCmd() cmd: " + cmd + ", timeoutMillis: " + timeoutMillis);
        errCount[0] = 0;
        try {
            process = Runtime.getRuntime().exec(new String[]{"/bin/sh", "-c", cmd});
            suc = process.waitFor(timeoutMillis, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!suc) {
            Log.e(TAG, "execShellCmd() timeout cmd: " + cmd);
            return null;
        }
        if (process.getErrorStream().available() > 0) {
            Log.e(TAG, "execShellCmd() error cmd: " + cmd);
            errCount[0] = Math.min(process.getErrorStream().available(), err.length);
            if (errCount[0] != process.getErrorStream().available()) {
                Log.e(TAG, "execShellCmd() error too large available: " + process.getErrorStream().available());
            }
            process.getErrorStream().read(err);
            return null;
        }
        if (process.getInputStream().available() > 0) {
            byte[] res = new byte[process.getInputStream().available()];
            int count = process.getInputStream().read(res);
            if (count != res.length) {
                Log.e(TAG, "execShellCmd() error count: " + count + " != res.size: " + res.length);
                return null;
            }
            return res;
        }
        return null;
    }

    /* JADX INFO: compiled from: AdverScreenService.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0016\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/service/adverscreen/AdverScreenService$Companion;", RobotConst.EMPTY_STR, "()V", "CMD_SWITCH_GET", RobotConst.EMPTY_STR, "CMD_SWITCH_GET_IDX", RobotConst.EMPTY_STR, "CMD_SWITCH_GET_SIZE", "CMD_SWITCH_OFF", "CMD_SWITCH_ON", "CMD_VERSION_REQUEST", "CMD_VERSION_RESPONSE_IDX", "CMD_VERSION_RESPONSE_SIZE", "INTERVAL_MILLIS", RobotConst.EMPTY_STR, "RETRY_TIME", "SWITCH_FLAG_OFF", "SWITCH_FLAG_ON", "TAG", "TIMEOUT_MILLIS", "instance", "Lcom/ubtechinc/coreservice/robotcontrolsdk/service/adverscreen/AdverScreenService;", "get", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AdverScreenService get() {
            return AdverScreenService.instance;
        }
    }
}
