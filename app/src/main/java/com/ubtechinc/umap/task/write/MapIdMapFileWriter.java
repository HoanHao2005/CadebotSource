package com.ubtechinc.umap.task.write;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.request.WriteRequest;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class MapIdMapFileWriter implements IMapFileWriter {
    static final String TAG = "MapIdMapFileWriter";

    @Override // com.ubtechinc.umap.task.write.IMapFileWriter
    public boolean write(File dir, WriteRequest request) {
        if (dir == null || request == null) {
            LogUtils.d(UMapConst.TAG, " MapIdMapFileWriter write: map dir is null or request is null");
            return false;
        }
        UMapData uMapData = request.getUMapData();
        if (uMapData == null) {
            LogUtils.d(UMapConst.TAG, " MapIdMapFileWriter write: uMapData is null");
            return false;
        }
        String mapId = request.getMapId();
        if (TextUtils.isEmpty(mapId)) {
            LogUtils.d(UMapConst.TAG, " MapIdMapFileWriter write: mapId is null");
            return false;
        }
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File file = new File(dir, mapId + ".map");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                LogUtils.d(UMapConst.TAG, " MapIdMapFileWriter write: create file fail");
                return false;
            }
        }
        FileWriter fileWriter = null;
        BufferedWriter bufferedWriter = null;
        Gson gson = new GsonBuilder().serializeNulls().setPrettyPrinting().create();
        boolean result = false;
        try {
            fileWriter = new FileWriter(file);
            bufferedWriter = new BufferedWriter(fileWriter);
            String jsonStr = gson.toJson(uMapData);
            bufferedWriter.write(jsonStr);
            result = true;
            LogUtils.d(UMapConst.TAG, " MapIdMapFileWriter write: write success");
        } finally {
            try {
            } finally {
            }
        }
        return result;
    }
}
