package com.ubtechinc.umap.task.read;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.ubtechinc.delivery.common.utils.FileUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.MapIdJsonFileData;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.utils.MapFileUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileReader;

/* JADX INFO: loaded from: classes.dex */
public class MapIdJsonFileReader implements IMapFileReader<MapIdJsonFileData> {
    static final String TAG = "MapIdJsonFileReader";

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ubtechinc.umap.task.read.IMapFileReader
    public MapIdJsonFileData read(File dir, String mapId) {
        StringBuilder sb;
        MapIdJsonFileData fileData = null;
        if (!UMapManager.getInstance().isFileProviderOwner()) {
            LogUtils.d(UMapConst.TAG, " MapIdJsonFileReader read: by provider");
            return readByProvider(mapId);
        }
        if (dir == null || TextUtils.isEmpty(mapId)) {
            LogUtils.d(UMapConst.TAG, " MapIdJsonFileReader read: map dir is null or request is null");
            return null;
        }
        File file = new File(dir, mapId + UMapConst.MapFile.JSON_FILE_SUFFIX);
        if (!file.exists()) {
            LogUtils.d(UMapConst.TAG, " MapIdJsonFileReader read: file is not exists");
            return null;
        }
        FileReader freader = null;
        BufferedReader bufferedReader = null;
        try {
            freader = new FileReader(file);
            bufferedReader = new BufferedReader(freader);
            sb = new StringBuilder();
        } finally {
            try {
            } finally {
            }
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb.append(line).append("\n");
            return fileData;
        }
        if (sb.length() > 0) {
            Gson gson = new Gson();
            try {
                fileData = (MapIdJsonFileData) gson.fromJson(sb.toString(), MapIdJsonFileData.class);
                LogUtils.d(UMapConst.TAG, " MapIdJsonFileReader read: read success");
            } catch (Throwable e) {
                e.printStackTrace();
                LogUtils.d(UMapConst.TAG, " MapIdJsonFileReader read: gson parse to obj with exception: " + e.getMessage());
            }
        }
        return fileData;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ubtechinc.umap.task.read.IMapFileReader
    public MapIdJsonFileData readByProvider(String mapId) {
        return readByfileDescriptor(FileUtils.getFileProviderDescriptor(UMapManager.getInstance().getContext(), MapFileUtils.generateServerProviderUri(UMapManager.getInstance().getProviderAuth(), mapId, mapId + UMapConst.MapFile.JSON_FILE_SUFFIX)));
    }

    private MapIdJsonFileData readByfileDescriptor(FileDescriptor fileDescriptor) {
        StringBuilder sb;
        if (fileDescriptor == null) {
            LogUtils.d(UMapConst.TAG, " MapIdJsonFileReader readByProvider: fileDescriptor is null");
            return null;
        }
        MapIdJsonFileData fileData = null;
        FileReader freader = null;
        BufferedReader bufferedReader = null;
        try {
            freader = new FileReader(fileDescriptor);
            bufferedReader = new BufferedReader(freader);
            sb = new StringBuilder();
        } finally {
            try {
            } finally {
            }
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb.append(line).append("\n");
            return fileData;
        }
        if (sb.length() > 0) {
            Gson gson = new Gson();
            try {
                fileData = (MapIdJsonFileData) gson.fromJson(sb.toString(), MapIdJsonFileData.class);
                LogUtils.d(UMapConst.TAG, " MapIdJsonFileReader readByProvider: read success");
            } catch (Throwable e) {
                e.printStackTrace();
                LogUtils.d(UMapConst.TAG, " MapIdJsonFileReader readByProvider: gson parse to obj with exception: " + e.getMessage());
            }
        }
        return fileData;
    }
}
