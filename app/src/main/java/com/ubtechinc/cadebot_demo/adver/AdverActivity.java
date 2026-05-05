package com.ubtechinc.cadebot_demo.adver;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import com.ubtechinc.cadebot_demo.R;

/* JADX INFO: loaded from: classes11.dex */
public class AdverActivity extends Activity {
    private Button adverExit;
    private Button closeScreen;
    private Button openScreen;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.adver);
        initView();
        initData();
    }

    private void initView() {
        this.adverExit = (Button) findViewById(R.id.adver_exit);
        this.openScreen = (Button) findViewById(R.id.open_screen);
        this.closeScreen = (Button) findViewById(R.id.close_screen);
        this.adverExit.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.adver.AdverActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m41lambda$initView$0$comubtechinccadebot_demoadverAdverActivity(view);
            }
        });
        this.openScreen.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.adver.AdverActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m42lambda$initView$1$comubtechinccadebot_demoadverAdverActivity(view);
            }
        });
        this.closeScreen.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.adver.AdverActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m43lambda$initView$2$comubtechinccadebot_demoadverAdverActivity(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initView$0$com-ubtechinc-cadebot_demo-adver-AdverActivity, reason: not valid java name */
    /* synthetic */ void m41lambda$initView$0$comubtechinccadebot_demoadverAdverActivity(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$initView$1$com-ubtechinc-cadebot_demo-adver-AdverActivity, reason: not valid java name */
    /* synthetic */ void m42lambda$initView$1$comubtechinccadebot_demoadverAdverActivity(View view) {
        setAdverScreenOpen();
    }

    /* JADX INFO: renamed from: lambda$initView$2$com-ubtechinc-cadebot_demo-adver-AdverActivity, reason: not valid java name */
    /* synthetic */ void m43lambda$initView$2$comubtechinccadebot_demoadverAdverActivity(View view) {
        setAdverScreenClose();
    }

    private void initData() {
        AdverPlayerControl.getInstance().getAdverScreenSwitch();
    }

    private void setAdverScreenOpen() {
        if (!AdverPlayerControl.getInstance().getCurrentScreenSwitch()) {
            if (isFastClick()) {
                return;
            }
            Toast.makeText(this, R.string.adver_set_wait, 1).show();
            AdverPlayerControl.getInstance().setAdverScreenSwitch(true);
            return;
        }
        Toast.makeText(this, R.string.adver_state_opne, 1).show();
    }

    private void setAdverScreenClose() {
        if (AdverPlayerControl.getInstance().getCurrentScreenSwitch()) {
            if (isFastClick()) {
                return;
            }
            Toast.makeText(this, R.string.adver_set_wait, 1).show();
            AdverPlayerControl.getInstance().setAdverScreenSwitch(false);
            return;
        }
        Toast.makeText(this, R.string.adver_state_close, 1).show();
    }

    private boolean isFastClick() {
        if (ClickHelper.isFastDoubleAdverSwitchClick(6000L)) {
            Toast.makeText(this, R.string.tips_adver_switch_conflict, 1).show();
            return true;
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        AdverPlayerControl.getInstance().quitAdverPlay();
    }
}
