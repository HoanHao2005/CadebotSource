package com.ubtechinc.coreservice.robotcontrol.data;

import kotlin.Metadata;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/data/DiagnosisTitle;", RobotConst.EMPTY_STR, "()V", "MSG_DIAGNOSIS", RobotConst.EMPTY_STR, "MSG_DIAGNOSIS_INFO", "MSG_DIAGNOSIS_INFO_RESPONSE", "MSG_DIAGNOSIS_RESPONSE", "MSG_GET_BATTERY", "MSG_GET_BATTERY_RES", "MSG_MOTOR_ERROR", "MSG_NOTIFY", "MSG_NOTIFY_BATTERY", "MSG_NOTIFY_WARM", "MSG_REPAIR", "MSG_REPAIR_RESPONSE", "MSG_REQUEST_CLEAR_MOTOR_ERROR", "MSG_RESPONSE_CLEAR_MOTOR_ERROR", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DiagnosisTitle {
    public static final DiagnosisTitle INSTANCE = new DiagnosisTitle();
    public static final String MSG_DIAGNOSIS = "request_diagnosis";
    public static final String MSG_DIAGNOSIS_INFO = "request_get_diagnostic_info";
    public static final String MSG_DIAGNOSIS_INFO_RESPONSE = "response_get_diagnostic_info";
    public static final String MSG_DIAGNOSIS_RESPONSE = "response_diagnosis";
    public static final String MSG_GET_BATTERY = "request_get_battery_info";
    public static final String MSG_GET_BATTERY_RES = "response_get_battery_info";
    public static final String MSG_MOTOR_ERROR = "notify_motor_error";
    public static final String MSG_NOTIFY = "notify_diagnosis";
    public static final String MSG_NOTIFY_BATTERY = "notify_battery_info";
    public static final String MSG_NOTIFY_WARM = "notify_warn_info";
    public static final String MSG_REPAIR = "request_repair";
    public static final String MSG_REPAIR_RESPONSE = "response_repair";
    public static final String MSG_REQUEST_CLEAR_MOTOR_ERROR = "request_clear_error";
    public static final String MSG_RESPONSE_CLEAR_MOTOR_ERROR = "response_clear_error";

    private DiagnosisTitle() {
    }
}
