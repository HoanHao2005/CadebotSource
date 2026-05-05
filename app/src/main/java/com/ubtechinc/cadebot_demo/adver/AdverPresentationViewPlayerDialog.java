package com.ubtechinc.cadebot_demo.adver;

import android.app.Presentation;
import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import com.ubtechinc.cadebot_demo.R;

/* JADX INFO: loaded from: classes11.dex */
public class AdverPresentationViewPlayerDialog extends Presentation {
    private static String TAG = "AdverPresentationViewPlayerDialog";

    public AdverPresentationViewPlayerDialog(Context outerContext, Display display) {
        super(outerContext, display);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFormat(-3);
        setContentView(R.layout.adver_dialog_viewplayer_layout);
    }

    @Override // android.app.Presentation, android.app.Dialog
    protected void onStop() {
        super.onStop();
        AdverPlayerManager.getInstance().stopPlayAdverTask();
    }
}
