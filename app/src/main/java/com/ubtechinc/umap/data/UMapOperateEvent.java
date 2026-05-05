package com.ubtechinc.umap.data;

/* JADX INFO: loaded from: classes.dex */
public interface UMapOperateEvent {
    public static final int ON_MAP_CONTENT_CHANGED = 2;
    public static final int ON_MAP_CREATED = 1;
    public static final int ON_MAP_DELETED = 4;
    public static final int ON_MAP_NAME_CHANGED = 5;
    public static final int ON_MAP_RELOCATION = 6;
    public static final int ON_MAP_USING_CHANGED = 3;

    public interface RelocationResultCode {
        public static final int CANCEL = 3;
        public static final int FAIL = 2;
        public static final int SUCCESS = 1;
    }
}
