package com.ubtechinc.coreservice.robotcontrolsdk.interfaces;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.VolumeMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.async.AsyncTask;
import com.ubtechinc.delivery.common.exception.CodeException;
import kotlin.Metadata;

/* JADX INFO: compiled from: IVoiceService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00060\u0003H&J\u0014\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0003H&J$\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H&J\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u000e\u001a\u00020\nH&J\u001c\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u000e\u001a\u00020\nH&J$\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH&J$\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\nH&J4\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0013\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\f\u001a\u00020\u0005H&J\u001c\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u000b\u001a\u00020\u0005H&¨\u0006\u0017"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrolsdk/interfaces/IVoiceService;", RobotConst.EMPTY_STR, "getSpeechFiles", "Lcom/ubtechinc/coreservice/robotcontrolsdk/async/AsyncTask;", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "Lcom/ubtechinc/delivery/common/exception/CodeException;", "getVolume", "Lcom/ubtechinc/coreservice/robotcontrol/message/VolumeMsg;", "saveSpeech", RobotConst.EMPTY_STR, "text", "filePath", "setDayVolume", "value", "setNightVolume", "setVolume", "dayVal", "nightVal", "mode", "speech", "speechFile", "speechText", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IVoiceService {
    AsyncTask<String[], CodeException> getSpeechFiles();

    AsyncTask<VolumeMsg, CodeException> getVolume();

    AsyncTask<Integer, CodeException> saveSpeech(String text, String filePath);

    AsyncTask<Integer, CodeException> setDayVolume(int value);

    AsyncTask<Integer, CodeException> setNightVolume(int value);

    AsyncTask<Integer, CodeException> setVolume(int dayVal, int nightVal);

    AsyncTask<Integer, CodeException> setVolume(String mode, int value);

    AsyncTask<Integer, CodeException> speech(String mode, String text, String filePath);

    AsyncTask<Integer, CodeException> speechFile(String filePath);

    AsyncTask<Integer, CodeException> speechText(String text);

    /* JADX INFO: compiled from: IVoiceService.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AsyncTask speech$default(IVoiceService iVoiceService, String str, String str2, String str3, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: speech");
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                str3 = null;
            }
            return iVoiceService.speech(str, str2, str3);
        }
    }
}
