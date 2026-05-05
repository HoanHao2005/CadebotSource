package com.ubtechinc.cadebot_demo.touchsensor;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.util.ThreadUtils;
import com.ubtechinc.coreservice.headerpower.bean.HeaderSensorStateEntity;
import com.ubtechinc.coreservice.headerpowersdk.HeaderPowerManager;
import com.ubtechinc.coreservice.headerpowersdk.iinterface.HeaderSensorStatusListener;

/* JADX INFO: loaded from: classes5.dex */
public class TouchSensorActivity extends Activity {
    private static final String TAG = "TouchSensorActivity";
    private HeaderSensorStatusListener sensorStatusListener = new AnonymousClass1();
    private TextView tvLeftValue;
    private TextView tvRightValue;

    /* JADX INFO: renamed from: com.ubtechinc.cadebot_demo.touchsensor.TouchSensorActivity$1, reason: invalid class name */
    class AnonymousClass1 implements HeaderSensorStatusListener {
        AnonymousClass1() {
        }

        @Override // com.ubtechinc.coreservice.headerpowersdk.iinterface.HeaderSensorStatusListener
        public void onStatusChange(final HeaderSensorStateEntity headerSensorStateEntity) {
            ThreadUtils.runInMain(new Runnable() { // from class: com.ubtechinc.cadebot_demo.touchsensor.TouchSensorActivity$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m108xc96401a6(headerSensorStateEntity);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onStatusChange$0$com-ubtechinc-cadebot_demo-touchsensor-TouchSensorActivity$1, reason: not valid java name */
        /* synthetic */ void m108xc96401a6(HeaderSensorStateEntity headerSensorStateEntity) {
            if (headerSensorStateEntity.getTouch_left()) {
                TouchSensorActivity.this.tvLeftValue.setText(R.string.touched);
            } else {
                TouchSensorActivity.this.tvLeftValue.setText(R.string.no_touch);
            }
            if (headerSensorStateEntity.getTouch_right()) {
                TouchSensorActivity.this.tvRightValue.setText(R.string.touched);
            } else {
                TouchSensorActivity.this.tvRightValue.setText(R.string.no_touch);
            }
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.touch_sensor);
        initView();
        initData();
    }

    private void initView() {
        this.tvLeftValue = (TextView) findViewById(R.id.tvLeftValue);
        this.tvRightValue = (TextView) findViewById(R.id.tvRightValue);
        findViewById(R.id.btnExit).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.touchsensor.TouchSensorActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m107x16fb7005(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initView$0$com-ubtechinc-cadebot_demo-touchsensor-TouchSensorActivity, reason: not valid java name */
    /* synthetic */ void m107x16fb7005(View view) {
        finish();
    }

    private void initData() {
        HeaderPowerManager.INSTANCE.get().setHeaderSensorStatusListener(this.sensorStatusListener);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        HeaderPowerManager.INSTANCE.get().removeHeaderSensorStatusListener(this.sensorStatusListener);
    }
}
