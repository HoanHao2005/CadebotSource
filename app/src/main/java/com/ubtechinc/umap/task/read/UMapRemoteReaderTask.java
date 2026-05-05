package com.ubtechinc.umap.task.read;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.Group;
import com.ubtechinc.umap.data.MapFileData;
import com.ubtechinc.umap.data.MapInfo;
import com.ubtechinc.umap.data.Path;
import com.ubtechinc.umap.data.Point;
import com.ubtechinc.umap.data.ProviderGroup;
import com.ubtechinc.umap.data.ProviderPath;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.data.Zone;
import com.ubtechinc.umap.providers.UMapProvider;
import com.ubtechinc.umap.request.ReadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class UMapRemoteReaderTask extends BaseUMapTask<ReadRequest, BaseResponse> {
    final String TAG = "UMapRemoteReaderTask";
    private int requestTimes = 0;

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        return 1;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    public BaseResponse run() {
        Type convertType;
        Type convertType2;
        if (!isCanceled()) {
            setState(1);
            BaseResponse<ReadRequest, Object> response = new BaseResponse<>();
            response.setOriginRequest((ReadRequest) this.request);
            Context context = UMapManager.getInstance().getContext();
            ((ReadRequest) this.request).setToPackage(context.getPackageName());
            String mapId = ((ReadRequest) this.request).getMapId();
            if (TextUtils.isEmpty(mapId)) {
                response.setCode(UMapCode.ERR_PARAM);
                LogUtils.d(UMapConst.TAG, " UMapRemoteReaderTask run mapId is null");
                return response;
            }
            Gson gson = new Gson();
            Cursor cursor = null;
            response.setCode(3);
            response.setMessage("read by content provider fail");
            switch (((ReadRequest) this.request).getReadType()) {
                case 1:
                    Type type = new TypeToken<BaseResponse<ReadRequest, MapInfo>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.1
                    }.getType();
                    convertType = null;
                    convertType2 = type;
                    break;
                case 2:
                    Type type2 = new TypeToken<BaseResponse<ReadRequest, List<Point>>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.2
                    }.getType();
                    convertType = null;
                    convertType2 = type2;
                    break;
                case 4:
                    Type type3 = new TypeToken<BaseResponse<ReadRequest, List<Point>>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.3
                    }.getType();
                    convertType = null;
                    convertType2 = type3;
                    break;
                case 8:
                    Type type4 = new TypeToken<BaseResponse<ReadRequest, Point>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.4
                    }.getType();
                    convertType = null;
                    convertType2 = type4;
                    break;
                case 16:
                    Type type5 = new TypeToken<BaseResponse<ReadRequest, List<Path>>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.7
                    }.getType();
                    Type convertType3 = new TypeToken<BaseResponse<ReadRequest, List<ProviderPath>>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.8
                    }.getType();
                    convertType = convertType3;
                    convertType2 = type5;
                    break;
                case 32:
                    Type type6 = new TypeToken<BaseResponse<ReadRequest, Path>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.9
                    }.getType();
                    Type convertType4 = new TypeToken<BaseResponse<ReadRequest, ProviderPath>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.10
                    }.getType();
                    convertType = convertType4;
                    convertType2 = type6;
                    break;
                case 64:
                    Type type7 = new TypeToken<BaseResponse<ReadRequest, List<Point>>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.11
                    }.getType();
                    convertType = null;
                    convertType2 = type7;
                    break;
                case 128:
                    Type type8 = new TypeToken<BaseResponse<ReadRequest, List<Path>>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.12
                    }.getType();
                    convertType = null;
                    convertType2 = type8;
                    break;
                case 256:
                    Type type9 = new TypeToken<BaseResponse<ReadRequest, List<Path>>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.13
                    }.getType();
                    convertType = null;
                    convertType2 = type9;
                    break;
                case 512:
                    Type type10 = new TypeToken<BaseResponse<ReadRequest, List<Zone>>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.14
                    }.getType();
                    convertType = null;
                    convertType2 = type10;
                    break;
                case 2048:
                    Type type11 = new TypeToken<BaseResponse<ReadRequest, List<Group>>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.5
                    }.getType();
                    Type convertType5 = new TypeToken<BaseResponse<ReadRequest, List<ProviderGroup>>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.6
                    }.getType();
                    convertType = convertType5;
                    convertType2 = type11;
                    break;
                case 4096:
                    Type type12 = new TypeToken<BaseResponse<ReadRequest, String>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.15
                    }.getType();
                    convertType = null;
                    convertType2 = type12;
                    break;
                case 8192:
                    Type type13 = new TypeToken<BaseResponse<ReadRequest, MapFileData.Extras>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.16
                    }.getType();
                    convertType = null;
                    convertType2 = type13;
                    break;
                case 16384:
                    Type type14 = new TypeToken<BaseResponse<ReadRequest, Integer>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.17
                    }.getType();
                    convertType = null;
                    convertType2 = type14;
                    break;
                case 32768:
                    Type type15 = new TypeToken<BaseResponse<ReadRequest, Integer>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.18
                    }.getType();
                    convertType = null;
                    convertType2 = type15;
                    break;
                case 65536:
                    Type type16 = new TypeToken<BaseResponse<ReadRequest, Boolean>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.19
                    }.getType();
                    convertType = null;
                    convertType2 = type16;
                    break;
                default:
                    Type type17 = new TypeToken<BaseResponse<ReadRequest, MapFileData>>() { // from class: com.ubtechinc.umap.task.read.UMapRemoteReaderTask.20
                    }.getType();
                    convertType = null;
                    convertType2 = type17;
                    break;
            }
            try {
                cursor = context.getContentResolver().query(UMapProvider.READ_URI, null, gson.toJson(this.request), null, null);
                if (cursor != null && cursor.moveToNext()) {
                    int index = cursor.getColumnIndex(UMapProvider.KEY_RESPONSE);
                    String responseStr = cursor.getString(index);
                    Type gsonType = convertType == null ? convertType2 : convertType;
                    BaseResponse<ReadRequest, Object> backResponse = (BaseResponse) gson.fromJson(responseStr, gsonType);
                    try {
                        switch (((ReadRequest) this.request).getReadType()) {
                            case 16:
                                if (backResponse.isSuccess()) {
                                    List<ProviderPath> providerPaths = (List) backResponse.getData();
                                    BaseResponse<ReadRequest, Object> tempResponse = new BaseResponse<>();
                                    tempResponse.setOriginRequest((ReadRequest) this.request);
                                    tempResponse.updateByResponse(backResponse);
                                    tempResponse.setData(ProviderPath.toPaths(providerPaths));
                                    backResponse = tempResponse;
                                }
                                response.updateByResponse(backResponse);
                                break;
                            case 32:
                                if (backResponse.isSuccess()) {
                                    ProviderPath providerPath = (ProviderPath) backResponse.getData();
                                    BaseResponse<ReadRequest, Object> tempResponse2 = new BaseResponse<>();
                                    tempResponse2.setOriginRequest((ReadRequest) this.request);
                                    tempResponse2.updateByResponse(backResponse);
                                    tempResponse2.setData(providerPath.toPath());
                                    backResponse = tempResponse2;
                                }
                                response.updateByResponse(backResponse);
                                break;
                            case 2048:
                                if (backResponse.isSuccess()) {
                                    List<ProviderGroup> providerGroups = (List) backResponse.getData();
                                    BaseResponse<ReadRequest, Object> tempResponse3 = new BaseResponse<>();
                                    tempResponse3.setOriginRequest((ReadRequest) this.request);
                                    tempResponse3.updateByResponse(backResponse);
                                    tempResponse3.setData(ProviderGroup.toGroups(providerGroups));
                                    backResponse = tempResponse3;
                                }
                                response.updateByResponse(backResponse);
                                break;
                            default:
                                response.updateByResponse(backResponse);
                                break;
                        }
                    } catch (Throwable th) {
                        e = th;
                        try {
                            e.printStackTrace();
                            response.setCode(3);
                            response.setMessage("read by content provider fail");
                            LogUtils.d(UMapConst.TAG, " UMapRemoteReaderTask run read by content provider fail");
                            if (cursor != null) {
                            }
                            return response;
                        } finally {
                            if (cursor != null) {
                                cursor.close();
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                e = th2;
            }
            return response;
        }
        LogUtils.d(UMapConst.TAG, " UMapRemoteReaderTask run task canceled");
        return null;
    }
}
