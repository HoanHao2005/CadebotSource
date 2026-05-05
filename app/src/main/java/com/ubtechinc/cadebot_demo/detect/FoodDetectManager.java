package com.ubtechinc.cadebot_demo.detect;

import android.app.Application;
import com.ubtechinc.cadebot_demo.util.LogUtils;
import com.ubtechinc.cadebot_demo.util.ThreadUtils;
import com.ubtechinc.coreservice.headerpower.bean.BoxObjectStatusEntity;
import com.ubtechinc.coreservice.headerpowersdk.HeaderPowerManager;
import com.ubtechinc.coreservice.headerpowersdk.iinterface.ObjectInBoxStatusListener;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes14.dex */
public class FoodDetectManager {
    public static final String TAG = "FoodDetectManager";
    private List<DetectionListener> mDetectionListeners;
    private ObjectInBoxStatusListener mListener;
    private HeaderPowerManager manager;

    private FoodDetectManager() {
        this.manager = HeaderPowerManager.INSTANCE.get();
        this.mDetectionListeners = new CopyOnWriteArrayList();
        this.mListener = new ObjectInBoxStatusListener() { // from class: com.ubtechinc.cadebot_demo.detect.FoodDetectManager$$ExternalSyntheticLambda2
            @Override // com.ubtechinc.coreservice.headerpowersdk.iinterface.ObjectInBoxStatusListener
            public final void onStatusChange(BoxObjectStatusEntity boxObjectStatusEntity) {
                this.f$0.m68lambda$new$1$comubtechinccadebot_demodetectFoodDetectManager(boxObjectStatusEntity);
            }
        };
    }

    static class INSTANCE {
        private static FoodDetectManager HOLDER = new FoodDetectManager();

        INSTANCE() {
        }
    }

    public static FoodDetectManager get() {
        return INSTANCE.HOLDER;
    }

    /* JADX INFO: renamed from: lambda$new$1$com-ubtechinc-cadebot_demo-detect-FoodDetectManager, reason: not valid java name */
    /* synthetic */ void m68lambda$new$1$comubtechinccadebot_demodetectFoodDetectManager(BoxObjectStatusEntity boxObjectStatusEntity) {
        LogUtils.i(TAG, " now data arrived");
        LogUtils.i(TAG, " detect enable");
        if (this.mDetectionListeners.size() > 0) {
            LogUtils.i(TAG, " boxObject status " + boxObjectStatusEntity);
            final List<DetectionResult> results = new ArrayList<>();
            results.add(new DetectionResult(1, boxObjectStatusEntity.getObject_left_top()));
            results.add(new DetectionResult(2, boxObjectStatusEntity.getObject_right_top()));
            results.add(new DetectionResult(3, boxObjectStatusEntity.getObject_left_bottom()));
            results.add(new DetectionResult(4, boxObjectStatusEntity.getObject_right_bottom()));
            ThreadUtils.runInMain(new Runnable() { // from class: com.ubtechinc.cadebot_demo.detect.FoodDetectManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m67lambda$new$0$comubtechinccadebot_demodetectFoodDetectManager(results);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$new$0$com-ubtechinc-cadebot_demo-detect-FoodDetectManager, reason: not valid java name */
    /* synthetic */ void m67lambda$new$0$comubtechinccadebot_demodetectFoodDetectManager(List results) {
        DetectionListener[] listeners = (DetectionListener[]) this.mDetectionListeners.toArray(new DetectionListener[0]);
        for (DetectionListener listener : listeners) {
            listener.onDetection(results);
        }
    }

    public void registerDetectionListener(DetectionListener detectionListener) {
        this.mDetectionListeners.add(detectionListener);
    }

    public void unregisterDetectionListener(DetectionListener detectionListener) {
        this.mDetectionListeners.remove(detectionListener);
    }

    public void init(Application application) {
        this.manager.initManager(application);
        ThreadUtils.runInMainDelay(new Runnable() { // from class: com.ubtechinc.cadebot_demo.detect.FoodDetectManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m66x54d4ca6e();
            }
        }, 1500L);
    }

    /* JADX INFO: renamed from: lambda$init$2$com-ubtechinc-cadebot_demo-detect-FoodDetectManager, reason: not valid java name */
    /* synthetic */ void m66x54d4ca6e() {
        this.manager.setObjectInBoxStatusListener(this.mListener);
    }

    public void startDetect() {
        LogUtils.i(TAG, " start detect ");
        this.manager.startDetect().start();
    }

    public void stopDetect() {
        LogUtils.i(TAG, " stop detect ");
        this.manager.stopDetect().start();
    }
}
