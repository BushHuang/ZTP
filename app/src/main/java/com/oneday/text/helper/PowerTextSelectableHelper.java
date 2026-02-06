package com.oneday.text.helper;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.style.BackgroundColorSpan;
import android.text.style.CharacterStyle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.oneday.text.utils.SizeUtils;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 @2\u00020\u0001:\u0005?@ABCB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010%\u001a\u00020&J\u0016\u0010'\u001a\b\u0018\u00010\fR\u00020\u00002\u0006\u0010(\u001a\u00020\u0006H\u0002J&\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\tJ\u001e\u0010.\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\tJ\u0006\u0010/\u001a\u00020&J\b\u00100\u001a\u00020&H\u0003J\u0018\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\tH\u0002J\u0006\u00105\u001a\u00020\u0006J\u0010\u00106\u001a\u00020&2\u0006\u00107\u001a\u00020\tH\u0002J\u0006\u00108\u001a\u00020&J\u0018\u00109\u001a\u00020&2\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\tH\u0002J\u0016\u0010<\u001a\u00020&2\f\u0010=\u001a\b\u0018\u00010\fR\u00020\u0000H\u0002J\u0018\u0010>\u001a\u00020&2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\tH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0018\u00010\fR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00060\u0014R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0018\u00010\fR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010!\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006D"}, d2 = {"Lcom/oneday/text/helper/PowerTextSelectableHelper;", "", "builder", "Lcom/oneday/text/helper/PowerTextSelectableHelper$Builder;", "(Lcom/oneday/text/helper/PowerTextSelectableHelper$Builder;)V", "isHide", "", "isHideWhenScroll", "mCursorHandleColor", "", "mCursorHandleSize", "mEndHandle", "Lcom/oneday/text/helper/PowerTextSelectableHelper$CursorHandle;", "mIsConsumeClickListener", "mOnPreDrawListener", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "mOnScrollChangedListener", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "mOperateOffsetY", "mOperateWindow", "Lcom/oneday/text/helper/PowerTextSelectableHelper$OperateWindow;", "mSelectedColor", "mShowSelectViewRunnable", "Ljava/lang/Runnable;", "mSpan", "Landroid/text/style/CharacterStyle;", "mSpannable", "Landroid/text/Spannable;", "mStartHandle", "mTextView", "Landroid/widget/TextView;", "mTouchX", "mTouchY", "selectionInfo", "Lcom/oneday/text/helper/PowerTextSelectableHelper$SelectionInfo;", "getSelectionInfo", "()Lcom/oneday/text/helper/PowerTextSelectableHelper$SelectionInfo;", "destroy", "", "getCursorHandle", "isLeft", "getHysteresisOffset", "textView", "x", "y", "previousOffset", "getPreciseOffset", "hideSelectView", "initTextView", "isEndOfLineOffset", "layout", "Landroid/text/Layout;", "offset", "isOperateShown", "postShowSelectView", "duration", "resetSelectionInfo", "selectText", "startPos", "endPos", "showCursorHandle", "cursorHandle", "showSelectView", "Builder", "Companion", "CursorHandle", "OperateWindow", "SelectionInfo", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class PowerTextSelectableHelper {
    private static final int DEFAULT_SELECTION_LENGTH = 1;
    private static final int DEFAULT_SHOW_DURATION = 100;
    private boolean isHide;
    private boolean isHideWhenScroll;
    private final int mCursorHandleColor;
    private final int mCursorHandleSize;
    private CursorHandle mEndHandle;
    private final boolean mIsConsumeClickListener;
    private ViewTreeObserver.OnPreDrawListener mOnPreDrawListener;
    private ViewTreeObserver.OnScrollChangedListener mOnScrollChangedListener;
    private final int mOperateOffsetY;
    private final OperateWindow mOperateWindow;
    private final int mSelectedColor;
    private final Runnable mShowSelectViewRunnable;
    private CharacterStyle mSpan;
    private Spannable mSpannable;
    private CursorHandle mStartHandle;
    private final TextView mTextView;
    private int mTouchX;
    private int mTouchY;
    private final SelectionInfo selectionInfo;
    private static final String TAG = PowerTextSelectableHelper.class.getSimpleName();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010#\u001a\u00020$J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0014J\u0010\u0010'\u001a\u00020\u00002\b\b\u0001\u0010(\u001a\u00020\bJ\u000e\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u000eJ\u000e\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u000eJ\u0010\u0010-\u001a\u00020\u00002\b\b\u0001\u0010.\u001a\u00020\bR\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b\u001d\u0010\u0012R\u001e\u0010\u001e\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006/"}, d2 = {"Lcom/oneday/text/helper/PowerTextSelectableHelper$Builder;", "", "mTextView", "Landroid/widget/TextView;", "mOperateContentView", "Landroid/view/View;", "(Landroid/widget/TextView;Landroid/view/View;)V", "mCursorHandleColor", "", "getMCursorHandleColor", "()I", "setMCursorHandleColor", "(I)V", "mCursorHandleSizeInDp", "", "getMCursorHandleSizeInDp", "()F", "setMCursorHandleSizeInDp", "(F)V", "mIsConsumeClickListener", "", "getMIsConsumeClickListener", "()Z", "setMIsConsumeClickListener", "(Z)V", "getMOperateContentView", "()Landroid/view/View;", "mOperateOffsetYInDp", "getMOperateOffsetYInDp", "setMOperateOffsetYInDp", "mSelectedColor", "getMSelectedColor", "setMSelectedColor", "getMTextView", "()Landroid/widget/TextView;", "build", "Lcom/oneday/text/helper/PowerTextSelectableHelper;", "setConsumeClickListener", "consumeClickListener", "setCursorHandleColor", "cursorHandleColor", "setCursorHandleSizeInDp", "cursorHandleSizeInDp", "setOperateOffsetYInDp", "operateOffsetYInDp", "setSelectedColor", "selectedBgColor", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
    public static final class Builder {
        private int mCursorHandleColor;
        private float mCursorHandleSizeInDp;
        private boolean mIsConsumeClickListener;
        private final View mOperateContentView;
        private float mOperateOffsetYInDp;
        private int mSelectedColor;
        private final TextView mTextView;

        public Builder(TextView textView, View view) {
            Intrinsics.checkParameterIsNotNull(textView, "mTextView");
            Intrinsics.checkParameterIsNotNull(view, "mOperateContentView");
            this.mTextView = textView;
            this.mOperateContentView = view;
            this.mCursorHandleColor = -15500842;
            this.mCursorHandleSizeInDp = 24.0f;
            this.mSelectedColor = -5250572;
            this.mOperateOffsetYInDp = -8.0f;
        }

        public final PowerTextSelectableHelper build() {
            return new PowerTextSelectableHelper(this, null);
        }

        public final int getMCursorHandleColor() {
            return this.mCursorHandleColor;
        }

        public final float getMCursorHandleSizeInDp() {
            return this.mCursorHandleSizeInDp;
        }

        public final boolean getMIsConsumeClickListener() {
            return this.mIsConsumeClickListener;
        }

        public final View getMOperateContentView() {
            return this.mOperateContentView;
        }

        public final float getMOperateOffsetYInDp() {
            return this.mOperateOffsetYInDp;
        }

        public final int getMSelectedColor() {
            return this.mSelectedColor;
        }

        public final TextView getMTextView() {
            return this.mTextView;
        }

        public final Builder setConsumeClickListener(boolean consumeClickListener) {
            this.mIsConsumeClickListener = consumeClickListener;
            return this;
        }

        public final Builder setCursorHandleColor(int cursorHandleColor) {
            this.mCursorHandleColor = cursorHandleColor;
            return this;
        }

        public final Builder setCursorHandleSizeInDp(float cursorHandleSizeInDp) {
            this.mCursorHandleSizeInDp = cursorHandleSizeInDp;
            return this;
        }

        public final void setMCursorHandleColor(int i) {
            this.mCursorHandleColor = i;
        }

        public final void setMCursorHandleSizeInDp(float f) {
            this.mCursorHandleSizeInDp = f;
        }

        public final void setMIsConsumeClickListener(boolean z) {
            this.mIsConsumeClickListener = z;
        }

        public final void setMOperateOffsetYInDp(float f) {
            this.mOperateOffsetYInDp = f;
        }

        public final void setMSelectedColor(int i) {
            this.mSelectedColor = i;
        }

        public final Builder setOperateOffsetYInDp(float operateOffsetYInDp) {
            this.mOperateOffsetYInDp = operateOffsetYInDp;
            return this;
        }

        public final Builder setSelectedColor(int selectedBgColor) {
            this.mSelectedColor = selectedBgColor;
            return this;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u0006\u0010\u001e\u001a\u00020\u001dJ\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0014J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$H\u0017J\u0016\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006J\u0016\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0006J\b\u0010+\u001a\u00020\u001dH\u0002R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/oneday/text/helper/PowerTextSelectableHelper$CursorHandle;", "Landroid/view/View;", "isLeft", "", "(Lcom/oneday/text/helper/PowerTextSelectableHelper;Z)V", "extraX", "", "getExtraX", "()I", "extraY", "getExtraY", "()Z", "setLeft", "(Z)V", "mAdjustX", "mAdjustY", "mBeforeDragEnd", "mBeforeDragStart", "mCircleRadius", "mCursorWindow", "Landroid/widget/PopupWindow;", "mHeight", "mPadding", "mPaint", "Landroid/graphics/Paint;", "mTempCoors", "", "mWidth", "changeDirection", "", "dismiss", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "show", "x", "y", "update", "rawX", "rawY", "updateCursorHandle", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
    private final class CursorHandle extends View {
        private HashMap _$_findViewCache;
        private boolean isLeft;
        private int mAdjustX;
        private int mAdjustY;
        private int mBeforeDragEnd;
        private int mBeforeDragStart;
        private final int mCircleRadius;
        private final PopupWindow mCursorWindow;
        private final int mHeight;
        private final int mPadding;
        private final Paint mPaint;
        private final int[] mTempCoors;
        private final int mWidth;

        public CursorHandle(boolean z) {
            super(PowerTextSelectableHelper.this.mTextView.getContext());
            this.isLeft = z;
            this.mPaint = new Paint(1);
            int i = PowerTextSelectableHelper.this.mCursorHandleSize / 2;
            this.mCircleRadius = i;
            this.mWidth = i * 2;
            this.mHeight = i * 2;
            this.mPadding = 25;
            this.mPaint.setColor(PowerTextSelectableHelper.this.mCursorHandleColor);
            PopupWindow popupWindow = new PopupWindow(this);
            this.mCursorWindow = popupWindow;
            popupWindow.setClippingEnabled(false);
            this.mCursorWindow.setWidth(this.mWidth + (this.mPadding * 2));
            this.mCursorWindow.setHeight(this.mHeight + (this.mPadding / 2));
            invalidate();
            this.mTempCoors = new int[2];
        }

        private final void changeDirection() {
            this.isLeft = !this.isLeft;
            invalidate();
        }

        private final void updateCursorHandle() {
            int mEnd;
            int i;
            PowerTextSelectableHelper.this.mTextView.getLocationInWindow(this.mTempCoors);
            Layout layout = PowerTextSelectableHelper.this.mTextView.getLayout();
            if (this.isLeft) {
                mEnd = PowerTextSelectableHelper.this.getSelectionInfo().getMStart();
                i = this.mWidth;
            } else {
                mEnd = PowerTextSelectableHelper.this.getSelectionInfo().getMEnd();
                i = 0;
            }
            this.mCursorWindow.update(((((int) layout.getPrimaryHorizontal(mEnd)) - i) + getExtraX()) - PowerTextSelectableHelper.this.mTextView.getScrollX(), (layout.getLineBottom(layout.getLineForOffset(mEnd)) + getExtraY()) - PowerTextSelectableHelper.this.mTextView.getScrollY(), -1, -1);
        }

        public void _$_clearFindViewByIdCache() {
            HashMap map = this._$_findViewCache;
            if (map != null) {
                map.clear();
            }
        }

        public View _$_findCachedViewById(int i) {
            if (this._$_findViewCache == null) {
                this._$_findViewCache = new HashMap();
            }
            View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
            if (view != null) {
                return view;
            }
            View viewFindViewById = findViewById(i);
            this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
            return viewFindViewById;
        }

        public final void dismiss() {
            this.mCursorWindow.dismiss();
        }

        public final int getExtraX() {
            return (this.mTempCoors[0] - this.mPadding) + PowerTextSelectableHelper.this.mTextView.getPaddingLeft();
        }

        public final int getExtraY() {
            return this.mTempCoors[1] + PowerTextSelectableHelper.this.mTextView.getPaddingTop();
        }

        public final boolean getIsLeft() {
            return this.isLeft;
        }

        @Override
        protected void onDraw(Canvas canvas) {
            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
            int i = this.mCircleRadius;
            canvas.drawCircle(i + this.mPadding, i, i, this.mPaint);
            if (this.isLeft) {
                int i2 = this.mCircleRadius;
                int i3 = this.mPadding;
                canvas.drawRect(i2 + i3, 0.0f, (i2 * 2) + i3, i2, this.mPaint);
            } else {
                int i4 = this.mPadding;
                int i5 = this.mCircleRadius;
                canvas.drawRect(i4, 0.0f, i5 + i4, i5, this.mPaint);
            }
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            int action = event.getAction();
            if (action == 0) {
                this.mBeforeDragStart = PowerTextSelectableHelper.this.getSelectionInfo().getMStart();
                this.mBeforeDragEnd = PowerTextSelectableHelper.this.getSelectionInfo().getMEnd();
                this.mAdjustX = (int) event.getX();
                this.mAdjustY = (int) event.getY();
            } else if (action == 1) {
                PowerTextSelectableHelper.this.mOperateWindow.show();
            } else if (action == 2) {
                PowerTextSelectableHelper.this.mOperateWindow.dismiss();
                update((((int) event.getRawX()) + this.mAdjustX) - this.mWidth, (((int) event.getRawY()) + this.mAdjustY) - this.mHeight);
            } else if (action == 3) {
            }
            return true;
        }

        public final void setLeft(boolean z) {
            this.isLeft = z;
        }

        public final void show(int x, int y) {
            PowerTextSelectableHelper.this.mTextView.getLocationInWindow(this.mTempCoors);
            int extraX = ((x - (this.isLeft ? this.mWidth : 0)) + getExtraX()) - PowerTextSelectableHelper.this.mTextView.getScrollX();
            int extraY = (y + getExtraY()) - PowerTextSelectableHelper.this.mTextView.getScrollY();
            int[] iArr = this.mTempCoors;
            if (extraX < iArr[0] || extraY < iArr[1]) {
                return;
            }
            this.mCursorWindow.showAtLocation(PowerTextSelectableHelper.this.mTextView, 0, extraX, extraY);
        }

        public final void update(int rawX, int rawY) {
            PowerTextSelectableHelper.this.mTextView.getLocationInWindow(this.mTempCoors);
            int mStart = this.isLeft ? PowerTextSelectableHelper.this.getSelectionInfo().getMStart() : PowerTextSelectableHelper.this.getSelectionInfo().getMEnd();
            int i = rawY - this.mTempCoors[1];
            PowerTextSelectableHelper powerTextSelectableHelper = PowerTextSelectableHelper.this;
            int hysteresisOffset = powerTextSelectableHelper.getHysteresisOffset(powerTextSelectableHelper.mTextView, rawX + PowerTextSelectableHelper.this.mTextView.getScrollX(), i + PowerTextSelectableHelper.this.mTextView.getScrollY(), mStart);
            if (hysteresisOffset != mStart) {
                PowerTextSelectableHelper.this.resetSelectionInfo();
                if (!this.isLeft) {
                    int i2 = this.mBeforeDragStart;
                    if (hysteresisOffset < i2) {
                        CursorHandle cursorHandle = PowerTextSelectableHelper.this.getCursorHandle(true);
                        if (cursorHandle != null) {
                            cursorHandle.changeDirection();
                        }
                        changeDirection();
                        int i3 = this.mBeforeDragStart;
                        this.mBeforeDragEnd = i3;
                        PowerTextSelectableHelper.this.selectText(hysteresisOffset, i3);
                        if (cursorHandle != null) {
                            cursorHandle.updateCursorHandle();
                        }
                    } else {
                        PowerTextSelectableHelper.this.selectText(i2, hysteresisOffset);
                    }
                } else if (hysteresisOffset > this.mBeforeDragEnd) {
                    CursorHandle cursorHandle2 = PowerTextSelectableHelper.this.getCursorHandle(false);
                    changeDirection();
                    if (cursorHandle2 != null) {
                        cursorHandle2.changeDirection();
                    }
                    int i4 = this.mBeforeDragEnd;
                    this.mBeforeDragStart = i4;
                    PowerTextSelectableHelper.this.selectText(i4, hysteresisOffset);
                    if (cursorHandle2 != null) {
                        cursorHandle2.updateCursorHandle();
                    }
                } else {
                    PowerTextSelectableHelper.this.selectText(hysteresisOffset, -1);
                }
                updateCursorHandle();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rR\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/oneday/text/helper/PowerTextSelectableHelper$OperateWindow;", "", "contentView", "Landroid/view/View;", "(Lcom/oneday/text/helper/PowerTextSelectableHelper;Landroid/view/View;)V", "isShowing", "", "()Z", "mTempCoors", "", "mWindow", "Landroid/widget/PopupWindow;", "dismiss", "", "show", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
    private final class OperateWindow {
        private final int[] mTempCoors;
        private final PopupWindow mWindow;
        final PowerTextSelectableHelper this$0;

        public OperateWindow(PowerTextSelectableHelper powerTextSelectableHelper, View view) {
            Intrinsics.checkParameterIsNotNull(view, "contentView");
            this.this$0 = powerTextSelectableHelper;
            this.mTempCoors = new int[2];
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            PopupWindow popupWindow = new PopupWindow(view, view.getMeasuredWidth(), view.getMeasuredHeight());
            this.mWindow = popupWindow;
            popupWindow.setClippingEnabled(false);
        }

        public final void dismiss() {
            this.mWindow.dismiss();
        }

        public final boolean isShowing() {
            return this.mWindow.isShowing();
        }

        public final void show() {
            this.this$0.mTextView.getLocationInWindow(this.mTempCoors);
            int width = this.mWindow.getWidth();
            int height = this.mWindow.getHeight();
            Layout layout = this.this$0.mTextView.getLayout();
            int primaryHorizontal = (((int) layout.getPrimaryHorizontal(this.this$0.getSelectionInfo().getMStart())) + this.mTempCoors[0]) - this.this$0.mTextView.getScrollX();
            int lineTop = (((layout.getLineTop(layout.getLineForOffset(this.this$0.getSelectionInfo().getMStart())) + this.mTempCoors[1]) - height) + this.this$0.mOperateOffsetY) - this.this$0.mTextView.getScrollY();
            if (primaryHorizontal + width > SizeUtils.INSTANCE.getScreenWidth()) {
                primaryHorizontal = (SizeUtils.INSTANCE.getScreenWidth() - width) - 16;
            }
            if (Build.VERSION.SDK_INT >= 21) {
                this.mWindow.setElevation(8.0f);
            }
            this.mWindow.showAtLocation(this.this$0.mTextView, 0, primaryHorizontal, lineTop);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/oneday/text/helper/PowerTextSelectableHelper$SelectionInfo;", "Ljava/io/Serializable;", "()V", "mEnd", "", "getMEnd", "()I", "setMEnd", "(I)V", "mSelectionContent", "", "getMSelectionContent", "()Ljava/lang/CharSequence;", "setMSelectionContent", "(Ljava/lang/CharSequence;)V", "mStart", "getMStart", "setMStart", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
    public static final class SelectionInfo implements Serializable {
        private int mEnd;
        private CharSequence mSelectionContent;
        private int mStart;

        public final int getMEnd() {
            return this.mEnd;
        }

        public final CharSequence getMSelectionContent() {
            return this.mSelectionContent;
        }

        public final int getMStart() {
            return this.mStart;
        }

        public final void setMEnd(int i) {
            this.mEnd = i;
        }

        public final void setMSelectionContent(CharSequence charSequence) {
            this.mSelectionContent = charSequence;
        }

        public final void setMStart(int i) {
            this.mStart = i;
        }
    }

    private PowerTextSelectableHelper(Builder builder) {
        this.selectionInfo = new SelectionInfo();
        this.isHide = true;
        this.mTextView = builder.getMTextView();
        this.mOperateWindow = new OperateWindow(this, builder.getMOperateContentView());
        this.mSelectedColor = builder.getMSelectedColor();
        this.mCursorHandleColor = builder.getMCursorHandleColor();
        this.mCursorHandleSize = (int) SizeUtils.INSTANCE.dp2px(builder.getMCursorHandleSizeInDp());
        this.mOperateOffsetY = (int) SizeUtils.INSTANCE.dp2px(builder.getMOperateOffsetYInDp());
        this.mIsConsumeClickListener = builder.getMIsConsumeClickListener();
        initTextView();
        this.mShowSelectViewRunnable = new Runnable() {
            @Override
            public final void run() {
                if (this.this$0.isHide) {
                    return;
                }
                this.this$0.mOperateWindow.show();
                if (this.this$0.mStartHandle != null) {
                    PowerTextSelectableHelper powerTextSelectableHelper = this.this$0;
                    powerTextSelectableHelper.showCursorHandle(powerTextSelectableHelper.mStartHandle);
                }
                if (this.this$0.mEndHandle != null) {
                    PowerTextSelectableHelper powerTextSelectableHelper2 = this.this$0;
                    powerTextSelectableHelper2.showCursorHandle(powerTextSelectableHelper2.mEndHandle);
                }
            }
        };
    }

    public PowerTextSelectableHelper(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    private final CursorHandle getCursorHandle(boolean isLeft) {
        CursorHandle cursorHandle = this.mStartHandle;
        return (cursorHandle == null || cursorHandle.getIsLeft() != isLeft) ? this.mEndHandle : this.mStartHandle;
    }

    private final void initTextView() {
        TextView textView = this.mTextView;
        textView.setText(textView.getText(), TextView.BufferType.SPANNABLE);
        this.mTextView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                PowerTextSelectableHelper powerTextSelectableHelper = PowerTextSelectableHelper.this;
                powerTextSelectableHelper.showSelectView(powerTextSelectableHelper.mTouchX, PowerTextSelectableHelper.this.mTouchY);
                PowerTextSelectableHelper.this.mTextView.setFocusable(true);
                PowerTextSelectableHelper.this.mTextView.setFocusableInTouchMode(true);
                PowerTextSelectableHelper.this.mTextView.requestFocus();
                PowerTextSelectableHelper.this.mTextView.requestFocusFromTouch();
                return true;
            }
        });
        this.mTextView.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                Intrinsics.checkParameterIsNotNull(motionEvent, "event");
                if (view instanceof TextView) {
                    TextView textView2 = (TextView) view;
                    PowerTextSelectableHelper.this.mTouchX = (int) motionEvent.getX();
                    PowerTextSelectableHelper.this.mTouchY = (int) motionEvent.getY();
                    PowerTextSelectableHelper.this.mTouchX -= textView2.getTotalPaddingLeft();
                    PowerTextSelectableHelper.this.mTouchY -= textView2.getTotalPaddingTop();
                    PowerTextSelectableHelper.this.mTouchX += textView2.getScrollX();
                    PowerTextSelectableHelper.this.mTouchY += textView2.getScrollY();
                }
                return false;
            }
        });
        if (this.mIsConsumeClickListener) {
            this.mTextView.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    PowerTextSelectableHelper.this.hideSelectView();
                }
            });
        }
        this.mTextView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() {
            @Override
            public void onViewAttachedToWindow(View v) {
                Intrinsics.checkParameterIsNotNull(v, "v");
            }

            @Override
            public void onViewDetachedFromWindow(View v) {
                Intrinsics.checkParameterIsNotNull(v, "v");
                PowerTextSelectableHelper.this.destroy();
            }
        });
        this.mOnPreDrawListener = new ViewTreeObserver.OnPreDrawListener() {
            @Override
            public final boolean onPreDraw() {
                if (!PowerTextSelectableHelper.this.isHideWhenScroll) {
                    return true;
                }
                PowerTextSelectableHelper.this.isHideWhenScroll = false;
                PowerTextSelectableHelper.this.postShowSelectView(100);
                return true;
            }
        };
        this.mTextView.getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        this.mOnScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() {
            @Override
            public final void onScrollChanged() {
                if (PowerTextSelectableHelper.this.isHideWhenScroll || PowerTextSelectableHelper.this.isHide) {
                    return;
                }
                PowerTextSelectableHelper.this.isHideWhenScroll = true;
                PowerTextSelectableHelper.this.mOperateWindow.dismiss();
                CursorHandle cursorHandle = PowerTextSelectableHelper.this.mStartHandle;
                if (cursorHandle != null) {
                    cursorHandle.dismiss();
                }
                CursorHandle cursorHandle2 = PowerTextSelectableHelper.this.mEndHandle;
                if (cursorHandle2 != null) {
                    cursorHandle2.dismiss();
                }
            }
        };
        this.mTextView.getViewTreeObserver().addOnScrollChangedListener(this.mOnScrollChangedListener);
    }

    private final boolean isEndOfLineOffset(Layout layout, int offset) {
        return offset > 0 && layout.getLineForOffset(offset) == layout.getLineForOffset(offset - 1) + 1;
    }

    private final void postShowSelectView(int duration) {
        this.mTextView.removeCallbacks(this.mShowSelectViewRunnable);
        if (duration <= 0) {
            this.mShowSelectViewRunnable.run();
        } else {
            this.mTextView.postDelayed(this.mShowSelectViewRunnable, duration);
        }
    }

    private final void selectText(int startPos, int endPos) {
        if (startPos != -1) {
            this.selectionInfo.setMStart(startPos);
        }
        if (endPos != -1) {
            this.selectionInfo.setMEnd(endPos);
        }
        if (this.selectionInfo.getMStart() > this.selectionInfo.getMEnd()) {
            int mStart = this.selectionInfo.getMStart();
            SelectionInfo selectionInfo = this.selectionInfo;
            selectionInfo.setMStart(selectionInfo.getMEnd());
            this.selectionInfo.setMEnd(mStart);
        }
        if (this.mSpannable != null) {
            if (this.mSpan == null) {
                this.mSpan = new BackgroundColorSpan(this.mSelectedColor);
            }
            try {
                SelectionInfo selectionInfo2 = this.selectionInfo;
                Spannable spannable = this.mSpannable;
                selectionInfo2.setMSelectionContent(spannable != null ? spannable.subSequence(this.selectionInfo.getMStart(), this.selectionInfo.getMEnd()) : null);
                Spannable spannable2 = this.mSpannable;
                if (spannable2 != null) {
                    spannable2.setSpan(this.mSpan, this.selectionInfo.getMStart(), this.selectionInfo.getMEnd(), 17);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private final void showCursorHandle(CursorHandle cursorHandle) {
        if (cursorHandle != null) {
            int mStart = cursorHandle.getIsLeft() ? this.selectionInfo.getMStart() : this.selectionInfo.getMEnd();
            Layout layout = this.mTextView.getLayout();
            if (layout != null) {
                cursorHandle.show((int) layout.getPrimaryHorizontal(mStart), layout.getLineBottom(layout.getLineForOffset(mStart)));
            }
        }
    }

    private final void showSelectView(int x, int y) {
        hideSelectView();
        this.isHide = false;
        if (this.mStartHandle == null) {
            this.mStartHandle = new CursorHandle(true);
        }
        if (this.mEndHandle == null) {
            this.mEndHandle = new CursorHandle(false);
        }
        int preciseOffset = getPreciseOffset(this.mTextView, x, y);
        int i = preciseOffset + 1;
        if (this.mTextView.getText() instanceof Spannable) {
            CharSequence text = this.mTextView.getText();
            if (text == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.text.Spannable");
            }
            this.mSpannable = (Spannable) text;
        }
        if (this.mSpannable == null || preciseOffset >= this.mTextView.getText().length()) {
            return;
        }
        selectText(preciseOffset, i);
        showCursorHandle(this.mStartHandle);
        showCursorHandle(this.mEndHandle);
        this.mOperateWindow.show();
    }

    public final void destroy() {
        this.mTextView.getViewTreeObserver().removeOnScrollChangedListener(this.mOnScrollChangedListener);
        this.mTextView.getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
        hideSelectView();
    }

    public final int getHysteresisOffset(TextView textView, int x, int y, int previousOffset) {
        Intrinsics.checkParameterIsNotNull(textView, "textView");
        Layout layout = textView.getLayout();
        if (layout == null) {
            return -1;
        }
        int lineForVertical = layout.getLineForVertical(y);
        if (isEndOfLineOffset(layout, previousOffset)) {
            int i = previousOffset - 1;
            int primaryHorizontal = (int) layout.getPrimaryHorizontal(i);
            int lineRight = (int) layout.getLineRight(lineForVertical);
            if (x > lineRight - ((lineRight - primaryHorizontal) / 2)) {
                previousOffset = i;
            }
        }
        int lineForOffset = layout.getLineForOffset(previousOffset);
        int lineTop = layout.getLineTop(lineForOffset);
        int lineBottom = layout.getLineBottom(lineForOffset);
        int i2 = (lineBottom - lineTop) / 2;
        if ((lineForVertical == lineForOffset + 1 && y - lineBottom < i2) || (lineForVertical == lineForOffset - 1 && lineTop - y < i2)) {
            lineForVertical = lineForOffset;
        }
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, x);
        if (offsetForHorizontal >= textView.getText().length() - 1) {
            return offsetForHorizontal;
        }
        int i3 = offsetForHorizontal + 1;
        if (!isEndOfLineOffset(layout, i3)) {
            return offsetForHorizontal;
        }
        int primaryHorizontal2 = (int) layout.getPrimaryHorizontal(offsetForHorizontal);
        int lineRight2 = (int) layout.getLineRight(lineForVertical);
        return x > lineRight2 - ((lineRight2 - primaryHorizontal2) / 2) ? i3 : offsetForHorizontal;
    }

    public final int getPreciseOffset(TextView textView, int x, int y) {
        Intrinsics.checkParameterIsNotNull(textView, "textView");
        Layout layout = textView.getLayout();
        if (layout == null) {
            return -1;
        }
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y), x);
        return ((int) layout.getPrimaryHorizontal(offsetForHorizontal)) > x ? layout.getOffsetToLeftOf(offsetForHorizontal) : offsetForHorizontal;
    }

    public final SelectionInfo getSelectionInfo() {
        return this.selectionInfo;
    }

    public final void hideSelectView() {
        this.isHide = true;
        this.mOperateWindow.dismiss();
        CursorHandle cursorHandle = this.mStartHandle;
        if (cursorHandle != null) {
            cursorHandle.dismiss();
        }
        CursorHandle cursorHandle2 = this.mEndHandle;
        if (cursorHandle2 != null) {
            cursorHandle2.dismiss();
        }
        resetSelectionInfo();
    }

    public final boolean isOperateShown() {
        return !this.isHide;
    }

    public final void resetSelectionInfo() {
        CharacterStyle characterStyle;
        this.selectionInfo.setMSelectionContent((CharSequence) null);
        Spannable spannable = this.mSpannable;
        if (spannable == null || (characterStyle = this.mSpan) == null) {
            return;
        }
        if (spannable != null) {
            spannable.removeSpan(characterStyle);
        }
        this.mSpan = (CharacterStyle) null;
    }
}
