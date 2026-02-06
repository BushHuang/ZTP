package com.xh.module.taskrewardstu.widget.ptc.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.oneday.text.drawable.CursorDrawable;
import com.oneday.text.utils.PTCLogUtils;
import com.oneday.text.utils.SizeUtils;
import com.xh.module.taskrewardstu.widget.ptc.CustomInputSpanListener;
import com.xh.module.taskrewardstu.widget.ptc.CustomInputTextViewCallback;

public class MyTextInputSpan extends ReplacementSpan implements CustomInputSpanListener {
    public static final boolean DEBUG = false;
    private static final String TAG = MyTextInputSpan.class.getSimpleName();
    private boolean mCanClick;
    private float mComposingStartWidth;
    private float mContentWidth;
    private float mCursorContentWidth;
    private CursorDrawable mCursorDrawable;
    private int mCursorPosition;
    private boolean mIsFocus;
    private Paint mPaint;
    private ViewPager mParentViewPager;
    private int mTextAreaColor;
    private int mTouchSlop;
    private float mWidth;
    private RectF mBounds = new RectF();
    private int mComposingStartPosition = -1;
    private float mStrokeWidth = SizeUtils.INSTANCE.dp2px(2.0f);
    private float mScrollX = 0.0f;
    private float mTouchDown = -1.0f;
    private float mLastPoint = -1.0f;
    private StringBuilder mText = new StringBuilder();
    private int mLimitLength = -1;
    private int mIndex = -1;
    private int mContentType = 2;
    private int mKeyboardType = -1;
    private int inputMode = 0;

    public MyTextInputSpan(int i, int i2, float f) {
        if (f < 0.0f) {
            return;
        }
        this.mCursorDrawable = new CursorDrawable(i);
        this.mTextAreaColor = i2;
        this.mWidth = SizeUtils.INSTANCE.oddIntToUpperEven(f);
    }

    private void disallowViewPagerInterceptTouchEvent(ViewParent viewParent, boolean z) {
        if (this.mParentViewPager != null) {
            viewParent.requestDisallowInterceptTouchEvent(z);
            return;
        }
        if (viewParent != null) {
            if (!(viewParent instanceof ViewPager)) {
                disallowViewPagerInterceptTouchEvent(viewParent.getParent(), z);
            } else {
                this.mParentViewPager = (ViewPager) viewParent;
                viewParent.requestDisallowInterceptTouchEvent(z);
            }
        }
    }

    private float getMeasureTextWidth(CharSequence charSequence) {
        return getMeasureTextWidth(charSequence, 0, charSequence.length());
    }

