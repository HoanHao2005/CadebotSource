package com.ubtechinc.coreservice.robotcontrol.message.map.response;

import com.google.gson.annotations.SerializedName;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MapInfoNotify.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/MapInfoNotify;", RobotConst.EMPTY_STR, "mapMetaData", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/MapMetaData;", "data", RobotConst.EMPTY_STR, "base64", RobotConst.EMPTY_STR, "base64Md5", "(Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/MapMetaData;[BLjava/lang/String;Ljava/lang/String;)V", "getBase64", "()Ljava/lang/String;", "setBase64", "(Ljava/lang/String;)V", "getBase64Md5", "setBase64Md5", "getData", "()[B", "setData", "([B)V", "getMapMetaData", "()Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/MapMetaData;", "setMapMetaData", "(Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/MapMetaData;)V", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MapInfoNotify {
    private String base64;
    private String base64Md5;
    private byte[] data;

    @SerializedName("MapMetaData")
    private MapMetaData mapMetaData;

    public MapInfoNotify() {
        this(null, null, null, null, 15, null);
    }

    public MapInfoNotify(MapMetaData mapMetaData, byte[] data, String base64, String base64Md5) {
        this.mapMetaData = mapMetaData;
        this.data = data;
        this.base64 = base64;
        this.base64Md5 = base64Md5;
    }

    public /* synthetic */ MapInfoNotify(MapMetaData mapMetaData, byte[] bArr, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : mapMetaData, (i & 2) != 0 ? null : bArr, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2);
    }

    public final MapMetaData getMapMetaData() {
        return this.mapMetaData;
    }

    public final void setMapMetaData(MapMetaData mapMetaData) {
        this.mapMetaData = mapMetaData;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final void setData(byte[] bArr) {
        this.data = bArr;
    }

    public final String getBase64() {
        return this.base64;
    }

    public final void setBase64(String str) {
        this.base64 = str;
    }

    public final String getBase64Md5() {
        return this.base64Md5;
    }

    public final void setBase64Md5(String str) {
        this.base64Md5 = str;
    }
}
