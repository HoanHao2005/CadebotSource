package com.ubtechinc.cadebot_demo.view.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import com.ubtechinc.cadebot_demo.R;

/* JADX INFO: loaded from: classes5.dex */
public class LoadingView extends View {
    private boolean isAutoStart;
    private final int mAngleGradient;
    private Handler mAnimHandler;
    private Runnable mAnimRunnable;
    private int mColor;
    private int[] mColors;
    private final int mLineCount;
    private Paint mPaint;
    private int mStartAngle;
    private float mStrokeWidth;
    private final int minAlpha;

    static /* synthetic */ int access$012(LoadingView x0, int x1) {
        int i = x0.mStartAngle + x1;
        x0.mStartAngle = i;
        return i;
    }

    public LoadingView(Context context) {
        this(context, null);
    }

    public LoadingView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public LoadingView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mColor = Color.argb(255, 255, 255, 255);
        this.mStartAngle = 0;
        this.mStrokeWidth = 0.0f;
        this.mLineCount = 12;
        this.minAlpha = 0;
        this.mAngleGradient = 30;
        this.mColors = new int[12];
        this.mAnimHandler = new Handler(Looper.getMainLooper());
        this.mAnimRunnable = new Runnable() { // from class: com.ubtechinc.cadebot_demo.view.widget.LoadingView.1
            @Override // java.lang.Runnable
            public void run() {
                LoadingView.access$012(LoadingView.this, 30);
                LoadingView.this.invalidate();
                LoadingView.this.mAnimHandler.postDelayed(LoadingView.this.mAnimRunnable, 50L);
            }
        };
        setup(context, attrs, defStyleAttr, 0);
    }

    private void setup(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.LoadingView, defStyleAttr, defStyleRes);
        this.mColor = typedArray.getColor(1, this.mColor);
        this.mStartAngle = typedArray.getInt(2, this.mStartAngle);
        this.mStrokeWidth = typedArray.getDimension(3, this.mStrokeWidth);
        this.isAutoStart = typedArray.getBoolean(0, true);
        typedArray.recycle();
        initialize();
    }

    private void initialize() {
        this.mPaint = new Paint(1);
        int alpha = Color.alpha(this.mColor);
        int red = Color.red(this.mColor);
        int green = Color.green(this.mColor);
        int blue = Color.blue(this.mColor);
        int alphaGradient = Math.abs(alpha + 0) / 12;
        int i = 0;
        while (true) {
            int[] iArr = this.mColors;
            if (i < iArr.length) {
                iArr[i] = Color.argb(alpha - (alphaGradient * i), red, green, blue);
                i++;
            } else {
                this.mPaint.setStrokeCap(Paint.Cap.ROUND);
                return;
            }
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;
        float radius = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom()) * 0.5f;
        if (this.mStrokeWidth == 0.0f) {
            this.mStrokeWidth = pointX(15, radius / 2.0f) / 2.0f;
        }
        this.mPaint.setStrokeWidth(this.mStrokeWidth);
        int i = 0;
        while (true) {
            int[] iArr = this.mColors;
            if (i < iArr.length) {
                this.mPaint.setColor(iArr[i]);
                canvas.drawLine(centerX + pointX((i * (-30)) + this.mStartAngle, radius / 2.0f), centerY + pointY((i * (-30)) + this.mStartAngle, radius / 2.0f), centerX + pointX((i * (-30)) + this.mStartAngle, radius - (this.mStrokeWidth / 2.0f)), centerY + pointY((i * (-30)) + this.mStartAngle, radius - (this.mStrokeWidth / 2.0f)), this.mPaint);
                i++;
            } else {
                return;
            }
        }
    }

    private float pointX(int angle, float radius) {
        return (float) (((double) radius) * Math.cos((((double) angle) * 3.141592653589793d) / 180.0d));
    }

    private float pointY(int angle, float radius) {
        return (float) (((double) radius) * Math.sin((((double) angle) * 3.141592653589793d) / 180.0d));
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.isAutoStart) {
            start();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mAnimHandler != null) {
            stop();
        }
    }

    public void start() {
        this.mAnimHandler.post(this.mAnimRunnable);
    }

    public void stop() {
        this.mAnimHandler.removeCallbacks(this.mAnimRunnable);
    }

    public void setColor(int color) {
        this.mColor = color;
    }

    public void setStrokeWidth(float strokeWidth) {
        this.mStrokeWidth = strokeWidth;
    }

    public void setStartAngle(int startAngle) {
        this.mStartAngle = startAngle;
    }
}
