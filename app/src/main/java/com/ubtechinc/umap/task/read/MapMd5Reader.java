package com.ubtechinc.umap.task.read;

import android.text.TextUtils;
import com.ubtechinc.delivery.common.utils.FileUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.task.write.MapMd5FileWriter;
import com.ubtechinc.umap.utils.MapFileUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileReader;

/* JADX INFO: loaded from: classes.dex */
public class MapMd5Reader implements IMapFileReader<String> {
    static final String TAG = "MapMd5Reader";

    @Override // com.ubtechinc.umap.task.read.IMapFileReader
    public String read(File dir, String mapId) {
        StringBuilder sb;
        String md5 = null;
        if (!UMapManager.getInstance().isFileProviderOwner()) {
            LogUtils.d(UMapConst.TAG, " MapMd5Reader read: by provider");
            return readByProvider(mapId);
        }
        if (dir == null || TextUtils.isEmpty(mapId)) {
            LogUtils.d(UMapConst.TAG, " MapMd5Reader read: map dir is null or request is null");
            return null;
        }
        File file = new File(dir, UMapConst.MapFile.MD5_FILE_NAME);
        if (!file.exists()) {
            LogUtils.d(UMapConst.TAG, " MapMd5Reader read: file is not exists");
            MapMd5FileWriter md5FileWriter = new MapMd5FileWriter();
            WriteRequest writeRequest = new WriteRequest.Builder().setMapId(mapId).build();
            if (!md5FileWriter.write(dir, writeRequest)) {
                return null;
            }
            return md5FileWriter.getWritedMd5();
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
            sb.append(line);
            return md5;
        }
        if (sb.length() > 0) {
            md5 = sb.toString();
        }
        return md5;
    }

    @Override // com.ubtechinc.umap.task.read.IMapFileReader
    public String readByProvider(String mapId) {
        return readByfileDescriptor(FileUtils.getFileProviderDescriptor(UMapManager.getInstance().getContext(), MapFileUtils.generateServerProviderUri(UMapManager.getInstance().getProviderAuth(), mapId, UMapConst.MapFile.MD5_FILE_NAME)));
    }

    private String readByfileDescriptor(FileDescriptor fileDescriptor) {
        StringBuilder sb;
        if (fileDescriptor == null) {
            LogUtils.d(UMapConst.TAG, " MapMd5Reader readByProvider: fileDescriptor is null");
            return null;
        }
        String fileData = null;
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
            sb.append(line);
            return fileData;
        }
        if (sb.length() > 0) {
            fileData = sb.toString();
        }
        return fileData;
    }
}
