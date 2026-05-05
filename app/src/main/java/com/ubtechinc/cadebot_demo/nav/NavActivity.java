package com.ubtechinc.cadebot_demo.nav;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.ubtechinc.cadebot_demo.R;

/* JADX INFO: loaded from: classes4.dex */
public class NavActivity extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.nav);
        findViewById(R.id.exit).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.NavActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m78lambda$onCreate$0$comubtechinccadebot_demonavNavActivity(view);
            }
        });
        findViewById(R.id.normal_nav).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.NavActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m79lambda$onCreate$1$comubtechinccadebot_demonavNavActivity(view);
            }
        });
        findViewById(R.id.go_charge).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.NavActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m80lambda$onCreate$2$comubtechinccadebot_demonavNavActivity(view);
            }
        });
        findViewById(R.id.set_navi_speed).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.NavActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m81lambda$onCreate$3$comubtechinccadebot_demonavNavActivity(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ubtechinc-cadebot_demo-nav-NavActivity, reason: not valid java name */
    /* synthetic */ void m78lambda$onCreate$0$comubtechinccadebot_demonavNavActivity(View v) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-ubtechinc-cadebot_demo-nav-NavActivity, reason: not valid java name */
    /* synthetic */ void m79lambda$onCreate$1$comubtechinccadebot_demonavNavActivity(View v) {
        Intent navIntent = new Intent(this, (Class<?>) NormalNavActivity.class);
        startActivity(navIntent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-ubtechinc-cadebot_demo-nav-NavActivity, reason: not valid java name */
    /* synthetic */ void m80lambda$onCreate$2$comubtechinccadebot_demonavNavActivity(View v) {
        Intent navIntent = new Intent(this, (Class<?>) GoChargeActivity.class);
        startActivity(navIntent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$3$com-ubtechinc-cadebot_demo-nav-NavActivity, reason: not valid java name */
    /* synthetic */ void m81lambda$onCreate$3$comubtechinccadebot_demonavNavActivity(View v) {
        Intent navIntent = new Intent(this, (Class<?>) SetSpeedActivity.class);
        startActivity(navIntent);
    }
}
