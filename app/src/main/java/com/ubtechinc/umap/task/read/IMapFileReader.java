package com.ubtechinc.umap.task.read;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public interface IMapFileReader<T> {
    T read(File dir, String mapId);

    T readByProvider(String mapId);
}
