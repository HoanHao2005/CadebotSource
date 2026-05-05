package com.ubtechinc.cadebot_demo.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.nav.NaviConst;
import com.ubtechinc.cadebot_demo.util.LogUtils;
import com.ubtechinc.cadebot_demo.util.Util;

/* JADX INFO: loaded from: classes6.dex */
public class SlideSelectView extends View {
    private static final String TAG = "SlideSelectView";
    private final int DOUBLE_TAP_TIMEOUT;
    private float currentPositionX;
    private boolean enableAnim;
    boolean isAniming;
    boolean isDraging;
    private int mCircleCount;
    private float[] mCirclesX;
    private int mContentHeight;
    private int mContentWidth;
    RectF mCurrStepRectF;
    private int mCurrentPosition;
    private float mInitX;
    private float mInitY;
    private float mLastX;
    private float mLastY;
    private int mMinHeight;
    private MotionEvent mPreviousDownEvent;
    private MotionEvent mPreviousUpEvent;
    private Paint mProgressBgPaint;
    private String[] mRates;
    private int mSelectTextSize;
    String mSpeedUnit;
    private Drawable mStepBg;
    private int mStepContentWidth;
    private int mStepHeight;
    private Drawable mStepIcon;
    private int mStepIconPaddingV;
    private int mStepIconSize;
    private float mStepItemCenter;
    private float mStepItemWidth;
    private int mStepPaddingH;
    RectF[] mStepRectF;
    private Drawable mStepSelectedIcon;
    private int mStepSelectedIconPaddingV;
    private int mStepSelectedIconSize;
    private int mTextColor;
    private int mTextMarginTop;
    private TextPaint mTextPaint;
    private int mTextSelectColor;
    private int mTextSize;
    float[] mTextWs;
    float[] mTextXs;
    int mTouchSlop;
    private onSelectListener selectListener;
    private int toCnt;
    private ValueAnimator valueAnimator;

    public interface onSelectListener {
        void onSelect(int i);
    }

    public SlideSelectView(Context context) {
        this(context, null);
    }

