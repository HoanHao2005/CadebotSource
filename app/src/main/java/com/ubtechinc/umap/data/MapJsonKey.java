package com.ubtechinc.umap.data;

/* JADX INFO: loaded from: classes.dex */
public interface MapJsonKey {
    public static final String KEY_MAP_INFO = "map";
    public static final String KEY_POINTS = "point";

    public interface MAPINFO {
        public static final String KEY_DB_ID = "id";
        public static final String KEY_FILE_NAME = "map_file";
        public static final String KEY_FLOOR_NUM = "floor";
        public static final String KEY_ID = "map_name";
        public static final String KEY_NAME = "nickname";
        public static final String KEY_OWNER_ID = "ownerId";
        public static final String KEY_PARAM = "map_param";
        public static final String KEY_PERMANENT = "permanent";
        public static final String KEY_STATUS = "map_status";
    }

    public interface POINTS {
        public static final String KEY_DB_ID = "id";
        public static final String KEY_FLAGS = "flags";
        public static final String KEY_GROUP_NAME = "group_name";
        public static final String KEY_ID = "name";
        public static final String KEY_IDX = "idx";
        public static final String KEY_MAP_ID = "map_name";
        public static final String KEY_MARK = "mark";
        public static final String KEY_NAME = "nickname";
        public static final String KEY_PARAM = "param";
        public static final String KEY_PERMANENT = "permanent";
        public static final String KEY_THETA = "theta";
        public static final String KEY_TYPE = "action";
        public static final String KEY_X = "x";
        public static final String KEY_Y = "y";
        public static final String LIST = "list";
    }
}
