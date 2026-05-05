package com.ubtechinc.cadebot_demo.battery;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.service.ServiceFactory;
import com.ubtechinc.cadebot_demo.util.LogUtils;
import com.ubtechinc.cadebot_demo.util.ThreadUtils;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrol.message.BatteryNotifyMsg;
import com.ubtechinc.coreservice.robotcontrolsdk.interfaces.IBatteryService;
import com.ubtechinc.coreservice.robotcontrolsdk.listener.BatteryStateListener;

/* JADX INFO: loaded from: classes9.dex */
public class BatteryActivity extends Activity {
    public static final String TAG = "BatteryActivity";
    private IBatteryService mBatteryService = ServiceFactory.getInstance().getBatteryService();
    private BatteryStateListener mListener = new AnonymousClass1();
    private TextView tvChargingDockValue;
    private TextView tvChargingLineValue;
    private TextView tvChargingValue;
    private TextView tvPowerValue;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.battery);
        initView();
    }

    private void initView() {
        this.tvPowerValue = (TextView) findViewById(R.id.tvPowerValue);
        this.tvChargingValue = (TextView) findViewById(R.id.tvChargingValue);
        this.tvChargingLineValue = (TextView) findViewById(R.id.tvChargingLineValue);
        this.tvChargingDockValue = (TextView) findViewById(R.id.tvChargingDockValue);
        findViewById(R.id.exit).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.battery.BatteryActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m55xdc3fbb8d(view);
            }
        });
        updateData();
        this.mBatteryService.addBatteryListener(this.mListener);
    }

    /* JADX INFO: renamed from: lambda$initView$0$com-ubtechinc-cadebot_demo-battery-BatteryActivity, reason: not valid java name */
    /* synthetic */ void m55xdc3fbb8d(View view) {
        finish();
    }

    private void updateData() {
        boolean isCharging = this.mBatteryService.isCharging();
        boolean isChargingLine = this.mBatteryService.isChargeLine();
        boolean isChargingDock = this.mBatteryService.isChargeDock();
        int level = 0;
        BatteryNotifyMsg notifyMsg = this.mBatteryService.getCachedBatteryMsg();
        if (notifyMsg != null) {
            level = notifyMsg.getSoc();
        }
        this.tvPowerValue.setText(RobotConst.EMPTY_STR + level);
        TextView textView = this.tvChargingValue;
        int i = R.string.yes;
        textView.setText(isCharging ? R.string.yes : R.string.no);
        this.tvChargingLineValue.setText(isChargingLine ? R.string.yes : R.string.no);
        TextView textView2 = this.tvChargingDockValue;
        if (!isChargingDock) {
            i = R.string.no;
        }
        textView2.setText(i);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mBatteryService.removeBatteryListener(this.mListener);
    }

    /* JADX INFO: renamed from: com.ubtechinc.cadebot_demo.battery.BatteryActivity$1, reason: invalid class name */
    class AnonymousClass1 implements BatteryStateListener {
        AnonymousClass1() {
        }

        @Override // com.ubtechinc.coreservice.robotcontrolsdk.listener.BatteryStateListener
        public void onBatteryChange(final BatteryNotifyMsg batteryNotifyMsg) {
            LogUtils.i(BatteryActivity.TAG, "on onBatteryChange  " + batteryNotifyMsg.getSoc());
            ThreadUtils.runInMain(new Runnable() { // from class: com.ubtechinc.cadebot_demo.battery.BatteryActivity$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m57x67fb310a(batteryNotifyMsg);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onBatteryChange$0$com-ubtechinc-cadebot_demo-battery-BatteryActivity$1, reason: not valid java name */
        /* synthetic */ void m56x4ddfb26b(BatteryNotifyMsg batteryNotifyMsg) {
            BatteryActivity.this.tvPowerValue.setText(RobotConst.EMPTY_STR + batteryNotifyMsg.getSoc());
        }

        /* JADX INFO: renamed from: lambda$onBatteryChange$1$com-ubtechinc-cadebot_demo-battery-BatteryActivity$1, reason: not valid java name */
        /* synthetic */ void m57x67fb310a(final BatteryNotifyMsg batteryNotifyMsg) {
            BatteryActivity.this.tvPowerValue.post(new Runnable() { // from class: com.ubtechinc.cadebot_demo.battery.BatteryActivity$1$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m56x4ddfb26b(batteryNotifyMsg);
                }
            });
        }

        @Override // com.ubtechinc.coreservice.robotcontrolsdk.listener.BatteryStateListener
        public void onCharging(int i) {
            ThreadUtils.runInMain(new Runnable() { // from class: com.ubtechinc.cadebot_demo.battery.BatteryActivity$1$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m58xf026655d();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onCharging$2$com-ubtechinc-cadebot_demo-battery-BatteryActivity$1, reason: not valid java name */
        /* synthetic */ void m58xf026655d() {
            BatteryActivity.this.tvChargingValue.setText(R.string.yes);
        }

        @Override // com.ubtechinc.coreservice.robotcontrolsdk.listener.BatteryStateListener
        public void onDisCharge() {
            ThreadUtils.runInMain(new Runnable() { // from class: com.ubtechinc.cadebot_demo.battery.BatteryActivity$1$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m60x57a311e3();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onDisCharge$3$com-ubtechinc-cadebot_demo-battery-BatteryActivity$1, reason: not valid java name */
        /* synthetic */ void m60x57a311e3() {
            BatteryActivity.this.tvChargingValue.setText(R.string.no);
        }

        @Override // com.ubtechinc.coreservice.robotcontrolsdk.listener.BatteryStateListener
        public void onConnecting(final int i) {
            ThreadUtils.runInMain(new Runnable() { // from class: com.ubtechinc.cadebot_demo.battery.BatteryActivity$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m59xb380b174(i);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onConnecting$4$com-ubtechinc-cadebot_demo-battery-BatteryActivity$1, reason: not valid java name */
        /* synthetic */ void m59xb380b174(int i) {
            if (i == 1) {
                BatteryActivity.this.tvChargingLineValue.setText(R.string.yes);
            } else if (i == 2) {
                BatteryActivity.this.tvChargingDockValue.setText(R.string.yes);
            }
        }

        @Override // com.ubtechinc.coreservice.robotcontrolsdk.listener.BatteryStateListener
        public void onDisconnect() {
            ThreadUtils.runInMain(new Runnable() { // from class: com.ubtechinc.cadebot_demo.battery.BatteryActivity$1$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m61xed6505af();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onDisconnect$5$com-ubtechinc-cadebot_demo-battery-BatteryActivity$1, reason: not valid java name */
        /* synthetic */ void m61xed6505af() {
            BatteryActivity.this.tvChargingLineValue.setText(R.string.no);
            BatteryActivity.this.tvChargingDockValue.setText(R.string.no);
        }
    }
}
