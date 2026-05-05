package com.ubtechinc.coreservice.robotcontrol.message;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class ClearMotorErrorMsg implements IRoboMsg {
    public static final Parcelable.Creator<ClearMotorErrorMsg> CREATOR = new Parcelable.Creator<ClearMotorErrorMsg>() { // from class: com.ubtechinc.coreservice.robotcontrol.message.ClearMotorErrorMsg.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ClearMotorErrorMsg createFromParcel(Parcel in) {
            return new ClearMotorErrorMsg(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ClearMotorErrorMsg[] newArray(int size) {
            return new ClearMotorErrorMsg[size];
        }
    };
    private String key;
    private int value;

    public ClearMotorErrorMsg() {
        this.key = "motor";
        this.value = 0;
    }

    protected ClearMotorErrorMsg(Parcel in) {
        this.key = "motor";
        this.value = 0;
        this.key = in.readString();
        this.value = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.key);
        dest.writeInt(this.value);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
