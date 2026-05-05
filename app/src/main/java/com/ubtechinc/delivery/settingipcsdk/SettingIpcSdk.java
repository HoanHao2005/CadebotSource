package com.ubtechinc.delivery.settingipcsdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.ubtechinc.delivery.IMapOperationEventListener;
import com.ubtechinc.delivery.IRelocateResultListener;
import com.ubtechinc.delivery.ISettingIpcInterface;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.delivery.common.utils.ThreadUtils;
import com.ubtechinc.delivery.settingipcsdk.interfaces.IOnMapOperationEventListener;
import com.ubtechinc.delivery.settingipcsdk.interfaces.IOnRelocationResultListener;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class SettingIpcSdk {
    public static final String TAG = "SettingIpcSdk";
    Object bindLock;
    Runnable bindRetryRunnable;
    boolean binded;
    boolean binding;
    Context context;
    IMapOperationEventListener mapOperationEventListener;
    CopyOnWriteArrayList<IOnMapOperationEventListener> mapOperationEventListeners;
    IRelocateResultListener relocateResultListener;
    CopyOnWriteArrayList<IOnRelocationResultListener> relocateResultListeners;
    ISettingIpcInterface settingIpcInterface;
    ServiceConnection settingIpcInterfaceConnection;
    long startBindTime;
    boolean stopped;

    private SettingIpcSdk() {
        this.binding = false;
        this.binded = false;
        this.bindLock = new Object();
        this.bindRetryRunnable = new Runnable() { // from class: com.ubtechinc.delivery.settingipcsdk.SettingIpcSdk.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (SettingIpcSdk.this.bindLock) {
                    if (SettingIpcSdk.this.stopped) {
                        LogUtils.d(SettingIpcSdk.TAG, " bindRetryRunnable run() is stopped");
                        return;
                    }
                    try {
                        SettingIpcSdk settingIpcSdk = SettingIpcSdk.this;
                        settingIpcSdk.bindService(settingIpcSdk.context);
                    } catch (Throwable e) {
                        e.printStackTrace();
                    }
                }
            }
        };
        this.settingIpcInterface = null;
        this.settingIpcInterfaceConnection = new ServiceConnection() { // from class: com.ubtechinc.delivery.settingipcsdk.SettingIpcSdk.2
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName name, IBinder service) {
                LogUtils.d(SettingIpcSdk.TAG, " onServiceConnected 000");
                if (service != null) {
                    try {
                        SettingIpcSdk.this.settingIpcInterface = ISettingIpcInterface.Stub.asInterface(service);
                        synchronized (SettingIpcSdk.this.bindLock) {
                            SettingIpcSdk.this.binded = true;
                            SettingIpcSdk.this.binding = false;
                            SettingIpcSdk.this.stopped = false;
                        }
                        ThreadUtils.INSTANCE.removeRunnable(SettingIpcSdk.this.bindRetryRunnable);
                        SettingIpcSdk.this.autoListenerAfterConnected();
                        LogUtils.d(SettingIpcSdk.TAG, " onServiceConnected 111");
                    } catch (Throwable e) {
                        LogUtils.d(SettingIpcSdk.TAG, " onServiceConnected e: " + e.getMessage());
                        e.printStackTrace();
                    }
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName name) {
                LogUtils.d(SettingIpcSdk.TAG, " onServiceDisconnected ");
                synchronized (SettingIpcSdk.this.bindLock) {
                    SettingIpcSdk.this.binded = false;
                    SettingIpcSdk.this.binding = false;
                }
                SettingIpcSdk.this.retryAutoConnect();
            }
        };
    }

    private static class INSTANCE {
        static SettingIpcSdk sInstance = new SettingIpcSdk();

        private INSTANCE() {
        }
    }

    public static SettingIpcSdk getInstance() {
        return INSTANCE.sInstance;
    }

    public boolean bindService(Context pcontext) {
        Throwable e;
        boolean res;
        LogUtils.d(TAG, " startIpcService 000 ");
        if (pcontext == null) {
            LogUtils.d(TAG, " startIpcService context is null ");
            return false;
        }
        if (this.context != pcontext) {
            this.context = pcontext.getApplicationContext();
        }
        Intent intent = new Intent("com.ubtechinc.delivery.denpends.ipc.service");
        intent.setClassName("com.ubtechinc.delivery.settings", "com.ubtechinc.delivery.denpends.ipc.IpcService");
        ThreadUtils.INSTANCE.removeRunnable(this.bindRetryRunnable);
        synchronized (this.bindLock) {
            try {
                if (this.binded) {
                    LogUtils.d(TAG, " startIpcService bindService is binded ");
                    return true;
                }
                long currTime = System.currentTimeMillis();
                if (this.binding) {
                    LogUtils.d(TAG, " bindService is binding");
                    long j = this.startBindTime;
                    if (j > 0 && currTime - j >= 15000) {
                        LogUtils.d(TAG, " bindService is binding bind >= 15000ms and force rebind");
                    } else {
                        LogUtils.d(TAG, " bindService is binding bind < 15000ms and retryAutoConnect");
                        retryAutoConnect();
                        return false;
                    }
                }
                this.binding = true;
                this.stopped = false;
                this.startBindTime = currTime;
                boolean z = this.binded;
                boolean res2 = z;
                if (!z) {
                    try {
                        res = this.context.bindService(intent, this.settingIpcInterfaceConnection, 1);
                    } catch (Throwable th) {
                        e = th;
                        res = res2;
                    }
                    try {
                        LogUtils.d(TAG, " request bind setting ipc service res: " + res);
                        res2 = res;
                    } catch (Throwable th2) {
                        e = th2;
                        try {
                            e.printStackTrace();
                            LogUtils.d(TAG, " bindService e: " + e.getMessage());
                            res2 = res;
                        } catch (Throwable e2) {
                            th = e2;
                            throw th;
                        }
                    }
                }
                retryAutoConnect();
                return res2;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public void addRelocateResultListener(IOnRelocationResultListener listener) {
        if (listener == null) {
            return;
        }
        if (this.relocateResultListeners == null) {
            this.relocateResultListeners = new CopyOnWriteArrayList<>();
        }
        if (!this.relocateResultListeners.contains(listener)) {
            this.relocateResultListeners.add(listener);
        }
    }

    public void removeRelocateResultListener(IOnRelocationResultListener listener) {
        CopyOnWriteArrayList<IOnRelocationResultListener> copyOnWriteArrayList;
        if (listener == null || (copyOnWriteArrayList = this.relocateResultListeners) == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        this.relocateResultListeners.remove(listener);
    }

    public void clearRelocateResultListener() {
        CopyOnWriteArrayList<IOnRelocationResultListener> copyOnWriteArrayList = this.relocateResultListeners;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        this.relocateResultListeners.clear();
    }

    private void addRemoteRelocateResultListener() {
        ISettingIpcInterface iSettingIpcInterface;
        if (this.relocateResultListener == null) {
            this.relocateResultListener = new IRelocateResultListener.Stub() { // from class: com.ubtechinc.delivery.settingipcsdk.SettingIpcSdk.3
                @Override // com.ubtechinc.delivery.IRelocateResultListener
                public void onReLocateResult(int result, Bundle data) throws RemoteException {
                    SettingIpcSdk.this.m133x3a29c9c1(result, data);
                }
            };
        }
        try {
            IRelocateResultListener iRelocateResultListener = this.relocateResultListener;
            if (iRelocateResultListener != null && this.binded && (iSettingIpcInterface = this.settingIpcInterface) != null) {
                iSettingIpcInterface.addRelocateListener(iRelocateResultListener);
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: notifyRelocationResult, reason: merged with bridge method [inline-methods] */
    public void m133x3a29c9c1(final int result, final Bundle data) {
        if (!ThreadUtils.INSTANCE.isInMain()) {
            ThreadUtils.INSTANCE.runInMain(new Runnable() { // from class: com.ubtechinc.delivery.settingipcsdk.SettingIpcSdk$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m133x3a29c9c1(result, data);
                }
            });
            return;
        }
        LogUtils.d(TAG, " notifyRelocationResult 000 result: " + result);
        try {
            CopyOnWriteArrayList<IOnRelocationResultListener> copyOnWriteArrayList = this.relocateResultListeners;
            if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                for (IOnRelocationResultListener item : this.relocateResultListeners) {
                    if (item != null) {
                        LogUtils.d(TAG, " notifyRelocationResult notifyItem: " + item);
                        try {
                            item.onReLocateResult(result, data);
                        } catch (Throwable e) {
                            e.printStackTrace();
                        }
                    }
                }
                return;
            }
            LogUtils.d(TAG, " notifyRelocationResult listeners is empty ");
        } catch (Throwable e2) {
            e2.printStackTrace();
        }
    }

    private void removeRemoteRelocateResultListener() {
        ISettingIpcInterface iSettingIpcInterface;
        try {
            IRelocateResultListener iRelocateResultListener = this.relocateResultListener;
            if (iRelocateResultListener != null && this.binded && (iSettingIpcInterface = this.settingIpcInterface) != null) {
                iSettingIpcInterface.removeRelocateListener(iRelocateResultListener);
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
        this.relocateResultListener = null;
    }

    public void addMapOperationEventListener(IOnMapOperationEventListener listener) {
        if (listener == null) {
            return;
        }
        if (this.mapOperationEventListeners == null) {
            this.mapOperationEventListeners = new CopyOnWriteArrayList<>();
        }
        if (!this.mapOperationEventListeners.contains(listener)) {
            this.mapOperationEventListeners.add(listener);
        }
    }

    public void removeMapOperationEventListener(IOnMapOperationEventListener listener) {
        CopyOnWriteArrayList<IOnMapOperationEventListener> copyOnWriteArrayList;
        if (listener == null || (copyOnWriteArrayList = this.mapOperationEventListeners) == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        this.mapOperationEventListeners.remove(listener);
    }

    private void addRemoteMapOperationEventListener() {
        ISettingIpcInterface iSettingIpcInterface;
        if (this.mapOperationEventListener == null) {
            this.mapOperationEventListener = new IMapOperationEventListener.Stub() { // from class: com.ubtechinc.delivery.settingipcsdk.SettingIpcSdk.4
                @Override // com.ubtechinc.delivery.IMapOperationEventListener
                public void onMapOperated(int event, String mapId) throws RemoteException {
                    SettingIpcSdk.this.m132xab16e322(event, mapId);
                }
            };
        }
        try {
            IMapOperationEventListener iMapOperationEventListener = this.mapOperationEventListener;
            if (iMapOperationEventListener != null && this.binded && (iSettingIpcInterface = this.settingIpcInterface) != null) {
                iSettingIpcInterface.addMapOperationListener(iMapOperationEventListener);
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: notifyMapOperationEvent, reason: merged with bridge method [inline-methods] */
    public void m132xab16e322(final int event, final String mapId) {
        if (!ThreadUtils.INSTANCE.isInMain()) {
            ThreadUtils.INSTANCE.runInMain(new Runnable() { // from class: com.ubtechinc.delivery.settingipcsdk.SettingIpcSdk$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m132xab16e322(event, mapId);
                }
            });
            return;
        }
        LogUtils.d(TAG, " notifyMapOperationEvent event: " + event + "; mapId: " + mapId);
        try {
            CopyOnWriteArrayList<IOnMapOperationEventListener> copyOnWriteArrayList = this.mapOperationEventListeners;
            if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                for (IOnMapOperationEventListener item : this.mapOperationEventListeners) {
                    if (item != null) {
                        LogUtils.d(TAG, " notifyMapOperationEvent notifyItem: " + item);
                        try {
                            item.onMapOperated(event, mapId);
                        } catch (Throwable e) {
                            e.printStackTrace();
                        }
                    }
                }
                return;
            }
            LogUtils.d(TAG, " notifyMapOperationEvent listeners is empty");
        } catch (Throwable e2) {
            e2.printStackTrace();
        }
    }

    private void removeRemoteMapOperationEventListener() {
        ISettingIpcInterface iSettingIpcInterface;
        try {
            IMapOperationEventListener iMapOperationEventListener = this.mapOperationEventListener;
            if (iMapOperationEventListener != null && this.binded && (iSettingIpcInterface = this.settingIpcInterface) != null) {
                iSettingIpcInterface.removeMapOperationListener(iMapOperationEventListener);
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
        this.mapOperationEventListener = null;
    }

    public void clearMapOperationEventListener() {
        CopyOnWriteArrayList<IOnMapOperationEventListener> copyOnWriteArrayList = this.mapOperationEventListeners;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        this.mapOperationEventListeners.clear();
    }

    public void clearAllListener() {
        clearRelocateResultListener();
        clearMapOperationEventListener();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0028 A[Catch: all -> 0x0038, TryCatch #1 {, blocks: (B:4:0x000a, B:6:0x000e, B:16:0x0028, B:17:0x0033, B:15:0x0025, B:8:0x0012, B:10:0x001c, B:12:0x0020), top: B:25:0x000a, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void unBindService() {
        /*
            r3 = this;
            java.lang.String r0 = "SettingIpcSdk"
            java.lang.String r1 = " unBindService 000 "
            com.ubtechinc.delivery.common.utils.LogUtils.d(r0, r1)
            java.lang.Object r0 = r3.bindLock
            monitor-enter(r0)
            boolean r1 = r3.binded     // Catch: java.lang.Throwable -> L38
            if (r1 != 0) goto L12
            boolean r1 = r3.binding     // Catch: java.lang.Throwable -> L38
            if (r1 == 0) goto L28
        L12:
            r3.removeRemoteRelocateResultListener()     // Catch: java.lang.Throwable -> L24
            r3.removeRemoteMapOperationEventListener()     // Catch: java.lang.Throwable -> L24
            android.content.Context r1 = r3.context     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L23
            android.content.ServiceConnection r2 = r3.settingIpcInterfaceConnection     // Catch: java.lang.Throwable -> L24
            if (r2 == 0) goto L23
            r1.unbindService(r2)     // Catch: java.lang.Throwable -> L24
        L23:
            goto L28
        L24:
            r1 = move-exception
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L38
        L28:
            r1 = 0
            r3.settingIpcInterface = r1     // Catch: java.lang.Throwable -> L38
            r1 = 1
            r3.stopped = r1     // Catch: java.lang.Throwable -> L38
            r1 = 0
            r3.binded = r1     // Catch: java.lang.Throwable -> L38
            r3.binding = r1     // Catch: java.lang.Throwable -> L38
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L38
            r3.clearAllListener()
            return
        L38:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L38
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.delivery.settingipcsdk.SettingIpcSdk.unBindService():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retryAutoConnect() {
        LogUtils.d(TAG, " retryAutoConnect 000 ");
        synchronized (this.bindLock) {
            if (this.stopped) {
                LogUtils.d(TAG, " retryAutoConnect is stopped ");
            } else {
                ThreadUtils.INSTANCE.removeRunnable(this.bindRetryRunnable);
                ThreadUtils.INSTANCE.runInMainDelay(this.bindRetryRunnable, 5000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void autoListenerAfterConnected() {
        autoListenerRelocate();
        autoListenerMapOperation();
    }

    private void autoListenerRelocate() {
        addRemoteRelocateResultListener();
    }

    private void autoListenerMapOperation() {
        addRemoteMapOperationEventListener();
    }

    public boolean isBinding() {
        return this.binding;
    }

    public boolean isBinded() {
        return this.binded;
    }

    public boolean isStopped() {
        return this.stopped;
    }
}
