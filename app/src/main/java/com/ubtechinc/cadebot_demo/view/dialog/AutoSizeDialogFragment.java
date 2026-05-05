package com.ubtechinc.cadebot_demo.view.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AutoSizeDialogFragment extends BaseDialogFragment {
    @Override // com.ubtechinc.cadebot_demo.view.dialog.BaseDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup container, Bundle savedInstanceState) {
        printParengPageLog(null);
        FrameLayout frameLayout = new FrameLayout(requireContext());
        FrameLayout.LayoutParams flp = new FrameLayout.LayoutParams(-1, -1);
        flp.gravity = 17;
        frameLayout.setLayoutParams(flp);
        View contentView = layoutInflater.inflate(getLayoutId(), (ViewGroup) frameLayout, false);
        frameLayout.addView(contentView);
        return frameLayout;
    }

    @Override // com.ubtechinc.cadebot_demo.view.dialog.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        View rootView = getView();
        if (rootView != null) {
            View childView = rootView instanceof ViewGroup ? ((ViewGroup) rootView).getChildAt(0) : rootView;
            final View contentView = childView == null ? rootView : childView;
            contentView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.ubtechinc.cadebot_demo.view.dialog.AutoSizeDialogFragment.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    AutoSizeDialogFragment.this.viewHeight = contentView.getMeasuredHeight();
                    AutoSizeDialogFragment.this.viewWidth = contentView.getMeasuredWidth();
                    if (AutoSizeDialogFragment.this.viewHeight > 0 && AutoSizeDialogFragment.this.viewWidth > 0) {
                        Log.d(BaseDialogFragment.TAG, " viewHeight: " + AutoSizeDialogFragment.this.viewHeight + "; viewWidth: " + AutoSizeDialogFragment.this.viewWidth);
                        contentView.removeOnLayoutChangeListener(this);
                        AutoSizeDialogFragment.this.setLayoutParams();
                    }
                }
            });
        }
        initSoftInputListener();
    }

    @Override // com.ubtechinc.cadebot_demo.view.dialog.BaseDialogFragment
    public void setLayoutParams() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(36);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = -1;
        params.height = -1;
        params.gravity = 17;
        window.setAttributes(params);
    }
}
