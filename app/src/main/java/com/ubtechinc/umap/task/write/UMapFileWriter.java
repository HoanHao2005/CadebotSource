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

/* JADX INFO: loaded from: classes.dex */
public class UMapFileWriter implements IMapFileWriter {
    static final String TAG = "UMapFileWriter";

    @Override // com.ubtechinc.umap.task.write.IMapFileWriter
    public boolean write(File dir, WriteRequest request) {
        if (dir == null || request == null) {
            LogUtils.d(UMapConst.TAG, " UMapFileWriter write: map dir is null or request is null");
            return false;
        }
        UMapData uMapData = request.getUMapData();
        if (uMapData == null) {
            LogUtils.d(UMapConst.TAG, " UMapFileWriter write: umapdata is null");
            return false;
        }
        String mapId = request.getMapId();
        if (TextUtils.isEmpty(mapId)) {
            LogUtils.d(UMapConst.TAG, " UMapFileWriter write: mapId is null");
            return false;
        }
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File file = new File(dir, UMapConst.MapFile.UMAP_FILE_NAME);
        if (!file.exists()) {
            LogUtils.d(UMapConst.TAG, " UMapFileWriter write: umap file is not exists");
            return false;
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
            LogUtils.d(UMapConst.TAG, " UMapFileWriter write: write success");
        } finally {
            try {
            } finally {
            }
        }
        return result;
    }
}
