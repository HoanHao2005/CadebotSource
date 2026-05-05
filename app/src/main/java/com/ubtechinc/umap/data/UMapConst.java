package com.ubtechinc.umap.data;

/* JADX INFO: loaded from: classes.dex */
public interface UMapConst {
    public static final int BUFFER_SIZE = 8192;
    public static final int COLOR_FREE = 0;
    public static final int COLOR_NOT_SURE = 6579200;
    public static final int COLOR_OBSTACLE = 16777215;
    public static final int COLOR_UNKNOWN = 13487565;
    public static final String MAP_SUFFIX = ".tar.gz";
    public static final int MAX_RUN_COUNT = 4;
    public static final int MAX_TASK_COUNT = 2147482647;
    public static final long MIN_AVAILABLE_SIZE = 52428800;
    public static final int POINT_PAGE_SIZE = 12;
    public static final String PROVIDE_AUTH_NAME = "U_MAP_PROVIDER_AUTH";
    public static final int RETRY_TIMES = 3;
    public static final int SET_MAP_SUPPORT_MAX_SIZE = 10000;
    public static final String SMALL_MAP_ID = "945fdce9060d43f99511687a3346e016-1705112298336-19127";
    public static final int STATE_CANCELED = 3;
    public static final int STATE_FAIL = 2;
    public static final int STATE_ING = 1;
    public static final int STATE_NONE = 1;
    public static final int STATE_SUCCESS = 2;
    public static final String TAG = "UMapManager";
    public static final int TASK_DELETE = 5;
    public static final int TASK_DOWNLOAD = 3;
    public static final String TASK_ID = "task-id";
    public static final int TASK_NORMAL = 0;
    public static final int TASK_READ = 1;
    public static final int TASK_RELOCATON = 9;
    public static final int TASK_SWITCH_PALLET = 8;
    public static final int TASK_UPGRADE = 6;
    public static final int TASK_UPLOAD = 4;
    public static final int TASK_USE_MAP = 7;
    public static final int TASK_WRITE = 2;
    public static final int TIMEOUT = 10000;
    public static final float ZONE_SPEED = 0.3f;

    public interface Direction {
        public static final int FORWARD = 1;
        public static final int REVERSE = 2;
        public static final int TWO_WAY = 3;
    }

    public interface EditorType {
        public static final int DELETE_MAP = 3;
        public static final int MODIFY_MAP_NAME = 6;
        public static final int NONE = 0;
        public static final int RELOCATION = 7;
        public static final int UPGRADE_ALL_MAP = 5;
        public static final int UPGRADE_MAP = 4;
        public static final int USE_MAP = 1;
        public static final int WRITE_MAP = 2;
    }

    public interface FileProvider {
        public static final String DIR = "maps";
        public static final String HOST = "com.ubtechinc.delivery.settings.umap.fileprovider";
        public static final String PROTOCOL = "content://";
    }

    public interface MapFile {
        public static final String BAK_PALLET_SUFFIX = "-bak-pallet";
        public static final String JSON_FILE_SUFFIX = ".json";
        public static final String LOCAL_DOWNLOAD_CACHE_SUFFIX = ".download";
        public static final String LOCAL_DOWNLOAD_CACHE_SUFFIX_ZIP = ".download.tar.gz";
        public static final String MAP_FILE_SUFFIX = ".map";
        public static final String MAP_JSON_FILE_NAME = "map.json";
        public static final String MAP_JSON_FILE_SUFFIX = ".map";
        public static final String MAP_PNG_FILE_NAME = "map.png";
        public static final String MAP_THUMBNAIL_FILE_NAME = "map_thumbnail.png";
        public static final String MD5_FILE_NAME = "md5.txt";
        public static final String PW_FILE_NAME = "map.pw";
        public static final String PW_FILE_SUFFIX = ".pw";
        public static final String UMAP_FILE_NAME = "map.umap";
        public static final String UMAP_FILE_SUFFIX = ".umap";
    }

