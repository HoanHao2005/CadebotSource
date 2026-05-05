package com.ubtechinc.delivery;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.ubtechinc.delivery.IMapOperationEventListener;
import com.ubtechinc.delivery.IRelocateResultListener;

/* JADX INFO: loaded from: classes.dex */
public interface ISettingIpcInterface extends IInterface {
    void addMapOperationListener(IMapOperationEventListener iMapOperationEventListener) throws RemoteException;

    void addRelocateListener(IRelocateResultListener iRelocateResultListener) throws RemoteException;

    void removeMapOperationListener(IMapOperationEventListener iMapOperationEventListener) throws RemoteException;

    void removeRelocateListener(IRelocateResultListener iRelocateResultListener) throws RemoteException;

    public static class Default implements ISettingIpcInterface {
        @Override // com.ubtechinc.delivery.ISettingIpcInterface
        public void addRelocateListener(IRelocateResultListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.delivery.ISettingIpcInterface
        public void removeRelocateListener(IRelocateResultListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.delivery.ISettingIpcInterface
        public void addMapOperationListener(IMapOperationEventListener listener) throws RemoteException {
        }

        @Override // com.ubtechinc.delivery.ISettingIpcInterface
        public void removeMapOperationListener(IMapOperationEventListener listener) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ISettingIpcInterface {
        private static final String DESCRIPTOR = "com.ubtechinc.delivery.ISettingIpcInterface";
        static final int TRANSACTION_addMapOperationListener = 3;
        static final int TRANSACTION_addRelocateListener = 1;
        static final int TRANSACTION_removeMapOperationListener = 4;
        static final int TRANSACTION_removeRelocateListener = 2;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ISettingIpcInterface asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof ISettingIpcInterface)) {
                return (ISettingIpcInterface) iin;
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
                    IRelocateResultListener _arg0 = IRelocateResultListener.Stub.asInterface(data.readStrongBinder());
                    addRelocateListener(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    IRelocateResultListener _arg02 = IRelocateResultListener.Stub.asInterface(data.readStrongBinder());
                    removeRelocateListener(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    IMapOperationEventListener _arg03 = IMapOperationEventListener.Stub.asInterface(data.readStrongBinder());
                    addMapOperationListener(_arg03);
                    reply.writeNoException();
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    IMapOperationEventListener _arg04 = IMapOperationEventListener.Stub.asInterface(data.readStrongBinder());
                    removeMapOperationListener(_arg04);
                    reply.writeNoException();
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ISettingIpcInterface {
            public static ISettingIpcInterface sDefaultImpl;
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

            @Override // com.ubtechinc.delivery.ISettingIpcInterface
            public void addRelocateListener(IRelocateResultListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().addRelocateListener(listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.delivery.ISettingIpcInterface
            public void removeRelocateListener(IRelocateResultListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().removeRelocateListener(listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.delivery.ISettingIpcInterface
            public void addMapOperationListener(IMapOperationEventListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().addMapOperationListener(listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.ubtechinc.delivery.ISettingIpcInterface
            public void removeMapOperationListener(IMapOperationEventListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(listener != null ? listener.asBinder() : null);
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().removeMapOperationListener(listener);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(ISettingIpcInterface impl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl != null) {
                Proxy.sDefaultImpl = impl;
                return true;
            }
            return false;
        }

        public static ISettingIpcInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
