package com.ubtechinc.cadebot_demo;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.ubtechinc.cadebot_demo.detect.FoodDetectManager;
import com.ubtechinc.cadebot_demo.service.ServiceFactory;
import com.ubtechinc.cadebot_demo.util.AppUtils;
import com.ubtechinc.cadebot_demo.util.LogUtils;
import com.ubtechinc.delivery.settingipcsdk.SettingIpcSdk;
import com.ubtechinc.delivery.settingipcsdk.interfaces.IOnMapOperationEventListener;
import com.ubtechinc.delivery.settingipcsdk.interfaces.IOnRelocationResultListener;

/* JADX INFO: loaded from: classes14.dex */
public class CadebotApplication extends Application {
    public static final String TAG = "CadebotApplication";
    public static Context sCadebotApplication;

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        AppUtils.setContext(this);
        sCadebotApplication = getApplicationContext();
        LogUtils.setTag(TAG);
        ServiceFactory.getInstance().init(this);
        FoodDetectManager.get().init(this);
        obseverMapOperateState();
    }

    public static Context getApp() {
        return sCadebotApplication;
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
    }

    private void obseverMapOperateState() {
        SettingIpcSdk.getInstance().bindService(this);
        SettingIpcSdk.getInstance().addRelocateResultListener(new IOnRelocationResultListener() { // from class: com.ubtechinc.cadebot_demo.CadebotApplication.1
            @Override // com.ubtechinc.delivery.settingipcsdk.interfaces.IOnRelocationResultListener
            public void onReLocateResult(int resultCode, Bundle data) {
                LogUtils.d(SettingIpcSdk.TAG, "CadebotApplication onReLocateResult() resultCode: " + resultCode);
                switch (resultCode) {
                    case 1:
                        LogUtils.d(SettingIpcSdk.TAG, "CadebotApplication onReLocateResult() relocation SUCCESS");
                        break;
                    case 2:
                        LogUtils.d(SettingIpcSdk.TAG, "CadebotApplication onReLocateResult() relocation FAIL");
                        break;
                    case 3:
                        LogUtils.d(SettingIpcSdk.TAG, "CadebotApplication onReLocateResult() relocation CANCEL");
                        break;
                }
            }
        });
        SettingIpcSdk.getInstance().addMapOperationEventListener(new IOnMapOperationEventListener() { // from class: com.ubtechinc.cadebot_demo.CadebotApplication.2
            @Override // com.ubtechinc.delivery.settingipcsdk.interfaces.IOnMapOperationEventListener
            public void onMapOperated(int event, String mapId) {
                LogUtils.d(SettingIpcSdk.TAG, "CadebotApplication onMapOperated() result: " + event + "; mapId: " + mapId);
                switch (event) {
                    case 1:
                        LogUtils.d(SettingIpcSdk.TAG, "CadebotApplication onMapOperated() event: ON_MAP_CREATED");
                        break;
                    case 2:
                        LogUtils.d(SettingIpcSdk.TAG, "CadebotApplication onMapOperated() event: ON_MAP_CONTENT_CHANGED");
                        break;
                    case 3:
                        LogUtils.d(SettingIpcSdk.TAG, "CadebotApplication onMapOperated() event: ON_MAP_USING_CHANGED");
                        break;
                    case 4:
                        LogUtils.d(SettingIpcSdk.TAG, "CadebotApplication onMapOperated() event: ON_MAP_DELETED");
                        break;
                    case 5:
                        LogUtils.d(SettingIpcSdk.TAG, "CadebotApplication onMapOperated() event: ON_MAP_NAME_CHANGED");
                        break;
                }
            }
        });
    }
}