    public interface OP_STATE {
        public static final int DOWNLOAD_FROM_ROBOT = 4000;
        public static final int SWITCH_PALLET = 2000;
        public static final int UPGRADE = 1000;
        public static final int UPLOAD_TO_ROBOT = 3000;
    }

    public interface Orientation {
        public static final int ADVANCE = 1;
        public static final int BACK = 2;
        public static final int SHIFT_LEFT = 3;
        public static final int SHIFT_RIGHT = 4;
    }

    public interface PalletSize {
        public static final int BIG = 36;
        public static final int DEFAULT = 32;
        public static final int SMALL = 32;
    }

    public interface READ {
        public static final int ALL = 0;
        public static final int EXTRAS = 8192;
        public static final int GROUP = 2048;
        public static final int INIT = 1;
        public static final int IS_POINT_ON_ROAD_NETWORK = 65536;
        public static final int MAP_INFO = 1;
        public static final int MAP_MD5 = 4096;
        public static final int PALLET = 32768;
        public static final int POINT = 8;
        public static final int POINTS = 2;
        public static final int POINTS_BY_TYPE = 4;
        public static final int QRCODES = 64;
        public static final int ROAD_NETWORK = 1024;
        public static final int ROUTE = 32;
        public static final int ROUTES = 16;
        public static final int TRACKS = 128;
        public static final int VERSION = 16384;
        public static final int VIRTUAL_WALL = 256;
        public static final int ZONES = 512;
    }

    public interface TASK_STATE {
        public static final int FAIL = 3;
        public static final int ING = 1;
        public static final int SUCCESS = 2;
    }

    public interface TASK_STEP {
        public static final int CONVERT = 2000;
        public static final int DOWNLOAD_FROM_ROBOT = 2004;
        public static final int NOTIFY_UPLOAD = 2003;
        public static final int REQUEST_SET_PALLET = 2005;
        public static final int UPLOAD_TO_ROBOT = 2002;
        public static final int WRITE = 2001;
    }

    public interface Timeout {
        public static final int DELETE = 300000;
        public static final int DOWNLOAD = 300000;
        public static final int GET_MAP = 30000;
        public static final int GET_MAP_LIST = 60000;
        public static final int GET_REMOTE_MAP_MD5 = 60000;
        public static final int MINUTE = 60000;
        public static final int READ = 300000;
        public static final int RELOCATION = 60000;
        public static final int SET_MAP = 300000;
        public static final int SET_MAX_MAP = 900000;
        public static final int SWITCH_PALLET = 420000;
        public static final int SWITCH_PALLET_ALL = 4200000;
        public static final int UPGRADE_ALL = 3000000;
        public static final int UPGRADE_SINGLE_FILE = 300000;
        public static final int UPLOAD = 300000;
        public static final int UPLOAD_SUCCESS_NOTIFY = 300000;
        public static final int WRITE = 180000;
    }

    public interface UPLOAD_STEP {
        public static final int BAK_LOCAP_MAP = 3002;
        public static final int CALC_MAP_PATH = 3001;
        public static final int COPY_CLOUD_MAP_FILE = 3003;
        public static final int START = 3000;
        public static final int UN_ZIP_CLOUND_MAP = 3004;
        public static final int UPGRADE_MAP = 3005;
        public static final int UPLOAD_ING = 3006;
    }

    public interface Version {
        public static final int CURR = 2;
        public static final int DEFAULT = 0;
        public static final int V_1 = 1;
        public static final int V_1_1_0 = 1;
        public static final int V_2 = 2;
    }

    public interface WRITE {
        public static final int ALL = 0;
        public static final int INIT = 1;
        public static final int MAP_INFO = 1;
        public static final int POINTS = 2;
        public static final int QRCODES = 64;
        public static final int ROUTES = 16;
        public static final int TRACKS = 128;
        public static final int VIRTUAL_WALL = 256;
        public static final int ZONES = 512;
    }
}
