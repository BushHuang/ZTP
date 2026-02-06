package com.oneday.text.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import com.oneday.text.utils.SizeUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0003H\u0016J\u0012\u0010\u001c\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u000e\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0006J\u000e\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006$"}, d2 = {"Lcom/oneday/text/drawable/CursorDrawable;", "Landroid/graphics/drawable/Drawable;", "color", "", "(I)V", "mEnabled", "", "mIsLongShow", "mNextSwitchTime", "", "mPaint", "Landroid/graphics/Paint;", "mStrokeWidth", "", "mSwitch", "scheduleRunnable", "Ljava/lang/Runnable;", "strokeWidthOffset", "getStrokeWidthOffset", "()F", "draw", "", "canvas", "Landroid/graphics/Canvas;", "getOpacity", "scheduleDrawable", "setAlpha", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "setLongShow", "longShow", "setStatus", "enabled", "Companion", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class CursorDrawable extends Drawable {
    private static final int TIME_INTERVAL = 400;
    private boolean mEnabled;
    private boolean mIsLongShow;
    private long mNextSwitchTime;
    private boolean mSwitch = true;
    private final Paint mPaint = new Paint(7);
    private final float mStrokeWidth = SizeUtils.INSTANCE.dp2px(2.0f);
    private final Runnable scheduleRunnable = new Runnable() {
        @Override
        public final void run() {
            this.this$0.scheduleDrawable();
            Drawable.Callback callback = this.this$0.getCallback();
            if (callback instanceof View) {
                ((View) callback).invalidate();
            }
        }
    };

    public CursorDrawable(int i) {
        this.mPaint.setStrokeWidth(this.mStrokeWidth);
        this.mPaint.setColor(i);
    }

    private final void scheduleDrawable() {
        if (SystemClock.uptimeMillis() > this.mNextSwitchTime) {
            this.mSwitch = this.mIsLongShow || !this.mSwitch;
            this.mIsLongShow = false;
            this.mNextSwitchTime += 400;
        }
        if (!this.mEnabled || getCallback() == null) {
            return;
        }
        scheduleSelf(this.scheduleRunnable, this.mNextSwitchTime);
    }

    @Override
    public void draw(Canvas canvas) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        if (this.mSwitch) {
            canvas.drawLine(0.0f, 0.0f, 0.0f, 200.0f, this.mPaint);
        }
    }

    @Override
    public int getOpacity() {
        return -1;
    }

    public final float getStrokeWidthOffset() {
        return this.mStrokeWidth / 2;
    }

    @Override
    public void setAlpha(int alpha) {
    }

    @Override
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public final void setLongShow(boolean longShow) {
        this.mIsLongShow = longShow;
    }

    public final void setStatus(boolean enabled) {
        this.mEnabled = enabled;
        this.mNextSwitchTime = SystemClock.uptimeMillis() + 400;
        scheduleDrawable();
    }
}
