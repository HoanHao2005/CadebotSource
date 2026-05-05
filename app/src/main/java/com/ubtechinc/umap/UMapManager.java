package com.ubtechinc.umap;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.db.UMapDatabase;
import com.ubtechinc.umap.listener.IMapOperatedListener;
import com.ubtechinc.umap.module.IUMapDownloader;
import com.ubtechinc.umap.module.IUMapEditor;
import com.ubtechinc.umap.module.IUMapReader;
import com.ubtechinc.umap.module.IUMapUploader;
import com.ubtechinc.umap.module.UMapDownloader;
import com.ubtechinc.umap.module.UMapEditor;
import com.ubtechinc.umap.module.UMapOperateObserver;
import com.ubtechinc.umap.module.UMapReader;
import com.ubtechinc.umap.module.UMapRemoteDownloader;
import com.ubtechinc.umap.module.UMapRemoteEditor;
import com.ubtechinc.umap.module.UMapRemoteReader;
import com.ubtechinc.umap.module.UMapRemoteUploader;
import com.ubtechinc.umap.module.UMapUploader;
import com.ubtechinc.umap.task.TaskDispathcer;
import com.ubtechinc.umap.utils.MapFileUtils;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class UMapManager {
    Context context;
    private UMapDatabase db;
    String fileProviderAuth;
    private UMapOperateObserver mapOperateObserver;
    private boolean providerOwner;
    TaskDispathcer taskDispathcer;
    UMapDownloader uMapDownloader;
    UMapEditor uMapEditor;
    UMapReader uMapReader;
    UMapUploader uMapUploader;
    private IUMapDownloader umapRemoteDownloader;
    private IUMapEditor umapRemoteEditor;
    private IUMapReader umapRemoteReader;
    private IUMapUploader umapRemoteUploader;

    private UMapManager() {
    }

    private static class INSTANCE {
        static UMapManager sUMapManager = new UMapManager();

        private INSTANCE() {
        }
    }

    public static UMapManager getInstance() {
        return INSTANCE.sUMapManager;
    }

    public void init(Context context, String pProviderAuth, boolean providerOwner) {
        if (context == null) {
            return;
        }
        this.context = context.getApplicationContext();
        if (providerOwner) {
            this.providerOwner = true;
        } else {
            this.providerOwner = false;
            this.fileProviderAuth = pProviderAuth;
        }
    }

    public boolean isFileProviderOwner() {
        return this.providerOwner;
    }

    public boolean isProviderOwner() {
        return this.providerOwner;
    }

    public String getProviderAuth() {
        File file;
        if (!this.providerOwner) {
            return this.fileProviderAuth;
        }
        if (TextUtils.isEmpty(this.fileProviderAuth)) {
            try {
                ApplicationInfo appInfo = this.context.getPackageManager().getApplicationInfo(this.context.getPackageName(), 128);
                this.fileProviderAuth = appInfo.metaData.getString(UMapConst.PROVIDE_AUTH_NAME);
            } catch (Throwable e) {
                e.printStackTrace();
            }
        }
        String result = this.fileProviderAuth;
        if (TextUtils.isEmpty(result) && (file = MapFileUtils.getMapsDir(this.context)) != null) {
            return file.getAbsolutePath();
        }
        return result;
    }

    public synchronized TaskDispathcer getTaskDispathcer() {
        if (this.taskDispathcer == null) {
            this.taskDispathcer = new TaskDispathcer();
        }
        return this.taskDispathcer;
    }

    public Context getContext() {
        return this.context;
    }

    public synchronized IUMapReader getReader() {
        if (!isProviderOwner()) {
            return getUMapReaderClient();
        }
        return getUMapReaderServer();
    }

    public synchronized IUMapEditor getEditor() {
        if (!isProviderOwner()) {
            return getEditorClient();
        }
        return getEditorServer();
    }

    public synchronized IUMapUploader getUploader() {
        if (!isProviderOwner()) {
            return getUploaderClient();
        }
        return getUploaderServer();
    }

    public synchronized IUMapDownloader getDownloader() {
        if (!isProviderOwner()) {
            return getDownloaderClient();
        }
        return getDownloaderServer();
    }

    public synchronized IUMapReader getUMapReaderServer() {
        if (this.uMapReader == null) {
            this.uMapReader = new UMapReader();
        }
        return this.uMapReader;
    }

    public synchronized UMapEditor getEditorServer() {
        if (this.uMapEditor == null) {
            this.uMapEditor = new UMapEditor();
        }
        return this.uMapEditor;
    }

    public synchronized UMapUploader getUploaderServer() {
        if (this.uMapUploader == null) {
            this.uMapUploader = new UMapUploader();
        }
        return this.uMapUploader;
    }

    public synchronized UMapDownloader getDownloaderServer() {
        if (this.uMapDownloader == null) {
            this.uMapDownloader = new UMapDownloader();
        }
        return this.uMapDownloader;
    }

    public synchronized IUMapReader getUMapReaderClient() {
        if (this.umapRemoteReader == null) {
            this.umapRemoteReader = new UMapRemoteReader();
        }
        return this.umapRemoteReader;
    }

    public synchronized IUMapEditor getEditorClient() {
        if (this.umapRemoteEditor == null) {
            this.umapRemoteEditor = new UMapRemoteEditor();
        }
        return this.umapRemoteEditor;
    }

    public synchronized IUMapUploader getUploaderClient() {
        if (this.umapRemoteUploader == null) {
            this.umapRemoteUploader = new UMapRemoteUploader();
        }
        return this.umapRemoteUploader;
    }

    public synchronized IUMapDownloader getDownloaderClient() {
        if (this.umapRemoteDownloader == null) {
            this.umapRemoteDownloader = new UMapRemoteDownloader();
        }
        return this.umapRemoteDownloader;
    }

    public UMapDatabase getDB() {
        return this.db;
    }

    private void initMapOperateObserver() {
        if (this.mapOperateObserver == null) {
            synchronized (UMapOperateObserver.class) {
                if (this.mapOperateObserver == null) {
                    this.mapOperateObserver = new UMapOperateObserver();
                }
            }
        }
    }

    public UMapOperateObserver getMapOperateObserver() {
        initMapOperateObserver();
        return this.mapOperateObserver;
    }

    public void addMapOperateListener(IMapOperatedListener listener) {
        if (listener == null) {
            return;
        }
        initMapOperateObserver();
        this.mapOperateObserver.addMapOperateListener(listener);
    }

    public void removeMapOperateListener(IMapOperatedListener listener) {
        if (listener == null) {
            return;
        }
        if (this.mapOperateObserver == null) {
            synchronized (UMapOperateObserver.class) {
                if (this.mapOperateObserver == null) {
                    return;
                }
            }
        }
        this.mapOperateObserver.removeMapOperateListener(listener);
    }

    public void clearMapOperateListener() {
        if (this.mapOperateObserver == null) {
            synchronized (UMapOperateObserver.class) {
                if (this.mapOperateObserver == null) {
                    return;
                }
            }
        }
        this.mapOperateObserver.clearMapOperateListener();
    }
}
