package com.ubtechinc.coreservice.robotcontrol;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface ITcpStateListener extends IInterface {
    void onTcpConnected() throws RemoteException;

    void onTcpConnecting() throws RemoteException;

    void onTcpDisConnected(int i) throws RemoteException;

    void onTcpDisConnecting() throws RemoteException;

    public static class Default implements ITcpStateListener {
        @Override // com.ubtechinc.coreservice.robotcontrol.ITcpStateListener
        public void onTcpConnecting() throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.robotcontrol.ITcpStateListener
        public void onTcpConnected() throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.robotcontrol.ITcpStateListener
        public void onTcpDisConnecting() throws RemoteException {
        }

        @Override // com.ubtechinc.coreservice.robotcontrol.ITcpStateListener
        public void onTcpDisConnected(int code) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ITcpStateListener {
        private static final String DESCRIPTOR = "com.ubtechinc.coreservice.robotcontrol.ITcpStateListener";
        static final int TRANSACTION_onTcpConnected = 2;
        static final int TRANSACTION_onTcpConnecting = 1;
        static final int TRANSACTION_onTcpDisConnected = 4;
        static final int TRANSACTION_onTcpDisConnecting = 3;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ITcpStateListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof ITcpStateListener)) {
                return (ITcpStateListener) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    onTcpConnecting();
                    reply.writeNoException();
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    onTcpConnected();
                    reply.writeNoException();
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    onTcpDisConnecting();
                    reply.writeNoException();
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    int _arg0 = data.readInt();
                    onTcpDisConnected(_arg0);
                    reply.writeNoException();
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ITcpStateListener {
            public static ITcpStateListener sDefaultImpl;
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

            @Override // com.ubtechinc.coreservice.robotcontrol.ITcpStateListener
            public void onTcpConnecting() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onTcpConnecting();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.robotcontrol.ITcpStateListener
            public void onTcpConnected() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onTcpConnected();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.robotcontrol.ITcpStateListener
            public void onTcpDisConnecting() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onTcpDisConnecting();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.coreservice.robotcontrol.ITcpStateListener
            public void onTcpDisConnected(int code) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(code);
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onTcpDisConnected(code);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(ITcpStateListener impl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl != null) {
                Proxy.sDefaultImpl = impl;
                return true;
            }
            return false;
        }

        public static ITcpStateListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
