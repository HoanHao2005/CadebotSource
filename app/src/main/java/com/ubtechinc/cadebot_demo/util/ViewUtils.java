package com.ubtechinc.cadebot_demo.util;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;

/* JADX INFO: loaded from: classes3.dex */
public class ViewUtils {
    public static float dp2pxf(Context context, float dp) {
        float density = context.getResources().getDisplayMetrics().density;
        return (dp * density) + 0.5f;
    }

    public static int dp2px(Context context, float dp) {
        float density = context.getResources().getDisplayMetrics().density;
        return (int) (((double) (dp * density)) + 0.5d);
    }

    public static int px2dp(Context context, float px) {
        float density = context.getResources().getDisplayMetrics().density;
        return (int) ((px / density) + 0.5f);
    }

    public static float px2dpf(Context context, float px) {
        float density = context.getResources().getDisplayMetrics().density;
        return (px / density) + 0.5f;
    }

    public static int px2sp(Context context, float pxValue) {
        float fontScale = context.getResources().getDisplayMetrics().scaledDensity;
        return (int) ((pxValue / fontScale) + 0.5f);
    }

    public static float px2spf(Context context, float pxValue) {
        float fontScale = context.getResources().getDisplayMetrics().scaledDensity;
        return (pxValue / fontScale) + 0.5f;
    }

    public static int sp2px(Context context, float spValue) {
        float fontScale = context.getResources().getDisplayMetrics().scaledDensity;
        return (int) ((spValue * fontScale) + 0.5f);
    }

    public static float sp2pxf(Context context, float spValue) {
        float fontScale = context.getResources().getDisplayMetrics().scaledDensity;
        return (spValue * fontScale) + 0.5f;
    }

    public static void setTintColorRes(ImageView view, int colorResId) {
        setTintColorRes(view, PorterDuff.Mode.SRC_IN, colorResId);
    }

    public static void setTintColorRes(ImageView view, PorterDuff.Mode tintMode, int colorResId) {
        if (view == null) {
            return;
        }
        setTintColor(view, tintMode, ContextCompat.getColor(view.getContext(), colorResId));
    }

    public static void setTintColor(ImageView view, int color) {
        setTintColor(view, PorterDuff.Mode.SRC_IN, color);
    }

    public static void setTintColor(ImageView view, PorterDuff.Mode tintMode, int color) {
        if (view == null) {
            return;
        }
        view.setImageTintMode(PorterDuff.Mode.SRC_IN);
        view.setImageTintList(ColorStateList.valueOf(color));
    }

    public static void clearTintColor(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        imageView.setImageTintMode(null);
    }

    public static void setTintColorRes(TextView view, int colorResId) {
        setTintColorRes(view, PorterDuff.Mode.SRC_IN, colorResId);
    }

    public static void setTintColorRes(TextView view, PorterDuff.Mode tintMode, int colorResId) {
        if (view == null) {
            return;
        }
        setTintColor(view, tintMode, ContextCompat.getColor(view.getContext(), colorResId));
    }

    public static void setTintColor(TextView view, int color) {
        setTintColor(view, PorterDuff.Mode.SRC_IN, color);
    }

    public static void setTintColor(TextView view, PorterDuff.Mode tintMode, int color) {
        if (view == null) {
            return;
        }
        view.setCompoundDrawableTintMode(PorterDuff.Mode.SRC_IN);
        view.setCompoundDrawableTintList(ColorStateList.valueOf(color));
    }

    public static void setTextViewTintColor(TextView view, int color) {
        setTextViewTintColor(view, PorterDuff.Mode.SRC_IN, color);
    }

    public static void setTextViewTintColor(TextView view, PorterDuff.Mode tintMode, int color) {
        if (view == null) {
            return;
        }
        for (Drawable drawable : view.getCompoundDrawables()) {
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(ContextCompat.getColor(view.getContext(), color), tintMode));
            }
        }
    }

    public static void clearTintColor(TextView view) {
        if (view == null) {
            return;
        }
        view.setCompoundDrawableTintMode(null);
    }

    public static boolean isVisible(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public static void setVisible(View view, boolean visible) {
        if (view == null || isVisible(view) == visible) {
            return;
        }
        view.setVisibility(visible ? 0 : 8);
    }

    public static void setVisible(View view, int visible) {
        if (view == null || view.getVisibility() == visible) {
            return;
        }
        view.setVisibility(visible);
    }

    public static boolean isTextOverOneLine(Context context, String text, float fontSize, int lineWidth) {
        if (!TextUtils.isEmpty(text)) {
            Paint paint = new Paint();
            paint.setTextSize(TypedValue.applyDimension(1, fontSize, context.getResources().getDisplayMetrics()));
            paint.setAntiAlias(true);
            float textWidth = paint.measureText(text);
            return textWidth > ((float) lineWidth);
        }
        return false;
    }

    public static Drawable tintDrawableColorRes(Context context, int resId, int colorResId) {
        return tintDrawableColorRes(context, resId, colorResId, false);
    }

    public static Drawable tintDrawableColorRes(Context context, int resId, int colorResId, boolean mutate) {
        if (context == null) {
            return null;
        }
        try {
            return tintDrawable(context, resId, context.getResources().getColor(colorResId), mutate);
        } catch (Throwable e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Drawable tintDrawable(Context context, int resId, int color) {
        return tintDrawable(context, resId, color, false);
    }

    public static Drawable tintDrawable(Context context, int resId, int color, boolean mutate) {
        try {
            Drawable unwrappedDrawable = AppCompatResources.getDrawable(context, resId);
            Drawable wrappedDrawable = DrawableCompat.wrap(unwrappedDrawable);
            if (mutate) {
                wrappedDrawable = wrappedDrawable.mutate();
            }
            wrappedDrawable.setBounds(0, 0, wrappedDrawable.getIntrinsicWidth(), wrappedDrawable.getIntrinsicHeight());
            DrawableCompat.setTint(wrappedDrawable, color);
            return wrappedDrawable;
        } catch (Throwable e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Drawable tintDrawable(Context context, Drawable unwrappedDrawable, int color, boolean mutate) {
        try {
            Drawable wrappedDrawable = DrawableCompat.wrap(unwrappedDrawable);
            if (mutate) {
                wrappedDrawable = wrappedDrawable.mutate();
            }
            wrappedDrawable.setBounds(0, 0, wrappedDrawable.getIntrinsicWidth(), wrappedDrawable.getIntrinsicHeight());
            DrawableCompat.setTint(wrappedDrawable, color);
            return wrappedDrawable;
        } catch (Throwable e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Drawable adjust(Drawable d, int[] FROM_COLOR, int THRESHOLD, int to) {
        Bitmap src = ((BitmapDrawable) d).getBitmap();
        Bitmap bitmap = src.copy(Bitmap.Config.ARGB_8888, true);
        for (int x = 0; x < bitmap.getWidth(); x++) {
            for (int y = 0; y < bitmap.getHeight(); y++) {
                if (match(bitmap.getPixel(x, y), FROM_COLOR, THRESHOLD)) {
                    bitmap.setPixel(x, y, to);
                }
            }
        }
        return new BitmapDrawable(bitmap);
    }

    public static boolean match(int pixel, int[] FROM_COLOR, int THRESHOLD) {
        return Math.abs(Color.red(pixel) - FROM_COLOR[0]) < THRESHOLD && Math.abs(Color.green(pixel) - FROM_COLOR[1]) < THRESHOLD && Math.abs(Color.blue(pixel) - FROM_COLOR[2]) < THRESHOLD;
    }
}
