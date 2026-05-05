package com.ubtechinc.cadebot_demo.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;

/* JADX INFO: loaded from: classes6.dex */
public class RadioGroupEx extends RadioGroup {
    private static final String TAG = "RadioGroupEx";

    public RadioGroupEx(Context context) {
        super(context);
    }

    public RadioGroupEx(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int widthSize;
        int widthSize2 = View.MeasureSpec.getSize(widthMeasureSpec);
        int widthMode = View.MeasureSpec.getMode(widthMeasureSpec);
        int heightSize = View.MeasureSpec.getSize(heightMeasureSpec);
        int heightMode = View.MeasureSpec.getMode(heightMeasureSpec);
        measureChildren(widthMeasureSpec, heightMeasureSpec);
        int maxWidth = 0;
        int totalHeight = 0;
        int maxLineHeight = 0;
        int maxLineHeight2 = 0;
        int count = getChildCount();
        int i = 0;
        while (i < count) {
            View child = getChildAt(i);
            ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) child.getLayoutParams();
            int oldHeight = maxLineHeight2;
            int oldWidth = maxWidth;
            int measuredWidth = child.getMeasuredWidth();
            int heightSize2 = heightSize;
            int heightSize3 = params.leftMargin;
            int deltaX = measuredWidth + heightSize3 + params.rightMargin;
            if (maxLineHeight + deltaX + getPaddingLeft() + getPaddingRight() > widthSize2) {
                maxWidth = Math.max(maxLineHeight, oldWidth);
                totalHeight += oldHeight;
                int measuredHeight = child.getMeasuredHeight();
                widthSize = widthSize2;
                int widthSize3 = params.topMargin;
                int maxLineHeight3 = measuredHeight + widthSize3 + params.bottomMargin;
                Log.v(TAG, "maxHeight:" + totalHeight + "---maxWidth:" + maxWidth);
                maxLineHeight2 = maxLineHeight3;
                maxLineHeight = deltaX;
            } else {
                widthSize = widthSize2;
                maxLineHeight += deltaX;
                int deltaY = child.getMeasuredHeight() + params.topMargin + params.bottomMargin;
                maxLineHeight2 = Math.max(maxLineHeight2, deltaY);
            }
            int deltaY2 = count - 1;
            if (i == deltaY2) {
                totalHeight += maxLineHeight2;
                maxWidth = Math.max(maxLineHeight, oldWidth);
            }
            i++;
            heightSize = heightSize2;
            widthSize2 = widthSize;
        }
        int widthSize4 = widthSize2;
        int heightSize4 = heightSize;
        int widthSize5 = getPaddingLeft();
        setMeasuredDimension(widthMode == 1073741824 ? widthSize4 : maxWidth + widthSize5 + getPaddingRight(), heightMode == 1073741824 ? heightSize4 : totalHeight + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int num;
        int count = getChildCount();
        int preLeft = getPaddingLeft();
        int preTop = getPaddingTop();
        int maxHeight = 0;
        if (count == 0) {
            return;
        }
        int i = 0;
        while (i < count) {
            if (i >= getChildCount()) {
                i = getChildCount() - 1;
            }
            if (i <= 0) {
                i = 0;
            }
            View child = getChildAt(i);
            ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) child.getLayoutParams();
            preLeft += params.leftMargin + child.getMeasuredWidth() + params.rightMargin;
            i++;
        }
        if (count > 2) {
            num = ((r - l) - preLeft) / (count - 1);
        } else {
            int num2 = r - l;
            num = (num2 - preLeft) / count;
        }
        int preLeft2 = getPaddingLeft();
        int i2 = 0;
        while (i2 < count) {
            if (i2 >= getChildCount()) {
                i2 = getChildCount() - 1;
            }
            if (i2 <= 0) {
                i2 = 0;
            }
            View child2 = getChildAt(i2);
            ViewGroup.MarginLayoutParams params2 = (ViewGroup.MarginLayoutParams) child2.getLayoutParams();
            if (params2.leftMargin + preLeft2 + child2.getMeasuredWidth() + params2.rightMargin + getPaddingRight() > r - l) {
                preLeft2 = getPaddingLeft();
                preTop += maxHeight;
                maxHeight = getChildAt(i2).getMeasuredHeight() + params2.topMargin + params2.bottomMargin;
            } else {
                int maxHeight2 = child2.getMeasuredHeight();
                maxHeight = Math.max(maxHeight, maxHeight2 + params2.topMargin + params2.bottomMargin);
            }
            int left = params2.leftMargin + preLeft2;
            int top = params2.topMargin + preTop;
            int right = child2.getMeasuredWidth() + left;
            int bottom = child2.getMeasuredHeight() + top;
            child2.layout(left, top, right, bottom);
            preLeft2 += params2.leftMargin + child2.getMeasuredWidth() + params2.rightMargin + num;
            i2++;
        }
    }
}
