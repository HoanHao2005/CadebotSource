package com.ubtechinc.umap.task.read;

import com.google.gson.Gson;
import com.ubtechinc.delivery.common.utils.FileUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.utils.MapFileUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileReader;

/* JADX INFO: loaded from: classes.dex */
public class UMapFileReader implements IMapFileReader<UMapData> {
    static final String TAG = "UMapFileReader";

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ubtechinc.umap.task.read.IMapFileReader
    public UMapData read(File dir, String mapId) {
        StringBuilder sb;
        UMapData fileData = null;
        if (!UMapManager.getInstance().isFileProviderOwner()) {
            LogUtils.d(UMapConst.TAG, " UMapFileReader read: by provider");
            return readByProvider(mapId);
        }
        if (dir == null) {
            LogUtils.d(UMapConst.TAG, " UMapFileReader read: map dir is null or request is null");
            return null;
        }
        File file = new File(dir, UMapConst.MapFile.UMAP_FILE_NAME);
        if (!file.exists()) {
            LogUtils.d(UMapConst.TAG, " UMapFileReader read: file is not exists");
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
                fileData = (UMapData) gson.fromJson(sb.toString(), UMapData.class);
                LogUtils.d(UMapConst.TAG, " UMapFileReader read: read success");
            } catch (Throwable e) {
                e.printStackTrace();
                LogUtils.d(UMapConst.TAG, " UMapFileReader read: gson parse to obj with exception: " + e.getMessage());
            }
        }
        return fileData;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ubtechinc.umap.task.read.IMapFileReader
    public UMapData readByProvider(String mapId) {
        return readByfileDescriptor(FileUtils.getFileProviderDescriptor(UMapManager.getInstance().getContext(), MapFileUtils.generateServerProviderUri(UMapManager.getInstance().getProviderAuth(), mapId, UMapConst.MapFile.UMAP_FILE_NAME)));
    }

    private UMapData readByfileDescriptor(FileDescriptor fileDescriptor) {
        StringBuilder sb;
        if (fileDescriptor == null) {
            LogUtils.d(UMapConst.TAG, " UMapFileReader readByProvider: fileDescriptor is null");
            return null;
        }
        UMapData fileData = null;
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
                fileData = (UMapData) gson.fromJson(sb.toString(), UMapData.class);
                LogUtils.d(UMapConst.TAG, " UMapFileReader readByProvider: read success");
            } catch (Throwable e) {
                e.printStackTrace();
                LogUtils.d(UMapConst.TAG, " UMapFileReader readByProvider: gson parse to obj with exception: " + e.getMessage());
            }
        }
        return fileData;
    }
}
