package com.ubtechinc.cadebot_demo.plateled;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.ubtechinc.cadebot_demo.R;

/* JADX INFO: loaded from: classes7.dex */
public class LampActivity extends Activity {
    public static final String TAG = "DetectActivity";

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lamp);
        findViewById(R.id.exit).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.plateled.LampActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m106x1edf268a(view);
            }
        });
        findViewById(R.id.open_lamp_1).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.plateled.LampActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LampManager.getInstance().setLamp(true, false, false, false);
            }
        });
        findViewById(R.id.close_lamp_1).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.plateled.LampActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LampManager.getInstance().closeLamp(1);
            }
        });
        findViewById(R.id.open_lamp_2).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.plateled.LampActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LampManager.getInstance().setLamp(false, true, false, false);
            }
        });
        findViewById(R.id.close_lamp_2).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.plateled.LampActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LampManager.getInstance().closeLamp(2);
            }
        });
        findViewById(R.id.open_lamp_3).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.plateled.LampActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LampManager.getInstance().setLamp(false, false, true, false);
            }
        });
        findViewById(R.id.close_lamp_3).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.plateled.LampActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LampManager.getInstance().closeLamp(3);
            }
        });
        findViewById(R.id.open_lamp_4).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.plateled.LampActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LampManager.getInstance().setLamp(false, false, false, true);
            }
        });
        findViewById(R.id.close_lamp_4).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.plateled.LampActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LampManager.getInstance().closeLamp(4);
            }
        });
        findViewById(R.id.open_all).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.plateled.LampActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LampManager.getInstance().setLamp(true, true, true, true);
            }
        });
        findViewById(R.id.close_all).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.plateled.LampActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LampManager.getInstance().setLamp(false, false, false, false);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ubtechinc-cadebot_demo-plateled-LampActivity, reason: not valid java name */
    /* synthetic */ void m106x1edf268a(View view) {
        finish();
    }
}
