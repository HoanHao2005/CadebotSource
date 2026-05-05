package com.ubtechinc.cadebot_demo.map;

import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.map.adapter.MapDemoItemAdapter;
import com.ubtechinc.cadebot_demo.map.data.MapDemoItem;
import com.ubtechinc.cadebot_demo.map.dialog.SelectLocationPositionDialog;
import com.ubtechinc.cadebot_demo.map.dialog.SelectMapDialog;
import com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback;
import com.ubtechinc.cadebot_demo.map.interfaces.IMapDemoPresenter;
import com.ubtechinc.cadebot_demo.map.presenter.MapDemoPresenter;
import com.ubtechinc.cadebot_demo.map.utils.MapDataUtils;
import com.ubtechinc.cadebot_demo.util.LogUtils;
import com.ubtechinc.cadebot_demo.view.dialog.LoadingDialog;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.umap.data.Group;
import com.ubtechinc.umap.data.LocalMapData;
import com.ubtechinc.umap.data.MapElementType;
import com.ubtechinc.umap.data.MapInfo;
import com.ubtechinc.umap.data.Path;
import com.ubtechinc.umap.data.Point;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class MapManagerActivity extends AppCompatActivity {
    Button btnClearOpeateState;
    private String currUseMapId;
    MapDemoItemAdapter demoItemAdapter;
    RecyclerView demoItemListView;
    private LoadingDialog loadingDialog;
    private String mapId;
    private List<LocalMapData> mapList;
    StringBuilder operateStateSb;
    private Point point;
    private List<Point> points;
    IMapDemoPresenter presenter;
    TextView tvOperateState;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map_manager);
        initView();
        initPageData();
    }

    private void initView() {
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
            actionBar.setTitle(R.string.map);
        }
        this.tvOperateState = (TextView) findViewById(R.id.tv_operate_state);
        this.btnClearOpeateState = (Button) findViewById(R.id.btn_clear);
        this.demoItemListView = (RecyclerView) findViewById(R.id.recyc_map_demo_items);
        this.tvOperateState.setMovementMethod(new ScrollingMovementMethod());
        this.btnClearOpeateState.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.map.MapManagerActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (MapManagerActivity.this.operateStateSb != null) {
                    MapManagerActivity.this.operateStateSb.setLength(0);
                }
                MapManagerActivity.this.tvOperateState.setText((CharSequence) null);
            }
        });
        this.demoItemAdapter = new MapDemoItemAdapter(new MapDemoItemAdapter.IOnMapDemoItemClickListener() { // from class: com.ubtechinc.cadebot_demo.map.MapManagerActivity.2
            @Override // com.ubtechinc.cadebot_demo.map.adapter.MapDemoItemAdapter.IOnMapDemoItemClickListener
            public void onItemClick(MapDemoItem itemData, int position) {
                MapManagerActivity.this.onDemoItemClick(itemData, position);
            }
        });
        this.demoItemListView.setLayoutManager(new GridLayoutManager(this, 2));
        this.demoItemListView.setAdapter(this.demoItemAdapter);
    }

    private void initPageData() {
        MapDemoPresenter mapDemoPresenter = new MapDemoPresenter();
        this.presenter = mapDemoPresenter;
        mapDemoPresenter.initDemoItemList(getApplicationContext());
        this.demoItemAdapter.setDatas(this.presenter.getDemoItemList());
        this.demoItemAdapter.notifyDataSetChanged();
        requestGetMapList(false);
        requestGetCurrUseMap(false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDemoItemClick(MapDemoItem itemData, int position) {
        if (itemData == null) {
        }
        switch (itemData.getId()) {
            case 1:
                requestGetMapList(true);
                break;
            case 2:
                requestGetCurrUseMap(true);
                break;
            case 3:
                requestSetCurrUseMap();
                break;
            case 4:
                requestLocation();
                break;
            case 5:
                requestGetLogicPoints();
                break;
            case 6:
                requestGetRoads();
                break;
            case 7:
                requestGetMapInfo();
                break;
            case 8:
                requestGroup();
                break;
        }
    }

    private void requestGetMapList(final boolean showLoading) {
        this.mapId = null;
        this.presenter.getMapList(getApplicationContext(), new CommonCallback<List<LocalMapData>>() { // from class: com.ubtechinc.cadebot_demo.map.MapManagerActivity.3
            @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
            public void onStart() {
                if (showLoading) {
                    MapManagerActivity.this.showLoading(null);
                    MapManagerActivity.this.appendOperateStateMsg("GetMapList-Start:\n");
                }
            }

            @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
            public void onSuccess(List<LocalMapData> response) {
                MapManagerActivity.this.hideLoading();
                int len = response == null ? 0 : response.size();
                StringBuilder sb = new StringBuilder("GetMapList-Success(").append(len).append("): [");
                if (len > 0) {
                    MapManagerActivity.this.mapList = response;
                    if (!TextUtils.isEmpty(MapManagerActivity.this.currUseMapId)) {
                        MapManagerActivity mapManagerActivity = MapManagerActivity.this;
                        mapManagerActivity.updateMapListUsing(mapManagerActivity.currUseMapId);
                    }
                    int index = 0;
                    for (LocalMapData item : response) {
                        if (item != null) {
                            if (index == 0 || TextUtils.isEmpty(MapManagerActivity.this.mapId)) {
                                MapManagerActivity.this.mapId = item.getMapId();
                            }
                            if (index > 0) {
                                sb.append(",");
                            }
                            sb.append("{").append("\"mapId\": \"").append(item.getMapId()).append("\",").append("\"mapName\": \"").append(item.getMapName()).append("\",").append("\"}");
                            index++;
                        }
                    }
                } else {
                    MapManagerActivity.this.mapList = null;
                }
                sb.append("]");
                String str = sb.toString();
                LogUtils.d(str);
                if (showLoading) {
                    MapManagerActivity.this.appendOperateStateMsg(str);
                }
            }

            @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
            public void onFail(int code, String errMsg) {
                if (showLoading) {
                    MapManagerActivity.this.doCommonFail("GetMapList", code, errMsg);
                }
            }
        });
    }

    private void requestGetCurrUseMap(final boolean showLoading) {
        this.presenter.getCurrUseMap(new CommonCallback<String>() { // from class: com.ubtechinc.cadebot_demo.map.MapManagerActivity.4
            @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
            public void onStart() {
                if (showLoading) {
                    MapManagerActivity.this.showLoading(null);
                    MapManagerActivity.this.appendOperateStateMsg("GetCurrUseMap-Start:\n");
                }
            }

            @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
            public void onSuccess(String response) {
                MapManagerActivity.this.hideLoading();
                MapManagerActivity.this.currUseMapId = response;
                MapManagerActivity.this.updateMapListUsing(response);
                if (!TextUtils.isEmpty(response)) {
                    MapManagerActivity.this.mapId = response;
                }
                StringBuilder sb = new StringBuilder("GetCurrUseMap-Success curr use mapId: ").append(response);
                String str = sb.toString();
                LogUtils.d(str);
                if (showLoading) {
                    MapManagerActivity.this.appendOperateStateMsg(str);
                }
            }

            @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
            public void onFail(int code, String errMsg) {
                if (showLoading) {
                    MapManagerActivity.this.doCommonFail("GetCurrUseMap", code, errMsg);
                }
                if (code == 2000 || code == 2002 || code == 2001 || code == 2003 || code == 1004) {
                    MapManagerActivity.this.currUseMapId = null;
                }
            }
        });
    }

    private void requestSetCurrUseMap() {
        List<LocalMapData> list = this.mapList;
        if (list == null || list.isEmpty()) {
            showToast("你未获取地图列表或者暂无地图，先尝试获取地图列表");
        } else {
            SelectMapDialog.show(this, this.mapList, new SelectMapDialog.ISelectMapListener() { // from class: com.ubtechinc.cadebot_demo.map.MapManagerActivity.5
                @Override // com.ubtechinc.cadebot_demo.map.dialog.SelectMapDialog.ISelectMapListener
                public void onSelectMap(String mapId) {
                    MapManagerActivity.this.requestSetCurrUseMapImpl(mapId);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestSetCurrUseMapImpl(final String switchToMapId) {
        this.presenter.setCurrUseMap(switchToMapId, new CommonCallback<Boolean>() { // from class: com.ubtechinc.cadebot_demo.map.MapManagerActivity.6
            @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
            public void onStart() {
                MapManagerActivity.this.showLoading(null);
                MapManagerActivity.this.appendOperateStateMsg("SetCurrUseMap-Start:\n");
            }

            @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
            public void onSuccess(Boolean response) {
                MapManagerActivity.this.hideLoading();
                if (response != null && response.booleanValue()) {
                    MapManagerActivity.this.currUseMapId = switchToMapId;
                    MapManagerActivity.this.updateMapListUsing(switchToMapId);
                    if (!TextUtils.equals(MapManagerActivity.this.mapId, switchToMapId)) {
                        MapManagerActivity.this.point = null;
                        MapManagerActivity.this.points = null;
                    }
                    MapManagerActivity.this.mapId = switchToMapId;
                }
                StringBuilder sb = new StringBuilder("SetCurrUseMap-Success result: ").append(response);
                MapManagerActivity.this.appendOperateStateMsg(sb.toString());
            }

            @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
            public void onFail(int code, String errMsg) {
                MapManagerActivity.this.doCommonFail("SetCurrUseMap", code, errMsg);
            }
        });
    }

    private void requestGetLogicPoints() {
        if (TextUtils.isEmpty(this.mapId)) {
            showToast("地图id为空或者暂无地图，先尝试获取地图列表");
            return;
        }
        this.point = null;
        this.points = null;
        this.presenter.getMapLogicPoints(this.mapId, new CommonCallback<List<Point>>() { // from class: com.ubtechinc.cadebot_demo.map.MapManagerActivity.7
            @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
            public void onStart() {
                MapManagerActivity.this.showLoading(null);
                MapManagerActivity.this.appendOperateStateMsg("getMapLogicPoints-Start:\n");
            }

            @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
            public void onSuccess(List<Point> response) {
                MapManagerActivity.this.hideLoading();
                int size = response == null ? 0 : response.size();
                StringBuilder sb = new StringBuilder("getMapLogicPoints-Success points: [");
                if (size > 0) {
                    MapManagerActivity.this.points = response;
                    int index = 0;
                    for (Point item : response) {
                        if (item != null) {
                            if (MapManagerActivity.this.point == null && MapElementType.POINT_ANCHOR_POINT.equals(item.getDefaulType())) {
                                MapManagerActivity.this.point = item;
                            }
                            MapDataUtils.pointToString(item, index, sb);
                            index++;
                        }
                    }
                }
                sb.append("]");
                String str = sb.toString();
                LogUtils.d("requestGetLogicPoints", str);
                MapManagerActivity.this.appendOperateStateMsg(str);
            }

            @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
            public void onFail(int code, String errMsg) {
                MapManagerActivity.this.doCommonFail("getMapLogicPoints", code, errMsg);
            }
        });
    }

    private void requestGetRoads() {
        if (TextUtils.isEmpty(this.mapId)) {
            showToast("地图id为空或者暂无地图，先尝试获取地图列表");
        } else {
            this.presenter.getMapRoads(this.mapId, new CommonCallback<List<Path>>() { // from class: com.ubtechinc.cadebot_demo.map.MapManagerActivity.8
                @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
                public void onStart() {
                    MapManagerActivity.this.showLoading(null);
                    MapManagerActivity.this.appendOperateStateMsg("getMapRoads-Start:\n");
                }

                @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
                public void onSuccess(List<Path> response) {
                    MapManagerActivity.this.hideLoading();
                    int size = response == null ? 0 : response.size();
                    StringBuilder sb = new StringBuilder("getMapRoads-Success points: [");
                    if (size > 0) {
                        int index = 0;
                        for (Path item : response) {
                            if (item != null) {
                                MapDataUtils.roadToString(item, index, sb);
                                index++;
                            }
                        }
                    }
                    sb.append("]");
                    MapManagerActivity.this.appendOperateStateMsg(sb.toString());
                }

                @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
                public void onFail(int code, String errMsg) {
                    MapManagerActivity.this.doCommonFail("getMapRoads", code, errMsg);
                }
            });
        }
    }

    private void requestLocation() {
        if (TextUtils.isEmpty(this.currUseMapId)) {
            showToast("还未设置地图，请先设置地图——即切换地图");
            return;
        }
        List<Point> list = this.points;
        if (list == null || list.isEmpty()) {
            showToast("当前暂无点位，先尝试获取地图上的点位");
        } else {
            SelectLocationPositionDialog.show(this, this.points, new SelectLocationPositionDialog.ISelectMapListener() { // from class: com.ubtechinc.cadebot_demo.map.MapManagerActivity.9
                @Override // com.ubtechinc.cadebot_demo.map.dialog.SelectLocationPositionDialog.ISelectMapListener
                public void onSelectItem(Point itemData, String pointId) {
                    if (itemData == null) {
                        return;
                    }
                    MapManagerActivity.this.requestLocationImpl(itemData);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestLocationImpl(Point selectedPoint) {
        if (selectedPoint == null) {
            showToast("重定位的位置为空，先尝试获取地图上的点位");
            return;
        }
        Point.Position position = selectedPoint.getPosition();
        Point.Attitude attitude = selectedPoint.getAttitude();
        if (position == null || attitude == null) {
            showToast("重定位的位置为空，先尝试获取地图上的点位");
            return;
        }
        float x = (float) position.getX();
        float y = (float) position.getY();
        float theta = (float) attitude.getYaw();
        this.presenter.location(x, y, theta, new CommonCallback<Boolean>() { // from class: com.ubtechinc.cadebot_demo.map.MapManagerActivity.10
            @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
            public void onStart() {
                MapManagerActivity.this.showLoading(null);
                MapManagerActivity.this.appendOperateStateMsg("Location-Start:\n");
            }

            @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
            public void onSuccess(Boolean response) {
                MapManagerActivity.this.hideLoading();
                StringBuilder sb = new StringBuilder("Location-Success result: ").append(response);
                MapManagerActivity.this.appendOperateStateMsg(sb.toString());
            }

            @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
            public void onFail(int code, String errMsg) {
                MapManagerActivity.this.doCommonFail("Location", code, errMsg);
            }
        });
    }

    private void requestGetMapInfo() {
        if (TextUtils.isEmpty(this.mapId)) {
            showToast("地图id为空或者暂无地图，先尝试获取地图列表");
        } else {
            this.presenter.getMapInfo(this.mapId, new CommonCallback<MapInfo>() { // from class: com.ubtechinc.cadebot_demo.map.MapManagerActivity.11
                @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
                public void onStart() {
                    MapManagerActivity.this.showLoading(null);
                    MapManagerActivity.this.appendOperateStateMsg("GetMapInfo-Start:\n");
                }

                @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
                public void onSuccess(MapInfo response) {
                    MapManagerActivity.this.hideLoading();
                    StringBuilder sb = new StringBuilder("GetMapInfo-Success MapInfo: {");
                    sb.append("\"mapName\": \"").append(response.getMapName()).append("\",");
                    sb.append("\"width\": ").append(response.getWidth()).append(",");
                    sb.append("\"height\": ").append(response.getHeight()).append(",");
                    sb.append("\"resolution\": ").append(response.getResolution()).append(",");
                    sb.append("\"ownerId\": ").append(response.getOwnerId()).append(",");
                    sb.append("\"origin\": {\"x\":").append(response.getOriginX()).append(",");
                    sb.append("\"y\":").append(response.getOriginY()).append(",");
                    sb.append("\"theta\":").append(response.getOriginTheta()).append(RobotConst.EMPTY_STR);
                    sb.append("}");
                    sb.append("}");
                    MapManagerActivity.this.appendOperateStateMsg(sb.toString());
                }

                @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
                public void onFail(int code, String errMsg) {
                    MapManagerActivity.this.doCommonFail("GetMapInfo", code, errMsg);
                }
            });
        }
    }

    private void requestGroup() {
        if (TextUtils.isEmpty(this.mapId)) {
            showToast("地图id为空或者暂无地图，先尝试获取地图列表");
        } else {
            this.presenter.getGroups(this.mapId, new CommonCallback<List<Group>>() { // from class: com.ubtechinc.cadebot_demo.map.MapManagerActivity.12
                @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
                public void onStart() {
                    MapManagerActivity.this.showLoading(null);
                    MapManagerActivity.this.appendOperateStateMsg("GetGroups-Start:\n");
                }

                @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
                public void onSuccess(List<Group> response) {
                    MapManagerActivity.this.hideLoading();
                    int size = response == null ? 0 : response.size();
                    StringBuilder sb = new StringBuilder("GetGroups-Success groups: [");
                    if (size > 0) {
                        int index = 0;
                        for (Group item : response) {
                            if (item != null) {
                                MapDataUtils.groupToString(item, index, sb);
                                index++;
                            }
                        }
                    }
                    sb.append("]");
                    MapManagerActivity.this.appendOperateStateMsg(sb.toString());
                }

                @Override // com.ubtechinc.cadebot_demo.map.interfaces.CommonCallback
                public void onFail(int code, String errMsg) {
                    MapManagerActivity.this.doCommonFail("GetGroups", code, errMsg);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMapListUsing(String mapId) {
        if (TextUtils.isEmpty(mapId)) {
            return;
        }
        this.currUseMapId = mapId;
        List<LocalMapData> list = this.mapList;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (LocalMapData item : this.mapList) {
            if (item != null) {
                if (TextUtils.equals(mapId, item.getMapId())) {
                    item.setUsing(true);
                } else {
                    item.setUsing(false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void appendOperateStateMsg(String msg) {
        if (TextUtils.isEmpty(msg)) {
            return;
        }
        if (this.operateStateSb == null) {
            this.operateStateSb = new StringBuilder();
        }
        int len = msg.length();
        this.operateStateSb.insert(0, msg);
        this.operateStateSb.insert(len, "\n");
        this.tvOperateState.setText(this.operateStateSb.toString());
        this.tvOperateState.scrollTo(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doCommonFail(String tag, int code, String errMsg) {
        hideLoading();
        StringBuilder sb = new StringBuilder(tag).append("-Fail: code = ").append(code).append("; errMsg = ").append(errMsg);
        appendOperateStateMsg(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLoading(String msg) {
        hideLoading();
        this.loadingDialog = LoadingDialog.show(this, msg);
    }

    private void showToast(String msg) {
        if (TextUtils.isEmpty(msg)) {
            return;
        }
        Toast.makeText(this, msg, 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideLoading() {
        LoadingDialog loadingDialog = this.loadingDialog;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
            this.loadingDialog = null;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        hideLoading();
    }
}
