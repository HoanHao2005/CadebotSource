package com.ubtechinc.delivery.common.exception;

import android.text.TextUtils;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CodeException.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0016\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0013\b\u0016\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0004B\u0013\b\u0016\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B\u0011\b\u0016\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB\u001d\b\u0016\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000bB'\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\rJ\b\u0010\u001e\u001a\u00020\u0006H\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000f\"\u0004\b\u0012\u0010\nR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0007R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\nR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0007¨\u0006\u001f"}, d2 = {"Lcom/ubtechinc/delivery/common/exception/CodeException;", RobotConst.EMPTY_STR, "()V", "cause", "(Ljava/lang/Throwable;)V", "message", RobotConst.EMPTY_STR, "(Ljava/lang/String;)V", "code", RobotConst.EMPTY_STR, "(I)V", "(ILjava/lang/String;)V", "msg", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "getCode", "()I", "extraCode", "getExtraCode", "setExtraCode", "extraMsg", "getExtraMsg", "()Ljava/lang/String;", "setExtraMsg", "getMessage", "originCode", "getOriginCode", "setOriginCode", "stateMsg", "getStateMsg", "setStateMsg", "toString", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class CodeException extends Throwable {
    private final int code;
    private int extraCode;
    private String extraMsg;
    private int originCode;
    private String stateMsg;

    public CodeException(int code, String msg, Throwable cause) {
        super(msg, cause);
        this.code = code;
        this.stateMsg = msg;
    }

    public /* synthetic */ CodeException(int i, String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : th);
    }

    public final int getCode() {
        return this.code;
    }

    public final int getExtraCode() {
        return this.extraCode;
    }

    public final void setExtraCode(int i) {
        this.extraCode = i;
    }

    public final String getExtraMsg() {
        return this.extraMsg;
    }

    public final void setExtraMsg(String str) {
        this.extraMsg = str;
    }

    public final int getOriginCode() {
        return this.originCode;
    }

    public final void setOriginCode(int i) {
        this.originCode = i;
    }

    public final String getStateMsg() {
        return this.stateMsg;
    }

    public final void setStateMsg(String str) {
        this.stateMsg = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return TextUtils.isEmpty(this.stateMsg) ? super.getMessage() : this.stateMsg;
    }

    public CodeException() {
        this(0, "un know error", (Throwable) null);
    }

    public CodeException(Throwable cause) {
        this(0, cause != null ? cause.toString() : null, cause);
    }

    public /* synthetic */ CodeException(Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : th);
    }

    public CodeException(String message) {
        this(0, message, (Throwable) null);
    }

    public /* synthetic */ CodeException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public CodeException(int code) {
        this(code, "errCode: " + code, (Throwable) null);
    }

    public /* synthetic */ CodeException(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    public CodeException(int code, String message) {
        this(code, message, (Throwable) null);
    }

    public /* synthetic */ CodeException(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "errCode: " + this.code + ", message: " + getMessage() + ", extraCode: " + this.extraCode + ", extraMsg: " + this.extraMsg + ", originCode: " + this.originCode + ", stateMsg: " + this.stateMsg;
    }
}