    public SlideSelectView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mCircleCount = 5;
        this.mContentWidth = -1;
        this.mStepContentWidth = -1;
        this.mTouchSlop = -1;
        this.DOUBLE_TAP_TIMEOUT = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        this.enableAnim = true;
        this.toCnt = 0;
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        initAttrs(context, attrs);
        initPaint();
        this.mCurrentPosition = this.mCircleCount / 2;
    }

    private void initPaint() {
        initProgressBgPaint();
        initTextPaint();
    }

    private void initProgressBgPaint() {
        Paint paint = new Paint();
        this.mProgressBgPaint = paint;
        paint.setAntiAlias(true);
    }

    private void initTextPaint() {
        if (this.mTextPaint == null) {
            this.mTextPaint = new TextPaint(5);
        }
    }

    private void initAttrs(Context context, AttributeSet attrs) {
        this.mCircleCount = 5;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.text);
        this.mTextSize = dimensionPixelSize;
        this.mSelectTextSize = dimensionPixelSize;
        this.mTextColor = getResources().getColor(R.color.color_333333_80);
        this.mTextSelectColor = getResources().getColor(R.color.color_1082FF);
        this.mSpeedUnit = context.getString(R.string.speed_unit);
        setValues(NaviConst.SPEEDS);
        this.mStepBg = getResources().getDrawable(R.drawable.bg_seekbar);
        this.mStepIcon = getResources().getDrawable(R.mipmap.ic_point_off_grey);
        this.mStepSelectedIcon = getResources().getDrawable(R.mipmap.ic_point_on_blue);
        int iDp2px = Util.dp2px(19.0f);
        this.mStepIconSize = iDp2px;
        this.mStepSelectedIconSize = iDp2px;
        int iDp2px2 = Util.dp2px(6.0f);
        this.mStepIconPaddingV = iDp2px2;
        this.mStepSelectedIconPaddingV = iDp2px2;
        this.mStepPaddingH = Util.dp2px(47.0f);
        this.mStepHeight = Util.dp2px(30.0f);
        this.mTextMarginTop = Util.dp2px(30.0f);
        this.mMinHeight = (int) (this.mStepHeight + r0 + (this.mTextSize * 1.5f));
        this.mCurrStepRectF = new RectF();
        setClickable(true);
    }

    public void setUnit(String unit) {
        this.mSpeedUnit = unit;
        invalidate();
    }

    public void setValues(float[] values) {
        int len = values == null ? 0 : values.length;
        String[] strArr = this.mRates;
        if (strArr == null || len != strArr.length) {
            this.mRates = new String[len];
        }
        if (len > 0) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < len; i++) {
                if (sb.length() > 0) {
                    sb.setLength(0);
                }
                this.mRates[i] = sb.append(values[i]).append(this.mSpeedUnit).toString();
            }
        }
        this.mCircleCount = this.mRates.length;
        onTextChangeed();
        if (this.mContentWidth < 0 || this.mContentHeight < 0) {
            return;
        }
        invalidate();
    }

    public void setValues(int[] values, String unit) {
        this.mSpeedUnit = unit;
        int len = values == null ? 0 : values.length;
        String[] strArr = this.mRates;
        if (strArr == null || len != strArr.length) {
            this.mRates = new String[len];
        }
        if (len > 0) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < len; i++) {
                if (sb.length() > 0) {
                    sb.setLength(0);
                }
                this.mRates[i] = sb.append(values[i]).append(this.mSpeedUnit).toString();
            }
        }
        this.mCircleCount = this.mRates.length;
        onTextChangeed();
        if (this.mContentWidth < 0 || this.mContentHeight < 0) {
            return;
        }
        invalidate();
    }

    public int getCurrentPosition() {
        return this.mCurrentPosition;
    }

    public void setCurrentPosition(int currentPosition) {
        int i;
        if (this.isDraging || currentPosition == (i = this.mCurrentPosition)) {
            return;
        }
        if (this.mContentWidth < 0 || this.mContentHeight < 0) {
            this.mCurrentPosition = currentPosition;
            return;
        }
        if (this.isAniming) {
            this.mCurrentPosition = currentPosition;
            onCurrentPositionChanged();
            invalidate();
        } else if (!this.enableAnim) {
            this.mCurrentPosition = currentPosition;
            onCurrentPositionChanged();
            invalidate();
        } else {
            this.toCnt = currentPosition;
            doAnim(getStepSelectedPostion(i), currentPosition);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int width;
        int height;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int widthMode = View.MeasureSpec.getMode(widthMeasureSpec);
        int widthSize = View.MeasureSpec.getSize(widthMeasureSpec);
        int heightMode = View.MeasureSpec.getMode(heightMeasureSpec);
        int heightSize = View.MeasureSpec.getSize(heightMeasureSpec);
        if (widthMode == 1073741824) {
            width = widthSize;
        } else {
            width = Util.dp2px(680.0f);
        }
        if (heightMode == 1073741824) {
            height = heightSize;
        } else {
            height = this.mMinHeight;
        }
        if (height < this.mMinHeight) {
            height = this.mMinHeight;
        }
        resetSlideSize(width, height);
        setMeasuredDimension(width, height);
    }

    private void resetSlideSize(int width, int height) {
        if (this.mContentWidth == width && this.mContentHeight == height) {
            return;
        }
        this.mContentWidth = width;
        this.mContentHeight = height;
        this.mStepContentWidth = width;
        int i = this.mCircleCount;
        float f = width;
        if (i != 0) {
            f = (f * 1.0f) / i;
        }
        this.mStepItemWidth = f;
        this.mStepItemCenter = f / 2.0f;
        resetStepPositions();
        Drawable drawable = this.mStepBg;
        if (drawable != null) {
            drawable.setBounds(0, 0, this.mContentWidth, this.mStepHeight);
        }
    }

    private void resetStepPositions() {
        float textWidth;
        float textLeft;
        float x = 0.0f;
        Rect textRect = new Rect();
        RectF[] rectFArr = this.mStepRectF;
        if (rectFArr == null || rectFArr.length != this.mCircleCount) {
            this.mStepRectF = new RectF[this.mCircleCount];
        }
        float[] fArr = this.mTextXs;
        if (fArr == null || fArr.length != this.mCircleCount) {
            int i = this.mCircleCount;
            this.mTextXs = new float[i];
            this.mTextWs = new float[i];
        }
        for (int i2 = 0; i2 < this.mCircleCount; i2++) {
            String text = this.mRates[i2];
            float f = this.mStepItemCenter;
            int i3 = this.mStepIconSize;
            float left = (x + f) - (i3 / 2);
            float right = left + i3;
            int i4 = this.mStepIconPaddingV;
            float top = i4 + (((this.mStepHeight - (i4 * 2)) - i3) / 2);
            float bottom = top + i3;
            if (i2 != this.mCurrentPosition) {
                this.mTextPaint.setColor(this.mTextColor);
                this.mTextPaint.setTextSize(this.mTextSize);
                this.mTextPaint.getTextBounds(text, 0, text.length(), textRect);
                textWidth = textRect.width();
                textLeft = (this.mStepItemCenter + x) - (textWidth / 2.0f);
            } else {
                this.mCurrStepRectF.left = (f + x) - (this.mStepSelectedIconSize / 2);
                RectF rectF = this.mCurrStepRectF;
                rectF.right = rectF.left + this.mStepSelectedIconSize;
                RectF rectF2 = this.mCurrStepRectF;
                int i5 = this.mStepSelectedIconPaddingV;
                rectF2.top = i5 + (((this.mStepHeight - (i5 * 2)) - this.mStepSelectedIconSize) / 2);
                RectF rectF3 = this.mCurrStepRectF;
                rectF3.bottom = rectF3.top + this.mStepSelectedIconSize;
                this.mTextPaint.setColor(this.mTextSelectColor);
                this.mTextPaint.setTextSize(this.mSelectTextSize);
                this.mTextPaint.getTextBounds(text, 0, text.length(), textRect);
                textWidth = textRect.width();
                textLeft = (this.mStepItemCenter + x) - (textWidth / 2.0f);
            }
            RectF[] rectFArr2 = this.mStepRectF;
            if (rectFArr2[i2] == null) {
                rectFArr2[i2] = new RectF();
            }
            this.mStepRectF[i2].left = left;
            this.mStepRectF[i2].top = top;
            this.mStepRectF[i2].right = right;
            this.mStepRectF[i2].bottom = bottom;
            this.mTextXs[i2] = textLeft;
            this.mTextWs[i2] = textWidth;
            x += this.mStepItemWidth;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCurrentPositionChanged() {
        if (this.mContentWidth < 0 || this.mContentHeight < 0) {
            return;
        }
        float x = 0.0f;
        RectF[] rectFArr = this.mStepRectF;
        if (rectFArr == null || rectFArr.length != this.mCircleCount) {
            this.mStepRectF = new RectF[this.mCircleCount];
        }
        for (int i = 0; i < this.mCircleCount; i++) {
            float f = this.mStepItemCenter;
            int i2 = this.mStepIconSize;
            float left = (x + f) - (i2 / 2);
            float right = left + i2;
            int i3 = this.mStepIconPaddingV;
            float top = i3 + (((this.mStepHeight - (i3 * 2)) - i2) / 2);
            float bottom = top + i2;
            if (i == this.mCurrentPosition) {
                this.mCurrStepRectF.left = (f + x) - (this.mStepSelectedIconSize / 2);
                RectF rectF = this.mCurrStepRectF;
                rectF.right = rectF.left + this.mStepSelectedIconSize;
                RectF rectF2 = this.mCurrStepRectF;
                int i4 = this.mStepSelectedIconPaddingV;
                rectF2.top = i4 + (((this.mStepHeight - (i4 * 2)) - this.mStepSelectedIconSize) / 2);
                RectF rectF3 = this.mCurrStepRectF;
                rectF3.bottom = rectF3.top + this.mStepSelectedIconSize;
            }
            RectF[] rectFArr2 = this.mStepRectF;
            if (rectFArr2[i] == null) {
                rectFArr2[i] = new RectF();
            }
            this.mStepRectF[i].left = left;
            this.mStepRectF[i].top = top;
            this.mStepRectF[i].right = right;
            this.mStepRectF[i].bottom = bottom;
            x += this.mStepItemWidth;
        }
    }

    private void onTextChangeed() {
        float textWidth;
        float f;
        if (this.mContentWidth < 0 || this.mContentHeight < 0) {
            return;
        }
        float x = 0.0f;
        Rect textRect = new Rect();
        float[] fArr = this.mTextXs;
        if (fArr == null || fArr.length != this.mCircleCount) {
            int i = this.mCircleCount;
            this.mTextXs = new float[i];
            this.mTextWs = new float[i];
        }
        for (int i2 = 0; i2 < this.mCircleCount; i2++) {
            String text = this.mRates[i2];
            if (i2 == this.mCurrentPosition) {
                this.mTextPaint.setColor(this.mTextSelectColor);
                this.mTextPaint.setTextSize(this.mSelectTextSize);
                this.mTextPaint.getTextBounds(text, 0, text.length(), textRect);
                textWidth = textRect.width();
                f = this.mStepItemCenter;
            } else {
                this.mTextPaint.setColor(this.mTextColor);
                this.mTextPaint.setTextSize(this.mTextSize);
                this.mTextPaint.getTextBounds(text, 0, text.length(), textRect);
                textWidth = textRect.width();
                f = this.mStepItemCenter;
            }
            float textLeft = (f + x) - (textWidth / 2.0f);
            this.mTextXs[i2] = textLeft;
            this.mTextWs[i2] = textWidth;
            x += this.mStepItemWidth;
        }
    }

    public void setOnSelectListener(onSelectListener listener) {
        this.selectListener = listener;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        drawBg(canvas);
        drawSteps(canvas);
    }

    private void drawSteps(Canvas canvas) {
        float textTop = this.mStepHeight + this.mTextMarginTop;
        for (int i = 0; i < this.mCircleCount; i++) {
            if (i == this.mCurrentPosition && !this.isAniming && !this.isDraging) {
                this.mTextPaint.setColor(this.mTextSelectColor);
            } else {
                this.mTextPaint.setColor(this.mTextColor);
            }
            this.mStepIcon.setBounds((int) this.mStepRectF[i].left, (int) this.mStepRectF[i].top, (int) this.mStepRectF[i].right, (int) this.mStepRectF[i].bottom);
            this.mStepIcon.draw(canvas);
            canvas.drawText(this.mRates[i], this.mTextXs[i], textTop, this.mTextPaint);
        }
        this.mStepSelectedIcon.setBounds((int) this.mCurrStepRectF.left, (int) this.mCurrStepRectF.top, (int) this.mCurrStepRectF.right, (int) this.mCurrStepRectF.bottom);
        this.mStepSelectedIcon.draw(canvas);
    }

    private void drawBg(Canvas canvas) {
        Drawable drawable = this.mStepBg;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    private boolean isOnStepPointer(float x, float y) {
        for (int i = 0; i < this.mCircleCount; i++) {
            if (x >= this.mStepRectF[i].left && x <= this.mStepRectF[i].right && y >= 0.0f && y <= this.mStepHeight) {
                this.toCnt = i;
                return true;
            }
        }
        return false;
    }

    private boolean isOnStepBar(float x, float y) {
        if (x >= 0.0f && x <= this.mContentWidth && y >= 0.0f && y <= this.mStepHeight) {
            return true;
        }
        return false;
    }

    private int getNearStepPointer(float x, float y) {
        LogUtils.d(TAG, "findNear x:" + x + "; y: " + y + "; enableAnim: " + this.enableAnim + ", mStepItemWidth: " + this.mStepItemWidth);
        if (this.enableAnim) {
            if (x <= 0.0f) {
                return 0;
            }
            if (x >= this.mStepContentWidth) {
                return this.mCircleCount - 1;
            }
            float px = 0.0f;
            for (int i = 0; i < this.mCircleCount; i++) {
                float f = this.mStepItemWidth + px;
                float f2 = this.mStepRectF[i].top;
                float f3 = this.mStepRectF[i].bottom;
                LogUtils.d(TAG, "findNear [" + i + "].left:" + px + " right: " + (this.mStepItemWidth + px) + " top: " + this.mStepRectF[i].top + " bottom: " + this.mStepRectF[i].bottom);
                if (x >= px && x <= this.mStepItemWidth + px) {
                    return i;
                }
                px += this.mStepItemWidth;
            }
            return -1;
        }
        float px2 = 0.0f;
        for (int i2 = 0; i2 < this.mCircleCount; i2++) {
            float left = px2;
            float right = this.mStepItemWidth + px2;
            float f4 = this.mStepRectF[i2].top;
            float f5 = this.mStepRectF[i2].bottom;
            LogUtils.d(TAG, "findNear [" + i2 + "].left:" + px2 + " right: " + (this.mStepItemWidth + px2) + " top: " + this.mStepRectF[i2].top + " bottom: " + this.mStepRectF[i2].bottom);
            float[] fArr = this.mTextWs;
            if (fArr == null || i2 > fArr.length - 1) {
                float fWidth = this.mStepRectF[i2].width() + Util.dp2px(20.0f);
            } else {
                float f6 = fArr[i2];
            }
            if (x >= left && x <= right) {
                return i2;
            }
            px2 += this.mStepItemWidth;
        }
        return -1;
    }

    private float getStepSelectedPostion(int pos) {
        return ((this.mStepItemWidth * pos) + this.mStepItemCenter) - (this.mStepSelectedIconSize / 2);
    }

    private void cancalAnim() {
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            if (valueAnimator.isRunning() || this.valueAnimator.isPaused()) {
                this.valueAnimator.removeAllUpdateListeners();
                this.valueAnimator.removeAllListeners();
                this.valueAnimator.cancel();
                this.valueAnimator = null;
            }
        }
    }

    private void doAnim(float currentPosLeft, final int targetToCnt) {
        if (targetToCnt < 0) {
            return;
        }
        float currentDistance = currentPosLeft - getStepSelectedPostion(targetToCnt);
        this.currentPositionX = this.mCurrStepRectF.left;
        this.mCurrentPosition = targetToCnt;
        this.isDraging = false;
        cancalAnim();
        LogUtils.d(TAG, " doAnim");
        if (!this.enableAnim) {
            this.isAniming = false;
            if (this.isDraging) {
                return;
            }
            this.mCurrentPosition = targetToCnt;
            this.toCnt = -1;
            onCurrentPositionChanged();
            invalidate();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(currentDistance);
        this.valueAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        this.valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ubtechinc.cadebot_demo.widget.SlideSelectView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.m110x47f69e7f(valueAnimator);
            }
        });
        this.valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.ubtechinc.cadebot_demo.widget.SlideSelectView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                super.onAnimationStart(animation);
                SlideSelectView.this.isAniming = true;
                LogUtils.d(SlideSelectView.TAG, " onAnimationStart ");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                super.onAnimationCancel(animation);
                SlideSelectView.this.isAniming = false;
                if (SlideSelectView.this.isDraging) {
                    LogUtils.d(SlideSelectView.TAG, " onAnimationCancel isDraging");
                    return;
                }
                LogUtils.d(SlideSelectView.TAG, " onAnimationCancel not isDraging");
                int i = targetToCnt;
                if (i >= 0) {
                    SlideSelectView.this.mCurrentPosition = i;
                    SlideSelectView.this.toCnt = -1;
                    SlideSelectView.this.onCurrentPositionChanged();
                    SlideSelectView.this.invalidate();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                SlideSelectView.this.isAniming = false;
                if (SlideSelectView.this.isDraging) {
                    LogUtils.d(SlideSelectView.TAG, " onAnimationEnd isDraging");
                    return;
                }
                LogUtils.d(SlideSelectView.TAG, " onAnimationEnd not isDraging");
                int i = targetToCnt;
                if (i >= 0) {
                    SlideSelectView.this.mCurrentPosition = i;
                    SlideSelectView.this.toCnt = -1;
                    SlideSelectView.this.onCurrentPositionChanged();
                    SlideSelectView.this.invalidate();
                }
            }
        });
        this.valueAnimator.setDuration(300L);
        this.valueAnimator.start();
        LogUtils.d(TAG, " doAnim start");
    }

    /* JADX INFO: renamed from: lambda$doAnim$0$com-ubtechinc-cadebot_demo-widget-SlideSelectView, reason: not valid java name */
    /* synthetic */ void m110x47f69e7f(ValueAnimator animation) {
        if (this.isDraging) {
            return;
        }
        float slideDistance = ((Float) animation.getAnimatedValue()).floatValue();
        this.mCurrStepRectF.left = this.currentPositionX - slideDistance;
        RectF rectF = this.mCurrStepRectF;
        rectF.right = rectF.left + this.mStepSelectedIconSize;
        invalidate();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cancalAnim();
    }

    private boolean isConsideredDoubleTap(MotionEvent firstUp, MotionEvent secondDown) {
        return secondDown.getEventTime() - firstUp.getEventTime() <= 200;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int i;
        float x = event.getX();
        float y = event.getY();
        switch (event.getActionMasked()) {
            case 0:
                this.toCnt = -1;
                this.mInitX = x;
                this.mInitY = y;
                this.mLastX = x;
                this.mLastY = y;
                this.isDraging = false;
                LogUtils.d("SlideMoveAction", " down, Y: " + y);
                return true;
            case 1:
            case 3:
                LogUtils.d(TAG, "SlideMoveAction up x: " + x + "; y: " + y + "; isDraging: " + this.isDraging);
                if (Math.abs(y - this.mLastY) > Math.abs(x - this.mLastX)) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    return super.onTouchEvent(event);
                }
                if (!this.enableAnim) {
                    int targetToCnt = getNearStepPointer(this.mInitX, this.mInitY);
                    this.isAniming = false;
                    this.isDraging = false;
                    if (targetToCnt != -1) {
                        this.mCurrentPosition = targetToCnt;
                        this.toCnt = -1;
                        onCurrentPositionChanged();
                        invalidate();
                    }
                    if (targetToCnt < 0) {
                        targetToCnt = 0;
                    }
                    onSelectListener onselectlistener = this.selectListener;
                    if (onselectlistener != null) {
                        onselectlistener.onSelect(targetToCnt);
                    }
                    return false;
                }
                if (!this.isDraging) {
                    int targetToCnt2 = getNearStepPointer(this.mInitX, this.mInitY);
                    if (targetToCnt2 != -1) {
                        this.mCurrentPosition = targetToCnt2;
                        this.toCnt = -1;
                        this.isAniming = false;
                        this.isDraging = false;
                        onCurrentPositionChanged();
                        invalidate();
                        return false;
                    }
                    boolean handle = isOnStepBar(x, y);
                    if (!handle) {
                        return false;
                    }
                }
                int targetToCnt3 = getNearStepPointer(x, y);
                if (targetToCnt3 == -1 || (targetToCnt3 == (i = this.mCurrentPosition) && !this.isDraging)) {
                    if (this.isDraging) {
                        this.isDraging = false;
                        invalidate();
                    }
                    return false;
                }
                if (x < 0.0f) {
                    x = 0.0f;
                } else {
                    int i2 = this.mStepContentWidth;
                    if (x > i2) {
                        x = i2;
                    }
                }
                if (targetToCnt3 < 0) {
                    targetToCnt3 = 0;
                }
                float currentPosLeft = this.isDraging ? x : getStepSelectedPostion(i);
                doAnim(currentPosLeft, targetToCnt3);
                onSelectListener onselectlistener2 = this.selectListener;
                if (onselectlistener2 != null) {
                    onselectlistener2.onSelect(targetToCnt3);
                }
                getParent().requestDisallowInterceptTouchEvent(false);
                return true;
            case 2:
                LogUtils.d(TAG, "SlideMoveAction move x: " + x + "; y: " + y + "; isDraging: " + this.isDraging);
                if (this.enableAnim) {
                    boolean handleMoving = false;
                    if (!this.isDraging && (handleMoving = isOnStepBar(x, y))) {
                        if (this.mTouchSlop < 0) {
                            this.mTouchSlop = Math.abs(ViewConfiguration.get(getContext()).getScaledTouchSlop());
                        }
                        if (this.mTouchSlop <= 0) {
                            this.mTouchSlop = 50;
                        }
                        if (Math.abs(this.mLastX - x) >= this.mTouchSlop) {
                            this.isDraging = true;
                            this.currentPositionX = this.mCurrStepRectF.left;
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    LogUtils.d(TAG, "SlideMoveAction move isDraging: " + this.isDraging + "; mTouchSlop: " + this.mTouchSlop + "; handle：" + handleMoving + "; dx: " + Math.abs(this.mLastX - x));
                    if (this.isDraging) {
                        this.currentPositionX = this.mCurrStepRectF.left;
                        this.mCurrStepRectF.left = x;
                        if (this.mCurrStepRectF.left < 0.0f) {
                            this.mCurrStepRectF.left = 0.0f;
                        } else {
                            float f = this.mCurrStepRectF.left;
                            int i3 = this.mStepContentWidth;
                            int i4 = this.mStepSelectedIconSize;
                            if (f > i3 - i4) {
                                this.mCurrStepRectF.left = i3 - i4;
                            }
                        }
                        RectF rectF = this.mCurrStepRectF;
                        rectF.right = rectF.left + this.mStepSelectedIconSize;
                        cancalAnim();
                        invalidate();
                    }
                }
                return true;
            default:
                return true;
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        resetSlideSize(w, h);
    }

    public boolean isEnableAnim() {
        return this.enableAnim;
    }

    public void setEnableAnim(boolean enableAnim) {
        this.enableAnim = enableAnim;
    }
}
