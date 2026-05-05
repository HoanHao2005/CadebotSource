package com.ubtechinc.umap.task.write;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.data.PwFileData;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.request.WriteRequest;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class MapPwFileWriter implements IMapFileWriter {
    static final String TAG = "MapPwFileWriter";

    @Override // com.ubtechinc.umap.task.write.IMapFileWriter
    public boolean write(File dir, WriteRequest request) {
        LogUtils.d(UMapConst.TAG, " MapPwFileWriter write: map dir is null or request is null");
        if (dir == null || request == null) {
            return false;
        }
        UMapData uMapData = request.getUMapData();
        if (uMapData == null) {
            LogUtils.d(UMapConst.TAG, " MapPwFileWriter write: umapdata is null");
            return false;
        }
        String mapId = request.getMapId();
        if (TextUtils.isEmpty(mapId)) {
            LogUtils.d(UMapConst.TAG, " MapPwFileWriter write: mapId is null");
            return false;
        }
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File file = new File(dir, UMapConst.MapFile.PW_FILE_NAME);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                LogUtils.d(UMapConst.TAG, " MapPwFileWriter write: create image file fail");
                return false;
            }
        }
        FileWriter fileWriter = null;
        BufferedWriter bufferedWriter = null;
        Gson gson = new GsonBuilder().serializeNulls().setPrettyPrinting().create();
        boolean result = false;
        PwFileData pwFileData = PwFileData.generateByUMapData(uMapData);
        try {
            fileWriter = new FileWriter(file);
            bufferedWriter = new BufferedWriter(fileWriter);
            String jsonStr = gson.toJson(pwFileData);
            bufferedWriter.write(jsonStr);
            result = true;
            LogUtils.d(UMapConst.TAG, " MapPwFileWriter write: write success");
        } finally {
            try {
            } finally {
            }
        }
        return result;
    }
}
