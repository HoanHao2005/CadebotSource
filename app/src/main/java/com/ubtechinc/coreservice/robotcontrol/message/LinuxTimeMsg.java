package com.ubtechinc.coreservice.robotcontrol.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinuxTimeMsg.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001d\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0010H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/LinuxTimeMsg;", "Lcom/ubtechinc/coreservice/robotcontrol/message/IRoboMsg;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "date", RobotConst.EMPTY_STR, "zone", "(Ljava/lang/String;Ljava/lang/String;)V", "getDate", "()Ljava/lang/String;", "setDate", "(Ljava/lang/String;)V", "getZone", "setZone", "describeContents", RobotConst.EMPTY_STR, "writeToParcel", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_FLAGS, "CREATOR", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LinuxTimeMsg implements IRoboMsg {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String date;
    private String zone;

    public LinuxTimeMsg() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public LinuxTimeMsg(String date, String zone) {
        this.date = date;
        this.zone = zone;
    }

    public /* synthetic */ LinuxTimeMsg(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public final String getDate() {
        return this.date;
    }

    public final void setDate(String str) {
        this.date = str;
    }

    public final String getZone() {
        return this.zone;
    }

    public final void setZone(String str) {
        this.zone = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinuxTimeMsg(Parcel parcel) {
        this(parcel.readString(), parcel.readString());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.date);
        parcel.writeString(this.zone);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrol.message.LinuxTimeMsg$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LinuxTimeMsg.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/LinuxTimeMsg$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/ubtechinc/coreservice/robotcontrol/message/LinuxTimeMsg;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", RobotConst.EMPTY_STR, "size", RobotConst.EMPTY_STR, "(I)[Lcom/ubtechinc/coreservice/robotcontrol/message/LinuxTimeMsg;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<LinuxTimeMsg> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LinuxTimeMsg createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LinuxTimeMsg(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LinuxTimeMsg[] newArray(int size) {
            return new LinuxTimeMsg[size];
        }
    }
}
