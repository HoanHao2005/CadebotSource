package com.ubtechinc.umap.task.write;

import android.text.TextUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.utils.MapFileUtils;
import com.ubtechinc.umap.utils.Md5Utils;
import com.ubtechinc.umap.utils.ZipUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class MapMd5FileWriter implements IMapFileWriter {
    static final String TAG = "MapMd5FileWriter";
    private String writedMd5;

    @Override // com.ubtechinc.umap.task.write.IMapFileWriter
    public boolean write(File dir, WriteRequest request) {
        if (dir == null || request == null) {
            LogUtils.d(UMapConst.TAG, " MapMd5FileWriter write: map dir is null or request is null");
            return false;
        }
        String mapId = request.getMapId();
        if (TextUtils.isEmpty(mapId)) {
            LogUtils.d(UMapConst.TAG, " MapMd5FileWriter write: mapId is null");
            return false;
        }
        if (!dir.exists() || !dir.isDirectory()) {
            LogUtils.d(UMapConst.TAG, " MapMd5FileWriter write: dir is not exists or is not directory");
            return false;
        }
        FileWriter fileWriter = null;
        BufferedWriter bufferedWriter = null;
        boolean result = false;
        String md5 = null;
        try {
            if (ZipUtils.tarGz(dir.getAbsolutePath(), null).booleanValue()) {
                String mapzipfile = MapFileUtils.generateMapZipPath(UMapManager.getInstance().getContext(), mapId);
                md5 = Md5Utils.getFileMD5(mapzipfile, true);
            }
            LogUtils.d(UMapConst.TAG, " MapMd5FileWriter write: md5: " + md5);
            if (!TextUtils.isEmpty(md5)) {
                File file = new File(dir, UMapConst.MapFile.MD5_FILE_NAME);
                if (!file.exists()) {
                    try {
                        file.createNewFile();
                    } catch (IOException e) {
                        return false;
                    }
                }
                fileWriter = new FileWriter(file);
                bufferedWriter = new BufferedWriter(fileWriter);
                bufferedWriter.write(md5);
                result = true;
                this.writedMd5 = md5;
                LogUtils.d(UMapConst.TAG, " MapMd5FileWriter write: write success");
            }
        } finally {
            try {
            } finally {
            }
        }
        return result;
    }

    public String getWritedMd5() {
        return this.writedMd5;
    }

    public void setWritedMd5(String writedMd5) {
        this.writedMd5 = writedMd5;
    }
}
