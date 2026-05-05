package com.ubtechinc.cadebot_demo.map.presenter;

import android.content.Context;
import com.ubtechinc.cadebot_demo.map.data.MapDemoItem;
import com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback;
import com.ubtechinc.cadebot_demo.map.interfaces.IMapDemoPresenter;
import com.ubtechinc.cadebot_demo.map.model.MapDemoListModel;
import com.ubtechinc.coreservice.robotcontrol.message.ExtraParams;
import com.ubtechinc.coreservice.robotcontrol.message.map.Location;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.callback.IUMapCallback;
import com.ubtechinc.umap.data.Group;
import com.ubtechinc.umap.data.LocalMapData;
import com.ubtechinc.umap.data.MapElementType;
import com.ubtechinc.umap.data.MapInfo;
import com.ubtechinc.umap.data.Path;
import com.ubtechinc.umap.data.Point;
import com.ubtechinc.umap.data.UMapConst;
import com.ubtechinc.umap.request.BaseRequest;
import com.ubtechinc.umap.request.ReadRequest;
import com.ubtechinc.umap.request.RelocationRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class MapDemoPresenter implements IMapDemoPresenter {
    private static final int MODE_PART_RELOCATION = 1;
    private static final int MODE_QRCODE_RELOCATION = 3;
    private static final long RELOCATE_TIMEOUT = 60000;
    private MapDemoListModel mapDemoListModel = new MapDemoListModel();

    @Override // com.ubtechinc.cadebot_demo.map.interfaces.IMapDemoPresenter
    public void initDemoItemList(Context context) {
        this.mapDemoListModel.initItemList(context);
    }

    @Override // com.ubtechinc.cadebot_demo.map.interfaces.IMapDemoPresenter
    public List<MapDemoItem> getDemoItemList() {
        MapDemoListModel mapDemoListModel = this.mapDemoListModel;
        if (mapDemoListModel == null) {
            return null;
        }
        return mapDemoListModel.getDemoItemList();
    }

    @Override // com.ubtechinc.cadebot_demo.map.interfaces.IMapDemoPresenter
    public void getMapList(Context context, final CommonCallback<List<LocalMapData>> callback) {
        if (callback != null) {
            callback.onStart();
        }
        UMapManager.getInstance().getReader().getLocalMapList(new IUMapCallback<BaseResponse<BaseRequest, List<LocalMapData>>>() { // from class: com.ubtechinc.cadebot_demo.map.presenter.MapDemoPresenter.1
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0018 A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #0 {all -> 0x0021, blocks: (B:5:0x0006, B:7:0x000c, B:8:0x0018), top: B:14:0x0006 }] */
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onSuccess(com.ubtechinc.umap.response.BaseResponse<com.ubtechinc.umap.request.BaseRequest, java.util.List<com.ubtechinc.umap.data.LocalMapData>> r4) {
                /*
                    r3 = this;
                    com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback r0 = r2
                    if (r0 == 0) goto L25
                    if (r4 == 0) goto L18
                    boolean r0 = r4.isSuccess()     // Catch: java.lang.Throwable -> L21
                    if (r0 == 0) goto L18
                    java.lang.Object r0 = r4.getData()     // Catch: java.lang.Throwable -> L21
                    java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L21
                    com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback r1 = r2     // Catch: java.lang.Throwable -> L21
                    r1.onSuccess(r0)     // Catch: java.lang.Throwable -> L21
                    goto L20
                L18:
                    com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback r0 = r2     // Catch: java.lang.Throwable -> L21
                    java.lang.String r1 = "unkonw error"
                    r2 = 3
                    r0.onFail(r2, r1)     // Catch: java.lang.Throwable -> L21
                L20:
                    goto L25
                L21:
                    r0 = move-exception
                    r0.printStackTrace()
                L25:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ubtechinc.cadebot_demo.map.presenter.MapDemoPresenter.AnonymousClass1.onSuccess(com.ubtechinc.umap.response.BaseResponse):void");
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException e) {
                CommonCallback commonCallback = callback;
                if (commonCallback != null && e != null) {
                    try {
                        commonCallback.onFail(e.getCode(), e.getMessage());
                    } catch (Throwable e2) {
                        e2.printStackTrace();
                    }
                }
            }
        });
    }

    @Override // com.ubtechinc.cadebot_demo.map.interfaces.IMapDemoPresenter
    public void getCurrUseMap(final CommonCallback<String> callback) {
        if (callback != null) {
            callback.onStart();
        }
        ExtraParams extraParams = new ExtraParams().conflictStategy(1).fixConflictTimeout(-2L).ignoreConflictFail(false);
        MapService.INSTANCE.get().getMap(extraParams).timeout(UMapConst.Timeout.GET_MAP).done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.map.presenter.MapDemoPresenter$$ExternalSyntheticLambda0
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                MapDemoPresenter.lambda$getCurrUseMap$0(callback, (String) obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.map.presenter.MapDemoPresenter$$ExternalSyntheticLambda1
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                MapDemoPresenter.lambda$getCurrUseMap$1(callback, (CodeException) obj);
            }
        }).start();
    }

    static /* synthetic */ void lambda$getCurrUseMap$0(CommonCallback callback, String result) {
        if (callback != null) {
            try {
                callback.onSuccess(result);
            } catch (Throwable e) {
                e.printStackTrace();
            }
        }
    }

    static /* synthetic */ void lambda$getCurrUseMap$1(CommonCallback callback, CodeException e) {
        if (callback != null && e != null) {
            try {
                callback.onFail(e.getCode(), e.getMessage());
            } catch (Throwable e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.ubtechinc.cadebot_demo.map.interfaces.IMapDemoPresenter
    public void setCurrUseMap(String mapId, final CommonCallback<Boolean> callback) {
        if (callback != null) {
            callback.onStart();
        }
        UMapManager.getInstance().getEditor().useMap(mapId, new IUMapCallback<BaseResponse>() { // from class: com.ubtechinc.cadebot_demo.map.presenter.MapDemoPresenter.2
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse response) {
                if (callback != null) {
                    if (response != null && response.isSuccess()) {
                        Object data = response.getData();
                        callback.onSuccess(Boolean.valueOf((data == null || !(data instanceof Boolean)) ? false : ((Boolean) data).booleanValue()));
                    } else {
                        callback.onFail(3, "unkonw error");
                    }
                }
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException e) {
                CommonCallback commonCallback = callback;
                if (commonCallback != null && e != null) {
                    commonCallback.onFail(e.getCode(), e.getMessage());
                }
            }
        });
    }

    @Override // com.ubtechinc.cadebot_demo.map.interfaces.IMapDemoPresenter
    public void location(float x, float y, float theta, final CommonCallback<Boolean> callback) {
        if (callback != null) {
            callback.onStart();
        }
        UMapManager.getInstance().getEditor().relocation(x, y, theta, new IUMapCallback<BaseResponse<RelocationRequest, Location>>() { // from class: com.ubtechinc.cadebot_demo.map.presenter.MapDemoPresenter.3
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<RelocationRequest, Location> response) {
                if (callback != null) {
                    if (response != null && response.isSuccess()) {
                        callback.onSuccess(true);
                    } else {
                        callback.onFail(3, "unkonw error");
                    }
                }
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException e) {
                CommonCallback commonCallback = callback;
                if (commonCallback != null && e != null) {
                    commonCallback.onFail(e.getCode(), e.getMessage());
                }
            }
        });
    }

    @Override // com.ubtechinc.cadebot_demo.map.interfaces.IMapDemoPresenter
    public void getMapInfo(String mapId, final CommonCallback<MapInfo> callback) {
        if (callback != null) {
            callback.onStart();
        }
        UMapManager.getInstance().getReader().getMapInfo(mapId, new IUMapCallback<BaseResponse<ReadRequest, MapInfo>>() { // from class: com.ubtechinc.cadebot_demo.map.presenter.MapDemoPresenter.4
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, MapInfo> response) {
                if (callback != null) {
                    if (response != null && response.isSuccess()) {
                        callback.onSuccess(response.getData());
                    } else {
                        callback.onFail(3, "unkonw error");
                    }
                }
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException e) {
                CommonCallback commonCallback = callback;
                if (commonCallback != null && e != null) {
                    commonCallback.onFail(e.getCode(), e.getMessage());
                }
            }
        });
    }

    @Override // com.ubtechinc.cadebot_demo.map.interfaces.IMapDemoPresenter
    public void getMapLogicPoints(String mapId, final CommonCallback<List<Point>> callback) {
        if (callback != null) {
            callback.onStart();
        }
        UMapManager.getInstance().getReader().getPointsByType(mapId, new String[]{MapElementType.POINT_DESTINATION, MapElementType.POINT_CHARGE, MapElementType.POINT_ANCHOR_POINT, MapElementType.POINT_DINING, MapElementType.POINT_RECYCLE, MapElementType.POINT_WELCOME}, new IUMapCallback<BaseResponse<ReadRequest, List<Point>>>() { // from class: com.ubtechinc.cadebot_demo.map.presenter.MapDemoPresenter.5
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, List<Point>> response) {
                if (callback != null) {
                    if (response != null && response.isSuccess()) {
                        callback.onSuccess(response.getData());
                    } else {
                        callback.onFail(3, "unkonw error");
                    }
                }
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException e) {
                CommonCallback commonCallback = callback;
                if (commonCallback != null && e != null) {
                    commonCallback.onFail(e.getCode(), e.getMessage());
                }
            }
        });
    }

    @Override // com.ubtechinc.cadebot_demo.map.interfaces.IMapDemoPresenter
    public void getMapRoads(String mapId, final CommonCallback<List<Path>> callback) {
        if (callback != null) {
            callback.onStart();
        }
        UMapManager.getInstance().getReader().getRoutes(mapId, new IUMapCallback<BaseResponse<ReadRequest, List<Path>>>() { // from class: com.ubtechinc.cadebot_demo.map.presenter.MapDemoPresenter.6
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, List<Path>> response) {
                if (callback != null) {
                    if (response != null && response.isSuccess()) {
                        callback.onSuccess(response.getData());
                    } else {
                        callback.onFail(3, "unkonw error");
                    }
                }
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException e) {
                CommonCallback commonCallback = callback;
                if (commonCallback != null && e != null) {
                    commonCallback.onFail(e.getCode(), e.getMessage());
                }
            }
        });
    }

    @Override // com.ubtechinc.cadebot_demo.map.interfaces.IMapDemoPresenter
    public void getGroups(String mapId, final CommonCallback<List<Group>> callback) {
        if (callback != null) {
            callback.onStart();
        }
        UMapManager.getInstance().getReader().getGroups(mapId, new IUMapCallback<BaseResponse<ReadRequest, List<Group>>>() { // from class: com.ubtechinc.cadebot_demo.map.presenter.MapDemoPresenter.7
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, List<Group>> response) {
                if (callback != null) {
                    if (response != null && response.isSuccess()) {
                        callback.onSuccess(response.getData());
                    } else {
                        callback.onFail(3, "unkonw error");
                    }
                }
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException e) {
                CommonCallback commonCallback = callback;
                if (commonCallback != null && e != null) {
                    commonCallback.onFail(e.getCode(), e.getMessage());
                }
            }
        });
    }
}
