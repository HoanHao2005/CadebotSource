package com.ubtechinc.delivery;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface IRelocateResultListener extends IInterface {
    void onReLocateResult(int i, Bundle bundle) throws RemoteException;

    public static class Default implements IRelocateResultListener {
        @Override // com.ubtechinc.delivery.IRelocateResultListener
        public void onReLocateResult(int result, Bundle data) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IRelocateResultListener {
        private static final String DESCRIPTOR = "com.ubtechinc.delivery.IRelocateResultListener";
        static final int TRANSACTION_onReLocateResult = 1;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IRelocateResultListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IRelocateResultListener)) {
                return (IRelocateResultListener) iin;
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
                    int _arg0 = data.readInt();
                    Bundle _arg1 = new Bundle();
                    onReLocateResult(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeInt(1);
                    _arg1.writeToParcel(reply, 1);
                    return true;
                case 1598968902:
                    reply.writeString(DESCRIPTOR);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IRelocateResultListener {
            public static IRelocateResultListener sDefaultImpl;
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

            @Override // com.ubtechinc.delivery.IRelocateResultListener
            public void onReLocateResult(int result, Bundle data) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(result);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onReLocateResult(result, data);
                        return;
                    }
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        data.readFromParcel(_reply);
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(IRelocateResultListener impl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl != null) {
                Proxy.sDefaultImpl = impl;
                return true;
            }
            return false;
        }

        public static IRelocateResultListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
