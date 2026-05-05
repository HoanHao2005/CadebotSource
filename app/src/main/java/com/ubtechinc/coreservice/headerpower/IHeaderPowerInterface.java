package com.ubtechinc.coreservice.headerpower;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.ubtechinc.coreservice.headerpower.IHeaderSensorStatusListener;
import com.ubtechinc.coreservice.headerpower.IObjectInBoxStatusListener;
import com.ubtechinc.coreservice.headerpower.IQueryCommandListener;
import com.ubtechinc.coreservice.headerpower.ISendCommandListener;

/* JADX INFO: loaded from: classes.dex */
public interface IHeaderPowerInterface extends IInterface {
    void queryAdvertScreenStatus(IQueryCommandListener iQueryCommandListener) throws RemoteException;

    void queryObjectInBoxStatus(IQueryCommandListener iQueryCommandListener) throws RemoteException;

    void queryPowerAndDeviceState(IQueryCommandListener iQueryCommandListener) throws RemoteException;

    void queryState(IQueryCommandListener iQueryCommandListener) throws RemoteException;

    void queryVersion(IQueryCommandListener iQueryCommandListener) throws RemoteException;

    void quryBoxDoorState(IQueryCommandListener iQueryCommandListener) throws RemoteException;

    void removeHeaderSensorStatusListener(IHeaderSensorStatusListener iHeaderSensorStatusListener) throws RemoteException;

    void removeObjectInBoxStatusListener(IObjectInBoxStatusListener iObjectInBoxStatusListener) throws RemoteException;

    void setAdvertScreenStatus(boolean z, boolean z2, ISendCommandListener iSendCommandListener) throws RemoteException;

    void setBoxDoorState(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, ISendCommandListener iSendCommandListener) throws RemoteException;

    void setDetectStatus(byte b, byte b2, byte b3, byte b4, ISendCommandListener iSendCommandListener) throws RemoteException;

    void setHeaderIRLamp(boolean z, ISendCommandListener iSendCommandListener) throws RemoteException;

    void setHeaderLighting(boolean z, boolean z2, boolean z3, boolean z4, ISendCommandListener iSendCommandListener) throws RemoteException;

    void setHeaderOff(int i, ISendCommandListener iSendCommandListener) throws RemoteException;

    void setHeaderReset(int i, ISendCommandListener iSendCommandListener) throws RemoteException;

    void setHeaderSensorStatusListener(IHeaderSensorStatusListener iHeaderSensorStatusListener) throws RemoteException;

    void setHeaderTime(long j, ISendCommandListener iSendCommandListener) throws RemoteException;

    void setHeaderUVLamp(boolean z, boolean z2, boolean z3, boolean z4, ISendCommandListener iSendCommandListener) throws RemoteException;

    void setIRLampPower(byte b, ISendCommandListener iSendCommandListener) throws RemoteException;

    void setObjectCheckThresholdValue(int i, int i2, int i3, int i4, ISendCommandListener iSendCommandListener) throws RemoteException;

    void setObjectInBoxStatusListener(IObjectInBoxStatusListener iObjectInBoxStatusListener) throws RemoteException;

    void setPowerAndDeviceState(int i, boolean z, ISendCommandListener iSendCommandListener) throws RemoteException;

    void setRGBLampEffect(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, ISendCommandListener iSendCommandListener) throws RemoteException;

    void setRGBLampPreset(int i, int i2, ISendCommandListener iSendCommandListener) throws RemoteException;

    void upgradeInfo(String str, int i, ISendCommandListener iSendCommandListener) throws RemoteException;

    void upgradeInfoHttp(String str, String str2, int i, ISendCommandListener iSendCommandListener) throws RemoteException;

