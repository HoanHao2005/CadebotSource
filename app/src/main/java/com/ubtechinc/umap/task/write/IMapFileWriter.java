package com.ubtechinc.umap.task.write;

import com.ubtechinc.umap.request.WriteRequest;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public interface IMapFileWriter {
    boolean write(File dir, WriteRequest request);
}
