package com.ubtechinc.cadebot_demo.view.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.util.AppUtils;
import com.ubtechinc.cadebot_demo.util.KeyboardUtils;
import com.ubtechinc.cadebot_demo.util.ViewUtils;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseDialogFragment extends DialogFragment {
    public static final String TAG = "BaseDialogFragment";
    private ViewTreeObserver.OnGlobalLayoutListener globalListener;
    protected boolean requestDismiss;
    protected boolean stateEnable;
    protected int viewWidth = 0;
    protected int viewHeight = 0;
    protected int paddingBottom = 0;
    protected boolean canCancledOnTouchOutside = false;

    public abstract int getLayoutId();

    public abstract void initView(View view);

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, R.style.DialogFullScreen);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        printParengPageLog(null);
        View view = inflater.inflate(getLayoutId(), container, false);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(isCanCancledOnTouchOutside());
        }
        return view;
    }

    protected void printParengPageLog(String tagName) {
        try {
            if (TextUtils.isEmpty(tagName)) {
                tagName = TAG;
            }
            Log.d(tagName, "DialogParentPageName:" + requireActivity().getClass().getName());
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initView(view);
        initSoftInputListener();
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.ubtechinc.cadebot_demo.view.dialog.BaseDialogFragment.1
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
                if (BaseDialogFragment.this.isCanCancledOnTouchOutside()) {
                    return false;
                }
                return keyCode == 4 || keyCode == 82;
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        setLayoutParams();
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Log.d(TAG, "onCreateDialog called for DialogFragment " + this);
        Dialog dialog = new Dialog(requireContext(), getTheme()) { // from class: com.ubtechinc.cadebot_demo.view.dialog.BaseDialogFragment.2
            @Override // android.app.Dialog, android.view.Window.Callback
            public boolean dispatchTouchEvent(MotionEvent ev) {
                if (!BaseDialogFragment.this.enableTouchHideSoftInput()) {
                    if (ev.getAction() == 0 && BaseDialogFragment.this.isCanCancledOnTouchOutside() && !BaseDialogFragment.this.isTouchInChildView(ev)) {
                        cancel();
                    }
                    return super.dispatchTouchEvent(ev);
                }
                if (ev.getAction() == 0) {
                    View focusView = getCurrentFocus();
                    if (BaseDialogFragment.this.isShouldHideKeyboard(focusView, ev)) {
                        KeyboardUtils.hideSoftInput(BaseDialogFragment.this.getDialog().getWindow());
                        if (BaseDialogFragment.this.isCanCancledOnTouchOutside() && !BaseDialogFragment.this.isTouchInChildView(ev)) {
                            cancel();
                        }
                    } else if (BaseDialogFragment.this.isCanCancledOnTouchOutside() && !BaseDialogFragment.this.isTouchInChildView(ev)) {
                        cancel();
                    }
                }
                return super.dispatchTouchEvent(ev);
            }

            @Override // android.app.Dialog
            protected void onCreate(Bundle savedInstanceState2) {
                super.onCreate(savedInstanceState2);
            }

            @Override // android.app.Dialog, android.view.Window.Callback
            public void onAttachedToWindow() {
                super.onAttachedToWindow();
            }
        };
        return dialog;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String tag) {
        try {
            Class<?> cls = Class.forName("androidx.fragment.app.DialogFragment");
            Object obj = cls.getConstructor(new Class[0]).newInstance(new Object[0]);
            Field dismissed = cls.getDeclaredField("mDismissed");
            dismissed.setAccessible(true);
            dismissed.set(obj, false);
            Field shownByMe = cls.getDeclaredField("mShownByMe");
            shownByMe.setAccessible(true);
            shownByMe.set(obj, true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            FragmentTransaction ft = manager.beginTransaction();
            ft.add(this, tag);
            ft.commitAllowingStateLoss();
        } catch (Throwable th) {
            try {
                super.show(manager, tag);
            } catch (Throwable e2) {
                e2.printStackTrace();
            }
        }
    }

    public boolean isCanCancledOnTouchOutside() {
        return this.canCancledOnTouchOutside;
    }

    public void setCanCancledOnTouchOutside(boolean canCancledOnTouchOutside) {
        this.canCancledOnTouchOutside = canCancledOnTouchOutside;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.stateEnable = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.stateEnable = true;
        if (this.requestDismiss) {
            this.requestDismiss = false;
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        this.stateEnable = false;
        super.onStop();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        this.stateEnable = false;
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (!this.stateEnable) {
            this.requestDismiss = true;
            return;
        }
        hideSoftInput();
        try {
            dismissAllowingStateLoss();
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        hideSoftInput();
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        hideSoftInput();
        super.onCancel(dialog);
    }

    protected View softInputTargetView() {
        return null;
    }

    protected void hideSoftInput() {
        View rootView;
        Dialog dialog = getDialog();
        if (dialog != null) {
            View focusView = softInputTargetView();
            View focusView2 = focusView == null ? dialog.getCurrentFocus() : focusView;
            if (focusView2 != null) {
                KeyboardUtils.hideSoftInput(focusView2);
                return;
            }
            int[] viewIds = hideSoftInputViews();
            if (viewIds == null || viewIds.length < 1 || (rootView = getView()) == null) {
                return;
            }
            View tempView = null;
            for (int id : viewIds) {
                tempView = rootView.findViewById(id);
                if (tempView != null) {
                    KeyboardUtils.hideSoftInput(tempView);
                    Log.d("hideSoftInput", "id: " + id);
                }
            }
            if (tempView == null) {
                KeyboardUtils.hideSoftInput(dialog.getWindow());
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        hideSoftInput();
        super.onDestroyView();
        Log.d(TAG, " onDestroyView");
        KeyboardUtils.unregisterSoftInputChangedListener(requireActivity(), this.globalListener);
    }

    public void setLayoutParams() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(36);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = getWidth();
        params.height = getHeight();
        params.gravity = 17;
        window.setAttributes(params);
    }

    protected boolean enableTouchHideSoftInput() {
        return false;
    }

    protected boolean isViewShouldHideKeyboard(View v) {
        if (v instanceof EditText) {
            return true;
        }
        return false;
    }

    protected int[] getShouldHideKeyboardHideIgnoreViewIds() {
        return null;
    }

    protected boolean isShouldHideKeyboard(View v, MotionEvent event) {
        View rootView = getView();
        if (rootView == null) {
            return false;
        }
        int[] viewIds = getShouldHideKeyboardHideIgnoreViewIds();
        if (viewIds == null || viewIds.length < 1) {
            return true;
        }
        for (int item : viewIds) {
            View view = rootView.findViewById(item);
            if (view != null && isTouchOnView(view, event)) {
                return false;
            }
        }
        return true;
    }

    protected boolean isTouchOnView(View v, MotionEvent event) {
        if (v == null) {
            return false;
        }
        int[] location = new int[2];
        v.getLocationOnScreen(location);
        int left = location[0];
        int top = location[1];
        int right = v.getMeasuredWidth() + left;
        int bottom = v.getMeasuredHeight() + top;
        float x = event.getRawX();
        float y = event.getRawY();
        if (y < top || y > bottom || x < left || x > right) {
            return false;
        }
        Log.d(TAG, "view:" + v + "; left: " + left + "; top: " + top + "; bottom: " + bottom + "; right: " + right + "; x: " + x + "; y: " + y);
        return true;
    }

    protected boolean enableAdjustSoftInput() {
        return false;
    }

    protected void initSoftInputListener() {
        Dialog dialog;
        final Window window;
        if (!enableAdjustSoftInput() || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(48);
        final Activity activity = requireActivity();
        this.globalListener = KeyboardUtils.registerSoftInputChangedListener(requireActivity(), new KeyboardUtils.OnSoftInputChangedListener() { // from class: com.ubtechinc.cadebot_demo.view.dialog.BaseDialogFragment$$ExternalSyntheticLambda0
            @Override // com.ubtechinc.cadebot_demo.util.KeyboardUtils.OnSoftInputChangedListener
            public final void onSoftInputChanged(int i) {
                this.f$0.m109x59aaa4ea(activity, window, i);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initSoftInputListener$0$com-ubtechinc-cadebot_demo-view-dialog-BaseDialogFragment, reason: not valid java name */
    /* synthetic */ void m109x59aaa4ea(Activity activity, Window window, int height) {
        int[] activityPos = {0, 0};
        int[] dialogPos = {0, 0};
        Window tempWindow = activity.getWindow();
        if (tempWindow == null) {
            return;
        }
        tempWindow.getDecorView().getLocationOnScreen(activityPos);
        window.getDecorView().getLocationOnScreen(dialogPos);
        int gap = (tempWindow.getDecorView().getBottom() + activityPos[1]) - (window.getDecorView().getBottom() + dialogPos[1]);
        if (height > 10 && gap < height) {
            this.paddingBottom = height - gap;
            window.getDecorView().setPadding(0, 0, 0, this.paddingBottom);
        } else {
            int i = this.viewHeight;
            int i2 = this.paddingBottom;
            this.viewHeight = i == i2 ? 0 : i - i2;
            window.getDecorView().setPadding(0, 0, 0, 0);
        }
    }

    protected int adjustSoftInputBottom() {
        return ViewUtils.dp2px(AppUtils.getApp(), 90.0f);
    }

    protected int getWidth() {
        return ViewUtils.dp2px(AppUtils.getApp(), 328.0f);
    }

    protected int getHeight() {
        return ViewUtils.dp2px(AppUtils.getApp(), 417.0f);
    }

    protected int[] hideSoftInputViews() {
        return null;
    }

    protected boolean isTouchInChildView(MotionEvent ev) {
        View rootView = getView();
        if (rootView != null && (rootView instanceof ViewGroup)) {
            int count = ((ViewGroup) rootView).getChildCount();
            for (int i = 0; i < count; i++) {
                View child = ((ViewGroup) rootView).getChildAt(i);
                if (child != null && isTouchOnView(child, ev)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void hideDialog(DialogFragment dialog) {
        if (dialog != null) {
            try {
                dialog.dismissAllowingStateLoss();
            } catch (Throwable e) {
                e.printStackTrace();
            }
        }
    }
}
