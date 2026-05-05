package com.ubtechinc.umap.module.upgrade;

import com.ubtechinc.umap.response.BaseResponse;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MapUpgradeManager {
    private CopyOnWriteArrayList<IMapUpgradeListener> listeners;

    private MapUpgradeManager() {
    }

    private static class INSTANCE {
        static MapUpgradeManager sInstance = new MapUpgradeManager();

        private INSTANCE() {
        }
    }

    public static MapUpgradeManager getInstance() {
        return INSTANCE.sInstance;
    }

    public void addListener(IMapUpgradeListener listener) {
        if (listener == null) {
            return;
        }
        if (this.listeners == null) {
            this.listeners = new CopyOnWriteArrayList<>();
        }
        if (!this.listeners.contains(listener)) {
            this.listeners.add(listener);
        }
    }

    public void removeListener(IMapUpgradeListener listener) {
        CopyOnWriteArrayList<IMapUpgradeListener> copyOnWriteArrayList;
        if (listener == null || (copyOnWriteArrayList = this.listeners) == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        this.listeners.remove(listener);
    }

    public void clearListener() {
        CopyOnWriteArrayList<IMapUpgradeListener> copyOnWriteArrayList = this.listeners;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        this.listeners.clear();
    }

    public void notifyMapUpgradeResult(BaseResponse response) {
        CopyOnWriteArrayList<IMapUpgradeListener> copyOnWriteArrayList;
        if (response == null || (copyOnWriteArrayList = this.listeners) == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        try {
            for (IMapUpgradeListener listener : this.listeners) {
                if (listener != null) {
                    listener.onMapUpgradeResult(response);
                }
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }
}