    private float getMeasureTextWidth(CharSequence charSequence, int i, int i2) {
        Paint paint;
        if (!TextUtils.isEmpty(charSequence) && (paint = this.mPaint) != null) {
            try {
                return paint.measureText(charSequence, i, i2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0.0f;
    }

    private void measureContentWidth() {
        measureCursorContentWidth();
        StringBuilder sb = this.mText;
        this.mContentWidth = this.mCursorContentWidth + getMeasureTextWidth(sb, this.mCursorPosition, sb.length());
        if (this.mComposingStartPosition > this.mCursorPosition) {
            PTCLogUtils.eTag(TAG, "mComposingStartPosition = [" + this.mComposingStartPosition + "], mCursorPosition = [" + this.mCursorPosition + "]");
            this.mComposingStartPosition = -1;
        }
    }

    private void measureCursorContentWidth() {
        this.mCursorContentWidth = getMeasureTextWidth(this.mText, 0, this.mCursorPosition);
    }

    private void resetComposing() {
        this.mComposingStartPosition = -1;
        this.mComposingStartWidth = 0.0f;
    }

    private void selectChar(float f) {
        if (this.mPaint == null || this.mText.length() <= 0) {
            return;
        }
        int i = 1;
        while (i < this.mText.length() && getMeasureTextWidth(this.mText, 0, i) <= f) {
            i++;
        }
        this.mCursorPosition = i;
    }

    private void updateScrollCursor() {
        this.mCursorDrawable.setLongShow(true);
        float f = this.mCursorContentWidth;
        measureContentWidth();
        updateScrollX(this.mCursorContentWidth - f);
    }

    private void updateScrollCursorByContent() {
        this.mCursorDrawable.setLongShow(true);
        float f = this.mContentWidth;
        measureContentWidth();
        updateScrollX(this.mContentWidth - f);
    }

    private void updateScrollX(float f) {
        float f2 = this.mCursorContentWidth;
        float f3 = this.mWidth;
        if (f2 <= f3) {
            this.mScrollX = 0.0f;
        } else if (f2 >= this.mContentWidth) {
            this.mScrollX = f2 - f3;
        } else {
            this.mScrollX += f;
        }
    }

    @Override
    public boolean commitText(TextView textView, String str) {
        if (this.inputMode == 0) {
            setText(str);
            this.mCursorPosition = this.mComposingStartPosition + str.length();
            resetComposing();
        } else {
            this.mText.insert(this.mCursorPosition, str);
            this.mCursorPosition += str.length();
        }
        if (this.mPaint == null) {
            return true;
        }
        measureContentWidth();
        updateScrollX(getMeasureTextWidth(str));
        return true;
    }

    @Override
    public boolean containIn(float f, float f2) {
        return this.mBounds.contains(f, f2);
    }

    @Override
    public void delChar() {
        int offsetBefore = TextUtils.getOffsetBefore(this.mText, this.mCursorPosition);
        if (offsetBefore < 0 || offsetBefore >= this.mText.length()) {
            return;
        }
        this.mText.delete(offsetBefore, this.mCursorPosition);
        this.mCursorPosition = offsetBefore;
        updateScrollCursorByContent();
    }

    @Override
    public void dpadLeft() {
        int offsetBefore = TextUtils.getOffsetBefore(this.mText, this.mCursorPosition);
        if (offsetBefore < 0 || offsetBefore >= this.mText.length()) {
            return;
        }
        this.mCursorPosition = offsetBefore;
        updateScrollCursor();
    }

    @Override
    public void dpadRight() {
        int offsetAfter = TextUtils.getOffsetAfter(this.mText, this.mCursorPosition);
        if (offsetAfter < 0 || offsetAfter > this.mText.length()) {
            return;
        }
        this.mCursorPosition = offsetAfter;
        updateScrollCursor();
    }

    @Override
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        if (this.mPaint == null) {
            Paint paint2 = new Paint(paint);
            this.mPaint = paint2;
            paint2.setAntiAlias(true);
            measureContentWidth();
        }
        paint.setColor(this.mTextAreaColor);
        paint.setStrokeWidth(this.mStrokeWidth);
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        this.mBounds.set(f, fontMetricsInt.top + i4, this.mWidth + f, fontMetricsInt.bottom + i4);
        canvas.save();
        canvas.clipRect(this.mBounds);
        canvas.drawLine(this.mBounds.left, this.mBounds.bottom, this.mBounds.right, this.mBounds.bottom, paint);
        canvas.translate(f - this.mScrollX, 0.0f);
        canvas.drawText(this.mText.toString(), 0.0f, i4, paint);
        if (this.mIsFocus) {
            float strokeWidthOffset = this.mCursorDrawable.getStrokeWidthOffset();
            float f2 = this.mCursorContentWidth;
            if (f2 != 0.0f) {
                strokeWidthOffset = f2 - strokeWidthOffset;
            }
            canvas.translate(strokeWidthOffset, i3);
            this.mCursorDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public void finishComposingText() {
        resetComposing();
    }

    @Override
    public void forwardDelChar() {
        int offsetAfter = TextUtils.getOffsetAfter(this.mText, this.mCursorPosition);
        if (offsetAfter <= this.mText.length()) {
            this.mText.delete(this.mCursorPosition, offsetAfter);
            measureContentWidth();
        }
    }

    public int getContentType() {
        return this.mContentType;
    }

    public int getIndex() {
        return this.mIndex;
    }

    public int getKeyboardType() {
        return this.mKeyboardType;
    }

    @Override
    public int getLimitLength() {
        return this.mLimitLength;
    }

    @Override
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = paint.getFontMetricsInt().ascent;
            fontMetricsInt.descent = paint.getFontMetricsInt().descent;
            fontMetricsInt.top = paint.getFontMetricsInt().top;
            fontMetricsInt.bottom = paint.getFontMetricsInt().bottom;
        }
        return (int) this.mWidth;
    }

    @Override
    public String getText() {
        return this.mText.toString();
    }

    @Override
    public void initFocus(TextView textView, boolean z, float f) {
        if (this.mCursorDrawable.getCallback() == null) {
            this.mCursorDrawable.setCallback(textView);
            this.mTouchSlop = ViewConfiguration.get(textView.getContext()).getScaledTouchSlop();
        }
        this.mIsFocus = z;
        this.mCursorDrawable.setStatus(z);
        this.mCursorPosition = this.mText.length();
        measureCursorContentWidth();
    }

    @Override
    public boolean getMIsCanClick() {
        return this.mCanClick;
    }

    @Override
    public void onClick(TextView textView, float f, float f2) {
        if (textView instanceof CustomInputTextViewCallback) {
            ((CustomInputTextViewCallback) textView).updateFocus(this, f, f2);
        }
    }

    @Override
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.mCursorDrawable.getCallback() == null) {
                this.mCursorDrawable.setCallback(textView);
                this.mTouchSlop = ViewConfiguration.get(textView.getContext()).getScaledTouchSlop();
            }
            this.mTouchDown = motionEvent.getX();
            this.mLastPoint = motionEvent.getX();
            return true;
        }
        if (action == 1) {
            boolean z = Math.abs(motionEvent.getX() - this.mTouchDown) >= ((float) this.mTouchSlop);
            this.mTouchDown = -1.0f;
            this.mLastPoint = -1.0f;
            return z;
        }
        if (action != 2) {
            return true;
        }
        if (TextUtils.isEmpty(this.mText) || this.mContentWidth < this.mWidth) {
            return false;
        }
        float x = motionEvent.getX();
        float f = this.mLastPoint;
        float f2 = x - f;
        if (f < 0.0f || Math.abs(f2) <= 4.0f) {
            return false;
        }
        if (f2 > 0.0f) {
            if (this.mScrollX <= 0.0f) {
                this.mScrollX = 0.0f;
                return true;
            }
        } else {
            if (f2 >= 0.0f) {
                return true;
            }
            float f3 = this.mContentWidth - this.mWidth;
            if (f3 == 0.0f) {
                return false;
            }
            if (f3 > 0.0f && this.mScrollX >= f3) {
                this.mScrollX = f3;
                return true;
            }
        }
        disallowViewPagerInterceptTouchEvent(textView.getParent(), true);
        this.mScrollX -= f2;
        this.mLastPoint = motionEvent.getX();
        return true;
    }

    public void setCanClick(boolean z) {
        this.mCanClick = z;
    }

    @Override
    public synchronized boolean setComposingText(TextView textView, String str) {
        return true;
    }

    public void setContentType(int i) {
        this.mContentType = i;
    }

    @Override
    public void setFocus(boolean z, float f) {
        resetComposing();
        this.mIsFocus = z;
        this.mCursorDrawable.setStatus(z);
        if (this.mIsFocus) {
            selectChar((f - this.mBounds.left) + this.mScrollX);
            measureCursorContentWidth();
        }
    }

    public void setIndex(int i) {
        this.mIndex = i;
    }

    public void setInputMode(int i) {
        this.inputMode = i;
    }

    public void setKeyboardType(int i) {
        this.mKeyboardType = i;
    }

    public void setLimitLength(int i) {
        this.mLimitLength = i;
    }

    public void setText(String str) {
        StringBuilder sb = this.mText;
        sb.delete(0, sb.length());
        this.mText.append(str);
    }

    public void setTextAreaColor(int i) {
        this.mTextAreaColor = i;
    }
}
