package com.ubtechinc.umap.task.read;

import android.net.Uri;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.delivery.common.utils.ThreadUtils;
import com.ubtechinc.umap.callback.IUMapCallback;
import com.ubtechinc.umap.data.LocalMapData;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.request.BaseRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class GetLocalMapTask extends BaseUMapTask<BaseRequest, BaseResponse<BaseRequest, List<LocalMapData>>> {
    private static final String AUTOHORITY = "com.ubtechinc.delivery.settings.provider.mapprovider";
    private static final String SHOP_LOCAL_CLOUD_MAP = "local_cloud";
    private static final String SHOP_LOCAL_MAP = "local";
    private static final String TABLE_NAME = "maps";
    private static final String TAG = "GetLocalMapTask";
    private static final Uri URI_MAP_DIR = Uri.parse("content://com.ubtechinc.delivery.settings.provider.mapprovider/maps");
    IUMapCallback<BaseResponse<BaseRequest, List<LocalMapData>>> callback;

    public GetLocalMapTask() {
    }

    public GetLocalMapTask(IUMapCallback<BaseResponse<BaseRequest, List<LocalMapData>>> callback) {
        this.callback = callback;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    public BaseResponse<BaseRequest, List<LocalMapData>> run() {
        LogUtils.d(UMapConst.TAG, " GetLocalMapTask run----");
        ThreadUtils.INSTANCE.runInThread(new Runnable() { // from class: com.ubtechinc.umap.task.read.GetLocalMapTask$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m163lambda$run$2$comubtechincumaptaskreadGetLocalMapTask();
            }
        });
        return super.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: lambda$run$2$com-ubtechinc-umap-task-read-GetLocalMapTask, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    /* synthetic */ void m163lambda$run$2$comubtechincumaptaskreadGetLocalMapTask() {
        /*
            Method dump skipped, instruction units count: 417
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.umap.task.read.GetLocalMapTask.m163lambda$run$2$comubtechincumaptaskreadGetLocalMapTask():void");
    }

    /* JADX INFO: renamed from: lambda$run$0$com-ubtechinc-umap-task-read-GetLocalMapTask, reason: not valid java name */
    /* synthetic */ void m161lambda$run$0$comubtechincumaptaskreadGetLocalMapTask(List finalMapList) {
        try {
            if (this.callback != null) {
                BaseResponse<BaseRequest, List<LocalMapData>> response = new BaseResponse<>();
                response.setData(finalMapList);
                this.callback.onSuccess(response);
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: lambda$run$1$com-ubtechinc-umap-task-read-GetLocalMapTask, reason: not valid java name */
    /* synthetic */ void m162lambda$run$1$comubtechincumaptaskreadGetLocalMapTask(Throwable e) {
        try {
            IUMapCallback<BaseResponse<BaseRequest, List<LocalMapData>>> iUMapCallback = this.callback;
            if (iUMapCallback != null) {
                iUMapCallback.onFail(new CodeException(3, e.getMessage()));
            }
        } catch (Throwable e2) {
            e2.printStackTrace();
        }
    }
}
