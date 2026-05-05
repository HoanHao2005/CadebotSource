package com.ubtechinc.umap.task.editor;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ubtechinc.coreservice.robotcontrol.message.map.Location;
import com.ubtechinc.delivery.common.utils.LogUtils;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.data.Group;
import com.ubtechinc.umap.data.Point;
import com.ubtechinc.umap.data.ProviderGroup;
import com.ubtechinc.umap.data.UMapCode;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.providers.UMapProvider;
import com.ubtechinc.umap.request.BaseRequest;
import com.ubtechinc.umap.request.ModifyMapNameRequest;
import com.ubtechinc.umap.request.ReadRequest;
import com.ubtechinc.umap.request.RelocationRequest;
import com.ubtechinc.umap.request.WriteRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtechinc.umap.task.BaseUMapTask;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class UMapRemoteEditorTask<R extends BaseRequest> extends BaseUMapTask<R, BaseResponse> {
    final String TAG = "UMapRemoteEditorTask";
    private int requestTimes = 0;
    private int editorType = 0;

    public void setEditorType(int editorType) {
        this.editorType = editorType;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IUMapTask
    public int getTaskType() {
        switch (this.editorType) {
        }
        return 2;
    }

    @Override // com.ubtechinc.umap.task.BaseUMapTask, com.ubtechinc.umap.task.IRealRunTask
    public BaseResponse run() {
        Uri uri;
        boolean checkMapId;
        Type convertType;
        Type convertType2;
        LogUtils.d(UMapConst.TAG, " UMapRemoteEditorTask run: ");
        if (isCanceled()) {
            LogUtils.d(UMapConst.TAG, " UMapRemoteEditorTask run task canceled");
            return null;
        }
        setState(1);
        BaseResponse<R, Object> response = new BaseResponse<>();
        response.setOriginRequest(this.request);
        Context context = UMapManager.getInstance().getContext();
        this.request.setToPackage(context.getPackageName());
        String mapId = this.request.getMapId();
        LogUtils.d(UMapConst.TAG, " UMapRemoteEditorTask mapId: " + mapId);
        Gson gson = new Gson();
        Cursor cursor = null;
        response.setCode(3);
        response.setMessage("edit by content provider fail");
        switch (this.editorType) {
            case 1:
                Type type = new TypeToken<BaseResponse<WriteRequest, Boolean>>() { // from class: com.ubtechinc.umap.task.editor.UMapRemoteEditorTask.1
                }.getType();
                Uri uri2 = UMapProvider.USE_MAP_URI;
                uri = uri2;
                checkMapId = true;
                convertType = null;
                convertType2 = type;
                break;
            case 2:
                Type type2 = new TypeToken<BaseResponse<ReadRequest, List<Point>>>() { // from class: com.ubtechinc.umap.task.editor.UMapRemoteEditorTask.2
                }.getType();
                Uri uri3 = UMapProvider.WRITE_URI;
                uri = uri3;
                checkMapId = true;
                convertType = null;
                convertType2 = type2;
                break;
            case 3:
                Type type3 = new TypeToken<BaseResponse>() { // from class: com.ubtechinc.umap.task.editor.UMapRemoteEditorTask.3
                }.getType();
                Uri uri4 = UMapProvider.DELETE_URI;
                uri = uri4;
                checkMapId = true;
                convertType = null;
                convertType2 = type3;
                break;
            case 4:
                Type type4 = new TypeToken<BaseResponse<ReadRequest, Point>>() { // from class: com.ubtechinc.umap.task.editor.UMapRemoteEditorTask.4
                }.getType();
                Uri uri5 = UMapProvider.UPGRADE_MAP_URI;
                uri = uri5;
                checkMapId = true;
                convertType = null;
                convertType2 = type4;
                break;
            case 5:
                Type type5 = new TypeToken<BaseResponse<ReadRequest, List<Group>>>() { // from class: com.ubtechinc.umap.task.editor.UMapRemoteEditorTask.5
                }.getType();
                Type convertType3 = new TypeToken<BaseResponse<ReadRequest, List<ProviderGroup>>>() { // from class: com.ubtechinc.umap.task.editor.UMapRemoteEditorTask.6
                }.getType();
                Uri uri6 = UMapProvider.UPGRADE_ALL_MAP_URI;
                uri = uri6;
                checkMapId = true;
                convertType = convertType3;
                convertType2 = type5;
                break;
            case 6:
                Type type6 = new TypeToken<BaseResponse<ModifyMapNameRequest, String>>() { // from class: com.ubtechinc.umap.task.editor.UMapRemoteEditorTask.7
                }.getType();
                Uri uri7 = UMapProvider.MODIFY_MAP_NAME_URI;
                uri = uri7;
                checkMapId = true;
                convertType = null;
                convertType2 = type6;
                break;
            case 7:
                Type type7 = new TypeToken<BaseResponse<RelocationRequest, Location>>() { // from class: com.ubtechinc.umap.task.editor.UMapRemoteEditorTask.8
                }.getType();
                Uri uri8 = UMapProvider.RELOCATION_URI;
                uri = uri8;
                checkMapId = false;
                convertType = null;
                convertType2 = type7;
                break;
            default:
                return response;
        }
        if (checkMapId && TextUtils.isEmpty(mapId)) {
            response.setCode(UMapCode.ERR_PARAM);
            LogUtils.d(UMapConst.TAG, " UMapRemoteEditorTask run mapId is null");
            return response;
        }
        try {
            cursor = context.getContentResolver().query(uri, null, gson.toJson(this.request), null, null);
            if (cursor != null && cursor.moveToNext()) {
                int index = cursor.getColumnIndex(UMapProvider.KEY_RESPONSE);
                String responseStr = cursor.getString(index);
                LogUtils.d(UMapConst.TAG, " UMapRemoteEditorTask responseStr: " + responseStr);
                Type gsonType = convertType == null ? convertType2 : convertType;
                BaseResponse<R, Object> backResponse = (BaseResponse) gson.fromJson(responseStr, gsonType);
                switch (this.editorType) {
                    case 1:
                        if (backResponse.isSuccess()) {
                            BaseResponse<R, Object> tempResponse = new BaseResponse<>();
                            tempResponse.setOriginRequest(this.request);
                            tempResponse.updateByResponse(backResponse);
                            backResponse = tempResponse;
                        }
                        break;
                    case 2:
                        break;
                    case 3:
                        if (backResponse.isSuccess()) {
                            BaseResponse<R, Object> tempResponse2 = new BaseResponse<>();
                            tempResponse2.setOriginRequest(this.request);
                            tempResponse2.updateByResponse(backResponse);
                            backResponse = tempResponse2;
                        }
                        break;
                    case 4:
                        break;
                    case 5:
                        break;
                    case 6:
                        if (backResponse.isSuccess()) {
                            BaseResponse<R, Object> tempResponse3 = new BaseResponse<>();
                            tempResponse3.setOriginRequest(this.request);
                            tempResponse3.updateByResponse(backResponse);
                            backResponse = tempResponse3;
                        }
                        break;
                    case 7:
                        break;
                    default:
                        return response;
                }
                response.updateByResponse(backResponse);
            }
        } catch (Throwable e) {
            try {
                e.printStackTrace();
                response.setCode(3);
                response.setMessage("edit by content provider fail");
                LogUtils.d(UMapConst.TAG, " UMapRemoteEditorTask run edit by content provider fail");
                if (cursor != null) {
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
        if (cursor != null) {
            cursor.close();
        }
        return response;
    }
}
