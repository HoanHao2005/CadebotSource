package com.ubtechinc.coreservice.robotcontrol.message.map;

import com.google.gson.annotations.SerializedName;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogicMapInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fR\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R \u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010\u0010R\u001c\u0010!\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010\u0016¨\u0006$"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/LogicMapInfo;", RobotConst.EMPTY_STR, "id", RobotConst.EMPTY_STR, "mapId", RobotConst.EMPTY_STR, "mapFile", "mapStatus", "nickname", "mapParam", "floorNum", MapJsonKey.MAPINFO.KEY_OWNER_ID, "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;II)V", "getFloorNum", "()I", "setFloorNum", "(I)V", "getId", "setId", "getMapFile", "()Ljava/lang/String;", "setMapFile", "(Ljava/lang/String;)V", "getMapId", "setMapId", "getMapParam", "setMapParam", "getMapStatus", "setMapStatus", "getNickname", "setNickname", "getOwnerId", "setOwnerId", "permanent", "getPermanent", "setPermanent", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LogicMapInfo {

    @SerializedName(MapJsonKey.MAPINFO.KEY_FLOOR_NUM)
    private int floorNum;
    private int id;

    @SerializedName(MapJsonKey.MAPINFO.KEY_FILE_NAME)
    private String mapFile;

    @SerializedName("map_name")
    private String mapId;

    @SerializedName(MapJsonKey.MAPINFO.KEY_PARAM)
    private String mapParam;

    @SerializedName(MapJsonKey.MAPINFO.KEY_STATUS)
    private int mapStatus;
    private String nickname;
    private int ownerId;
    private String permanent;

    public LogicMapInfo(int id, String mapId, String mapFile, int mapStatus, String nickname, String mapParam, int floorNum, int ownerId) {
        Intrinsics.checkNotNullParameter(mapId, "mapId");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        this.id = id;
        this.mapId = mapId;
        this.mapFile = mapFile;
        this.mapStatus = mapStatus;
        this.nickname = nickname;
        this.mapParam = mapParam;
        this.floorNum = floorNum;
        this.ownerId = ownerId;
    }

    public /* synthetic */ LogicMapInfo(int i, String str, String str2, int i2, String str3, String str4, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, str, (i5 & 4) != 0 ? null : str2, (i5 & 8) != 0 ? 0 : i2, str3, str4, (i5 & 64) != 0 ? 0 : i3, (i5 & 128) != 0 ? 0 : i4);
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final String getMapId() {
        return this.mapId;
    }

    public final void setMapId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mapId = str;
    }

    public final String getMapFile() {
        return this.mapFile;
    }

    public final void setMapFile(String str) {
        this.mapFile = str;
    }

    public final int getMapStatus() {
        return this.mapStatus;
    }

    public final void setMapStatus(int i) {
        this.mapStatus = i;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final void setNickname(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickname = str;
    }

    public final String getMapParam() {
        return this.mapParam;
    }

    public final void setMapParam(String str) {
        this.mapParam = str;
    }

    public final int getFloorNum() {
        return this.floorNum;
    }

    public final void setFloorNum(int i) {
        this.floorNum = i;
    }

    public final int getOwnerId() {
        return this.ownerId;
    }

    public final void setOwnerId(int i) {
        this.ownerId = i;
    }

    public final String getPermanent() {
        return this.permanent;
    }

    public final void setPermanent(String str) {
        this.permanent = str;
    }
}
