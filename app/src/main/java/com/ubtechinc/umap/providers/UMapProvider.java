package com.ubtechinc.umap.providers;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ubtechinc.coreservice.robotcontrol.message.map.Location;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.callback.IUMapCallback;
import com.ubtechinc.umap.callback.IUMapProgressCallback;
import com.ubtechinc.umap.request.BaseRequest;
import com.ubtechinc.umap.request.DownloadRequest;
import com.ubtechinc.umap.request.ModifyMapNameRequest;
import com.ubtechinc.umap.request.ReadRequest;
import com.ubtechinc.umap.request.RelocationRequest;
import com.ubtechinc.umap.request.UploadRequest;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.RunTask;
import com.ubtechinc.umap.utils.MapFileUtils;

/* JADX INFO: loaded from: classes.dex */
public class UMapProvider extends ContentProvider {
    public static final Uri DELETE_URI;
    public static final Uri DOWNLOAD_URI;
    public static String HOST = "com.ubtechinc.delivery.settings.umap.contentprovider";
    public static final Uri HOST_URI;
    public static final String KEY_RESPONSE = "key_response";
    public static final Uri MODIFY_MAP_NAME_URI;
    private static final int OP_TYPE_DELETE = 300;
    private static final int OP_TYPE_DOWNLOAD = 500;
    private static final int OP_TYPE_MODIFY_MAP_NAME = 800;
    private static final int OP_TYPE_READ = 1;
    private static final int OP_TYPE_RELOCATION = 900;
    private static final int OP_TYPE_UPGRADE_ALL_MAP = 701;
    private static final int OP_TYPE_UPGRADE_MAP = 700;
    private static final int OP_TYPE_UPLOAD = 400;
    private static final int OP_TYPE_USE_MAP = 600;
    private static final int OP_TYPE_WRITE = 200;
    public static final String PATH_DELETE = "delete";
    public static final String PATH_DOWNLOAD = "download";
    public static final String PATH_MODIFY_MAP_NAME = "modify_map_name";
    public static final String PATH_READ = "read";
    public static final String PATH_RELOCATION = "relocation";
    public static final String PATH_UPGRADE_ALL_MAP = "upgrade_all_map";
    public static final String PATH_UPGRADE_MAP = "upgrade_map";
    public static final String PATH_UPLOAD = "upload";
    public static final String PATH_USE_MAP = "use_map";
    public static final String PATH_WRITE = "write";
    public static final Uri READ_URI;
    public static final Uri RELOCATION_URI;
    public static final Uri UPGRADE_ALL_MAP_URI;
    public static final Uri UPGRADE_MAP_URI;
    public static final Uri UPLOAD_URI;
    public static final Uri USE_MAP_URI;
    public static final Uri WRITE_URI;
    private static final UriMatcher uriMatcher;

