package com.ubtechinc.cadebot_demo.nav;

import android.app.Activity;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.util.LogUtils;
import com.ubtechinc.cadebot_demo.util.SpUtil;
import com.ubtechinc.cadebot_demo.widget.RadioGroupEx;
import com.ubtechinc.cadebot_demo.widget.SlideSelectView;
import com.ubtechinc.coreservice.robotcontrol.data.RobotConst;
import com.ubtechinc.coreservice.robotcontrolsdk.service.property.PropertyService;
import com.ubtechinc.delivery.common.exception.CodeException;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class SetSpeedActivity extends Activity {
    public static final String TAG = "SetSpeedActivity";
    private final Map<Integer, Integer> mNaviTypeMap = new ArrayMap();
    private SlideSelectView rgCruiseSpeed;
    private SlideSelectView rgDeliverSpeed;
    private RadioGroupEx rgNaviType;
    private SlideSelectView rgReturnSpeed;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.set_navi_speed);
        findViewById(R.id.exit).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m98x9b15a393(view);
            }
        });
        initSelectViews();
        initNaviType();
        loadDeliverSpeeds();
        loadCruiseSpeeds();
        loadReturnSpeeds();
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ubtechinc-cadebot_demo-nav-SetSpeedActivity, reason: not valid java name */
    /* synthetic */ void m98x9b15a393(View view) {
        finish();
    }

    private void initSelectViews() {
        SlideSelectView slideSelectView = (SlideSelectView) findViewById(R.id.rgDeliverSpeed);
        this.rgDeliverSpeed = slideSelectView;
        slideSelectView.setEnableAnim(false);
        this.rgDeliverSpeed.setValues(NaviConst.SPEEDS);
        this.rgDeliverSpeed.setCurrentPosition(5);
        this.rgDeliverSpeed.setOnSelectListener(new SlideSelectView.onSelectListener() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda9
            @Override // com.ubtechinc.cadebot_demo.widget.SlideSelectView.onSelectListener
            public final void onSelect(int i) {
                this.f$0.m92x85ab4521(i);
            }
        });
        SlideSelectView slideSelectView2 = (SlideSelectView) findViewById(R.id.rgCruiseSpeed);
        this.rgCruiseSpeed = slideSelectView2;
        slideSelectView2.setEnableAnim(false);
        this.rgCruiseSpeed.setValues(NaviConst.SPEEDS);
        this.rgCruiseSpeed.setCurrentPosition(5);
        this.rgCruiseSpeed.setOnSelectListener(new SlideSelectView.onSelectListener() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda10
            @Override // com.ubtechinc.cadebot_demo.widget.SlideSelectView.onSelectListener
            public final void onSelect(int i) {
                this.f$0.m93x8534df22(i);
            }
        });
        SlideSelectView slideSelectView3 = (SlideSelectView) findViewById(R.id.rgReturnSpeed);
        this.rgReturnSpeed = slideSelectView3;
        slideSelectView3.setEnableAnim(false);
        this.rgReturnSpeed.setValues(NaviConst.SPEEDS);
        this.rgReturnSpeed.setCurrentPosition(5);
        this.rgReturnSpeed.setOnSelectListener(new SlideSelectView.onSelectListener() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda11
            @Override // com.ubtechinc.cadebot_demo.widget.SlideSelectView.onSelectListener
            public final void onSelect(int i) {
                this.f$0.m94x84be7923(i);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initSelectViews$1$com-ubtechinc-cadebot_demo-nav-SetSpeedActivity, reason: not valid java name */
    /* synthetic */ void m92x85ab4521(int index) {
        if (index >= 0 && index < NaviConst.SPEEDS.length) {
            setDeliverSpeed(NaviConst.SPEEDS[index]);
        }
    }

    /* JADX INFO: renamed from: lambda$initSelectViews$2$com-ubtechinc-cadebot_demo-nav-SetSpeedActivity, reason: not valid java name */
    /* synthetic */ void m93x8534df22(int index) {
        if (index >= 0 && index < NaviConst.SPEEDS.length) {
            setCruiseSpeed(NaviConst.SPEEDS[index]);
        }
    }

    /* JADX INFO: renamed from: lambda$initSelectViews$3$com-ubtechinc-cadebot_demo-nav-SetSpeedActivity, reason: not valid java name */
    /* synthetic */ void m94x84be7923(int index) {
        if (index >= 0 && index < NaviConst.SPEEDS.length) {
            setReturnSpeed(NaviConst.SPEEDS[index]);
        }
    }

    private void initNaviType() {
        this.rgNaviType = (RadioGroupEx) findViewById(R.id.rgDeliverType);
        int naviType = SpUtil.getInt(this, NaviConst.NAV_TYPE_SP_NAME, 0);
        for (int i = 0; i < NaviConst.NAVI_TYPE_VALUES.length; i++) {
            RadioButton rbType = (RadioButton) LayoutInflater.from(this).inflate(R.layout.radiobtn_item, (ViewGroup) this.rgNaviType, false);
            this.rgNaviType.addView(rbType);
            if (naviType == NaviConst.NAVI_TYPE_VALUES[i]) {
                rbType.setChecked(true);
            }
            rbType.setText(getString(NaviConst.NAVI_TYPE_STR_RES[i]));
            this.mNaviTypeMap.put(Integer.valueOf(rbType.getId()), Integer.valueOf(NaviConst.NAVI_TYPE_VALUES[i]));
        }
        this.rgNaviType.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda6
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i2) {
                this.f$0.m91x434a1b4c(radioGroup, i2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initNaviType$4$com-ubtechinc-cadebot_demo-nav-SetSpeedActivity, reason: not valid java name */
    /* synthetic */ void m91x434a1b4c(RadioGroup group, int checkedId) {
        if (this.mNaviTypeMap.containsKey(Integer.valueOf(checkedId)) && this.mNaviTypeMap.get(Integer.valueOf(checkedId)) != null) {
            SpUtil.setInt(this, NaviConst.NAV_TYPE_SP_NAME, this.mNaviTypeMap.get(Integer.valueOf(checkedId)).intValue());
        }
    }

    private void loadDeliverSpeeds() {
        PropertyService.INSTANCE.get().getMealSpeed().done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda0
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m96x1f3137ce((String) obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda8
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                LogUtils.e(SetSpeedActivity.TAG, "[loadDeliverSpeeds] ex", (CodeException) obj);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$loadDeliverSpeeds$5$com-ubtechinc-cadebot_demo-nav-SetSpeedActivity, reason: not valid java name */
    /* synthetic */ void m96x1f3137ce(String speed) {
        float speedF = Float.parseFloat(speed);
        for (int i = 0; i < NaviConst.SPEEDS.length; i++) {
            if (speedF == NaviConst.SPEEDS[i]) {
                this.rgDeliverSpeed.setCurrentPosition(i);
                return;
            }
        }
    }

    private void setDeliverSpeed(float speed) {
        PropertyService.INSTANCE.get().setMealsSpeed(speed + RobotConst.EMPTY_STR).done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda16
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m101x8b8674a9((Integer) obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda1
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                this.f$0.m102x8b100eaa((CodeException) obj);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$setDeliverSpeed$7$com-ubtechinc-cadebot_demo-nav-SetSpeedActivity, reason: not valid java name */
    /* synthetic */ void m101x8b8674a9(Integer code) {
        Toast.makeText(this, R.string.set_success, 0).show();
        LogUtils.i(TAG, "[setDeliverSpeed] success");
    }

    /* JADX INFO: renamed from: lambda$setDeliverSpeed$8$com-ubtechinc-cadebot_demo-nav-SetSpeedActivity, reason: not valid java name */
    /* synthetic */ void m102x8b100eaa(CodeException e) {
        Toast.makeText(this, R.string.set_failed, 0).show();
        LogUtils.e(TAG, "[setDeliverSpeed] ex", e);
    }

    private void loadCruiseSpeeds() {
        PropertyService.INSTANCE.get().getCruiseSpeed().done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda2
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m95xe7234428((String) obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda3
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                LogUtils.e(SetSpeedActivity.TAG, "[loadCruiseSpeeds] ex", (CodeException) obj);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$loadCruiseSpeeds$9$com-ubtechinc-cadebot_demo-nav-SetSpeedActivity, reason: not valid java name */
    /* synthetic */ void m95xe7234428(String speed) {
        float speedF = Float.parseFloat(speed);
        for (int i = 0; i < NaviConst.SPEEDS.length; i++) {
            if (speedF == NaviConst.SPEEDS[i]) {
                this.rgCruiseSpeed.setCurrentPosition(i);
                return;
            }
        }
    }

    private void setCruiseSpeed(float speed) {
        PropertyService.INSTANCE.get().setCruiseSpeed(speed + RobotConst.EMPTY_STR).done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda4
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m99xa02b0406((Integer) obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda5
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                this.f$0.m100x9fb49e07((CodeException) obj);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$setCruiseSpeed$11$com-ubtechinc-cadebot_demo-nav-SetSpeedActivity, reason: not valid java name */
    /* synthetic */ void m99xa02b0406(Integer code) {
        Toast.makeText(this, R.string.set_success, 0).show();
        LogUtils.i(TAG, "[setCruiseSpeed] success");
    }

    /* JADX INFO: renamed from: lambda$setCruiseSpeed$12$com-ubtechinc-cadebot_demo-nav-SetSpeedActivity, reason: not valid java name */
    /* synthetic */ void m100x9fb49e07(CodeException e) {
        Toast.makeText(this, R.string.set_failed, 0).show();
        LogUtils.e(TAG, "[setCruiseSpeed] ex", e);
    }

    private void loadReturnSpeeds() {
        PropertyService.INSTANCE.get().getReversalSpeed().done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda14
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m97x9f10a656((String) obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda15
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                LogUtils.e(SetSpeedActivity.TAG, "[loadReturnSpeeds] ex", (CodeException) obj);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$loadReturnSpeeds$13$com-ubtechinc-cadebot_demo-nav-SetSpeedActivity, reason: not valid java name */
    /* synthetic */ void m97x9f10a656(String speed) {
        float speedF = Float.parseFloat(speed);
        for (int i = 0; i < NaviConst.SPEEDS.length; i++) {
            if (speedF == NaviConst.SPEEDS[i]) {
                this.rgReturnSpeed.setCurrentPosition(i);
                return;
            }
        }
    }

    private void setReturnSpeed(float speed) {
        PropertyService.INSTANCE.get().setReversalSpeed(speed + RobotConst.EMPTY_STR).done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda12
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m103x5dc9d765((Integer) obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.nav.SetSpeedActivity$$ExternalSyntheticLambda13
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                this.f$0.m104x5d537166((CodeException) obj);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$setReturnSpeed$15$com-ubtechinc-cadebot_demo-nav-SetSpeedActivity, reason: not valid java name */
    /* synthetic */ void m103x5dc9d765(Integer code) {
        Toast.makeText(this, R.string.set_success, 0).show();
        LogUtils.i(TAG, "[setReturnSpeed] success");
    }

    /* JADX INFO: renamed from: lambda$setReturnSpeed$16$com-ubtechinc-cadebot_demo-nav-SetSpeedActivity, reason: not valid java name */
    /* synthetic */ void m104x5d537166(CodeException e) {
        Toast.makeText(this, R.string.set_failed, 0).show();
        LogUtils.e(TAG, "[setReturnSpeed] ex", e);
    }
}
