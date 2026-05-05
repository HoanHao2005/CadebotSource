package com.ubtechinc.coreservice.robotcontrol;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.ubtechinc.coreservice.robotcontrol.IRobotMsgListener;
import com.ubtechinc.coreservice.robotcontrol.ITcpStateListener;

/* JADX INFO: loaded from: classes.dex */
public interface IRobotControlInterface extends IInterface {
    void addListener(String str, IRobotMsgListener iRobotMsgListener) throws RemoteException;

    void addTcpStateListener(ITcpStateListener iTcpStateListener) throws RemoteException;

    void removeListener(String str, IRobotMsgListener iRobotMsgListener) throws RemoteException;

    void removeTcpStateListener(ITcpStateListener iTcpStateListener) throws RemoteException;

    void sendMsg(Bundle bundle, IRobotMsgListener iRobotMsgListener) throws RemoteException;

    public static class Default implements IRobotControlInterface {
        @Override // com.ubtechinc.coreservice.robotcontrol.IRobotControlInterface
        public void addListener(String title, IRobotMsgListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.robotcontrol.IRobotControlInterface
        public void removeListener(String title, IRobotMsgListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.robotcontrol.IRobotControlInterface
        public void sendMsg(Bundle data, IRobotMsgListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.robotcontrol.IRobotControlInterface
        public void addTcpStateListener(ITcpStateListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.robotcontrol.IRobotControlInterface
        public void removeTcpStateListener(ITcpStateListener listener) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IRobotControlInterface {
        private static final String DESCRIPTOR = "com.ubtechinc.coreservice.robotcontrol.IRobotControlInterface";
        static final int TRANSACTION_addListener = 1;
        static final int TRANSACTION_addTcpStateListener = 4;
        static final int TRANSACTION_removeListener = 2;
        static final int TRANSACTION_removeTcpStateListener = 5;
        static final int TRANSACTION_sendMsg = 3;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IRobotControlInterface asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IRobotControlInterface)) {
                return (IRobotControlInterface) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            Bundle _arg0;
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    String _arg02 = data.readString();
                    IRobotMsgListener _arg1 = IRobotMsgListener.Stub.asInterface(data.readStrongBinder());
                    addListener(_arg02, _arg1);
                    reply.writeNoException();
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    String _arg03 = data.readString();
                    IRobotMsgListener _arg12 = IRobotMsgListener.Stub.asInterface(data.readStrongBinder());
                    removeListener(_arg03, _arg12);
                    reply.writeNoException();
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    if (data.readInt() != 0) {
                        _arg0 = (Bundle) Bundle.CREATOR.createFromParcel(data);
                    } else {
                        _arg0 = null;
                    }
                    IRobotMsgListener _arg13 = IRobotMsgListener.Stub.asInterface(data.readStrongBinder());
                    sendMsg(_arg0, _arg13);
                    reply.writeNoException();
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    ITcpStateListener _arg04 = ITcpStateListener.Stub.asInterface(data.readStrongBinder());
                    addTcpStateListener(_arg04);
                    reply.writeNoException();
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    ITcpStateListener _arg05 = ITcpStateListener.Stub.asInterface(data.readStrongBinder());
                    removeTcpStateListener(_arg05);
                    reply.writeNoException();
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IRobotControlInterface {
            public static IRobotControlInterface sDefaultImpl;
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

            @Override // com.ubtechinc.coreservice.robotcontrol.IRobotControlInterface
            public void addListener(String title, IRobotMsgListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(title);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().addListener(title, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.robotcontrol.IRobotControlInterface
            public void removeListener(String title, IRobotMsgListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(title);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().removeListener(title, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.robotcontrol.IRobotControlInterface
            public void sendMsg(Bundle data, IRobotMsgListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (data != null) {
                        _data.writeInt(1);
                        data.writeToParcel(_data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendMsg(data, listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.robotcontrol.IRobotControlInterface
            public void addTcpStateListener(ITcpStateListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().addTcpStateListener(listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.robotcontrol.IRobotControlInterface
            public void removeTcpStateListener(ITcpStateListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(5, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().removeTcpStateListener(listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(IRobotControlInterface impl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl != null) {
                Proxy.sDefaultImpl = impl;
                return true;
            }
            return false;
        }

        public static IRobotControlInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
