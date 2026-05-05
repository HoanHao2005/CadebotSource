package com.ubtechinc.cadebot_demo.adver;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.util.Log;
import android.view.Display;
import com.ubtechinc.cadebot_demo.util.LogUtils;

/* JADX INFO: loaded from: classes11.dex */
public class AdverPlayerManager {
    private static final String TAG = "AdverPlayerManager";
    private static AdverPresentationViewPlayerDialog adverPresentationDialog;

    private AdverPlayerManager() {
    }

    public static AdverPlayerManager getInstance() {
        return Instance.instance;
    }

    private static class Instance {
        static AdverPlayerManager instance = new AdverPlayerManager();

        private Instance() {
        }
    }

    public boolean setAdverViewPlayerDialog(Context context) {
        DisplayManager mDisplayManager = (DisplayManager) context.getSystemService("display");
        Display[] displays = mDisplayManager.getDisplays();
        if (displays.length > 1) {
            if (adverPresentationDialog != null) {
                LogUtils.w("AdverPlayerManager::setAdverViewPlayerDialog", "ignore for adverPresentationDialog !=null");
                return true;
            }
            LogUtils.d("AdverPlayerManager::setAdverViewPlayerDialog", "显示广告Dialog");
            AdverPresentationViewPlayerDialog adverPresentationViewPlayerDialog = new AdverPresentationViewPlayerDialog(context, displays[1]);
            adverPresentationDialog = adverPresentationViewPlayerDialog;
            adverPresentationViewPlayerDialog.show();
            return true;
        }
        LogUtils.w("AdverPlayerManager::setAdverViewPlayerDialog", "ignore for displays.length: " + displays.length);
        return false;
    }

    public AdverPresentationViewPlayerDialog getAdverPresentationDialog() {
        return adverPresentationDialog;
    }

    public void stopPlayAdverTask() {
        if (adverPresentationDialog != null) {
            Log.w(TAG, "stopPlayAdverTask......");
            adverPresentationDialog.dismiss();
            adverPresentationDialog = null;
        }
    }
}
