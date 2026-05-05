package com.ubtechinc.cadebot_demo.ambientlight;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.service.ServiceFactory;
import com.ubtechinc.cadebot_demo.util.LogUtils;
import com.ubtechinc.coreservice.robotcontrolsdk.service.lamp.LampService;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;

/* JADX INFO: loaded from: classes4.dex */
public class CustomizedAmbientLightActivity extends Activity {
    private static final String TAG = "CustomizedAmbientLightActivity";
    private EditText etBlueValue;
    private EditText etDuration;
    private EditText etFrequency;
    private EditText etGreenValue;
    private EditText etMode;
    private EditText etRedValue;
    private LampService lampService = ServiceFactory.getInstance().getLampManager();

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.customized_ambient_light);
        initView();
    }

    private void initView() {
        this.etMode = (EditText) findViewById(R.id.etMode);
        this.etRedValue = (EditText) findViewById(R.id.etRedValue);
        this.etGreenValue = (EditText) findViewById(R.id.etGreenValue);
        this.etBlueValue = (EditText) findViewById(R.id.etBlueValue);
        this.etFrequency = (EditText) findViewById(R.id.etFrequency);
        this.etDuration = (EditText) findViewById(R.id.etDuration);
        findViewById(R.id.btnExit).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.ambientlight.CustomizedAmbientLightActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m52xd703ae(view);
            }
        });
        findViewById(R.id.btnSetEffect).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.ambientlight.CustomizedAmbientLightActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m53x8321b88d(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initView$0$com-ubtechinc-cadebot_demo-ambientlight-CustomizedAmbientLightActivity, reason: not valid java name */
    /* synthetic */ void m52xd703ae(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$initView$1$com-ubtechinc-cadebot_demo-ambientlight-CustomizedAmbientLightActivity, reason: not valid java name */
    /* synthetic */ void m53x8321b88d(View view) {
        setCustomerEffect();
    }

    private void setCustomerEffect() {
        String mode = this.etMode.getText().toString().trim();
        if (mode == null || mode.isEmpty()) {
            this.etMode.requestFocus();
            return;
        }
        String red = this.etRedValue.getText().toString().trim();
        if (red == null || red.isEmpty()) {
            this.etRedValue.requestFocus();
            return;
        }
        String green = this.etGreenValue.getText().toString().trim();
        if (green == null || green.isEmpty()) {
            this.etGreenValue.requestFocus();
            return;
        }
        String blue = this.etBlueValue.getText().toString().trim();
        if (blue == null || blue.isEmpty()) {
            this.etBlueValue.requestFocus();
            return;
        }
        String frequency = this.etFrequency.getText().toString().trim();
        if (frequency == null || frequency.isEmpty()) {
            this.etFrequency.requestFocus();
            return;
        }
        String duration = this.etDuration.getText().toString().trim();
        if (duration == null || duration.isEmpty()) {
            this.etDuration.requestFocus();
        } else {
            this.lampService.setLampRGB(0, Integer.parseInt(mode), Integer.parseInt(red), Integer.parseInt(green), Integer.parseInt(blue), Integer.parseInt(frequency), Integer.parseInt(duration), 0).done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.ambientlight.CustomizedAmbientLightActivity$$ExternalSyntheticLambda0
                @Override // com.ubtrobot.async.DoneCallback
                public final void onDone(Object obj) {
                    LogUtils.i(CustomizedAmbientLightActivity.TAG, "[setLampRGB] success!");
                }
            }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.ambientlight.CustomizedAmbientLightActivity$$ExternalSyntheticLambda1
                @Override // com.ubtrobot.async.FailCallback
                public final void onFail(Object obj) {
                    LogUtils.e(CustomizedAmbientLightActivity.TAG, "[setLampRGB] fail: " + ((CodeException) obj).getMessage());
                }
            }).start();
        }
    }
}
