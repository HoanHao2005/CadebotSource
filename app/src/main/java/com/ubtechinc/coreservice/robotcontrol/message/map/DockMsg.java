package com.ubtechinc.coreservice.robotcontrol.message.map;

import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.Pose;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DockMsg.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001$B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\u0006\u0010!\u001a\u00020\"J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015¨\u0006%"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/DockMsg;", RobotConst.EMPTY_STR, "type", RobotConst.EMPTY_STR, "map_name", RobotConst.EMPTY_STR, "task_type", "pose", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/Pose;", "(ILjava/lang/String;ILcom/ubtechinc/coreservice/robotcontrol/message/map/response/Pose;)V", "getMap_name", "()Ljava/lang/String;", "setMap_name", "(Ljava/lang/String;)V", "getPose", "()Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/Pose;", "setPose", "(Lcom/ubtechinc/coreservice/robotcontrol/message/map/response/Pose;)V", "getTask_type", "()I", "setTask_type", "(I)V", "getType", "setType", "component1", "component2", "component3", "component4", "copy", "equals", RobotConst.EMPTY_STR, MapProgress.PROGRESS_OTHER, "hashCode", "toJsonObject", "Lorg/json/JSONObject;", "toString", "Type", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class DockMsg {
    private String map_name;
    private Pose pose;
    private int task_type;
    private int type;

    public static /* synthetic */ DockMsg copy$default(DockMsg dockMsg, int i, String str, int i2, Pose pose, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = dockMsg.type;
        }
        if ((i3 & 2) != 0) {
            str = dockMsg.map_name;
        }
        if ((i3 & 4) != 0) {
            i2 = dockMsg.task_type;
        }
        if ((i3 & 8) != 0) {
            pose = dockMsg.pose;
        }
        return dockMsg.copy(i, str, i2, pose);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMap_name() {
        return this.map_name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTask_type() {
        return this.task_type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Pose getPose() {
        return this.pose;
    }

    public final DockMsg copy(int type, String map_name, int task_type, Pose pose) {
        Intrinsics.checkNotNullParameter(map_name, "map_name");
        Intrinsics.checkNotNullParameter(pose, "pose");
        return new DockMsg(type, map_name, task_type, pose);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DockMsg)) {
            return false;
        }
        DockMsg dockMsg = (DockMsg) other;
        return this.type == dockMsg.type && Intrinsics.areEqual(this.map_name, dockMsg.map_name) && this.task_type == dockMsg.task_type && Intrinsics.areEqual(this.pose, dockMsg.pose);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.type) * 31) + this.map_name.hashCode()) * 31) + Integer.hashCode(this.task_type)) * 31) + this.pose.hashCode();
    }

    public String toString() {
        return "DockMsg(type=" + this.type + ", map_name=" + this.map_name + ", task_type=" + this.task_type + ", pose=" + this.pose + ")";
    }

    public DockMsg(int type, String map_name, int task_type, Pose pose) {
        Intrinsics.checkNotNullParameter(map_name, "map_name");
        Intrinsics.checkNotNullParameter(pose, "pose");
        this.type = type;
        this.map_name = map_name;
        this.task_type = task_type;
        this.pose = pose;
    }

    public /* synthetic */ DockMsg(int i, String str, int i2, Pose pose, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, str, i2, pose);
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final String getMap_name() {
        return this.map_name;
    }

    public final void setMap_name(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.map_name = str;
    }

    public final int getTask_type() {
        return this.task_type;
    }

    public final void setTask_type(int i) {
        this.task_type = i;
    }

    public final Pose getPose() {
        return this.pose;
    }

    public final void setPose(Pose pose) {
        Intrinsics.checkNotNullParameter(pose, "<set-?>");
        this.pose = pose;
    }

    /* JADX INFO: compiled from: DockMsg.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/DockMsg$Type;", RobotConst.EMPTY_STR, "()V", "CANCEL", RobotConst.EMPTY_STR, "getCANCEL", "()I", "DOWN", "getDOWN", "UP", "getUP", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Type {
        private static final int UP = 0;
        public static final Type INSTANCE = new Type();
        private static final int DOWN = 1;
        private static final int CANCEL = -1;

        private Type() {
        }

        public final int getUP() {
            return UP;
        }

        public final int getDOWN() {
            return DOWN;
        }

        public final int getCANCEL() {
            return CANCEL;
        }
    }

    public final JSONObject toJsonObject() throws JSONException {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("type", this.type);
        jsonObject.put("map_name", this.map_name);
        jsonObject.put("task_type", this.task_type);
        JSONObject poseObj = new JSONObject();
        poseObj.put(MapJsonKey.POINTS.KEY_X, Float.valueOf(this.pose.getX()));
        poseObj.put(MapJsonKey.POINTS.KEY_Y, Float.valueOf(this.pose.getY()));
        poseObj.put(MapJsonKey.POINTS.KEY_THETA, Float.valueOf(this.pose.getTheta()));
        jsonObject.put("pose", poseObj);
        return jsonObject;
    }
}
