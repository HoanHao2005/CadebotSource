package com.ubtechinc.coreservice.robotcontrol.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public class MotoErrorNotifyMsg implements IRoboMsg {
    public static final Parcelable.Creator<MotoErrorNotifyMsg> CREATOR = new Parcelable.Creator<MotoErrorNotifyMsg>() { // from class: com.ubtechinc.coreservice.robotcontrol.message.MotoErrorNotifyMsg.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MotoErrorNotifyMsg createFromParcel(Parcel in) {
            return new MotoErrorNotifyMsg(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MotoErrorNotifyMsg[] newArray(int size) {
            return new MotoErrorNotifyMsg[size];
        }
    };

    @SerializedName("left_motor")
    private int leftMotor;

    @SerializedName("other_error")
    private int otherError;

    @SerializedName("right_motor")
    private int rightMotor;

    protected MotoErrorNotifyMsg(Parcel in) {
        this.leftMotor = in.readInt();
        this.rightMotor = in.readInt();
        this.otherError = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.leftMotor);
        dest.writeInt(this.rightMotor);
        dest.writeInt(this.otherError);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isChange(MotoErrorNotifyMsg other) {
        return (other.leftMotor == this.leftMotor && other.rightMotor == this.rightMotor && other.otherError == this.otherError) ? false : true;
    }

    public int getLeftMotor() {
        return this.leftMotor;
    }

    public void setLeftMotor(int leftMotor) {
        this.leftMotor = leftMotor;
    }

    public int getRightMotor() {
        return this.rightMotor;
    }

    public void setRightMotor(int rightMotor) {
        this.rightMotor = rightMotor;
    }

    public int getOtherError() {
        return this.otherError;
    }

    public void setOtherError(int otherError) {
        this.otherError = otherError;
    }

    public void reset() {
        this.leftMotor = 0;
        this.rightMotor = 0;
        this.otherError = 0;
    }
}
