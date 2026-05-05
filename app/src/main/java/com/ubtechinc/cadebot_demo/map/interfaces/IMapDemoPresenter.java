package com.ubtechinc.cadebot_demo.map.interfaces;

import android.content.Context;
import com.ubtechinc.cadebot_demo.map.data.MapDemoItem;
import com.ubtechinc.umap.data.Group;
import com.ubtechinc.umap.data.LocalMapData;
import com.ubtechinc.umap.data.MapInfo;
import com.ubtechinc.umap.data.Path;
import com.ubtechinc.umap.data.Point;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface IMapDemoPresenter {
    void getCurrUseMap(CommonCallback<String> commonCallback);

    List<MapDemoItem> getDemoItemList();

    void getGroups(String str, CommonCallback<List<Group>> commonCallback);

    void getMapInfo(String str, CommonCallback<MapInfo> commonCallback);

    void getMapList(Context context, CommonCallback<List<LocalMapData>> commonCallback);

    void getMapLogicPoints(String str, CommonCallback<List<Point>> commonCallback);

    void getMapRoads(String str, CommonCallback<List<Path>> commonCallback);

    void initDemoItemList(Context context);

    void location(float f, float f2, float f3, CommonCallback<Boolean> commonCallback);

    void setCurrUseMap(String str, CommonCallback<Boolean> commonCallback);
}
