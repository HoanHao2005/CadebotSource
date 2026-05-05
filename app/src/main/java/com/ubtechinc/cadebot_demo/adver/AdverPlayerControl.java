package com.ubtechinc.cadebot_demo.adver;

import com.ubtechinc.cadebot_demo.CadebotApplication;
import com.ubtechinc.cadebot_demo.util.LogUtils;
import com.ubtechinc.coreservice.headerpowersdk.HeaderPowerManager;
import com.ubtechinc.coreservice.headerpowersdk.HeaderPowerThrowable;
import com.ubtechinc.coreservice.robotcontrolsdk.service.adverscreen.AdverScreenService;
import com.ubtechinc.delivery.common.utils.ThreadUtils;
import com.ubtrobot.async.AsyncTask;
import com.ubtrobot.async.DoneCallback;
import com.ubtrobot.async.FailCallback;

/* JADX INFO: loaded from: classes11.dex */
public class AdverPlayerControl {
    private static final int HDML_NEW_VERSION_3 = 3;
    private static final int HDML_NEW_VERSION_4 = 4;
    private static String TAG = "AdverPlayerControl";
    private static Boolean mCurrentAdverScreen = false;
    private static int HDML_VERSION = 0;

    private AdverPlayerControl() {
    }

    public static AdverPlayerControl getInstance() {
        return Instance.instance;
    }

    private static class Instance {
        static AdverPlayerControl instance = new AdverPlayerControl();

        private Instance() {
        }
    }

