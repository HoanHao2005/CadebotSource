package com.ubtechinc.umap.db;

/* JADX INFO: loaded from: classes.dex */
public interface DBConst {
    public static final String DB_NAME = "db_u_map";

    public interface COLUMN {
        public static final String FAIL_CODE = "fail_code";
        public static final String MAP_ID = "map_id";
        public static final String STEP = "step";
        public static final String STEP_STATE = "step_state";
        public static final String TASK = "task";
        public static final String TASK_STATE = "task_state";
    }

    public interface TB_NAME {
        public static final String MAP_TASK_RECORD = "tb_map_task_state_record";
    }

    public interface VERSION {
        public static final int V1 = 1;
    }
}