    static {
        UriMatcher uriMatcher2 = new UriMatcher(-1);
        uriMatcher = uriMatcher2;
        Uri uri = Uri.parse("content://" + HOST);
        HOST_URI = uri;
        READ_URI = Uri.withAppendedPath(uri, PATH_READ);
        WRITE_URI = Uri.withAppendedPath(uri, PATH_WRITE);
        DELETE_URI = Uri.withAppendedPath(uri, PATH_DELETE);
        UPLOAD_URI = Uri.withAppendedPath(uri, PATH_UPLOAD);
        DOWNLOAD_URI = Uri.withAppendedPath(uri, PATH_DOWNLOAD);
        USE_MAP_URI = Uri.withAppendedPath(uri, PATH_USE_MAP);
        UPGRADE_MAP_URI = Uri.withAppendedPath(uri, PATH_UPGRADE_MAP);
        UPGRADE_ALL_MAP_URI = Uri.withAppendedPath(uri, PATH_UPGRADE_ALL_MAP);
        MODIFY_MAP_NAME_URI = Uri.withAppendedPath(uri, PATH_MODIFY_MAP_NAME);
        RELOCATION_URI = Uri.withAppendedPath(uri, PATH_RELOCATION);
        uriMatcher2.addURI(HOST, PATH_READ, 1);
        uriMatcher2.addURI(HOST, PATH_WRITE, 200);
        uriMatcher2.addURI(HOST, PATH_DELETE, 300);
        uriMatcher2.addURI(HOST, PATH_UPLOAD, OP_TYPE_UPLOAD);
        uriMatcher2.addURI(HOST, PATH_DOWNLOAD, OP_TYPE_DOWNLOAD);
        uriMatcher2.addURI(HOST, PATH_USE_MAP, 600);
        uriMatcher2.addURI(HOST, PATH_UPGRADE_MAP, 700);
        uriMatcher2.addURI(HOST, PATH_UPGRADE_ALL_MAP, 701);
        uriMatcher2.addURI(HOST, PATH_MODIFY_MAP_NAME, OP_TYPE_MODIFY_MAP_NAME);
        uriMatcher2.addURI(HOST, PATH_RELOCATION, 900);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        final ReadRequest readRequest;
        final Gson gson = new Gson();
        String[] cols = {KEY_RESPONSE};
        final BaseResponse backResponse = new BaseResponse();
        final MatrixCursor cursor = new MatrixCursor(cols, 1);
        final Object lock = new Object();
        if (TextUtils.isEmpty(selection)) {
            backResponse.setCode(300);
            backResponse.setMessage("params error");
            return null;
        }
        switch (uriMatcher.match(uri)) {
            case 1:
                try {
                    readRequest = (ReadRequest) gson.fromJson(selection, ReadRequest.class);
                    try {
                        backResponse.setOriginRequest(readRequest);
                    } catch (Throwable th) {
                        e = th;
                    }
                } catch (Throwable th2) {
                    e = th2;
                }
                try {
                    RunTask runTask = UMapManager.getInstance().getReader().newReadMapTask(readRequest, new IUMapCallback<BaseResponse<ReadRequest, Object>>() { // from class: com.ubtechinc.umap.providers.UMapProvider.1
                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onStart() {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onSuccess(BaseResponse<ReadRequest, Object> response) {
                            String jsonStr = gson.toJson(response);
                            Object[] values = {jsonStr};
                            MapFileUtils.generateMapFolderPermission(UMapManager.getInstance().getContext(), readRequest.getMapId(), readRequest.getToPackage(), UMapManager.getInstance().getProviderAuth(), true, false);
                            cursor.addRow(values);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onFail(CodeException exception) {
                            BaseResponse<ReadRequest, Object> backResponse2 = new BaseResponse<>();
                            String msg = exception.getStateMsg();
                            if (TextUtils.isEmpty(msg)) {
                                msg = exception.getMessage();
                            }
                            backResponse2.setCode(exception.getCode());
                            backResponse2.setMessage(msg);
                            String jsonStr = gson.toJson(backResponse2);
                            Object[] values = {jsonStr};
                            cursor.addRow(values);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }
                    });
                    runTask.execute();
                    synchronized (lock) {
                        lock.wait();
                        break;
                    }
                } catch (Throwable th3) {
                    e = th3;
                    e.printStackTrace();
                    backResponse.setCode(3);
                    String msg = e.getMessage();
                    backResponse.setMessage(msg);
                }
                return cursor;
            case 200:
                try {
                    WriteRequest writeRequest = (WriteRequest) gson.fromJson(selection, WriteRequest.class);
                    backResponse.setOriginRequest(writeRequest);
                    RunTask runTask2 = UMapManager.getInstance().getEditor().newWriteMapTask(writeRequest, new IUMapCallback<BaseResponse>() { // from class: com.ubtechinc.umap.providers.UMapProvider.4
                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onStart() {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onSuccess(BaseResponse response) {
                            backResponse.updateByResponse(response);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onFail(CodeException exception) {
                            String msg2 = exception.getStateMsg();
                            if (TextUtils.isEmpty(msg2)) {
                                msg2 = exception.getMessage();
                            }
                            backResponse.setCode(exception.getCode());
                            backResponse.setMessage(msg2);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }
                    });
                    runTask2.execute();
                    synchronized (lock) {
                        lock.wait();
                        break;
                    }
                } catch (Throwable e) {
                    e.printStackTrace();
                    backResponse.setCode(3);
                    String msg2 = e.getMessage();
                    backResponse.setMessage(msg2);
                }
                return cursor;
            case 300:
                try {
                    BaseRequest deleteRequest = (BaseRequest) gson.fromJson(selection, BaseRequest.class);
                    backResponse.setOriginRequest(deleteRequest);
                    RunTask runTask3 = UMapManager.getInstance().getEditor().newDeleteMapTask(deleteRequest, new IUMapCallback<BaseResponse>() { // from class: com.ubtechinc.umap.providers.UMapProvider.2
                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onStart() {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onSuccess(BaseResponse response) {
                            String jsonStr = gson.toJson(response);
                            Object[] values = {jsonStr};
                            cursor.addRow(values);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onFail(CodeException exception) {
                            BaseResponse<ReadRequest, Object> backResponse2 = new BaseResponse<>();
                            String msg3 = exception.getStateMsg();
                            if (TextUtils.isEmpty(msg3)) {
                                msg3 = exception.getMessage();
                            }
                            backResponse2.setCode(exception.getCode());
                            backResponse2.setMessage(msg3);
                            String jsonStr = gson.toJson(backResponse2);
                            Object[] values = {jsonStr};
                            cursor.addRow(values);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }
                    });
                    runTask3.execute();
                    synchronized (lock) {
                        lock.wait();
                        break;
                    }
                } catch (Throwable e2) {
                    e2.printStackTrace();
                    backResponse.setCode(3);
                    String msg3 = e2.getMessage();
                    backResponse.setMessage(msg3);
                }
                return cursor;
            case OP_TYPE_UPLOAD /* 400 */:
                try {
                    UploadRequest uploadRequest = (UploadRequest) gson.fromJson(selection, UploadRequest.class);
                    backResponse.setOriginRequest(uploadRequest);
                    RunTask runTask4 = UMapManager.getInstance().getUploader().newUploadMapToRobotTask(uploadRequest, new IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>>() { // from class: com.ubtechinc.umap.providers.UMapProvider.5
                        @Override // com.ubtechinc.umap.callback.IUMapProgressCallback
                        public void onProgressChange(UploadRequest request, float process) {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onStart() {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onSuccess(BaseResponse<UploadRequest, Boolean> response) {
                            backResponse.updateByResponse(response);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onFail(CodeException exception) {
                            String msg4 = exception.getStateMsg();
                            if (TextUtils.isEmpty(msg4)) {
                                msg4 = exception.getMessage();
                            }
                            backResponse.setCode(exception.getCode());
                            backResponse.setMessage(msg4);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }
                    });
                    runTask4.execute();
                    synchronized (lock) {
                        lock.wait();
                        break;
                    }
                } catch (Throwable e3) {
                    e3.printStackTrace();
                    backResponse.setCode(3);
                    String msg4 = e3.getMessage();
                    backResponse.setMessage(msg4);
                }
                return cursor;
            case OP_TYPE_DOWNLOAD /* 500 */:
                try {
                    DownloadRequest downloadRequest = (DownloadRequest) gson.fromJson(selection, DownloadRequest.class);
                    backResponse.setOriginRequest(downloadRequest);
                    RunTask runTask5 = UMapManager.getInstance().getDownloader().newDownloadMapFromRobotTask(downloadRequest, new IUMapProgressCallback<DownloadRequest, BaseResponse<DownloadRequest, Boolean>>() { // from class: com.ubtechinc.umap.providers.UMapProvider.6
                        @Override // com.ubtechinc.umap.callback.IUMapProgressCallback
                        public void onProgressChange(DownloadRequest request, float process) {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onStart() {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onSuccess(BaseResponse<DownloadRequest, Boolean> response) {
                            backResponse.updateByResponse(response);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onFail(CodeException exception) {
                            String msg5 = exception.getStateMsg();
                            if (TextUtils.isEmpty(msg5)) {
                                msg5 = exception.getMessage();
                            }
                            backResponse.setCode(exception.getCode());
                            backResponse.setMessage(msg5);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }
                    });
                    runTask5.execute();
                    synchronized (lock) {
                        lock.wait();
                        break;
                    }
                } catch (Throwable e4) {
                    e4.printStackTrace();
                    backResponse.setCode(3);
                    String msg5 = e4.getMessage();
                    backResponse.setMessage(msg5);
                }
                return cursor;
            case 600:
                try {
                    WriteRequest useMapRequest = (WriteRequest) gson.fromJson(selection, WriteRequest.class);
                    backResponse.setOriginRequest(useMapRequest);
                    RunTask runTask6 = UMapManager.getInstance().getEditor().useMap(useMapRequest, new IUMapCallback<BaseResponse>() { // from class: com.ubtechinc.umap.providers.UMapProvider.7
                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onStart() {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onSuccess(BaseResponse response) {
                            String jsonStr = gson.toJson(response);
                            Object[] values = {jsonStr};
                            cursor.addRow(values);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onFail(CodeException exception) {
                            BaseResponse<WriteRequest, Object> backResponse2 = new BaseResponse<>();
                            String msg6 = exception.getStateMsg();
                            if (TextUtils.isEmpty(msg6)) {
                                msg6 = exception.getMessage();
                            }
                            backResponse2.setCode(exception.getCode());
                            backResponse2.setMessage(msg6);
                            String jsonStr = gson.toJson(backResponse2);
                            Object[] values = {jsonStr};
                            cursor.addRow(values);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }
                    });
                    runTask6.execute();
                    synchronized (lock) {
                        lock.wait();
                        break;
                    }
                } catch (Throwable e5) {
                    e5.printStackTrace();
                    backResponse.setCode(3);
                    String msg6 = e5.getMessage();
                    backResponse.setMessage(msg6);
                }
                return cursor;
            case OP_TYPE_MODIFY_MAP_NAME /* 800 */:
                try {
                    ModifyMapNameRequest modifyRequest = (ModifyMapNameRequest) gson.fromJson(selection, ModifyMapNameRequest.class);
                    backResponse.setOriginRequest(modifyRequest);
                    RunTask runTask7 = UMapManager.getInstance().getEditor().modifyMapName(modifyRequest, new IUMapCallback<BaseResponse<? extends BaseRequest, String>>() { // from class: com.ubtechinc.umap.providers.UMapProvider.3
                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onStart() {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onSuccess(BaseResponse<? extends BaseRequest, String> response) {
                            String jsonStr = gson.toJson(response);
                            Object[] values = {jsonStr};
                            cursor.addRow(values);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onFail(CodeException exception) {
                            BaseResponse<ReadRequest, Object> backResponse2 = new BaseResponse<>();
                            String msg7 = exception.getStateMsg();
                            if (TextUtils.isEmpty(msg7)) {
                                msg7 = exception.getMessage();
                            }
                            backResponse2.setCode(exception.getCode());
                            backResponse2.setMessage(msg7);
                            String jsonStr = gson.toJson(backResponse2);
                            Object[] values = {jsonStr};
                            cursor.addRow(values);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }
                    });
                    runTask7.execute();
                    synchronized (lock) {
                        lock.wait();
                        break;
                    }
                } catch (Throwable e6) {
                    e6.printStackTrace();
                    backResponse.setCode(3);
                    String msg7 = e6.getMessage();
                    backResponse.setMessage(msg7);
                }
                return cursor;
            case 900:
                try {
                    RelocationRequest relocationRequest = (RelocationRequest) gson.fromJson(selection, RelocationRequest.class);
                    backResponse.setOriginRequest(relocationRequest);
                    RunTask runTask8 = UMapManager.getInstance().getEditor().newRelocationTask(relocationRequest, new IUMapCallback<BaseResponse<RelocationRequest, Location>>() { // from class: com.ubtechinc.umap.providers.UMapProvider.8
                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onStart() {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onSuccess(BaseResponse<RelocationRequest, Location> response) {
                            String jsonStr = gson.toJson(response);
                            Object[] values = {jsonStr};
                            cursor.addRow(values);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onFail(CodeException exception) {
                            BaseResponse<ReadRequest, Object> backResponse2 = new BaseResponse<>();
                            String msg8 = exception.getStateMsg();
                            if (TextUtils.isEmpty(msg8)) {
                                msg8 = exception.getMessage();
                            }
                            backResponse2.setCode(exception.getCode());
                            backResponse2.setMessage(msg8);
                            String jsonStr = gson.toJson(backResponse2);
                            Object[] values = {jsonStr};
                            cursor.addRow(values);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }
                    });
                    runTask8.execute();
                    synchronized (lock) {
                        lock.wait();
                        break;
                    }
                } catch (Throwable e7) {
                    e7.printStackTrace();
                    backResponse.setCode(3);
                    String msg8 = e7.getMessage();
                    backResponse.setMessage(msg8);
                }
                return cursor;
            default:
                backResponse.setCode(6);
                backResponse.setMessage("operate not support");
                String jsonStr = gson.toJson(backResponse);
                Object[] values = {jsonStr};
                cursor.addRow(values);
                return cursor;
        }
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        final Gson gson = new Gson();
        BaseResponse backResponse = new BaseResponse();
        final Object lock = new Object();
        String[] cols = {KEY_RESPONSE};
        final MatrixCursor cursor = new MatrixCursor(cols, 1);
        switch (uriMatcher.match(uri)) {
            case 300:
                try {
                    BaseRequest deleteRequest = (BaseRequest) gson.fromJson(selection, BaseRequest.class);
                    backResponse.setOriginRequest(deleteRequest);
                    RunTask runTask = UMapManager.getInstance().getEditor().newDeleteMapTask(deleteRequest, new IUMapCallback<BaseResponse>() { // from class: com.ubtechinc.umap.providers.UMapProvider.9
                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onStart() {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onSuccess(BaseResponse response) {
                            String jsonStr = gson.toJson(response);
                            Object[] values = {jsonStr};
                            cursor.addRow(values);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onFail(CodeException exception) {
                            BaseResponse<ReadRequest, Object> backResponse2 = new BaseResponse<>();
                            String msg = exception.getStateMsg();
                            if (TextUtils.isEmpty(msg)) {
                                msg = exception.getMessage();
                            }
                            backResponse2.setCode(exception.getCode());
                            backResponse2.setMessage(msg);
                            String jsonStr = gson.toJson(backResponse2);
                            Object[] values = {jsonStr};
                            cursor.addRow(values);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }
                    });
                    runTask.execute();
                    synchronized (lock) {
                        lock.wait();
                        break;
                    }
                } catch (Throwable e) {
                    e.printStackTrace();
                    backResponse.setCode(3);
                    String msg = e.getMessage();
                    backResponse.setMessage(msg);
                }
                break;
            default:
                backResponse.setCode(6);
                backResponse.setMessage("operate not support");
                break;
        }
        int result = backResponse.isSuccess() ? 1 : -1;
        return result;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        final Gson gson = new Gson();
        final BaseResponse backResponse = new BaseResponse();
        final Object lock = new Object();
        String[] cols = {KEY_RESPONSE};
        final MatrixCursor cursor = new MatrixCursor(cols, 1);
        switch (uriMatcher.match(uri)) {
            case 200:
                try {
                    WriteRequest writeRequest = (WriteRequest) gson.fromJson(selection, WriteRequest.class);
                    backResponse.setOriginRequest(writeRequest);
                    RunTask runTask = UMapManager.getInstance().getEditor().newWriteMapTask(writeRequest, new IUMapCallback<BaseResponse>() { // from class: com.ubtechinc.umap.providers.UMapProvider.12
                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onStart() {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onSuccess(BaseResponse response) {
                            backResponse.updateByResponse(response);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onFail(CodeException exception) {
                            String msg = exception.getStateMsg();
                            if (TextUtils.isEmpty(msg)) {
                                msg = exception.getMessage();
                            }
                            backResponse.setCode(exception.getCode());
                            backResponse.setMessage(msg);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }
                    });
                    runTask.execute();
                    synchronized (lock) {
                        lock.wait();
                        break;
                    }
                } catch (Throwable e) {
                    e.printStackTrace();
                    backResponse.setCode(3);
                    String msg = e.getMessage();
                    backResponse.setMessage(msg);
                }
                break;
            case 300:
                try {
                    BaseRequest deleteRequest = (BaseRequest) gson.fromJson(selection, BaseRequest.class);
                    backResponse.setOriginRequest(deleteRequest);
                    RunTask runTask2 = UMapManager.getInstance().getEditor().newDeleteMapTask(deleteRequest, new IUMapCallback<BaseResponse>() { // from class: com.ubtechinc.umap.providers.UMapProvider.10
                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onStart() {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onSuccess(BaseResponse response) {
                            String jsonStr = gson.toJson(response);
                            Object[] values2 = {jsonStr};
                            cursor.addRow(values2);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onFail(CodeException exception) {
                            BaseResponse<ReadRequest, Object> backResponse2 = new BaseResponse<>();
                            String msg2 = exception.getStateMsg();
                            if (TextUtils.isEmpty(msg2)) {
                                msg2 = exception.getMessage();
                            }
                            backResponse2.setCode(exception.getCode());
                            backResponse2.setMessage(msg2);
                            String jsonStr = gson.toJson(backResponse2);
                            Object[] values2 = {jsonStr};
                            cursor.addRow(values2);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }
                    });
                    runTask2.execute();
                    synchronized (lock) {
                        lock.wait();
                        break;
                    }
                } catch (Throwable e2) {
                    e2.printStackTrace();
                    backResponse.setCode(3);
                    String msg2 = e2.getMessage();
                    backResponse.setMessage(msg2);
                }
                break;
            case OP_TYPE_UPLOAD /* 400 */:
                try {
                    UploadRequest uploadRequest = (UploadRequest) gson.fromJson(selection, UploadRequest.class);
                    backResponse.setOriginRequest(uploadRequest);
                    RunTask runTask3 = UMapManager.getInstance().getUploader().newUploadMapToRobotTask(uploadRequest, new IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>>() { // from class: com.ubtechinc.umap.providers.UMapProvider.13
                        @Override // com.ubtechinc.umap.callback.IUMapProgressCallback
                        public void onProgressChange(UploadRequest request, float process) {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onStart() {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onSuccess(BaseResponse<UploadRequest, Boolean> response) {
                            backResponse.updateByResponse(response);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onFail(CodeException exception) {
                            String msg3 = exception.getStateMsg();
                            if (TextUtils.isEmpty(msg3)) {
                                msg3 = exception.getMessage();
                            }
                            backResponse.setCode(exception.getCode());
                            backResponse.setMessage(msg3);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }
                    });
                    runTask3.execute();
                    synchronized (lock) {
                        lock.wait();
                        break;
                    }
                } catch (Throwable e3) {
                    e3.printStackTrace();
                    backResponse.setCode(3);
                    String msg3 = e3.getMessage();
                    backResponse.setMessage(msg3);
                }
                break;
            case OP_TYPE_DOWNLOAD /* 500 */:
                try {
                    DownloadRequest downloadRequest = (DownloadRequest) gson.fromJson(selection, DownloadRequest.class);
                    backResponse.setOriginRequest(downloadRequest);
                    RunTask runTask4 = UMapManager.getInstance().getDownloader().newDownloadMapFromRobotTask(downloadRequest, new IUMapProgressCallback<DownloadRequest, BaseResponse<DownloadRequest, Boolean>>() { // from class: com.ubtechinc.umap.providers.UMapProvider.14
                        @Override // com.ubtechinc.umap.callback.IUMapProgressCallback
                        public void onProgressChange(DownloadRequest request, float process) {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onStart() {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onSuccess(BaseResponse<DownloadRequest, Boolean> response) {
                            backResponse.updateByResponse(response);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onFail(CodeException exception) {
                            String msg4 = exception.getStateMsg();
                            if (TextUtils.isEmpty(msg4)) {
                                msg4 = exception.getMessage();
                            }
                            backResponse.setCode(exception.getCode());
                            backResponse.setMessage(msg4);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }
                    });
                    runTask4.execute();
                    synchronized (lock) {
                        lock.wait();
                        break;
                    }
                } catch (Throwable e4) {
                    e4.printStackTrace();
                    backResponse.setCode(3);
                    String msg4 = e4.getMessage();
                    backResponse.setMessage(msg4);
                }
                break;
            case 600:
                try {
                    WriteRequest useMapRequest = (WriteRequest) gson.fromJson(selection, WriteRequest.class);
                    backResponse.setOriginRequest(useMapRequest);
                    RunTask runTask5 = UMapManager.getInstance().getEditor().useMap(useMapRequest, new IUMapCallback<BaseResponse>() { // from class: com.ubtechinc.umap.providers.UMapProvider.15
                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onStart() {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onSuccess(BaseResponse response) {
                            String jsonStr = gson.toJson(response);
                            Object[] values2 = {jsonStr};
                            cursor.addRow(values2);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onFail(CodeException exception) {
                            BaseResponse<WriteRequest, Object> backResponse2 = new BaseResponse<>();
                            String msg5 = exception.getStateMsg();
                            if (TextUtils.isEmpty(msg5)) {
                                msg5 = exception.getMessage();
                            }
                            backResponse2.setCode(exception.getCode());
                            backResponse2.setMessage(msg5);
                            String jsonStr = gson.toJson(backResponse2);
                            Object[] values2 = {jsonStr};
                            cursor.addRow(values2);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }
                    });
                    runTask5.execute();
                    synchronized (lock) {
                        lock.wait();
                        break;
                    }
                } catch (Throwable e5) {
                    e5.printStackTrace();
                    backResponse.setCode(3);
                    String msg5 = e5.getMessage();
                    backResponse.setMessage(msg5);
                }
                break;
            case OP_TYPE_MODIFY_MAP_NAME /* 800 */:
                try {
                    ModifyMapNameRequest modifyRequest = (ModifyMapNameRequest) gson.fromJson(selection, ModifyMapNameRequest.class);
                    backResponse.setOriginRequest(modifyRequest);
                    RunTask runTask6 = UMapManager.getInstance().getEditor().modifyMapName(modifyRequest, new IUMapCallback<BaseResponse<? extends BaseRequest, String>>() { // from class: com.ubtechinc.umap.providers.UMapProvider.11
                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onStart() {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onSuccess(BaseResponse<? extends BaseRequest, String> response) {
                            String jsonStr = gson.toJson(response);
                            Object[] values2 = {jsonStr};
                            cursor.addRow(values2);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onFail(CodeException exception) {
                            BaseResponse<ReadRequest, Object> backResponse2 = new BaseResponse<>();
                            String msg6 = exception.getStateMsg();
                            if (TextUtils.isEmpty(msg6)) {
                                msg6 = exception.getMessage();
                            }
                            backResponse2.setCode(exception.getCode());
                            backResponse2.setMessage(msg6);
                            String jsonStr = gson.toJson(backResponse2);
                            Object[] values2 = {jsonStr};
                            cursor.addRow(values2);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }
                    });
                    runTask6.execute();
                    synchronized (lock) {
                        lock.wait();
                        break;
                    }
                } catch (Throwable e6) {
                    e6.printStackTrace();
                    backResponse.setCode(3);
                    String msg6 = e6.getMessage();
                    backResponse.setMessage(msg6);
                }
                break;
            case 900:
                try {
                    RelocationRequest relocationRequest = (RelocationRequest) gson.fromJson(selection, RelocationRequest.class);
                    backResponse.setOriginRequest(relocationRequest);
                    RunTask runTask7 = UMapManager.getInstance().getEditor().newRelocationTask(relocationRequest, new IUMapCallback<BaseResponse<RelocationRequest, Location>>() { // from class: com.ubtechinc.umap.providers.UMapProvider.16
                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onStart() {
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onSuccess(BaseResponse<RelocationRequest, Location> response) {
                            String jsonStr = gson.toJson(response);
                            Object[] values2 = {jsonStr};
                            cursor.addRow(values2);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }

                        @Override // com.ubtechinc.umap.callback.IUMapCallback
                        public void onFail(CodeException exception) {
                            BaseResponse<ReadRequest, Object> backResponse2 = new BaseResponse<>();
                            String msg7 = exception.getStateMsg();
                            if (TextUtils.isEmpty(msg7)) {
                                msg7 = exception.getMessage();
                            }
                            backResponse2.setCode(exception.getCode());
                            backResponse2.setMessage(msg7);
                            String jsonStr = gson.toJson(backResponse2);
                            Object[] values2 = {jsonStr};
                            cursor.addRow(values2);
                            synchronized (lock) {
                                lock.notifyAll();
                            }
                        }
                    });
                    runTask7.execute();
                    synchronized (lock) {
                        lock.wait();
                        break;
                    }
                } catch (Throwable e7) {
                    e7.printStackTrace();
                    backResponse.setCode(3);
                    String msg7 = e7.getMessage();
                    backResponse.setMessage(msg7);
                }
                break;
            default:
                backResponse.setCode(6);
                backResponse.setMessage("operate not support");
                break;
        }
        int result = backResponse.isSuccess() ? 1 : -1;
        return result;
    }
}
