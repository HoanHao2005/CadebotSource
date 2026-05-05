package com.ubtechinc.cadebot_demo.nav;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.util.LogUtils;
import com.ubtechinc.cadebot_demo.util.SpUtil;
import com.ubtechinc.coreservice.robotcontrol.message.ExtraParams;
import com.ubtechinc.coreservice.robotcontrol.message.map.LiftPose;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapProgress;
import com.ubtechinc.coreservice.robotcontrol.message.map.RequestNavToMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.async.ProgressiveAsyncTask;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IMapService;
import com.ubtechinc.coreservice.robotcontrolsdk.service.map.MapService;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtechinc.umap.UMapManager;
import com.ubtechinc.umap.callback.IUMapCallback;
import com.ubtechinc.umap.data.MapElementType;
import com.ubtechinc.umap.data.Point;
import com.ubtechinc.umap.request.ReadRequest;
import com.ubtechinc.umap.response.BaseResponse;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;
import com.ubtrobot.async.ProgressCallback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class NormalNavActivity extends Activity {
    public static final String TAG = "NormalNavActivity";
    private UmapPointAdapter mDestinationAdapter;
    private View mDestinationLayout;
    private RecyclerView mDestinationPointRecyclerView;
    private Button mGetMap;
    private String mMapName;
    private IMapService mMapService = MapService.INSTANCE.get();
    private ProgressiveAsyncTask<Object, CodeException, MapProgress> mNavigationTask;
    private UmapPointAdapter mOtherAdapter;
    private View mOtherLayout;
    private RecyclerView mOtherPointRecyclerView;
    private Point mSelectPoint;
    private Button mStart;
    private TextView mStateTextView;
    private Button mStop;
    private TextView mTextNaviType;
    private UmapPointAdapter mWelcomeAdapter;
    private View mWelcomeLayout;
    private RecyclerView mWelcomePointRecyclerView;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.normal_nav);
        findViewById(R.id.exit).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.NormalNavActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m84xb4a27d6c(view);
            }
        });
        this.mStart = (Button) findViewById(R.id.start);
        this.mStop = (Button) findViewById(R.id.stop);
        this.mGetMap = (Button) findViewById(R.id.get_map);
        this.mStateTextView = (TextView) findViewById(R.id.map_name);
        this.mStart.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.NormalNavActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m85xa64c238b(view);
            }
        });
        this.mStop.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.NormalNavActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m86x97f5c9aa(view);
            }
        });
        this.mDestinationLayout = findViewById(R.id.destination_layout);
        this.mDestinationPointRecyclerView = (RecyclerView) findViewById(R.id.destination_rv);
        UmapPointAdapter umapPointAdapter = new UmapPointAdapter(this);
        this.mDestinationAdapter = umapPointAdapter;
        this.mDestinationPointRecyclerView.setAdapter(umapPointAdapter);
        this.mDestinationPointRecyclerView.setLayoutManager(new GridLayoutManager(this, 6));
        this.mDestinationAdapter.setOnPointClickListener(new OnPointClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.NormalNavActivity.1
            @Override // com.ubtechinc.cadebot_demo.nav.OnPointClickListener
            public void onPointClick(Point point) {
                NormalNavActivity.this.mWelcomeAdapter.clear();
                NormalNavActivity.this.mOtherAdapter.clear();
                NormalNavActivity.this.mSelectPoint = point;
                if (NormalNavActivity.this.mSelectPoint != null) {
                    NormalNavActivity.this.mStart.setEnabled(true);
                } else {
                    NormalNavActivity.this.mStart.setEnabled(false);
                }
            }
        });
        this.mWelcomeLayout = findViewById(R.id.welcome_layout);
        this.mWelcomePointRecyclerView = (RecyclerView) findViewById(R.id.welcome_rv);
        UmapPointAdapter umapPointAdapter2 = new UmapPointAdapter(this);
        this.mWelcomeAdapter = umapPointAdapter2;
        this.mWelcomePointRecyclerView.setAdapter(umapPointAdapter2);
        this.mWelcomePointRecyclerView.setLayoutManager(new GridLayoutManager(this, 6));
        this.mWelcomeAdapter.setOnPointClickListener(new OnPointClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.NormalNavActivity.2
            @Override // com.ubtechinc.cadebot_demo.nav.OnPointClickListener
            public void onPointClick(Point point) {
                NormalNavActivity.this.mDestinationAdapter.clear();
                NormalNavActivity.this.mOtherAdapter.clear();
                NormalNavActivity.this.mSelectPoint = point;
                if (NormalNavActivity.this.mSelectPoint != null) {
                    NormalNavActivity.this.mStart.setEnabled(true);
                } else {
                    NormalNavActivity.this.mStart.setEnabled(false);
                }
            }
        });
        this.mOtherLayout = findViewById(R.id.other_layout);
        this.mOtherPointRecyclerView = (RecyclerView) findViewById(R.id.other_rv);
        UmapPointAdapter umapPointAdapter3 = new UmapPointAdapter(this);
        this.mOtherAdapter = umapPointAdapter3;
        this.mOtherPointRecyclerView.setAdapter(umapPointAdapter3);
        this.mOtherPointRecyclerView.setLayoutManager(new GridLayoutManager(this, 6));
        this.mOtherAdapter.setOnPointClickListener(new OnPointClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.NormalNavActivity.3
            @Override // com.ubtechinc.cadebot_demo.nav.OnPointClickListener
            public void onPointClick(Point point) {
                NormalNavActivity.this.mDestinationAdapter.clear();
                NormalNavActivity.this.mWelcomeAdapter.clear();
                NormalNavActivity.this.mSelectPoint = point;
                if (NormalNavActivity.this.mSelectPoint != null) {
                    NormalNavActivity.this.mStart.setEnabled(true);
                } else {
                    NormalNavActivity.this.mStart.setEnabled(false);
                }
            }
        });
        this.mGetMap.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.NormalNavActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m87x899f6fc9(view);
            }
        });
        this.mTextNaviType = (TextView) findViewById(R.id.navi_type);
        int naviType = SpUtil.getInt(this, NaviConst.NAV_TYPE_SP_NAME, 0);
        this.mTextNaviType.setText(getString(R.string.navi_type) + " : " + getString(NaviConst.NAVI_TYPE_STR_RES[naviType]));
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ubtechinc-cadebot_demo-nav-NormalNavActivity, reason: not valid java name */
    /* synthetic */ void m84xb4a27d6c(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-ubtechinc-cadebot_demo-nav-NormalNavActivity, reason: not valid java name */
    /* synthetic */ void m85xa64c238b(View v) {
        startNavigation();
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-ubtechinc-cadebot_demo-nav-NormalNavActivity, reason: not valid java name */
    /* synthetic */ void m86x97f5c9aa(View v) {
        stopNavigation();
    }

    /* JADX INFO: renamed from: lambda$onCreate$3$com-ubtechinc-cadebot_demo-nav-NormalNavActivity, reason: not valid java name */
    /* synthetic */ void m87x899f6fc9(View v) {
        fetchPointsInMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearViewState() {
        this.mDestinationAdapter.clear();
        this.mWelcomeAdapter.clear();
        this.mOtherAdapter.clear();
        this.mSelectPoint = null;
        if (!TextUtils.isEmpty(this.mMapName)) {
            this.mStateTextView.setText(" Map name : " + this.mMapName);
        } else {
            this.mStateTextView.setText(" is not set map or map is null ");
        }
        this.mStart.setEnabled(false);
        this.mStop.setEnabled(false);
    }

    private void fetchPointsInMap() {
        this.mMapService.getMap(null).done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.nav.NormalNavActivity$$ExternalSyntheticLambda1
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m82x92d5fc89((String) obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.nav.NormalNavActivity$$ExternalSyntheticLambda2
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                this.f$0.m83x847fa2a8((CodeException) obj);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$fetchPointsInMap$4$com-ubtechinc-cadebot_demo-nav-NormalNavActivity, reason: not valid java name */
    /* synthetic */ void m82x92d5fc89(String s) {
        LogUtils.i(TAG, "[fetchPointsInMap] get Map success " + s);
        this.mMapName = s;
        this.mStateTextView.setText(" Map name : " + s);
        getPoints(s);
    }

    /* JADX INFO: renamed from: lambda$fetchPointsInMap$5$com-ubtechinc-cadebot_demo-nav-NormalNavActivity, reason: not valid java name */
    /* synthetic */ void m83x847fa2a8(CodeException e) {
        LogUtils.e(TAG, "[fetchPointsInMap] get Map fail ", e);
        this.mMapName = null;
        this.mStateTextView.setText(" is not set map or map is null ");
    }

    private int getNavTaskType() {
        int naviType = SpUtil.getInt(this, NaviConst.NAV_TYPE_SP_NAME, 0);
        switch (naviType) {
            case 1:
                return 3;
            case 2:
                return 2;
            default:
                return 4;
        }
    }

    private void startNavigation() {
        Point point = this.mSelectPoint;
        if (point == null) {
            LogUtils.i(TAG, " no point return ");
            return;
        }
        cancelNavigation();
        RequestNavToMsg liftMsg = new RequestNavToMsg();
        liftMsg.setCurrentPose(new LiftPose(0, 1.0f, 1.0f, 1.0f));
        liftMsg.setDestPose(new LiftPose(0, (float) point.getPosition().getX(), (float) point.getPosition().getY(), (float) point.getAttitude().getYaw()));
        liftMsg.setTask_type(getNavTaskType());
        ExtraParams extraParams = new ExtraParams().conflictStategy(1).fixConflictTimeout(-2L).ignoreConflictFail(false);
        ProgressiveAsyncTask<Object, CodeException, MapProgress> progressiveAsyncTaskNavigationToLift = this.mMapService.navigationToLift(liftMsg, extraParams);
        this.mNavigationTask = progressiveAsyncTaskNavigationToLift;
        progressiveAsyncTaskNavigationToLift.progress(new ProgressCallback() { // from class: com.ubtechinc.cadebot_demo.nav.NormalNavActivity$$ExternalSyntheticLambda3
            @Override // com.ubtrobot.async.ProgressCallback
            public final void onProgress(Object obj) {
                this.f$0.m88x7b02d345((MapProgress) obj);
            }
        }).done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.nav.NormalNavActivity$$ExternalSyntheticLambda4
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m89x6cac7964(obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.nav.NormalNavActivity$$ExternalSyntheticLambda5
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                this.f$0.m90x5e561f83((CodeException) obj);
            }
        }).start();
        this.mStateTextView.setText(R.string.navigating);
        this.mStart.setEnabled(false);
        this.mStop.setEnabled(true);
    }

    /* JADX INFO: renamed from: lambda$startNavigation$6$com-ubtechinc-cadebot_demo-nav-NormalNavActivity, reason: not valid java name */
    /* synthetic */ void m88x7b02d345(MapProgress progress) {
        String msg = progress.getProgress();
        LogUtils.i(TAG, "[startNavigation] navi progress " + msg);
        if (MapProgress.PROGRESS_OBSTACLE.equals(msg)) {
            this.mStateTextView.setText(R.string.obstacle);
            return;
        }
        if (MapProgress.PROGRESS_DOWN_CHARGE_ING.equals(msg)) {
            this.mStateTextView.setText(R.string.down_station);
        } else if (MapProgress.PROGRESS_OBSTACLE_CLEAR.equals(msg) || MapProgress.PROGRESS_DOWN_CHARGE_SUCCESS.equals(msg)) {
            this.mStateTextView.setText(R.string.navigating);
        }
    }

    /* JADX INFO: renamed from: lambda$startNavigation$7$com-ubtechinc-cadebot_demo-nav-NormalNavActivity, reason: not valid java name */
    /* synthetic */ void m89x6cac7964(Object o) {
        this.mStateTextView.setText(R.string.navigation_success);
        this.mStateTextView.postDelayed(new NormalNavActivity$$ExternalSyntheticLambda0(this), 2000L);
    }

    /* JADX INFO: renamed from: lambda$startNavigation$8$com-ubtechinc-cadebot_demo-nav-NormalNavActivity, reason: not valid java name */
    /* synthetic */ void m90x5e561f83(CodeException e) {
        int code = e.getCode();
        String msg = getString(R.string.navigation_failed) + code;
        this.mStateTextView.setText(msg);
        this.mStateTextView.postDelayed(new NormalNavActivity$$ExternalSyntheticLambda0(this), 2000L);
    }

    private void cancelNavigation() {
        ProgressiveAsyncTask<Object, CodeException, MapProgress> progressiveAsyncTask = this.mNavigationTask;
        if (progressiveAsyncTask != null) {
            progressiveAsyncTask.cancel();
        }
    }

    private void stopNavigation() {
        cancelNavigation();
        ExtraParams extraParams = new ExtraParams().conflictStategy(1).fixConflictTimeout(-2L).ignoreConflictFail(false);
        this.mMapService.stopNavigationTo(extraParams).start();
        clearViewState();
    }

    private void getPoints(String mapName) {
        UMapManager.getInstance().getReader().getPointsByType(mapName, new String[]{MapElementType.POINT_DESTINATION, MapElementType.POINT_DINING, MapElementType.POINT_RECYCLE, MapElementType.POINT_WELCOME}, new IUMapCallback<BaseResponse<ReadRequest, List<Point>>>() { // from class: com.ubtechinc.cadebot_demo.nav.NormalNavActivity.4
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, List<Point>> response) {
                if (response == null || response.getData() == null || response.getData().isEmpty()) {
                    NormalNavActivity.this.mStart.setEnabled(false);
                    return;
                }
                LogUtils.i(NormalNavActivity.TAG, "[getPoints] get response, data size: " + response.getData().size());
                NormalNavActivity.this.mStart.setEnabled(true);
                List<Point> desPoints = new ArrayList<>();
                List<Point> welcomePoints = new ArrayList<>();
                List<Point> otherPoints = new ArrayList<>();
                for (Point point : response.getData()) {
                    if (point.getDefaulType().equals(MapElementType.POINT_DESTINATION)) {
                        desPoints.add(point);
                    } else if (point.getDefaulType().equals(MapElementType.POINT_WELCOME)) {
                        welcomePoints.add(point);
                    } else {
                        otherPoints.add(point);
                    }
                }
                if (desPoints.isEmpty()) {
                    NormalNavActivity.this.mDestinationLayout.setVisibility(8);
                } else {
                    NormalNavActivity.this.mDestinationLayout.setVisibility(0);
                    NormalNavActivity.this.mDestinationAdapter.setDestinations(desPoints);
                }
                if (welcomePoints.isEmpty()) {
                    NormalNavActivity.this.mWelcomeLayout.setVisibility(8);
                } else {
                    NormalNavActivity.this.mWelcomeLayout.setVisibility(0);
                    NormalNavActivity.this.mWelcomeAdapter.setDestinations(welcomePoints);
                }
                if (otherPoints.isEmpty()) {
                    NormalNavActivity.this.mOtherLayout.setVisibility(8);
                } else {
                    NormalNavActivity.this.mOtherLayout.setVisibility(0);
                    NormalNavActivity.this.mOtherAdapter.setDestinations(otherPoints);
                }
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.e(NormalNavActivity.TAG, "[getPoints] error ", exception);
                NormalNavActivity.this.mStart.setEnabled(false);
            }
        });
    }
}
