package com.ubtechinc.cadebot_demo.plateled;

import com.ubtechinc.cadebot_demo.util.LogUtils;
import com.ubtechinc.coreservice.headerpowersdk.HeaderPowerManager;
import com.ubtechinc.coreservice.headerpowersdk.HeaderPowerThrowable;
import com.ubtrobot.async.AsyncTask;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;

/* JADX INFO: loaded from: classes7.dex */
public class LampManager {
    public static final String TAG = "LampManager";
    private HeaderPowerManager manager = HeaderPowerManager.INSTANCE.get();
    private static LampManager sInstance = new LampManager();
    private static final int[] mBoxIds2DeviceIds = {6, 7, 8, 9};

    private LampManager() {
    }

    public static LampManager getInstance() {
        return sInstance;
    }

    public void setLamp(boolean firstOpen, boolean secondOpen, boolean thirdOpen, boolean fourthOpen) {
        LogUtils.i(TAG, " setLamp lamp :  " + firstOpen + ", " + secondOpen + ", " + thirdOpen + ", " + fourthOpen);
        AsyncTask<Integer, HeaderPowerThrowable> task = this.manager.setHeaderLighting(firstOpen, secondOpen, thirdOpen, fourthOpen);
        task.promise().done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.plateled.LampManager$$ExternalSyntheticLambda0
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                LogUtils.d(LampManager.TAG, "setHeaderLighting success");
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.plateled.LampManager$$ExternalSyntheticLambda1
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                LogUtils.d(LampManager.TAG, "setHeaderLighting fail: " + ((HeaderPowerThrowable) obj).getMessage());
            }
        });
        task.start();
    }

    public void closeLamp(int boxId) {
        StringBuilder sbAppend = new StringBuilder().append(" close lamp : boxId ").append(boxId).append(" device id ");
        int[] iArr = mBoxIds2DeviceIds;
        LogUtils.i(TAG, sbAppend.append(iArr[boxId - 1]).toString());
        this.manager.setPowerAndDeviceState(iArr[boxId - 1], false).start();
    }

    public void closeAllLamp() {
        this.manager.setHeaderLighting(false, false, false, false).start();
    }
}