    public void getAdverScreenSwitch() {
        AsyncTask<Boolean, HeaderPowerThrowable> asyncTask = HeaderPowerManager.INSTANCE.get().getAdvertScreenSwitch();
        asyncTask.promise().done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.adver.AdverPlayerControl$$ExternalSyntheticLambda3
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m44xa4d98d8d((Boolean) obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.adver.AdverPlayerControl$$ExternalSyntheticLambda4
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                LogUtils.e(AdverPlayerControl.TAG, "getAdverScreenSwitch is fial: " + ((HeaderPowerThrowable) obj).toString());
            }
        });
        asyncTask.start();
    }

    /* JADX INFO: renamed from: lambda$getAdverScreenSwitch$0$com-ubtechinc-cadebot_demo-adver-AdverPlayerControl, reason: not valid java name */
    /* synthetic */ void m44xa4d98d8d(Boolean it) {
        LogUtils.d(TAG, "getAdverScreenSwitch check is: " + it);
        mCurrentAdverScreen = it;
        getDeviceVersion(it.booleanValue());
    }

    public void setAdverScreenSwitch(Boolean checked) {
        LogUtils.d(TAG, "setAdverScreenSwitch click check is: " + checked);
        getDeviceVersion(checked.booleanValue());
    }

    public void quitAdverPlay() {
        int i = HDML_VERSION;
        if (i == 3 || i == 4) {
            setAdverSreenState(false);
        } else {
            setAdverScreenSwitchTask(false);
        }
        setCloseAdver();
        HDML_VERSION = 0;
    }

    private void setAdverScreenSwitchTask(final Boolean checked) {
        if (mCurrentAdverScreen == checked) {
            LogUtils.w(TAG, "ignore setAdvertScreenSwitch check is: " + checked);
        }
        LogUtils.d(TAG, "setAdvertScreenSwitch check is: " + checked);
        AsyncTask<Integer, HeaderPowerThrowable> advertScreenSwitch = HeaderPowerManager.INSTANCE.get().setAdvertScreenSwitch(checked.booleanValue(), checked.booleanValue());
        advertScreenSwitch.promise().done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.adver.AdverPlayerControl$$ExternalSyntheticLambda0
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m45xf2cb2468(checked, (Integer) obj);
            }
        }).fail(new FailCallback() { // from class: com.ubtechinc.cadebot_demo.adver.AdverPlayerControl$$ExternalSyntheticLambda1
            @Override // com.ubtrobot.async.FailCallback
            public final void onFail(Object obj) {
                LogUtils.e(AdverPlayerControl.TAG, "setAdvertScreenSwitch is fail: " + obj.toString());
            }
        });
        advertScreenSwitch.start();
    }

    /* JADX INFO: renamed from: lambda$setAdverScreenSwitchTask$2$com-ubtechinc-cadebot_demo-adver-AdverPlayerControl, reason: not valid java name */
    /* synthetic */ void m45xf2cb2468(Boolean checked, Integer o) {
        if (o.intValue() == 0) {
            mCurrentAdverScreen = checked;
            if (checked.booleanValue()) {
                setPlayAdver();
            } else {
                setCloseAdver();
            }
            LogUtils.d(TAG, "setAdvertScreenSwitch done is success...");
            return;
        }
        LogUtils.d(TAG, "setAdvertScreenSwitch done is fail...");
    }

    private void setAdverSreenState(final boolean isOpen) {
        LogUtils.d(TAG, "setAdverSreenState isOpen: " + isOpen);
        AdverScreenService.INSTANCE.get().setAdverScreenSwitch(isOpen).done(new DoneCallback() { // from class: com.ubtechinc.cadebot_demo.adver.AdverPlayerControl$$ExternalSyntheticLambda5
            @Override // com.ubtrobot.async.DoneCallback
            public final void onDone(Object obj) {
                this.f$0.m46x819d8847(isOpen, (Boolean) obj);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$setAdverSreenState$4$com-ubtechinc-cadebot_demo-adver-AdverPlayerControl, reason: not valid java name */
    /* synthetic */ void m46x819d8847(boolean isOpen, Boolean aBoolean) {
        if (aBoolean.booleanValue()) {
            mCurrentAdverScreen = Boolean.valueOf(isOpen);
            if (isOpen) {
                setPlayAdver();
            } else {
                setCloseAdver();
            }
        }
        LogUtils.d(TAG, "setAdverSreenState run aBoolean is: " + aBoolean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkTaskType(boolean isOpen) {
        int i = HDML_VERSION;
        if (i == 3 || i == 4) {
            setAdverSreenState(isOpen);
        } else {
            setAdverScreenSwitchTask(Boolean.valueOf(isOpen));
        }
    }

    private void getDeviceVersion(final boolean isOpen) {
        LogUtils.d(TAG, "getDeviceVersion is start...");
        int i = HDML_VERSION;
        if (i == 3 || i == 4) {
            LogUtils.w(TAG, "current device version hdmiVersion is: 3");
            checkTaskType(isOpen);
        } else {
            AdverScreenService.INSTANCE.get().getDeviceVersion().done((DoneCallback<? super Integer>) new DoneCallback<Integer>() { // from class: com.ubtechinc.cadebot_demo.adver.AdverPlayerControl.1
                @Override // com.ubtrobot.async.DoneCallback
                public void onDone(Integer integer) {
                    int unused = AdverPlayerControl.HDML_VERSION = integer.intValue();
                    LogUtils.d(AdverPlayerControl.TAG, "init get hdmiVersion is: " + integer);
                    AdverPlayerControl.this.checkTaskType(isOpen);
                }
            }).start();
        }
    }

    public boolean getCurrentScreenSwitch() {
        int i = HDML_VERSION;
        return (i == 3 || i == 4) ? AdverPlayerManager.getInstance().getAdverPresentationDialog() != null : mCurrentAdverScreen.booleanValue();
    }

    private void setPlayAdver() {
        if (AdverPlayerManager.getInstance().getAdverPresentationDialog() == null) {
            AdverPlayerManager.getInstance().setAdverViewPlayerDialog(CadebotApplication.sCadebotApplication);
        }
    }

    private void setCloseAdver() {
        ThreadUtils.INSTANCE.runInMainDelay(new Runnable() { // from class: com.ubtechinc.cadebot_demo.adver.AdverPlayerControl$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AdverPlayerControl.lambda$setCloseAdver$5();
            }
        }, 1000L);
    }

    static /* synthetic */ void lambda$setCloseAdver$5() {
        if (AdverPlayerManager.getInstance().getAdverPresentationDialog() != null) {
            AdverPlayerManager.getInstance().stopPlayAdverTask();
        }
    }
}
