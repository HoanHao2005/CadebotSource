package com.ubtechinc.umap.task.read;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.ubtechinc.delivery.common.utils.FileUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.utils.MapFileUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileReader;

/* JADX INFO: loaded from: classes.dex */
public class MapIdJsonFileReaderV2 implements IMapFileReader<MapFileData> {
    static final String TAG = "MapIdJsonFileReaderV2";

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ubtechinc.umap.task.read.IMapFileReader
    public MapFileData read(File dir, String mapId) {
        StringBuilder sb;
        MapFileData.Extras extras;
        MapFileData fileData = null;
        if (!UMapManager.getInstance().isFileProviderOwner()) {
            LogUtils.d(UMapConst.TAG, " MapIdJsonFileReaderV2 read: by provider");
            return readByProvider(mapId);
        }
        if (dir == null || TextUtils.isEmpty(mapId)) {
            LogUtils.d(UMapConst.TAG, " MapIdJsonFileReaderV2 read: map dir is null or request is null");
            return null;
        }
        File file = new File(dir, mapId + UMapConst.MapFile.JSON_FILE_SUFFIX);
        if (!file.exists()) {
            LogUtils.d(UMapConst.TAG, " MapIdJsonFileReaderV2 read: file is not exists");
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
                fileData = (MapFileData) gson.fromJson(sb.toString(), MapFileData.class);
                LogUtils.d(UMapConst.TAG, " MapIdJsonFileReaderV2 read: read success");
            } catch (Throwable e) {
                e.printStackTrace();
                LogUtils.d(UMapConst.TAG, " MapIdJsonFileReaderV2 read: gson parse to obj with exception: " + e.getMessage());
            }
            if (fileData != null && (extras = fileData.getExtras()) != null) {
                int palletSize = extras.getPalletSize();
                if (palletSize == 0) {
                    extras.setPalletSize(32);
                } else if (palletSize == 1) {
                    extras.setPalletSize(36);
                }
            }
        }
        return fileData;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ubtechinc.umap.task.read.IMapFileReader
    public MapFileData readByProvider(String mapId) {
        return readByfileDescriptor(FileUtils.getFileProviderDescriptor(UMapManager.getInstance().getContext(), MapFileUtils.generateServerProviderUri(UMapManager.getInstance().getProviderAuth(), mapId, mapId + UMapConst.MapFile.JSON_FILE_SUFFIX)));
    }

    private MapFileData readByfileDescriptor(FileDescriptor fileDescriptor) {
        StringBuilder sb;
        if (fileDescriptor == null) {
            LogUtils.d(UMapConst.TAG, " MapIdJsonFileReaderV2 readByProvider: fileDescriptor is null");
            return null;
        }
        MapFileData fileData = null;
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
                fileData = (MapFileData) gson.fromJson(sb.toString(), MapFileData.class);
                LogUtils.d(UMapConst.TAG, " MapIdJsonFileReaderV2 readByProvider: read success");
            } catch (Throwable e) {
                e.printStackTrace();
                LogUtils.d(UMapConst.TAG, " MapIdJsonFileReaderV2 readByProvider: gson parse to obj with exception: " + e.getMessage());
            }
        }
        return fileData;
    }
}
