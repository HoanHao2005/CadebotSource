package com.ubtechinc.umap.module;

import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.delivery.common.utils.ThreadUtils;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.listener.IMapOperatedListener;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class UMapOperateObserver implements IMapOperatedListener {
    private static final String TAG = "UMapOperateObserver";
    private CopyOnWriteArrayList<IMapOperatedListener> listeners;

    private void initListeners() {
        if (this.listeners == null) {
            synchronized (UMapOperateObserver.class) {
                if (this.listeners == null) {
                    this.listeners = new CopyOnWriteArrayList<>();
                }
            }
        }
    }

    private boolean hasListener() {
        CopyOnWriteArrayList<IMapOperatedListener> copyOnWriteArrayList = this.listeners;
        return (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) ? false : true;
    }

    public void addMapOperateListener(IMapOperatedListener listener) {
        if (listener == null) {
            return;
        }
        initListeners();
        if (this.listeners.contains(listener)) {
            return;
        }
        this.listeners.add(listener);
    }

    public void removeMapOperateListener(IMapOperatedListener listener) {
        if (listener != null && hasListener()) {
            this.listeners.remove(listener);
        }
    }

    public void clearMapOperateListener() {
        if (hasListener()) {
            this.listeners.clear();
        }
    }

    @Override // com.ubtechinc.umap.listener.IMapOperatedListener
    /* JADX INFO: renamed from: onUsingMapChanged, reason: merged with bridge method [inline-methods] */
    public void m152x874ffa2(final String mapId, final boolean byRemoteClient) {
        if (!ThreadUtils.INSTANCE.isInMain()) {
            ThreadUtils.INSTANCE.runInMain(new Runnable() { // from class: com.ubtechinc.umap.module.UMapOperateObserver$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m152x874ffa2(mapId, byRemoteClient);
                }
            });
            return;
        }
        LogUtils.d(UMapConst.TAG, " UMapOperateObserver onUsingMapChanged mapId: " + mapId);
        if (!hasListener()) {
            LogUtils.d(UMapConst.TAG, " UMapOperateObserver onUsingMapChanged mapId: " + mapId + "; no listeners");
            return;
        }
        try {
            for (IMapOperatedListener item : this.listeners) {
                if (item != null) {
                    try {
                        item.m152x874ffa2(mapId, byRemoteClient);
                    } catch (Throwable e) {
                        e.getMessage();
                        LogUtils.d(UMapConst.TAG, " UMapOperateObserver onUsingMapChanged mapId: " + mapId + "; inner exception: " + e.getMessage());
                    }
                }
            }
        } catch (Throwable e2) {
            e2.printStackTrace();
            LogUtils.d(UMapConst.TAG, " UMapOperateObserver onUsingMapChanged mapId: " + mapId + "; outer exception: " + e2.getMessage());
        }
    }

    @Override // com.ubtechinc.umap.listener.IMapOperatedListener
    /* JADX INFO: renamed from: onRelocationChanged, reason: merged with bridge method [inline-methods] */
    public void m151x12e35633(final float x, final float y, final float theta, final boolean byRemoteClient) {
        if (!ThreadUtils.INSTANCE.isInMain()) {
            ThreadUtils.INSTANCE.runInMain(new Runnable() { // from class: com.ubtechinc.umap.module.UMapOperateObserver$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m151x12e35633(x, y, theta, byRemoteClient);
                }
            });
            return;
        }
        LogUtils.d(UMapConst.TAG, " UMapOperateObserver onRelocationChanged x: " + x + "; y: " + y + "; theta: " + theta);
        if (!hasListener()) {
            LogUtils.d(UMapConst.TAG, " UMapOperateObserver onRelocationChanged  x: " + x + "; y: " + y + "; theta: " + theta + "; no listeners");
            return;
        }
        try {
            for (IMapOperatedListener item : this.listeners) {
                if (item != null) {
                    try {
                        item.m151x12e35633(x, y, theta, byRemoteClient);
                    } catch (Throwable e) {
                        e.getMessage();
                        LogUtils.d(UMapConst.TAG, " UMapOperateObserver onRelocationChanged  x: " + x + "; y: " + y + "; theta: " + theta + "; inner exception: " + e.getMessage());
                    }
                }
            }
        } catch (Throwable e2) {
            e2.printStackTrace();
            LogUtils.d(UMapConst.TAG, " UMapOperateObserver onRelocationChanged  x: " + x + "; y: " + y + "; theta: " + theta + "; outer exception: " + e2.getMessage());
        }
    }

    @Override // com.ubtechinc.umap.listener.IMapOperatedListener
    /* JADX INFO: renamed from: onMapNameChanged, reason: merged with bridge method [inline-methods] */
    public void m148xe840b1ed(final String mapId, final String newMapName, final String md5, final boolean byRemoteClient) {
        if (!ThreadUtils.INSTANCE.isInMain()) {
            ThreadUtils.INSTANCE.runInMain(new Runnable() { // from class: com.ubtechinc.umap.module.UMapOperateObserver$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m148xe840b1ed(mapId, newMapName, md5, byRemoteClient);
                }
            });
            return;
        }
        LogUtils.d(UMapConst.TAG, " UMapOperateObserver onMapNameChanged mapId: " + mapId + "; newMapName: " + newMapName + "; md5: " + md5);
        if (!hasListener()) {
            LogUtils.d(UMapConst.TAG, " UMapOperateObserver onMapNameChanged mapId: " + mapId + "; no listeners");
            return;
        }
        try {
            for (IMapOperatedListener item : this.listeners) {
                if (item != null) {
                    try {
                        item.m148xe840b1ed(mapId, newMapName, md5, byRemoteClient);
                    } catch (Throwable e) {
                        e.getMessage();
                        LogUtils.d(UMapConst.TAG, " UMapOperateObserver onMapNameChanged mapId: " + mapId + "; inner exception: " + e.getMessage());
                    }
                }
            }
        } catch (Throwable e2) {
            e2.printStackTrace();
            LogUtils.d(UMapConst.TAG, " UMapOperateObserver onMapNameChanged mapId: " + mapId + "; outer exception: " + e2.getMessage());
        }
    }

    @Override // com.ubtechinc.umap.listener.IMapOperatedListener
    /* JADX INFO: renamed from: onMapDeleted, reason: merged with bridge method [inline-methods] */
    public void m147xb0f7ca9e(final String mapId, final boolean byRemoteClient) {
        if (!ThreadUtils.INSTANCE.isInMain()) {
            ThreadUtils.INSTANCE.runInMain(new Runnable() { // from class: com.ubtechinc.umap.module.UMapOperateObserver$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m147xb0f7ca9e(mapId, byRemoteClient);
                }
            });
            return;
        }
        LogUtils.d(UMapConst.TAG, " UMapOperateObserver onMapDeleted mapId: " + mapId);
        if (!hasListener()) {
            LogUtils.d(UMapConst.TAG, " UMapOperateObserver onMapDeleted mapId: " + mapId + "; no listeners");
            return;
        }
        try {
            for (IMapOperatedListener item : this.listeners) {
                if (item != null) {
                    try {
                        item.m147xb0f7ca9e(mapId, byRemoteClient);
                    } catch (Throwable e) {
                        e.getMessage();
                        LogUtils.d(UMapConst.TAG, " UMapOperateObserver onMapDeleted mapId: " + mapId + "; inner exception: " + e.getMessage());
                    }
                }
            }
        } catch (Throwable e2) {
            e2.printStackTrace();
            LogUtils.d(UMapConst.TAG, " UMapOperateObserver onMapDeleted mapId: " + mapId + "; outer exception: " + e2.getMessage());
        }
    }

    @Override // com.ubtechinc.umap.listener.IMapOperatedListener
    /* JADX INFO: renamed from: onMapWrited, reason: merged with bridge method [inline-methods] */
    public void m150x37db952b(final String mapId, final String md5, final boolean byRemoteClient) {
        if (!ThreadUtils.INSTANCE.isInMain()) {
            ThreadUtils.INSTANCE.runInMain(new Runnable() { // from class: com.ubtechinc.umap.module.UMapOperateObserver$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m150x37db952b(mapId, md5, byRemoteClient);
                }
            });
            return;
        }
        LogUtils.d(UMapConst.TAG, " UMapOperateObserver onMapWrited mapId: " + mapId + "; md5: " + md5);
        if (!hasListener()) {
            LogUtils.d(UMapConst.TAG, " UMapOperateObserver onMapWrited mapId: " + mapId + "; no listeners");
            return;
        }
        try {
            for (IMapOperatedListener item : this.listeners) {
                if (item != null) {
                    try {
                        item.m150x37db952b(mapId, md5, byRemoteClient);
                    } catch (Throwable e) {
                        e.getMessage();
                        LogUtils.d(UMapConst.TAG, " UMapOperateObserver onMapWrited mapId: " + mapId + "; inner exception: " + e.getMessage());
                    }
                }
            }
        } catch (Throwable e2) {
            e2.printStackTrace();
            LogUtils.d(UMapConst.TAG, " UMapOperateObserver onMapWrited mapId: " + mapId + "; outer exception: " + e2.getMessage());
        }
    }

    @Override // com.ubtechinc.umap.listener.IMapOperatedListener
    /* JADX INFO: renamed from: onMapUploadedToRobot, reason: merged with bridge method [inline-methods] */
    public void m149xb5b47136(final String mapId, final String md5, final boolean byRemoteClient) {
        if (!ThreadUtils.INSTANCE.isInMain()) {
            ThreadUtils.INSTANCE.runInMain(new Runnable() { // from class: com.ubtechinc.umap.module.UMapOperateObserver$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m149xb5b47136(mapId, md5, byRemoteClient);
                }
            });
            return;
        }
        LogUtils.d(UMapConst.TAG, " UMapOperateObserver onMapUploadedToRobot mapId: " + mapId + "; md5: " + md5);
        if (!hasListener()) {
            LogUtils.d(UMapConst.TAG, " UMapOperateObserver onMapUploadedToRobot mapId: " + mapId + "; no listeners");
            return;
        }
        try {
            for (IMapOperatedListener item : this.listeners) {
                if (item != null) {
                    try {
                        item.m149xb5b47136(mapId, md5, byRemoteClient);
                    } catch (Throwable e) {
                        e.getMessage();
                        LogUtils.d(UMapConst.TAG, " UMapOperateObserver onMapUploadedToRobot mapId: " + mapId + "; inner exception: " + e.getMessage());
                    }
                }
            }
        } catch (Throwable e2) {
            e2.printStackTrace();
            LogUtils.d(UMapConst.TAG, " UMapOperateObserver onMapUploadedToRobot mapId: " + mapId + "; outer exception: " + e2.getMessage());
        }
    }
}
