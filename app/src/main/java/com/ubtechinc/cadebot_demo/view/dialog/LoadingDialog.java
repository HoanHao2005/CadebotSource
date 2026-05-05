package com.ubtechinc.cadebot_demo.view.dialog;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.ubtechinc.cadebot_demo.R;

/* JADX INFO: loaded from: classes8.dex */
public class LoadingDialog extends AutoSizeDialogFragment {
    String warmMsg;

    @Override // com.ubtechinc.cadebot_demo.view.dialog.BaseDialogFragment
    public boolean isCanCancledOnTouchOutside() {
        return false;
    }

    @Override // com.ubtechinc.cadebot_demo.view.dialog.BaseDialogFragment
    public int getLayoutId() {
        return R.layout.dialog_loading;
    }

    @Override // com.ubtechinc.cadebot_demo.view.dialog.BaseDialogFragment
    public void initView(View rootView) {
        TextView tvLoading = (TextView) rootView.findViewById(R.id.tv_loading);
        if (TextUtils.isEmpty(this.warmMsg)) {
            tvLoading.setVisibility(8);
        } else {
            tvLoading.setVisibility(0);
            tvLoading.setText(this.warmMsg);
        }
    }

    public static LoadingDialog show(AppCompatActivity activity, int warmMsgResId) {
        if (activity == null) {
            return null;
        }
        return show(activity, warmMsgResId != 0 ? activity.getString(warmMsgResId) : null);
    }

    public static LoadingDialog show(AppCompatActivity activity, String warmMsg) {
        if (activity == null) {
            return null;
        }
        LoadingDialog dialog = new LoadingDialog();
        dialog.warmMsg = warmMsg;
        dialog.show(activity.getSupportFragmentManager(), "LoadingDialog");
        return dialog;
    }
}
