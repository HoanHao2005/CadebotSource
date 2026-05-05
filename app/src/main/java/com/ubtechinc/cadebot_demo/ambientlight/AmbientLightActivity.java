package com.ubtechinc.cadebot_demo.ambientlight;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.ambientlight.adapter.AmbientLightAdapter;
import com.ubtechinc.cadebot_demo.ambientlight.data.AmbientLightData;
import com.ubtechinc.cadebot_demo.ambientlight.interfaces.AmbientLightItemClickListener;
import com.ubtechinc.cadebot_demo.ambientlight.model.AmbientLightModel;
import com.ubtechinc.cadebot_demo.service.ServiceFactory;
import com.ubtechinc.cadebot_demo.util.LogUtils;
import com.ubtechinc.coreservice.robotcontrolsdk.service.lamp.LampService;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;

/* JADX INFO: loaded from: classes4.dex */
public class AmbientLightActivity extends Activity {
    private static final String TAG = "AmbientLightActivity";
    private RecyclerView mRecyclerView;
    private LampService mLampService = ServiceFactory.getInstance().getLampManager();
    private AmbientLightItemClickListener itemClickListener = new AmbientLightItemClickListener() { // from class: com.ubtechinc.cadebot_demo.ambientlight.AmbientLightActivity$$ExternalSyntheticLambda4
        @Override // com.ubtechinc.cadebot_demo.ambientlight.interfaces.AmbientLightItemClickListener
        public final void onItemClick(int i, AmbientLightData ambientLightData) {
            this.f$0.m51x510d9f7a(i, ambientLightData);
        }
    };

    /* JADX INFO: renamed from: lambda$new$2$com-ubtechinc-cadebot_demo-ambientlight-AmbientLightActivity, reason: not valid java name */
    /* synthetic */ void m51x510d9f7a(int position, final AmbientLightData ambientLightData) {
        this.mLampService.setLampEffects(ambientLightData.type).done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.ambientlight.AmbientLightActivity$$ExternalSyntheticLambda2
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m49x2890c03c(ambientLightData, (Integer) obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.ambientlight.AmbientLightActivity$$ExternalSyntheticLambda3
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                this.f$0.m50xbccf2fdb(ambientLightData, (CodeException) obj);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$new$0$com-ubtechinc-cadebot_demo-ambientlight-AmbientLightActivity, reason: not valid java name */
    /* synthetic */ void m49x2890c03c(AmbientLightData ambientLightData, Integer integer) {
        LogUtils.d(TAG, "[setLampEffects] success, " + getString(ambientLightData.text_res));
    }

    /* JADX INFO: renamed from: lambda$new$1$com-ubtechinc-cadebot_demo-ambientlight-AmbientLightActivity, reason: not valid java name */
    /* synthetic */ void m50xbccf2fdb(AmbientLightData ambientLightData, CodeException e) {
        LogUtils.d(TAG, "[setLampEffects] fail, " + getString(ambientLightData.text_res));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ambient_light);
        initView();
        initData();
    }

    private void initView() {
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        findViewById(R.id.btnExit).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.ambientlight.AmbientLightActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m47xb0e82c6a(view);
            }
        });
        findViewById(R.id.customized_ambient_lighting).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.ambientlight.AmbientLightActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m48x45269c09(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initView$3$com-ubtechinc-cadebot_demo-ambientlight-AmbientLightActivity, reason: not valid java name */
    /* synthetic */ void m47xb0e82c6a(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$initView$4$com-ubtechinc-cadebot_demo-ambientlight-AmbientLightActivity, reason: not valid java name */
    /* synthetic */ void m48x45269c09(View view) {
        Intent navIntent = new Intent(this, (Class<?>) CustomizedAmbientLightActivity.class);
        startActivity(navIntent);
    }

    private void initData() {
        AmbientLightModel ambientLightModel = new AmbientLightModel();
        AmbientLightAdapter adapter = new AmbientLightAdapter();
        adapter.setItemClickListener(this.itemClickListener);
        this.mRecyclerView.setAdapter(adapter);
        GridLayoutManager manager = new GridLayoutManager(this, 2);
        this.mRecyclerView.setLayoutManager(manager);
        adapter.setDataList(ambientLightModel.getListData());
    }
}
