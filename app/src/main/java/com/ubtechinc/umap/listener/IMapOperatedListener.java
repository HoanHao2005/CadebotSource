package com.ubtechinc.umap.listener;

/* JADX INFO: loaded from: classes.dex */
public interface IMapOperatedListener {
    void onMapDeleted(String mapId, boolean byRemoteClient);

    void onMapNameChanged(String mapId, String newMapName, String md5, boolean byRemoteClient);

    void onMapUploadedToRobot(String mapId, String md5, boolean byRemoteClient);

    void onMapWrited(String mapId, String md5, boolean byRemoteClient);

    void onRelocationChanged(float x, float y, float theta, boolean byRemoteClient);

    void onUsingMapChanged(String mapId, boolean byRemoteClient);
}
