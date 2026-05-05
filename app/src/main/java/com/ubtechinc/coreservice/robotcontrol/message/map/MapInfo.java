package com.ubtechinc.coreservice.robotcontrol.message.map;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.FrameMetricsAggregator;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.IRoboMsg;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 A2\u00020\u0001:\u0001AB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004Bi\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J\b\u00108\u001a\u00020\u0012H\u0016J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<H\u0096\u0002J\b\u0010=\u001a\u00020\u0006H\u0016J\u0018\u0010>\u001a\u00020?2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u0012H\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\"\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001b\"\u0004\b5\u0010\u001dR\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001b\"\u0004\b7\u0010\u001d¨\u0006B"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapInfo;", "Lcom/ubtechinc/coreservice/robotcontrol/message/IRoboMsg;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "name", RobotConst.EMPTY_STR, "resolution", RobotConst.EMPTY_STR, "width", "height", "origin", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapOrigin;", "imgData", RobotConst.EMPTY_STR, "base64", "base64Md5", "onwerId", RobotConst.EMPTY_STR, "(Ljava/lang/String;FFFLcom/ubtechinc/coreservice/robotcontrol/message/map/MapOrigin;[BLjava/lang/String;Ljava/lang/String;I)V", "getBase64", "()Ljava/lang/String;", "setBase64", "(Ljava/lang/String;)V", "getBase64Md5", "setBase64Md5", "getHeight", "()F", "setHeight", "(F)V", "getImgData", "()[B", "setImgData", "([B)V", "mapData", RobotConst.EMPTY_STR, RobotConst.EMPTY_STR, "getMapData", "()[[I", "setMapData", "([[I)V", "[[I", "getName", "setName", "getOnwerId", "()I", "setOnwerId", "(I)V", "getOrigin", "()Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapOrigin;", "setOrigin", "(Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapOrigin;)V", "getResolution", "setResolution", "getWidth", "setWidth", "describeContents", "equals", RobotConst.EMPTY_STR, MapProgress.PROGRESS_OTHER, RobotConst.EMPTY_STR, "toString", "writeToParcel", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_FLAGS, "CREATOR", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MapInfo implements IRoboMsg {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String base64;
    private String base64Md5;
    private float height;
    private byte[] imgData;
    private int[][] mapData;
    private String name;
    private int onwerId;
    private MapOrigin origin;
    private float resolution;
    private float width;

    public MapInfo() {
        this(null, 0.0f, 0.0f, 0.0f, null, null, null, null, 0, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public MapInfo(String name, float resolution, float width, float height, MapOrigin origin, byte[] imgData, String base64, String base64Md5, int onwerId) {
        this.name = name;
        this.resolution = resolution;
        this.width = width;
        this.height = height;
        this.origin = origin;
        this.imgData = imgData;
        this.base64 = base64;
        this.base64Md5 = base64Md5;
        this.onwerId = onwerId;
    }

    public /* synthetic */ MapInfo(String str, float f, float f2, float f3, MapOrigin mapOrigin, byte[] bArr, String str2, String str3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? 0.0f : f, (i2 & 4) != 0 ? 0.0f : f2, (i2 & 8) == 0 ? f3 : 0.0f, (i2 & 16) != 0 ? null : mapOrigin, (i2 & 32) != 0 ? null : bArr, (i2 & 64) != 0 ? null : str2, (i2 & 128) == 0 ? str3 : null, (i2 & 256) != 0 ? 0 : i);
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final float getResolution() {
        return this.resolution;
    }

    public final void setResolution(float f) {
        this.resolution = f;
    }

    public final float getWidth() {
        return this.width;
    }

    public final void setWidth(float f) {
        this.width = f;
    }

    public final float getHeight() {
        return this.height;
    }

    public final void setHeight(float f) {
        this.height = f;
    }

    public final MapOrigin getOrigin() {
        return this.origin;
    }

    public final void setOrigin(MapOrigin mapOrigin) {
        this.origin = mapOrigin;
    }

    public final byte[] getImgData() {
        return this.imgData;
    }

    public final void setImgData(byte[] bArr) {
        this.imgData = bArr;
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

    public final int getOnwerId() {
        return this.onwerId;
    }

    public final void setOnwerId(int i) {
        this.onwerId = i;
    }

    public final int[][] getMapData() {
        return this.mapData;
    }

    public final void setMapData(int[][] iArr) {
        this.mapData = iArr;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapInfo(Parcel parcel) {
        this(parcel.readString(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), (MapOrigin) parcel.readParcelable(MapOrigin.class.getClassLoader()), parcel.createByteArray(), parcel.readString(), parcel.readString(), parcel.readInt());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L5d
            java.lang.Class r1 = r4.getClass()
            com.ubtechinc.coreservice.robotcontrol.message.map.MapInfo$CREATOR r2 = com.ubtechinc.coreservice.robotcontrol.message.map.MapInfo.INSTANCE
            java.lang.Class r2 = r2.getClass()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L5d
            r1 = r5
            com.ubtechinc.coreservice.robotcontrol.message.map.MapInfo r1 = (com.ubtechinc.coreservice.robotcontrol.message.map.MapInfo) r1
            float r2 = r1.resolution
            float r3 = r4.resolution
            int r2 = java.lang.Float.compare(r2, r3)
            if (r2 != 0) goto L5b
            float r2 = r1.width
            float r3 = r4.width
            int r2 = java.lang.Float.compare(r2, r3)
            if (r2 != 0) goto L5b
            float r2 = r1.height
            float r3 = r4.height
            int r2 = java.lang.Float.compare(r2, r3)
            if (r2 != 0) goto L5b
            com.ubtechinc.coreservice.robotcontrol.message.map.MapOrigin r2 = r1.origin
            if (r2 == 0) goto L43
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            com.ubtechinc.coreservice.robotcontrol.message.map.MapOrigin r3 = r4.origin
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L4b
        L43:
            com.ubtechinc.coreservice.robotcontrol.message.map.MapOrigin r2 = r1.origin
            if (r2 != 0) goto L5b
            com.ubtechinc.coreservice.robotcontrol.message.map.MapOrigin r2 = r4.origin
            if (r2 != 0) goto L5b
        L4b:
            java.lang.String r2 = r4.base64Md5
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.String r3 = r1.base64Md5
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 == 0) goto L5b
            r0 = 1
            goto L5e
        L5b:
            goto L5e
        L5d:
        L5e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.coreservice.robotcontrol.message.map.MapInfo.equals(java.lang.Object):boolean");
    }

    public String toString() {
        return "MapInfo(name=" + this.name + ", base64=" + this.base64 + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.name);
        parcel.writeFloat(this.resolution);
        parcel.writeFloat(this.width);
        parcel.writeFloat(this.height);
        parcel.writeParcelable(this.origin, flags);
        parcel.writeByteArray(this.imgData);
        parcel.writeString(this.base64);
        parcel.writeString(this.base64Md5);
        parcel.writeInt(this.onwerId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrol.message.map.MapInfo$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MapInfo.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapInfo$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapInfo;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", RobotConst.EMPTY_STR, "size", RobotConst.EMPTY_STR, "(I)[Lcom/ubtechinc/coreservice/robotcontrol/message/map/MapInfo;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<MapInfo> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MapInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MapInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MapInfo[] newArray(int size) {
            return new MapInfo[size];
        }
    }
}
