package com.ubtechinc.coreservice.robotcontrol.message;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapProgress;
import com.ubtechinc.umap.data.MapJsonKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WarmInfoMsg.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001)B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B'\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J+\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\b\u0010\u001f\u001a\u00020\tH\u0016J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0096\u0002J\t\u0010$\u001a\u00020\tHÖ\u0001J\b\u0010%\u001a\u00020\u0006H\u0016J\u0018\u0010&\u001a\u00020'2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\tH\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006*"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/WarmInfoMsg;", "Lcom/ubtechinc/coreservice/robotcontrol/message/IRoboMsg;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "type", RobotConst.EMPTY_STR, "msg", "value", RobotConst.EMPTY_STR, "(Ljava/lang/String;Ljava/lang/String;I)V", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "recevieTime", RobotConst.EMPTY_STR, "getRecevieTime", "()J", "setRecevieTime", "(J)V", "getType", "setType", "getValue", "()I", "setValue", "(I)V", "component1", "component2", "component3", "copy", "describeContents", "equals", RobotConst.EMPTY_STR, MapProgress.PROGRESS_OTHER, RobotConst.EMPTY_STR, "hashCode", "toString", "writeToParcel", RobotConst.EMPTY_STR, MapJsonKey.POINTS.KEY_FLAGS, "CREATOR", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class WarmInfoMsg implements IRoboMsg {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String msg;
    private transient long recevieTime;
    private String type;
    private int value;

    public WarmInfoMsg() {
        this(null, null, 0, 7, null);
    }

    public static /* synthetic */ WarmInfoMsg copy$default(WarmInfoMsg warmInfoMsg, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = warmInfoMsg.type;
        }
        if ((i2 & 2) != 0) {
            str2 = warmInfoMsg.msg;
        }
        if ((i2 & 4) != 0) {
            i = warmInfoMsg.value;
        }
        return warmInfoMsg.copy(str, str2, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    public final WarmInfoMsg copy(String type, String msg, int value) {
        return new WarmInfoMsg(type, msg, value);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.msg;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.value);
    }

    public WarmInfoMsg(String type, String msg, int value) {
        this.type = type;
        this.msg = msg;
        this.value = value;
        this.recevieTime = System.currentTimeMillis();
    }

    public /* synthetic */ WarmInfoMsg(String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? 0 : i);
    }

    public final String getType() {
        return this.type;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public final long getRecevieTime() {
        return this.recevieTime;
    }

    public final void setRecevieTime(long j) {
        this.recevieTime = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WarmInfoMsg(Parcel parcel) {
        this(parcel.readString(), parcel.readString(), parcel.readInt());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.type);
        parcel.writeString(this.msg);
        parcel.writeInt(this.value);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (other == null || !(other instanceof WarmInfoMsg) || !TextUtils.equals(((WarmInfoMsg) other).type, this.type) || !TextUtils.equals(((WarmInfoMsg) other).msg, this.msg) || ((WarmInfoMsg) other).value != this.value) {
            return false;
        }
        return true;
    }

    public String toString() {
        return "WarmInfoMsg(type=" + this.type + ", msg=" + this.msg + ", value=" + this.value + ", recevieTime=" + this.recevieTime + ")";
    }

    /* JADX INFO: renamed from: com.ubtechinc.coreservice.robotcontrol.message.WarmInfoMsg$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WarmInfoMsg.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ubtechinc/coreservice/robotcontrol/message/WarmInfoMsg$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/ubtechinc/coreservice/robotcontrol/message/WarmInfoMsg;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", RobotConst.EMPTY_STR, "size", RobotConst.EMPTY_STR, "(I)[Lcom/ubtechinc/coreservice/robotcontrol/message/WarmInfoMsg;", "robotcontrolsdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<WarmInfoMsg> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WarmInfoMsg createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new WarmInfoMsg(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WarmInfoMsg[] newArray(int size) {
            return new WarmInfoMsg[size];
        }
    }
}
