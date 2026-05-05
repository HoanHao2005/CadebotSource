package com.ubtechinc.coreservice.robotcontrol.message.map;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.FrameMetricsAggregator;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.IRoboMsg;
import com.ubtechinc.umap.data.MapJsonKey;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavMapMsg.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 62\u00020\u0001:\u00016B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0081\u0001\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0015J\b\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u00020\u0006H\u0016J\u0018\u00103\u001a\u0002042\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00105\u001a\u000201H\u0016R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001b\"\u0004\b+\u0010\u001dR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00067"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/NavMapMsg;", "Lcom/ubtechinc/coreservice/robotcontrol/message/IRoboMsg;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "id", RobotConst.EMPTY_STR, "name", "scale", RobotConst.EMPTY_STR, "groundOverlayList", RobotConst.EMPTY_STR, "Lcom/ubtechinc/coreservice/robotcontrol/message/map/GroundOverlay;", "markerList", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/Marker;", "polylineList", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/Polyline;", "navFile", "Landroid/net/Uri;", "navFileUrl", "extension", "(Ljava/lang/String;Ljava/lang/String;FLjava/util/List;Ljava/util/List;Ljava/util/List;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)V", "getExtension", "()Ljava/lang/String;", "setExtension", "(Ljava/lang/String;)V", "getGroundOverlayList", "()Ljava/util/List;", "setGroundOverlayList", "(Ljava/util/List;)V", "getId", "setId", "getMarkerList", "setMarkerList", "getName", "setName", "getNavFile", "()Landroid/net/Uri;", "setNavFile", "(Landroid/net/Uri;)V", "getNavFileUrl", "setNavFileUrl", "getPolylineList", "setPolylineList", "getScale", "()F", "setScale", "(F)V", "describeContents", RobotConst.EMPTY_STR, "toString", "writeToParcel", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_FLAGS, "CREATOR", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NavMapMsg implements IRoboMsg {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String extension;
    private List<GroundOverlay> groundOverlayList;
    private String id;
    private List<Marker> markerList;
    private String name;
    private Uri navFile;
    private String navFileUrl;
    private List<Polyline> polylineList;
    private float scale;

    public NavMapMsg() {
        this(null, null, 0.0f, null, null, null, null, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public NavMapMsg(String id, String name, float scale, List<GroundOverlay> list, List<Marker> list2, List<Polyline> list3, Uri navFile, String navFileUrl, String extension) {
        this.id = id;
        this.name = name;
        this.scale = scale;
        this.groundOverlayList = list;
        this.markerList = list2;
        this.polylineList = list3;
        this.navFile = navFile;
        this.navFileUrl = navFileUrl;
        this.extension = extension;
    }

    public /* synthetic */ NavMapMsg(String str, String str2, float f, List list, List list2, List list3, Uri uri, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? 0.0f : f, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : list2, (i & 32) != 0 ? null : list3, (i & 64) != 0 ? null : uri, (i & 128) != 0 ? null : str3, (i & 256) == 0 ? str4 : null);
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final float getScale() {
        return this.scale;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final List<GroundOverlay> getGroundOverlayList() {
        return this.groundOverlayList;
    }

    public final void setGroundOverlayList(List<GroundOverlay> list) {
        this.groundOverlayList = list;
    }

    public final List<Marker> getMarkerList() {
        return this.markerList;
    }

    public final void setMarkerList(List<Marker> list) {
        this.markerList = list;
    }

    public final List<Polyline> getPolylineList() {
        return this.polylineList;
    }

    public final void setPolylineList(List<Polyline> list) {
        this.polylineList = list;
    }

    public final Uri getNavFile() {
        return this.navFile;
    }

    public final void setNavFile(Uri uri) {
        this.navFile = uri;
    }

    public final String getNavFileUrl() {
        return this.navFileUrl;
    }

    public final void setNavFileUrl(String str) {
        this.navFileUrl = str;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final void setExtension(String str) {
        this.extension = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavMapMsg(Parcel parcel) {
        this(parcel.readString(), parcel.readString(), parcel.readFloat(), parcel.createTypedArrayList(GroundOverlay.INSTANCE), parcel.createTypedArrayList(Marker.INSTANCE), parcel.createTypedArrayList(Polyline.INSTANCE), (Uri) parcel.readParcelable(Uri.class.getClassLoader()), parcel.readString(), parcel.readString());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeFloat(this.scale);
        parcel.writeTypedList(this.groundOverlayList);
        parcel.writeTypedList(this.markerList);
        parcel.writeTypedList(this.polylineList);
        parcel.writeParcelable(this.navFile, flags);
        parcel.writeString(this.navFileUrl);
        parcel.writeString(this.extension);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "NavMapMsg(id=" + this.id + ", name=" + this.name + ", scale=" + this.scale + ", groundOverlayList=" + this.groundOverlayList + ", markerList=" + this.markerList + ", polylineList=" + this.polylineList + ", navFile=" + this.navFile + ", navFileUrl=" + this.navFileUrl + ", extension=" + this.extension + ")";
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrol.message.map.NavMapMsg$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavMapMsg.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/map/NavMapMsg$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/ubtechinc/coreservice/robotcontrol/message/map/NavMapMsg;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", RobotConst.EMPTY_STR, "size", RobotConst.EMPTY_STR, "(I)[Lcom/ubtechinc/coreservice/robotcontrol/message/map/NavMapMsg;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<NavMapMsg> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NavMapMsg createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NavMapMsg(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NavMapMsg[] newArray(int size) {
            return new NavMapMsg[size];
        }
    }
}
