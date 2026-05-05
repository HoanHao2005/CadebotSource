package com.ubtechinc.umap.task.write;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.MapJsonFileData;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.data.UMapData;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.task.read.MapJsonFileReader;
import com.ubtechinc.umap.utils.DataConverter;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class MapJsonFileWriter implements IMapFileWriter {
    static final String TAG = "MapJsonFileWriter";

    @Override // com.ubtechinc.umap.task.write.IMapFileWriter
    public boolean write(File dir, WriteRequest request) {
        if (dir == null || request == null) {
            LogUtils.d(UMapConst.TAG, " MapJsonFileWriter write: map dir is null or request is null");
            return false;
        }
        MapFileData mapData = request.getMapFileData();
        UMapData uMapData = request.getUMapData();
        if (mapData == null || uMapData == null) {
            LogUtils.d(UMapConst.TAG, " MapJsonFileWriter write: mapData or umapdata is null");
            return false;
        }
        String mapId = request.getMapId();
        if (TextUtils.isEmpty(mapId)) {
            LogUtils.d(UMapConst.TAG, " MapJsonFileWriter write: mapId is null");
            return false;
        }
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File file = new File(dir, UMapConst.MapFile.MAP_JSON_FILE_NAME);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                LogUtils.d(UMapConst.TAG, " MapJsonFileWriter write: create image file fail");
                return false;
            }
        }
        FileWriter fileWriter = null;
        BufferedWriter bufferedWriter = null;
        Gson gson = new GsonBuilder().serializeNulls().setPrettyPrinting().create();
        boolean result = false;
        MapJsonFileData mapJsonFileData = MapJsonFileData.generateByUMapData(uMapData);
        mapJsonFileData.setVersion(2);
        MapJsonFileReader mapJsonFileReader = new MapJsonFileReader();
        MapJsonFileData mapJsonFileReadData = mapJsonFileReader.read(dir, mapId);
        if (mapJsonFileReadData != null) {
            String[] userMakers = mapJsonFileReadData.getUser_makers();
            if (userMakers != null && userMakers.length > 0) {
                mapJsonFileData.setUser_makers(userMakers);
            }
        }
        MapJsonFileData mapJsonFileData2 = DataConverter.mapFileDataToMapJsonFileData(mapJsonFileData, mapData);
        try {
            fileWriter = new FileWriter(file);
            bufferedWriter = new BufferedWriter(fileWriter);
            String jsonStr = gson.toJson(mapJsonFileData2);
            bufferedWriter.write(jsonStr);
            result = true;
            LogUtils.d(UMapConst.TAG, " MapJsonFileWriter write: write png success");
        } finally {
            try {
            } finally {
            }
        }
        return result;
    }
}