    public static class Default implements IHeaderPowerInterface {
        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void setHeaderTime(long timeStamp, ISendCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void setHeaderReset(int second, ISendCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void setHeaderOff(int second, ISendCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void setBoxDoorState(boolean left_top_start, boolean left_top_open, boolean right_top_start, boolean right_top_open, boolean left_bottom_start, boolean left_bottom_open, boolean right_bottom_start, boolean right_bottom_open, ISendCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void quryBoxDoorState(IQueryCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void setObjectCheckThresholdValue(int left_top, int right_top, int left_bottom, int right_bottom, ISendCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void queryPowerAndDeviceState(IQueryCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void setPowerAndDeviceState(int deviceId, boolean open, ISendCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void setRGBLampPreset(int deviceType, int mode, ISendCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void setRGBLampEffect(int deviceId, int mode, int r, int g, int b, int frequency, int times, int priority, int expend, ISendCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void setHeaderLighting(boolean left_top_open, boolean right_top_open, boolean left_bottom_open, boolean right_bottom_open, ISendCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void setHeaderUVLamp(boolean left_top_open, boolean right_top_open, boolean left_bottom_open, boolean right_bottom_open, ISendCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void setHeaderIRLamp(boolean open, ISendCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void setIRLampPower(byte power, ISendCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void queryState(IQueryCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void queryObjectInBoxStatus(IQueryCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void queryVersion(IQueryCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void upgradeInfo(String filePath, int upgradeMode, ISendCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void upgradeInfoHttp(String filePath, String fileUrl, int upgradeMode, ISendCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void setObjectInBoxStatusListener(IObjectInBoxStatusListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void removeObjectInBoxStatusListener(IObjectInBoxStatusListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void setHeaderSensorStatusListener(IHeaderSensorStatusListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void removeHeaderSensorStatusListener(IHeaderSensorStatusListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void setDetectStatus(byte left_top, byte right_top, byte left_bottom, byte right_bottom, ISendCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void setAdvertScreenStatus(boolean open, boolean save, ISendCommandListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
        public void queryAdvertScreenStatus(IQueryCommandListener listener) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IHeaderPowerInterface {
        private static final String DESCRIPTOR = "com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface";
        static final int TRANSACTION_queryAdvertScreenStatus = 26;
        static final int TRANSACTION_queryObjectInBoxStatus = 16;
        static final int TRANSACTION_queryPowerAndDeviceState = 7;
        static final int TRANSACTION_queryState = 15;
        static final int TRANSACTION_queryVersion = 17;
        static final int TRANSACTION_quryBoxDoorState = 5;
        static final int TRANSACTION_removeHeaderSensorStatusListener = 23;
        static final int TRANSACTION_removeObjectInBoxStatusListener = 21;
        static final int TRANSACTION_setAdvertScreenStatus = 25;
        static final int TRANSACTION_setBoxDoorState = 4;
        static final int TRANSACTION_setDetectStatus = 24;
        static final int TRANSACTION_setHeaderIRLamp = 13;
        static final int TRANSACTION_setHeaderLighting = 11;
        static final int TRANSACTION_setHeaderOff = 3;
        static final int TRANSACTION_setHeaderReset = 2;
        static final int TRANSACTION_setHeaderSensorStatusListener = 22;
        static final int TRANSACTION_setHeaderTime = 1;
        static final int TRANSACTION_setHeaderUVLamp = 12;
        static final int TRANSACTION_setIRLampPower = 14;
        static final int TRANSACTION_setObjectCheckThresholdValue = 6;
        static final int TRANSACTION_setObjectInBoxStatusListener = 20;
        static final int TRANSACTION_setPowerAndDeviceState = 8;
        static final int TRANSACTION_setRGBLampEffect = 10;
        static final int TRANSACTION_setRGBLampPreset = 9;
        static final int TRANSACTION_upgradeInfo = 18;
        static final int TRANSACTION_upgradeInfoHttp = 19;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IHeaderPowerInterface asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IHeaderPowerInterface)) {
                return (IHeaderPowerInterface) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            boolean _arg1;
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    long _arg0 = data.readLong();
                    setHeaderTime(_arg0, ISendCommandListener.Stub.asInterface(data.readStrongBinder()));
                    reply.writeNoException();
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    int _arg02 = data.readInt();
                    setHeaderReset(_arg02, ISendCommandListener.Stub.asInterface(data.readStrongBinder()));
                    reply.writeNoException();
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    int _arg03 = data.readInt();
                    setHeaderOff(_arg03, ISendCommandListener.Stub.asInterface(data.readStrongBinder()));
                    reply.writeNoException();
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    boolean _arg04 = data.readInt() != 0;
                    boolean _arg12 = data.readInt() != 0;
                    boolean _arg2 = data.readInt() != 0;
                    boolean _arg3 = data.readInt() != 0;
                    boolean _arg4 = data.readInt() != 0;
                    boolean _arg5 = data.readInt() != 0;
                    boolean _arg6 = data.readInt() != 0;
                    boolean _arg7 = data.readInt() != 0;
                    ISendCommandListener _arg8 = ISendCommandListener.Stub.asInterface(data.readStrongBinder());
                    setBoxDoorState(_arg04, _arg12, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8);
                    reply.writeNoException();
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    IQueryCommandListener _arg05 = IQueryCommandListener.Stub.asInterface(data.readStrongBinder());
                    quryBoxDoorState(_arg05);
                    reply.writeNoException();
                    return true;
                case 6:
                    data.enforceInterface(DESCRIPTOR);
                    int _arg06 = data.readInt();
                    int _arg13 = data.readInt();
                    int _arg22 = data.readInt();
                    int _arg32 = data.readInt();
                    ISendCommandListener _arg42 = ISendCommandListener.Stub.asInterface(data.readStrongBinder());
                    setObjectCheckThresholdValue(_arg06, _arg13, _arg22, _arg32, _arg42);
                    reply.writeNoException();
                    return true;
                case 7:
                    data.enforceInterface(DESCRIPTOR);
                    IQueryCommandListener _arg07 = IQueryCommandListener.Stub.asInterface(data.readStrongBinder());
                    queryPowerAndDeviceState(_arg07);
                    reply.writeNoException();
                    return true;
                case 8:
                    data.enforceInterface(DESCRIPTOR);
                    int _arg08 = data.readInt();
                    _arg1 = data.readInt() != 0;
                    ISendCommandListener _arg23 = ISendCommandListener.Stub.asInterface(data.readStrongBinder());
                    setPowerAndDeviceState(_arg08, _arg1, _arg23);
                    reply.writeNoException();
                    return true;
                case 9:
                    data.enforceInterface(DESCRIPTOR);
                    int _arg09 = data.readInt();
                    int _arg14 = data.readInt();
                    ISendCommandListener _arg24 = ISendCommandListener.Stub.asInterface(data.readStrongBinder());
                    setRGBLampPreset(_arg09, _arg14, _arg24);
                    reply.writeNoException();
                    return true;
                case 10:
                    data.enforceInterface(DESCRIPTOR);
                    int _arg010 = data.readInt();
                    int _arg15 = data.readInt();
                    int _arg25 = data.readInt();
                    int _arg33 = data.readInt();
                    int _arg43 = data.readInt();
                    int _arg52 = data.readInt();
                    int _arg62 = data.readInt();
                    int _arg72 = data.readInt();
                    int _arg82 = data.readInt();
                    ISendCommandListener _arg9 = ISendCommandListener.Stub.asInterface(data.readStrongBinder());
                    setRGBLampEffect(_arg010, _arg15, _arg25, _arg33, _arg43, _arg52, _arg62, _arg72, _arg82, _arg9);
                    reply.writeNoException();
                    return true;
                case 11:
                    data.enforceInterface(DESCRIPTOR);
                    boolean _arg011 = data.readInt() != 0;
                    boolean _arg16 = data.readInt() != 0;
                    boolean _arg26 = data.readInt() != 0;
                    boolean _arg34 = data.readInt() != 0;
                    ISendCommandListener _arg44 = ISendCommandListener.Stub.asInterface(data.readStrongBinder());
                    setHeaderLighting(_arg011, _arg16, _arg26, _arg34, _arg44);
                    reply.writeNoException();
                    return true;
                case 12:
                    data.enforceInterface(DESCRIPTOR);
                    boolean _arg012 = data.readInt() != 0;
                    boolean _arg17 = data.readInt() != 0;
                    boolean _arg27 = data.readInt() != 0;
                    boolean _arg35 = data.readInt() != 0;
                    ISendCommandListener _arg45 = ISendCommandListener.Stub.asInterface(data.readStrongBinder());
                    setHeaderUVLamp(_arg012, _arg17, _arg27, _arg35, _arg45);
                    reply.writeNoException();
                    return true;
                case 13:
                    data.enforceInterface(DESCRIPTOR);
                    _arg1 = data.readInt() != 0;
                    setHeaderIRLamp(_arg1, ISendCommandListener.Stub.asInterface(data.readStrongBinder()));
                    reply.writeNoException();
                    return true;
                case 14:
                    data.enforceInterface(DESCRIPTOR);
                    byte _arg013 = data.readByte();
                    setIRLampPower(_arg013, ISendCommandListener.Stub.asInterface(data.readStrongBinder()));
                    reply.writeNoException();
                    return true;
                case 15:
                    data.enforceInterface(DESCRIPTOR);
                    IQueryCommandListener _arg014 = IQueryCommandListener.Stub.asInterface(data.readStrongBinder());
                    queryState(_arg014);
                    reply.writeNoException();
                    return true;
                case 16:
                    data.enforceInterface(DESCRIPTOR);
                    IQueryCommandListener _arg015 = IQueryCommandListener.Stub.asInterface(data.readStrongBinder());
                    queryObjectInBoxStatus(_arg015);
                    reply.writeNoException();
                    return true;
                case 17:
                    data.enforceInterface(DESCRIPTOR);
                    IQueryCommandListener _arg016 = IQueryCommandListener.Stub.asInterface(data.readStrongBinder());
                    queryVersion(_arg016);
                    reply.writeNoException();
                    return true;
                case 18:
                    data.enforceInterface(DESCRIPTOR);
                    String _arg017 = data.readString();
                    int _arg18 = data.readInt();
                    ISendCommandListener _arg28 = ISendCommandListener.Stub.asInterface(data.readStrongBinder());
                    upgradeInfo(_arg017, _arg18, _arg28);
                    reply.writeNoException();
                    return true;
                case 19:
                    data.enforceInterface(DESCRIPTOR);
                    String _arg018 = data.readString();
                    String _arg19 = data.readString();
                    int _arg29 = data.readInt();
                    ISendCommandListener _arg36 = ISendCommandListener.Stub.asInterface(data.readStrongBinder());
                    upgradeInfoHttp(_arg018, _arg19, _arg29, _arg36);
                    reply.writeNoException();
                    return true;
                case 20:
                    data.enforceInterface(DESCRIPTOR);
                    IObjectInBoxStatusListener _arg019 = IObjectInBoxStatusListener.Stub.asInterface(data.readStrongBinder());
                    setObjectInBoxStatusListener(_arg019);
                    reply.writeNoException();
                    return true;
                case 21:
                    data.enforceInterface(DESCRIPTOR);
                    IObjectInBoxStatusListener _arg020 = IObjectInBoxStatusListener.Stub.asInterface(data.readStrongBinder());
                    removeObjectInBoxStatusListener(_arg020);
                    reply.writeNoException();
                    return true;
                case 22:
                    data.enforceInterface(DESCRIPTOR);
                    IHeaderSensorStatusListener _arg021 = IHeaderSensorStatusListener.Stub.asInterface(data.readStrongBinder());
                    setHeaderSensorStatusListener(_arg021);
                    reply.writeNoException();
                    return true;
                case 23:
                    data.enforceInterface(DESCRIPTOR);
                    IHeaderSensorStatusListener _arg022 = IHeaderSensorStatusListener.Stub.asInterface(data.readStrongBinder());
                    removeHeaderSensorStatusListener(_arg022);
                    reply.writeNoException();
                    return true;
                case 24:
                    data.enforceInterface(DESCRIPTOR);
                    byte _arg023 = data.readByte();
                    byte _arg110 = data.readByte();
                    byte _arg210 = data.readByte();
                    byte _arg37 = data.readByte();
                    ISendCommandListener _arg46 = ISendCommandListener.Stub.asInterface(data.readStrongBinder());
                    setDetectStatus(_arg023, _arg110, _arg210, _arg37, _arg46);
                    reply.writeNoException();
                    return true;
                case 25:
                    data.enforceInterface(DESCRIPTOR);
                    boolean _arg024 = data.readInt() != 0;
                    _arg1 = data.readInt() != 0;
                    ISendCommandListener _arg211 = ISendCommandListener.Stub.asInterface(data.readStrongBinder());
                    setAdvertScreenStatus(_arg024, _arg1, _arg211);
                    reply.writeNoException();
                    return true;
                case 26:
                    data.enforceInterface(DESCRIPTOR);
                    IQueryCommandListener _arg025 = IQueryCommandListener.Stub.asInterface(data.readStrongBinder());
                    queryAdvertScreenStatus(_arg025);
                    reply.writeNoException();
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IHeaderPowerInterface {
            public static IHeaderPowerInterface sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void setHeaderTime(long timeStamp, ISendCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeLong(timeStamp);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setHeaderTime(timeStamp, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void setHeaderReset(int second, ISendCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(second);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setHeaderReset(second, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void setHeaderOff(int second, ISendCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(second);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setHeaderOff(second, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void setBoxDoorState(boolean left_top_start, boolean left_top_open, boolean right_top_start, boolean right_top_open, boolean left_bottom_start, boolean left_bottom_open, boolean right_bottom_start, boolean right_bottom_open, ISendCommandListener listener) throws Throwable {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    int i = 1;
                    _data.writeInt(left_top_start ? 1 : 0);
                    _data.writeInt(left_top_open ? 1 : 0);
                    _data.writeInt(right_top_start ? 1 : 0);
                    _data.writeInt(right_top_open ? 1 : 0);
                    _data.writeInt(left_bottom_start ? 1 : 0);
                    _data.writeInt(left_bottom_open ? 1 : 0);
                    _data.writeInt(right_bottom_start ? 1 : 0);
                    if (!right_bottom_open) {
                        i = 0;
                    }
                    _data.writeInt(i);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setBoxDoorState(left_top_start, left_top_open, right_top_start, right_top_open, left_bottom_start, left_bottom_open, right_bottom_start, right_bottom_open, listener);
                        _reply.recycle();
                        _data.recycle();
                    } else {
                        _reply.readException();
                        _reply.recycle();
                        _data.recycle();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void quryBoxDoorState(IQueryCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(5, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().quryBoxDoorState(listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void setObjectCheckThresholdValue(int left_top, int right_top, int left_bottom, int right_bottom, ISendCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(left_top);
                    _data.writeInt(right_top);
                    _data.writeInt(left_bottom);
                    _data.writeInt(right_bottom);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(6, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setObjectCheckThresholdValue(left_top, right_top, left_bottom, right_bottom, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void queryPowerAndDeviceState(IQueryCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(7, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().queryPowerAndDeviceState(listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void setPowerAndDeviceState(int deviceId, boolean open, ISendCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceId);
                    _data.writeInt(open ? 1 : 0);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(8, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setPowerAndDeviceState(deviceId, open, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void setRGBLampPreset(int deviceType, int mode, ISendCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(deviceType);
                    _data.writeInt(mode);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(9, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setRGBLampPreset(deviceType, mode, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void setRGBLampEffect(int deviceId, int mode, int r, int g, int b, int frequency, int times, int priority, int expend, ISendCommandListener listener) throws Throwable {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    _data.writeInt(deviceId);
                } catch (Throwable th2) {
                    th = th2;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
                try {
                    _data.writeInt(mode);
                    _data.writeInt(r);
                    _data.writeInt(g);
                    _data.writeInt(b);
                    _data.writeInt(frequency);
                    _data.writeInt(times);
                    _data.writeInt(priority);
                    _data.writeInt(expend);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(10, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setRGBLampEffect(deviceId, mode, r, g, b, frequency, times, priority, expend, listener);
                        _reply.recycle();
                        _data.recycle();
                    } else {
                        _reply.readException();
                        _reply.recycle();
                        _data.recycle();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void setHeaderLighting(boolean left_top_open, boolean right_top_open, boolean left_bottom_open, boolean right_bottom_open, ISendCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    int i = 1;
                    _data.writeInt(left_top_open ? 1 : 0);
                    _data.writeInt(right_top_open ? 1 : 0);
                    _data.writeInt(left_bottom_open ? 1 : 0);
                    if (!right_bottom_open) {
                        i = 0;
                    }
                    _data.writeInt(i);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(11, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setHeaderLighting(left_top_open, right_top_open, left_bottom_open, right_bottom_open, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void setHeaderUVLamp(boolean left_top_open, boolean right_top_open, boolean left_bottom_open, boolean right_bottom_open, ISendCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    int i = 1;
                    _data.writeInt(left_top_open ? 1 : 0);
                    _data.writeInt(right_top_open ? 1 : 0);
                    _data.writeInt(left_bottom_open ? 1 : 0);
                    if (!right_bottom_open) {
                        i = 0;
                    }
                    _data.writeInt(i);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(12, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setHeaderUVLamp(left_top_open, right_top_open, left_bottom_open, right_bottom_open, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void setHeaderIRLamp(boolean open, ISendCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(open ? 1 : 0);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(13, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setHeaderIRLamp(open, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void setIRLampPower(byte power, ISendCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeByte(power);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(14, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setIRLampPower(power, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void queryState(IQueryCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(15, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().queryState(listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void queryObjectInBoxStatus(IQueryCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(16, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().queryObjectInBoxStatus(listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void queryVersion(IQueryCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(17, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().queryVersion(listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void upgradeInfo(String filePath, int upgradeMode, ISendCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(filePath);
                    _data.writeInt(upgradeMode);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(18, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().upgradeInfo(filePath, upgradeMode, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void upgradeInfoHttp(String filePath, String fileUrl, int upgradeMode, ISendCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(filePath);
                    _data.writeString(fileUrl);
                    _data.writeInt(upgradeMode);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(19, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().upgradeInfoHttp(filePath, fileUrl, upgradeMode, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void setObjectInBoxStatusListener(IObjectInBoxStatusListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(20, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setObjectInBoxStatusListener(listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void removeObjectInBoxStatusListener(IObjectInBoxStatusListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(21, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().removeObjectInBoxStatusListener(listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void setHeaderSensorStatusListener(IHeaderSensorStatusListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(22, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setHeaderSensorStatusListener(listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void removeHeaderSensorStatusListener(IHeaderSensorStatusListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(23, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().removeHeaderSensorStatusListener(listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void setDetectStatus(byte left_top, byte right_top, byte left_bottom, byte right_bottom, ISendCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeByte(left_top);
                    _data.writeByte(right_top);
                    _data.writeByte(left_bottom);
                    _data.writeByte(right_bottom);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(24, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setDetectStatus(left_top, right_top, left_bottom, right_bottom, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void setAdvertScreenStatus(boolean open, boolean save, ISendCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    int i = 1;
                    _data.writeInt(open ? 1 : 0);
                    if (!save) {
                        i = 0;
                    }
                    _data.writeInt(i);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(25, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setAdvertScreenStatus(open, save, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.headerpower.IHeaderPowerInterface
            public void queryAdvertScreenStatus(IQueryCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(26, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().queryAdvertScreenStatus(listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(IHeaderPowerInterface impl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl != null) {
                Proxy.sDefaultImpl = impl;
                return true;
            }
            return false;
        }

        public static IHeaderPowerInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
