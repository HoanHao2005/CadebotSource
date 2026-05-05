package com.ubtechinc.coreservice.robotcontrol.message.map;

import com.google.gson.annotations.SerializedName;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogicMapPoint.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b+\b\u0016\u0018\u00002\u00020\u0001By\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0010R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001e\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R \u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018R\u001c\u0010 \u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R \u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010\u0018R\u0013\u0010'\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R \u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0016\"\u0004\b,\u0010\u0018R\u001a\u0010\f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010.\"\u0004\b4\u00100¨\u00065"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/LogicMapPoint;", RobotConst.EMPTY_STR, "id", RobotConst.EMPTY_STR, "pointId", RobotConst.EMPTY_STR, "nickname", "pointType", "groupName", MapJsonKey.POINTS.KEY_X, RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_Y, MapJsonKey.POINTS.KEY_THETA, "index", MapJsonKey.POINTS.KEY_FLAGS, "params", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FFFIILjava/lang/String;)V", "getFlags", "()I", "setFlags", "(I)V", "getGroupName", "()Ljava/lang/String;", "setGroupName", "(Ljava/lang/String;)V", "getId", "setId", "getIndex", "setIndex", "mapName", "getMapName", "setMapName", MapJsonKey.POINTS.KEY_MARK, "getMark", "setMark", "getNickname", "setNickname", "getParams", "setParams", "permanent", "getPermanent", "getPointId", "setPointId", "getPointType", "setPointType", "getTheta", "()F", "setTheta", "(F)V", "getX", "setX", "getY", "setY", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class LogicMapPoint {
    private int flags;

    @SerializedName(MapJsonKey.POINTS.KEY_GROUP_NAME)
    private String groupName;
    private int id;

    @SerializedName(MapJsonKey.POINTS.KEY_IDX)
    private int index;

    @SerializedName("map_name")
    private String mapName;
    private String mark;
    private String nickname;

    @SerializedName(MapJsonKey.POINTS.KEY_PARAM)
    private String params;
    private final String permanent;

    @SerializedName("name")
    private String pointId;

    @SerializedName(MapJsonKey.POINTS.KEY_TYPE)
    private String pointType;
    private float theta;
    private float x;
    private float y;

    public LogicMapPoint(int id, String pointId, String nickname, String pointType, String groupName, float x, float y, float theta, int index, int flags, String params) {
        Intrinsics.checkNotNullParameter(pointId, "pointId");
        this.id = id;
        this.pointId = pointId;
        this.nickname = nickname;
        this.pointType = pointType;
        this.groupName = groupName;
        this.x = x;
        this.y = y;
        this.theta = theta;
        this.index = index;
        this.flags = flags;
        this.params = params;
    }

    public /* synthetic */ LogicMapPoint(int i, String str, String str2, String str3, String str4, float f, float f2, float f3, int i2, int i3, String str5, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, str, (i4 & 4) != 0 ? null : str2, (i4 & 8) != 0 ? null : str3, (i4 & 16) != 0 ? null : str4, (i4 & 32) != 0 ? 0.0f : f, (i4 & 64) != 0 ? 0.0f : f2, (i4 & 128) != 0 ? 0.0f : f3, (i4 & 256) != 0 ? 0 : i2, (i4 & 512) != 0 ? 0 : i3, (i4 & 1024) != 0 ? null : str5);
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final String getPointId() {
        return this.pointId;
    }

    public final void setPointId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pointId = str;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final void setNickname(String str) {
        this.nickname = str;
    }

    public final String getPointType() {
        return this.pointType;
    }

    public final void setPointType(String str) {
        this.pointType = str;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final void setGroupName(String str) {
        this.groupName = str;
    }

    public final float getX() {
        return this.x;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final float getY() {
        return this.y;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public final float getTheta() {
        return this.theta;
    }

    public final void setTheta(float f) {
        this.theta = f;
    }

    public final int getIndex() {
        return this.index;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final int getFlags() {
        return this.flags;
    }

    public final void setFlags(int i) {
        this.flags = i;
    }

    public final String getParams() {
        return this.params;
    }

    public final void setParams(String str) {
        this.params = str;
    }

    public final String getMapName() {
        return this.mapName;
    }

    public final void setMapName(String str) {
        this.mapName = str;
    }

    public final String getMark() {
        return this.mark;
    }

    public final void setMark(String str) {
        this.mark = str;
    }

    public final String getPermanent() {
        return this.permanent;
    }
}
