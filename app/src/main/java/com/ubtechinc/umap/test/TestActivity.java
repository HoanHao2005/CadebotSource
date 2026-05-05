package com.ubtechinc.umap.test;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ubtechinc.coreservice.robotcontrolsdk.RobotControlManager;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.FileUtils;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.delivery.common.utils.ThreadUtils;
import com.ubtechinc.umap.R;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.callback.IUMapCallback;
import com.ubtechinc.umap.callback.IUMapProgressCallback;
import com.ubtechinc.umap.data.Group;
import com.ubtechinc.umap.data.MapElementType;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.MapInfo;
import com.ubtechinc.umap.data.Path;
import com.ubtechinc.umap.data.Point;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.request.DownloadRequest;
import com.ubtechinc.umap.request.ReadRequest;
import com.ubtechinc.umap.request.UploadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.utils.MapEncoder;
import com.ubtechinc.umap.utils.MapFileUtils;
import com.ubtechinc.umap.utils.ZipUtils;
import java.io.File;
import java.io.FileDescriptor;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TestActivity extends AppCompatActivity {
    Bitmap bitmap;
    MapFileData readedMapData;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Context context = getApplicationContext();
        RobotControlManager.INSTANCE.get().init(context);
        RobotControlManager.INSTANCE.get().startMapService();
        setContentView(R.layout.umap_sdk_activity_test);
        UMapManager.getInstance().init(this, UMapConst.FileProvider.HOST, false);
        View.OnClickListener clickListener = new View.OnClickListener() { // from class: com.ubtechinc.umap.test.TestActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                int id = v.getId();
                if (id == R.id.btn_zip) {
                    TestActivity.this.doZip();
                    return;
                }
                if (id == R.id.btn_unzip) {
                    TestActivity.this.doUnZip();
                    return;
                }
                if (id == R.id.btn_read_all) {
                    TestActivity.this.doRealAll();
                    return;
                }
                if (id == R.id.btn_write_all) {
                    TestActivity.this.doWriteAll();
                    return;
                }
                if (id == R.id.btn_download) {
                    TestActivity.this.doDownload();
                    return;
                }
                if (id == R.id.btn_upload) {
                    TestActivity.this.doUpload();
                    return;
                }
                if (id == R.id.btn_delete) {
                    TestActivity.this.doDelete();
                    return;
                }
                if (id == R.id.btn_upgrade) {
                    TestActivity.this.doUpgrade();
                    return;
                }
                if (id == R.id.btn_get_map_info) {
                    TestActivity.this.doGetMapInfo();
                    return;
                }
                if (id == R.id.btn_get_points) {
                    TestActivity.this.doGetPoints();
                    return;
                }
                if (id == R.id.btn_get_points_by_type) {
                    TestActivity.this.doGetPointByType();
                    return;
                }
                if (id == R.id.btn_get_point) {
                    TestActivity.this.doGetPointById();
                    return;
                }
                if (id == R.id.btn_get_groups) {
                    TestActivity.this.getGroups();
                    return;
                }
                if (id == R.id.btn_get_routes) {
                    TestActivity.this.getRoutes();
                    return;
                }
                if (id == R.id.btn_get_route) {
                    TestActivity.this.getRoute();
                    return;
                }
                if (id == R.id.btn_get_md5) {
                    TestActivity.this.getMapMd5();
                    return;
                }
                if (id == R.id.btn_get_extras) {
                    TestActivity.this.getExtras();
                    return;
                }
                if (id == R.id.btn_get_version) {
                    TestActivity.this.getVersion();
                    return;
                }
                if (id == R.id.btn_get_pallet) {
                    TestActivity.this.getPalletSize();
                } else if (id == R.id.btn_set_map) {
                    TestActivity.this.setMap();
                } else if (id == R.id.btn_point_on_road) {
                    TestActivity.this.isPointOnRoadNetwork();
                }
            }
        };
        findViewById(R.id.btn_zip).setOnClickListener(clickListener);
        findViewById(R.id.btn_unzip).setOnClickListener(clickListener);
        findViewById(R.id.btn_read_all).setOnClickListener(clickListener);
        findViewById(R.id.btn_write_all).setOnClickListener(clickListener);
        findViewById(R.id.btn_download).setOnClickListener(clickListener);
        findViewById(R.id.btn_upload).setOnClickListener(clickListener);
        findViewById(R.id.btn_delete).setOnClickListener(clickListener);
        findViewById(R.id.btn_delete).setOnClickListener(clickListener);
        findViewById(R.id.btn_upgrade).setOnClickListener(clickListener);
        findViewById(R.id.btn_get_map_info).setOnClickListener(clickListener);
        findViewById(R.id.btn_get_points).setOnClickListener(clickListener);
        findViewById(R.id.btn_get_points_by_type).setOnClickListener(clickListener);
        findViewById(R.id.btn_get_point).setOnClickListener(clickListener);
        findViewById(R.id.btn_get_groups).setOnClickListener(clickListener);
        findViewById(R.id.btn_get_routes).setOnClickListener(clickListener);
        findViewById(R.id.btn_get_route).setOnClickListener(clickListener);
        findViewById(R.id.btn_get_md5).setOnClickListener(clickListener);
        findViewById(R.id.btn_get_extras).setOnClickListener(clickListener);
        findViewById(R.id.btn_get_version).setOnClickListener(clickListener);
        findViewById(R.id.btn_get_pallet).setOnClickListener(clickListener);
        findViewById(R.id.btn_set_map).setOnClickListener(clickListener);
        findViewById(R.id.btn_point_on_road).setOnClickListener(clickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doZip() {
        final File dir = MapFileUtils.getMapsDir(this);
        LogUtils.d("doZip dir = " + dir.getAbsolutePath());
        final String mapId = "b4daba66-530b-4e4b-b60b-696c16eb8950";
        ThreadUtils.INSTANCE.runInThread(new Runnable() { // from class: com.ubtechinc.umap.test.TestActivity.2
            @Override // java.lang.Runnable
            public void run() {
                boolean result = ZipUtils.tarGz(dir + File.separator + mapId, null).booleanValue();
                LogUtils.d(" TestActivity doZip result: " + result);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doUnZip() {
        final File dir = MapFileUtils.getMapsDir(this);
        LogUtils.d("doUnZip dir = " + dir.getAbsolutePath());
        final String mapId = "b4daba66-530b-4e4b-b60b-696c16eb8950";
        ThreadUtils.INSTANCE.runInThread(new Runnable() { // from class: com.ubtechinc.umap.test.TestActivity.3
            @Override // java.lang.Runnable
            public void run() {
                boolean result = ZipUtils.unTarGz(dir + File.separator + mapId + UMapConst.MAP_SUFFIX, null).booleanValue();
                LogUtils.d(" TestActivity doUnZip result: " + result);
            }
        });
    }

    private void recycelBitmap() {
        Bitmap bitmap = this.bitmap;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.bitmap.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMapImg(String path) {
        LogUtils.d("doRealAll showMapImg path: " + path);
        if (!TextUtils.isEmpty(path)) {
            FileDescriptor fis = FileUtils.getFileProviderDescriptor(this, path);
            recycelBitmap();
            try {
                this.bitmap = BitmapFactory.decodeFileDescriptor(fis);
            } catch (Throwable e) {
                e.printStackTrace();
            }
            showMapImgOnUiThread(this.bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMapImgOnUiThread(final Bitmap bitmap) {
        if (!ThreadUtils.INSTANCE.isInMain()) {
            ThreadUtils.INSTANCE.runInMain(new Runnable() { // from class: com.ubtechinc.umap.test.TestActivity.4
                @Override // java.lang.Runnable
                public void run() {
                    TestActivity.this.showMapImgOnUiThread(bitmap);
                }
            });
        } else if (bitmap != null) {
            ImageView iv = (ImageView) findViewById(R.id.iv_test);
            iv.setImageBitmap(bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doRealAll() {
        doRealAllInner(1);
    }

    private void doRealAllInner(final int index) {
        LogUtils.d(UMapConst.TAG, " TestActivity doRealAll index: " + index);
        UMapManager.getInstance().getReader().getMapData("a4604b55-2c0c-432d-9401-e48fae79f772", new IUMapCallback<BaseResponse<ReadRequest, MapFileData>>() { // from class: com.ubtechinc.umap.test.TestActivity.5
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity doRealAll onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, MapFileData> response) {
                Gson gson = new GsonBuilder().serializeNulls().create();
                String jsonStr = gson.toJson(response);
                LogUtils.d(UMapConst.TAG, " TestActivity doRealAll index: " + index + "; onSuccess: " + jsonStr);
                if (response != null) {
                    MapFileData logicMapData = response.getData();
                    TestActivity.this.readedMapData = logicMapData;
                    if (logicMapData != null) {
                        String path = logicMapData.getMapImgPath();
                        if (UMapManager.getInstance().isProviderOwner()) {
                            path = logicMapData.getMapImgProviderPath();
                        }
                        TestActivity.this.showMapImg(path);
                    }
                }
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " TestActivity doRealAll onFail index: " + index + ";  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doWriteAll() {
        for (int i = 0; i < 1; i++) {
            final int index = i;
            ThreadUtils.INSTANCE.runInThread(new Runnable() { // from class: com.ubtechinc.umap.test.TestActivity.6
                @Override // java.lang.Runnable
                public void run() {
                    TestActivity.this.doWriteAllInner(index);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doWriteAllInner(final int index) {
        LogUtils.d(" TestActivity doWriteAllInner index: " + index);
        MapFileUtils.generateMapImagePath(this, "67f6372d-4db4-46f4-8ea8-ff9ed20b630a");
        boolean setImg = false;
        int[][] mapImageData = null;
        try {
            mapImageData = MapEncoder.bitmapToMapData(this.bitmap);
            if (mapImageData != null && mapImageData.length > 0) {
                if (this.readedMapData != null) {
                    setImg = true;
                }
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
        UMapManager.getInstance().getEditor().writeMap(this.readedMapData, mapImageData, setImg, new IUMapCallback<BaseResponse>() { // from class: com.ubtechinc.umap.test.TestActivity.7
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d("doWriteAllInner onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse response) {
                LogUtils.d(" TestActivity  doWriteAllInner index: " + index + "; onSuccess: " + response.getData());
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(" TestActivity doWriteAllInner onFail index: " + index + ";  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doDownload() {
        for (int i = 0; i < 10; i++) {
            final int index = i;
            ThreadUtils.INSTANCE.runInThread(new Runnable() { // from class: com.ubtechinc.umap.test.TestActivity.8
                @Override // java.lang.Runnable
                public void run() {
                    TestActivity.this.doDownloadInner(index);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doDownloadInner(final int index) {
        LogUtils.d(UMapConst.TAG, " TestActivity doDownloadInner index: " + index);
        UMapManager.getInstance().getDownloader().downloadFromRobot("67f6372d-4db4-46f4-8ea8-ff9ed20b630a", new IUMapProgressCallback<DownloadRequest, BaseResponse<DownloadRequest, Boolean>>() { // from class: com.ubtechinc.umap.test.TestActivity.9
            @Override // com.ubtechinc.umap.callback.IUMapProgressCallback
            public void onProgressChange(DownloadRequest request, float process) {
                LogUtils.d(UMapConst.TAG, " TestActivity doDownloadInner onProgressChange process: " + process + ", isInMain: " + ThreadUtils.INSTANCE.isInMain());
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity doDownloadInner onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse response) {
                LogUtils.d(UMapConst.TAG, " TestActivity doDownloadInner index: " + index + "; onSuccess: " + response.getData());
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " TestActivity doDownloadInner onFail index: " + index + ";  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    protected void doUpload() {
        doUpload("67f6372d-4db4-46f4-8ea8-ff9ed20b630a");
        doUpload(UMapConst.SMALL_MAP_ID);
        doUpload("b22b19b2-4314-42c0-a041-0a87e1de8d4f");
    }

    protected void doUpload(String mapId) {
        for (int i = 0; i < 10; i++) {
            int index = i;
            doUploadInner(index, mapId);
        }
    }

    private void doUploadInner(final int index, final String mapId) {
        LogUtils.d(UMapConst.TAG, " TestActivity doUploadInner index: " + index + "; mapId: " + mapId);
        UMapManager.getInstance().getUploader().uploadMapToRobot(mapId, 56, false, new IUMapProgressCallback<UploadRequest, BaseResponse<UploadRequest, Boolean>>() { // from class: com.ubtechinc.umap.test.TestActivity.10
            @Override // com.ubtechinc.umap.callback.IUMapProgressCallback
            public void onProgressChange(UploadRequest request, float process) {
                LogUtils.d(UMapConst.TAG, " TestActivity doUploadInner onProgressChange process: " + process + ", isInMain: " + ThreadUtils.INSTANCE.isInMain());
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity doUploadInner onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse response) {
                LogUtils.d(UMapConst.TAG, " TestActivity doUploadInner index: " + index + "; mapId: " + mapId + "; onSuccess: " + response.getData());
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " TestActivity doUploadInner onFail index: " + index + "; mapId: " + mapId + ";  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    public void doDelete() {
        for (int i = 0; i < 1; i++) {
            final int index = i;
            ThreadUtils.INSTANCE.runInThread(new Runnable() { // from class: com.ubtechinc.umap.test.TestActivity.11
                @Override // java.lang.Runnable
                public void run() {
                    TestActivity.this.doDeleteInner(index);
                }
            });
        }
    }

    public void doDeleteInner(final int index) {
        LogUtils.d(UMapConst.TAG, " doUploadInner index: " + index);
        UMapManager.getInstance().getEditor().deleteMap(UMapConst.SMALL_MAP_ID, new IUMapCallback<BaseResponse>() { // from class: com.ubtechinc.umap.test.TestActivity.12
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity doDeleteInner onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse response) {
                LogUtils.d(UMapConst.TAG, " TestActivity doDeleteInner index: " + index + "; onSuccess: " + response.getData());
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " TestActivity doDeleteInner onFail index: " + index + ";  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doUpgrade() {
        LogUtils.d(UMapConst.TAG, " TestActivity doUpgrade index: 0");
        UMapManager.getInstance().getEditor().upgradeMap("67f6372d-4db4-46f4-8ea8-ff9ed20b630a", true, false, new IUMapCallback<BaseResponse>() { // from class: com.ubtechinc.umap.test.TestActivity.13
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity doUpgrade onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse response) {
                LogUtils.d(UMapConst.TAG, " TestActivity doUpgrade index: 0; onSuccess: " + response.getData());
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " TestActivity doUpgrade onFail index: 0;  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    public void doGetMapInfo() {
        LogUtils.d(UMapConst.TAG, " TestActivity doGetMapInfo index: 0");
        UMapManager.getInstance().getReader().getMapInfo("f82f823b-65f0-4c76-818d-26a222a44de8", new IUMapCallback<BaseResponse<ReadRequest, MapInfo>>() { // from class: com.ubtechinc.umap.test.TestActivity.14
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity doGetMapInfo onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, MapInfo> response) {
                Gson gson = new GsonBuilder().serializeNulls().create();
                String jsonStr = gson.toJson(response);
                LogUtils.d(UMapConst.TAG, " TestActivity doGetMapInfo  onSuccess: " + jsonStr);
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " TestActivity doGetMapInfo onFail index: 0;  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetPoints() {
        LogUtils.d(UMapConst.TAG, " TestActivity doGetPoints index: 0");
        UMapManager.getInstance().getReader().getPoints("f82f823b-65f0-4c76-818d-26a222a44de8", new IUMapCallback<BaseResponse<ReadRequest, List<Point>>>() { // from class: com.ubtechinc.umap.test.TestActivity.15
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity doGetPoints onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, List<Point>> response) {
                Gson gson = new GsonBuilder().serializeNulls().create();
                String jsonStr = gson.toJson(response);
                LogUtils.d(UMapConst.TAG, " TestActivity doGetPoints  onSuccess: " + jsonStr);
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " TestActivity doGetPoints onFail index: 0;  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetPointByType() {
        LogUtils.d(UMapConst.TAG, " TestActivity doGetPoints index: 0");
        String[] types = {MapElementType.POINT_ANCHOR_POINT};
        UMapManager.getInstance().getReader().getPointsByType("f82f823b-65f0-4c76-818d-26a222a44de8", types, new IUMapCallback<BaseResponse<ReadRequest, List<Point>>>() { // from class: com.ubtechinc.umap.test.TestActivity.16
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity doGetPointByType onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, List<Point>> response) {
                Gson gson = new GsonBuilder().serializeNulls().create();
                String jsonStr = gson.toJson(response);
                LogUtils.d(UMapConst.TAG, " TestActivity doGetPointByType  onSuccess: " + jsonStr);
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " TestActivity doGetPointByType onFail index: 0;  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetPointById() {
        LogUtils.d(UMapConst.TAG, " TestActivity doGetPoints index: 0");
        UMapManager.getInstance().getReader().getPointById("f82f823b-65f0-4c76-818d-26a222a44de8", "be97af1d-2b9d-4f98-9f45-eaa253f109d5,1300,,", new IUMapCallback<BaseResponse<ReadRequest, Point>>() { // from class: com.ubtechinc.umap.test.TestActivity.17
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity doGetPointById onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, Point> response) {
                Gson gson = new GsonBuilder().serializeNulls().create();
                String jsonStr = gson.toJson(response);
                LogUtils.d(UMapConst.TAG, " TestActivity doGetPointById  onSuccess: " + jsonStr);
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " TestActivity doGetPointById onFail index: 0;  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getGroups() {
        LogUtils.d(UMapConst.TAG, " TestActivity doGetPoints index: 0");
        UMapManager.getInstance().getReader().getGroups("f82f823b-65f0-4c76-818d-26a222a44de8", new IUMapCallback<BaseResponse<ReadRequest, List<Group>>>() { // from class: com.ubtechinc.umap.test.TestActivity.18
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity getGroups onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, List<Group>> response) {
                Gson gson = new GsonBuilder().serializeNulls().create();
                String jsonStr = gson.toJson(response);
                LogUtils.d(UMapConst.TAG, " TestActivity getGroups  onSuccess: " + jsonStr);
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " TestActivity getGroups onFail index: 0;  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getRoutes() {
        LogUtils.d(UMapConst.TAG, " TestActivity getRoutes index: 0");
        UMapManager.getInstance().getReader().getRoutes("f82f823b-65f0-4c76-818d-26a222a44de8", new IUMapCallback<BaseResponse<ReadRequest, List<Path>>>() { // from class: com.ubtechinc.umap.test.TestActivity.19
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity getRoutes onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, List<Path>> response) {
                Gson gson = new GsonBuilder().serializeNulls().create();
                String jsonStr = gson.toJson(response);
                LogUtils.d(UMapConst.TAG, " TestActivity getRoutes  onSuccess: " + jsonStr);
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " TestActivity getRoutes onFail index: 0;  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getRoute() {
        LogUtils.d(UMapConst.TAG, " TestActivity getRoutes index: 0");
        UMapManager.getInstance().getReader().getRoute("f82f823b-65f0-4c76-818d-26a222a44de8", "5c19aee2a537450994e5318d104ef2d9-1702297433899-3802", new IUMapCallback<BaseResponse<ReadRequest, Path>>() { // from class: com.ubtechinc.umap.test.TestActivity.20
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity getRoute onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, Path> response) {
                Gson gson = new GsonBuilder().serializeNulls().create();
                String jsonStr = gson.toJson(response);
                LogUtils.d(UMapConst.TAG, " TestActivity getRoute  onSuccess: " + jsonStr);
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " TestActivity getRoute onFail index: 0;  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getMapMd5() {
        LogUtils.d(UMapConst.TAG, " TestActivity getMapMd5 index: 0");
        UMapManager.getInstance().getReader().getMapMd5("f82f823b-65f0-4c76-818d-26a222a44de8", new IUMapCallback<BaseResponse<ReadRequest, String>>() { // from class: com.ubtechinc.umap.test.TestActivity.21
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity getMapMd5 onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, String> response) {
                LogUtils.d(UMapConst.TAG, " TestActivity getMapMd5  onSuccess: " + (response == null ? null : response.getData()));
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " TestActivity getMapMd5 onFail index: 0;  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getExtras() {
        LogUtils.d(UMapConst.TAG, " TestActivity getExtras index: 0");
        UMapManager.getInstance().getReader().getMapExtras("f82f823b-65f0-4c76-818d-26a222a44de8", new IUMapCallback<BaseResponse<ReadRequest, MapFileData.Extras>>() { // from class: com.ubtechinc.umap.test.TestActivity.22
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity getExtras onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, MapFileData.Extras> response) {
                Gson gson = new GsonBuilder().serializeNulls().create();
                String jsonStr = gson.toJson(response);
                LogUtils.d(UMapConst.TAG, " TestActivity getExtras  onSuccess: " + jsonStr);
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " TestActivity getExtras onFail index: 0;  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getVersion() {
        LogUtils.d(UMapConst.TAG, " TestActivity getVersion index: 0");
        UMapManager.getInstance().getReader().getMapVersion("f82f823b-65f0-4c76-818d-26a222a44de8", new IUMapCallback<BaseResponse<ReadRequest, Integer>>() { // from class: com.ubtechinc.umap.test.TestActivity.23
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity getVersion onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, Integer> response) {
                LogUtils.d(UMapConst.TAG, " TestActivity getVersion  onSuccess: " + (response == null ? null : response.getData()));
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " TestActivity getVersion onFail index: 0;  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getPalletSize() {
        LogUtils.d(UMapConst.TAG, " TestActivity getPalletSize index: 0");
        UMapManager.getInstance().getReader().getPalletSize("fd11fa19a4c64603b00ad6d22d6b62e4-1703072034580-801431", new IUMapCallback<BaseResponse<ReadRequest, Integer>>() { // from class: com.ubtechinc.umap.test.TestActivity.24
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity  getPalletSize onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, Integer> response) {
                LogUtils.d(UMapConst.TAG, " TestActivity  getPalletSize  onSuccess: " + (response == null ? null : response.getData()));
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " TestActivity  getPalletSize onFail index: 0;  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMap() {
        LogUtils.d(UMapConst.TAG, " TestActivity setMap index: 0");
        UMapManager.getInstance().getEditor().useMap("b22b19b2-4314-42c0-a041-0a87e1de8d4f", new IUMapCallback<BaseResponse>() { // from class: com.ubtechinc.umap.test.TestActivity.25
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity setMap onStart: ");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse response) {
                LogUtils.d(UMapConst.TAG, " TestActivity setMap  onSuccess: " + (response == null ? null : response.getData()));
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " setMap onFail index: 0;  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void isPointOnRoadNetwork() {
        final String pointId = "a1bdeb75f924498dbe2b464be7238461-1711349530419-497661";
        LogUtils.d(UMapConst.TAG, " TestActivity isPointOnRoadNetwork index: 0");
        UMapManager.getInstance().getReader().isPointOnRoadNetwork("23f8544f19be491eafa4bfcbeef677fb-1711165272998-555625", "a1bdeb75f924498dbe2b464be7238461-1711349530419-497661", new IUMapCallback<BaseResponse<ReadRequest, Boolean>>() { // from class: com.ubtechinc.umap.test.TestActivity.26
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
                LogUtils.d(UMapConst.TAG, " TestActivity isPointOnRoadNetwork onStart: pointId：" + pointId);
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, Boolean> response) {
                LogUtils.d(UMapConst.TAG, " TestActivity isPointOnRoadNetwork  onSuccess: " + (response == null ? null : response.getData()) + "; pointId：" + pointId);
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.d(UMapConst.TAG, " isPointOnRoadNetwork  + pointId：" + pointId + "; onFail index: 0;  code : " + exception.getCode() + "; message: " + exception.getMessage());
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        recycelBitmap();
    }
}
