package com.ubtechinc.cadebot_demo.detect;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.util.LogUtils;
import com.ubtechinc.cadebot_demo.util.ThreadUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public class DetectActivity extends Activity {
    public static final String TAG = "DetectActivity";
    private DetectionListener mListener = new DetectionListener() { // from class: com.ubtechinc.cadebot_demo.detect.DetectActivity$$ExternalSyntheticLambda1
        @Override // com.ubtechinc.cadebot_demo.detect.DetectionListener
        public final void onDetection(List list) {
            this.f$0.m63lambda$new$1$comubtechinccadebot_demodetectDetectActivity(list);
        }
    };
    private TextView mPlate1;
    private TextView mPlate2;
    private TextView mPlate3;
    private TextView mPlate4;

    /* JADX INFO: renamed from: lambda$new$1$com-ubtechinc-cadebot_demo-detect-DetectActivity, reason: not valid java name */
    /* synthetic */ void m63lambda$new$1$comubtechinccadebot_demodetectDetectActivity(final List results) {
        LogUtils.i("DetectActivity", " have data ");
        ThreadUtils.runInMain(new Runnable() { // from class: com.ubtechinc.cadebot_demo.detect.DetectActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m62lambda$new$0$comubtechinccadebot_demodetectDetectActivity(results);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$new$0$com-ubtechinc-cadebot_demo-detect-DetectActivity, reason: not valid java name */
    /* synthetic */ void m62lambda$new$0$comubtechinccadebot_demodetectDetectActivity(List results) {
        Iterator it = results.iterator();
        while (it.hasNext()) {
            DetectionResult dr = (DetectionResult) it.next();
            setResult(dr);
        }
    }

    private void setResult(DetectionResult dr) {
        TextView mText;
        if (dr.boxId == 1) {
            mText = this.mPlate1;
        } else if (dr.boxId == 2) {
            mText = this.mPlate2;
        } else if (dr.boxId == 3) {
            mText = this.mPlate3;
        } else {
            mText = this.mPlate4;
        }
        String string = getString(R.string.plate_state);
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(dr.boxId);
        objArr[1] = getString(dr.exist ? R.string.state_have_food : R.string.plate_no_food);
        mText.setText(String.format(string, objArr));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.detect);
        this.mPlate1 = (TextView) findViewById(R.id.tray_1);
        this.mPlate2 = (TextView) findViewById(R.id.tray_2);
        this.mPlate3 = (TextView) findViewById(R.id.tray_3);
        this.mPlate4 = (TextView) findViewById(R.id.tray_4);
        FoodDetectManager.get().registerDetectionListener(this.mListener);
        findViewById(R.id.exit).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.detect.DetectActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m64xd6673565(view);
            }
        });
        findViewById(R.id.start).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.detect.DetectActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FoodDetectManager.get().startDetect();
            }
        });
        findViewById(R.id.stop).setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.detect.DetectActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m65xb9ba81a3(view);
            }
        });
        resetPlateStatus();
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-ubtechinc-cadebot_demo-detect-DetectActivity, reason: not valid java name */
    /* synthetic */ void m64xd6673565(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$onCreate$4$com-ubtechinc-cadebot_demo-detect-DetectActivity, reason: not valid java name */
    /* synthetic */ void m65xb9ba81a3(View view) {
        FoodDetectManager.get().stopDetect();
        resetPlateStatus();
    }

    private void resetPlateStatus() {
        this.mPlate1.setText(String.format(getString(R.string.plate_state), 1, getString(R.string.plate_unkonw)));
        this.mPlate2.setText(String.format(getString(R.string.plate_state), 2, getString(R.string.plate_unkonw)));
        this.mPlate3.setText(String.format(getString(R.string.plate_state), 3, getString(R.string.plate_unkonw)));
        this.mPlate4.setText(String.format(getString(R.string.plate_state), 4, getString(R.string.plate_unkonw)));
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        FoodDetectManager.get().stopDetect();
        FoodDetectManager.get().unregisterDetectionListener(this.mListener);
    }
}
