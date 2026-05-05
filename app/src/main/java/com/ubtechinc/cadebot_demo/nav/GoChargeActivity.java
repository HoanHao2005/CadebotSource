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
import com.ubtechinc.coreservice.robotcontrol.message.map.DockMsg;
import com.ubtechinc.coreservice.robotcontrol.message.map.MapProgress;
import com.ubtechinc.coreservice.robotcontrol.message.map.response.Pose;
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
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GoChargeActivity extends Activity {
    public static final String TAG = "GoChargeActivity";
    private UmapPointAdapter mDestinationAdapter;
    private View mDestinationLayout;
    private RecyclerView mDestinationPointRecyclerView;
    private Button mGetMap;
    private String mMapName;
    private IMapService mMapService = MapService.INSTANCE.get();
    private ProgressiveAsyncTask<Object, CodeException, MapProgress> mNavigationTask;
    private Point mSelectPoint;
    private Button mStart;
    private TextView mStateTextView;
    private Button mStop;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.go_charge);
        findViewById(R.id.exit).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.GoChargeActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m71x7929094a(view);
            }
        });
        this.mStart = (Button) findViewById(R.id.start);
        this.mStop = (Button) findViewById(R.id.stop);
        this.mGetMap = (Button) findViewById(R.id.get_map);
        this.mStateTextView = (TextView) findViewById(R.id.map_name);
        this.mStart.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.GoChargeActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m72x78b2a34b(view);
            }
        });
        this.mStop.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.GoChargeActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m73x783c3d4c(view);
            }
        });
        this.mDestinationLayout = findViewById(R.id.destination_layout);
        this.mDestinationPointRecyclerView = (RecyclerView) findViewById(R.id.destination_rv);
        UmapPointAdapter umapPointAdapter = new UmapPointAdapter(this);
        this.mDestinationAdapter = umapPointAdapter;
        this.mDestinationPointRecyclerView.setAdapter(umapPointAdapter);
        this.mDestinationPointRecyclerView.setLayoutManager(new GridLayoutManager(this, 6));
        this.mDestinationAdapter.setOnPointClickListener(new OnPointClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.GoChargeActivity.1
            @Override // com.ubtechinc.cadebot_demo.nav.OnPointClickListener
            public void onPointClick(Point point) {
                GoChargeActivity.this.mSelectPoint = point;
                if (GoChargeActivity.this.mSelectPoint != null) {
                    GoChargeActivity.this.mStart.setEnabled(true);
                } else {
                    GoChargeActivity.this.mStart.setEnabled(false);
                }
            }
        });
        this.mGetMap.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.GoChargeActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m74x77c5d74d(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ubtechinc-cadebot_demo-nav-GoChargeActivity, reason: not valid java name */
    /* synthetic */ void m71x7929094a(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-ubtechinc-cadebot_demo-nav-GoChargeActivity, reason: not valid java name */
    /* synthetic */ void m72x78b2a34b(View v) {
        startNavigation();
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-ubtechinc-cadebot_demo-nav-GoChargeActivity, reason: not valid java name */
    /* synthetic */ void m73x783c3d4c(View v) {
        stopNavigation();
    }

    /* JADX INFO: renamed from: lambda$onCreate$3$com-ubtechinc-cadebot_demo-nav-GoChargeActivity, reason: not valid java name */
    /* synthetic */ void m74x77c5d74d(View v) {
        fetchPointsInMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearViewState() {
        this.mDestinationAdapter.clear();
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
        this.mMapService.getMap(null).done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.nav.GoChargeActivity$$ExternalSyntheticLambda0
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m69xdb2ab28d((String) obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.nav.GoChargeActivity$$ExternalSyntheticLambda3
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                this.f$0.m70xdab44c8e((CodeException) obj);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$fetchPointsInMap$4$com-ubtechinc-cadebot_demo-nav-GoChargeActivity, reason: not valid java name */
    /* synthetic */ void m69xdb2ab28d(String s) {
        LogUtils.i(TAG, "[fetchPointsInMap] get Map success " + s);
        this.mMapName = s;
        this.mStateTextView.setText(" Map name : " + s);
        getPoints(s);
    }

    /* JADX INFO: renamed from: lambda$fetchPointsInMap$5$com-ubtechinc-cadebot_demo-nav-GoChargeActivity, reason: not valid java name */
    /* synthetic */ void m70xdab44c8e(CodeException e) {
        LogUtils.e(TAG, "[fetchPointsInMap] get Map fail ", e);
        this.mMapName = null;
        this.mStateTextView.setText(" is not set map or map is null ");
    }

    private void getPoints(String mapName) {
        UMapManager.getInstance().getReader().getPointsByType(mapName, new String[]{MapElementType.POINT_CHARGE}, new IUMapCallback<BaseResponse<ReadRequest, List<Point>>>() { // from class: com.ubtechinc.cadebot_demo.nav.GoChargeActivity.2
            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onStart() {
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onSuccess(BaseResponse<ReadRequest, List<Point>> response) {
                if (response == null || response.getData() == null || response.getData().isEmpty()) {
                    GoChargeActivity.this.mDestinationLayout.setVisibility(8);
                    GoChargeActivity.this.mStart.setEnabled(false);
                } else {
                    LogUtils.i(GoChargeActivity.TAG, "[getPoints] get response, data size: " + response.getData().size());
                    GoChargeActivity.this.mDestinationLayout.setVisibility(0);
                    GoChargeActivity.this.mDestinationAdapter.setDestinations(response.getData());
                    GoChargeActivity.this.mStart.setEnabled(true);
                }
            }

            @Override // com.ubtechinc.umap.callback.IUMapCallback
            public void onFail(CodeException exception) {
                LogUtils.e(GoChargeActivity.TAG, "[getPoints] error ", exception);
            }
        });
    }

    private void startNavigation() {
        Point point = this.mSelectPoint;
        if (point == null) {
            LogUtils.i(TAG, "[startNavigation] no point return ");
            return;
        }
        cancelNavigation();
        Pose pose = new Pose((float) point.getPosition().getX(), (float) point.getPosition().getY(), (float) point.getAttitude().getYaw());
        DockMsg dockMsg = new DockMsg(DockMsg.Type.INSTANCE.getUP(), this.mMapName, 0, pose);
        this.mMapService.autoGoStop(dockMsg).progress(new ProgressCallback() { // from class: com.ubtechinc.cadebot_demo.nav.GoChargeActivity$$ExternalSyntheticLambda4
            @Override // com.ubtrobot.async.ProgressCallback
            public final void onProgress(Object obj) {
                this.f$0.m75xeaea1451((MapProgress) obj);
            }
        }).done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.nav.GoChargeActivity$$ExternalSyntheticLambda5
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m76xea73ae52(obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.nav.GoChargeActivity$$ExternalSyntheticLambda6
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                this.f$0.m77xe9fd4853((CodeException) obj);
            }
        }).start();
        this.mStart.setEnabled(false);
        this.mStop.setEnabled(true);
    }

    /* JADX INFO: renamed from: lambda$startNavigation$6$com-ubtechinc-cadebot_demo-nav-GoChargeActivity, reason: not valid java name */
    /* synthetic */ void m75xeaea1451(MapProgress mapProgress) {
        String msg = mapProgress.getProgress();
        LogUtils.i(TAG, "[startNavigation] navi progress " + msg);
        if (MapProgress.PROGRESS_TO_CHARGE.equals(mapProgress.getProgress())) {
            this.mStateTextView.setText(R.string.navigating);
            return;
        }
        if (MapProgress.PROGRESS_TO_DOCK.equals(mapProgress.getProgress())) {
            this.mStateTextView.setText(R.string.go_station);
        } else if (MapProgress.PROGRESS_OBSTACLE.equals(msg)) {
            this.mStateTextView.setText(R.string.obstacle);
        } else if (MapProgress.PROGRESS_OBSTACLE_CLEAR.equals(msg)) {
            this.mStateTextView.setText(R.string.navigating);
        }
    }

    /* JADX INFO: renamed from: lambda$startNavigation$7$com-ubtechinc-cadebot_demo-nav-GoChargeActivity, reason: not valid java name */
    /* synthetic */ void m76xea73ae52(Object o) {
        this.mStateTextView.setText(R.string.navigation_success);
        this.mStateTextView.postDelayed(new GoChargeActivity$$ExternalSyntheticLambda7(this), 2000L);
    }

    /* JADX INFO: renamed from: lambda$startNavigation$8$com-ubtechinc-cadebot_demo-nav-GoChargeActivity, reason: not valid java name */
    /* synthetic */ void m77xe9fd4853(CodeException e) {
        int code = e.getCode();
        String msg = getString(R.string.navigation_failed) + code;
        this.mStateTextView.setText(msg);
        this.mStateTextView.postDelayed(new GoChargeActivity$$ExternalSyntheticLambda7(this), 2000L);
    }

    private void cancelNavigation() {
        ProgressiveAsyncTask<Object, CodeException, MapProgress> progressiveAsyncTask = this.mNavigationTask;
        if (progressiveAsyncTask != null) {
            progressiveAsyncTask.cancel();
        }
    }

    private void stopNavigation() {
        cancelNavigation();
        this.mMapService.cancelStop().done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.nav.GoChargeActivity$$ExternalSyntheticLambda8
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                LogUtils.i(GoChargeActivity.TAG, "[stopNavigation] cancelStop done ");
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.nav.GoChargeActivity$$ExternalSyntheticLambda9
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                LogUtils.e(GoChargeActivity.TAG, "[stopNavigation] cancelStop failed ", (CodeException) obj);
            }
        }).start();
        clearViewState();
    }
}
