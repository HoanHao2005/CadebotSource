package com.ubtechinc.coreservice.robotcontrol.message.map;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MapDownloadInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapDownloadInfo;", RobotConst.EMPTY_STR, "ftpUrl", RobotConst.EMPTY_STR, "dir", "fileName", "base64", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBase64", "()Ljava/lang/String;", "setBase64", "(Ljava/lang/String;)V", "getDir", "setDir", "getFileName", "setFileName", "getFtpUrl", "setFtpUrl", "toString", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MapDownloadInfo {
    private String base64;
    private String dir;
    private String fileName;
    private String ftpUrl;

    public MapDownloadInfo() {
        this(null, null, null, null, 15, null);
    }

    public MapDownloadInfo(String ftpUrl, String dir, String fileName, String base64) {
        this.ftpUrl = ftpUrl;
        this.dir = dir;
        this.fileName = fileName;
        this.base64 = base64;
    }

    public /* synthetic */ MapDownloadInfo(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public final String getFtpUrl() {
        return this.ftpUrl;
    }

    public final void setFtpUrl(String str) {
        this.ftpUrl = str;
    }

    public final String getDir() {
        return this.dir;
    }

    public final void setDir(String str) {
        this.dir = str;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final void setFileName(String str) {
        this.fileName = str;
    }

    public final String getBase64() {
        return this.base64;
    }

    public final void setBase64(String str) {
        this.base64 = str;
    }

    public String toString() {
        return "MapDownloadInfo(ftpUrl=" + this.ftpUrl + ", dir=" + this.dir + ", fileName=" + this.fileName + ", base64=" + this.base64 + ")";
    }
}
