package com.ubtechinc.coreservice.robotcontrol.data;

import kotlin.Metadata;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/data/Voice;", RobotConst.EMPTY_STR, "()V", "DEFAULT_VAL", RobotConst.EMPTY_STR, "MODE_DAY", RobotConst.EMPTY_STR, "MODE_NIGHT", "MSG_GET_VOLUME", "MSG_GET_VOLUME_RESPONSE", "MSG_SET_VOLUME", "MSG_SET_VOLUME_RESPONSE", "MSG_SPEECH", "MSG_SPEECH_RESPONSE", "SPEECH_MODE_FILE", "SPEECH_MODE_SAVE_FILE", "SPEECH_MODE_TXT", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Voice {
    public static final int DEFAULT_VAL = 80;
    public static final Voice INSTANCE = new Voice();
    public static final String MODE_DAY = "day";
    public static final String MODE_NIGHT = "night";
    public static final String MSG_GET_VOLUME = "request_get_volume";
    public static final String MSG_GET_VOLUME_RESPONSE = "response_get_volume";
    public static final String MSG_SET_VOLUME = "request_set_volume";
    public static final String MSG_SET_VOLUME_RESPONSE = "response_set_volume";
    public static final String MSG_SPEECH = "request_voiceAplay";
    public static final String MSG_SPEECH_RESPONSE = "response_voiceAplay";
    public static final String SPEECH_MODE_FILE = "aplay_file";
    public static final String SPEECH_MODE_SAVE_FILE = "save_file";
    public static final String SPEECH_MODE_TXT = "aplay_txt";

    private Voice() {
    }
}
