package com.ubtechinc.cadebot_demo;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.ubtechinc.cadebot_demo.adver.AdverActivity;
import com.ubtechinc.cadebot_demo.ambientlight.AmbientLightActivity;
import com.ubtechinc.cadebot_demo.battery.BatteryActivity;
import com.ubtechinc.cadebot_demo.detect.DetectActivity;
import com.ubtechinc.cadebot_demo.map.MapManagerActivity;
import com.ubtechinc.cadebot_demo.nav.NavActivity;
import com.ubtechinc.cadebot_demo.plateled.LampActivity;
import com.ubtechinc.cadebot_demo.touchsensor.TouchSensorActivity;

/* JADX INFO: loaded from: classes14.dex */
public class MainActivity extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        findViewById(R.id.exit).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.MainActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m31lambda$onCreate$0$comubtechinccadebot_demoMainActivity(view);
            }
        });
        findViewById(R.id.map).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.MainActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m32lambda$onCreate$1$comubtechinccadebot_demoMainActivity(view);
            }
        });
        findViewById(R.id.nav).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.MainActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m33lambda$onCreate$2$comubtechinccadebot_demoMainActivity(view);
            }
        });
        findViewById(R.id.detect).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.MainActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m34lambda$onCreate$3$comubtechinccadebot_demoMainActivity(view);
            }
        });
        findViewById(R.id.lamp).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.MainActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m35lambda$onCreate$4$comubtechinccadebot_demoMainActivity(view);
            }
        });
        findViewById(R.id.battery).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.MainActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m36lambda$onCreate$5$comubtechinccadebot_demoMainActivity(view);
            }
        });
        findViewById(R.id.adver).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.MainActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m37lambda$onCreate$6$comubtechinccadebot_demoMainActivity(view);
            }
        });
        findViewById(R.id.ambient_light).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.MainActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m38lambda$onCreate$7$comubtechinccadebot_demoMainActivity(view);
            }
        });
        findViewById(R.id.touch_sensor).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.MainActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m39lambda$onCreate$8$comubtechinccadebot_demoMainActivity(view);
            }
        });
        findViewById(R.id.setting).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.MainActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m40lambda$onCreate$9$comubtechinccadebot_demoMainActivity(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ubtechinc-cadebot_demo-MainActivity, reason: not valid java name */
    /* synthetic */ void m31lambda$onCreate$0$comubtechinccadebot_demoMainActivity(View v) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-ubtechinc-cadebot_demo-MainActivity, reason: not valid java name */
    /* synthetic */ void m32lambda$onCreate$1$comubtechinccadebot_demoMainActivity(View v) {
        Intent navIntent = new Intent(this, (Class<?>) MapManagerActivity.class);
        startActivity(navIntent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-ubtechinc-cadebot_demo-MainActivity, reason: not valid java name */
    /* synthetic */ void m33lambda$onCreate$2$comubtechinccadebot_demoMainActivity(View v) {
        Intent navIntent = new Intent(this, (Class<?>) NavActivity.class);
        startActivity(navIntent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$3$com-ubtechinc-cadebot_demo-MainActivity, reason: not valid java name */
    /* synthetic */ void m34lambda$onCreate$3$comubtechinccadebot_demoMainActivity(View v) {
        Intent navIntent = new Intent(this, (Class<?>) DetectActivity.class);
        startActivity(navIntent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$4$com-ubtechinc-cadebot_demo-MainActivity, reason: not valid java name */
    /* synthetic */ void m35lambda$onCreate$4$comubtechinccadebot_demoMainActivity(View v) {
        Intent navIntent = new Intent(this, (Class<?>) LampActivity.class);
        startActivity(navIntent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$5$com-ubtechinc-cadebot_demo-MainActivity, reason: not valid java name */
    /* synthetic */ void m36lambda$onCreate$5$comubtechinccadebot_demoMainActivity(View v) {
        Intent navIntent = new Intent(this, (Class<?>) BatteryActivity.class);
        startActivity(navIntent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$6$com-ubtechinc-cadebot_demo-MainActivity, reason: not valid java name */
    /* synthetic */ void m37lambda$onCreate$6$comubtechinccadebot_demoMainActivity(View view) {
        Intent navIntent = new Intent(this, (Class<?>) AdverActivity.class);
        startActivity(navIntent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$7$com-ubtechinc-cadebot_demo-MainActivity, reason: not valid java name */
    /* synthetic */ void m38lambda$onCreate$7$comubtechinccadebot_demoMainActivity(View view) {
        Intent navIntent = new Intent(this, (Class<?>) AmbientLightActivity.class);
        startActivity(navIntent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$8$com-ubtechinc-cadebot_demo-MainActivity, reason: not valid java name */
    /* synthetic */ void m39lambda$onCreate$8$comubtechinccadebot_demoMainActivity(View view) {
        Intent navIntent = new Intent(this, (Class<?>) TouchSensorActivity.class);
        startActivity(navIntent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$9$com-ubtechinc-cadebot_demo-MainActivity, reason: not valid java name */
    /* synthetic */ void m40lambda$onCreate$9$comubtechinccadebot_demoMainActivity(View v) {
        Intent intent = new Intent("com.ubtechinc.action.settings");
        intent.setFlags(268435456);
        startActivity(intent);
    }
}
