package com.oneday.text.drawable;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\bH\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0016J\b\u0010\u001f\u001a\u00020\u0019H\u0002J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\bH\u0016J\u0016\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\bJ\u0012\u0010%\u001a\u00020\u00192\b\u0010&\u001a\u0004\u0018\u00010'H\u0016R(\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006("}, d2 = {"Lcom/oneday/text/drawable/AsyncBitmapDrawable;", "Landroid/graphics/drawable/Drawable;", "src", "", "bitmap", "Landroid/graphics/Bitmap;", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "width", "", "height", "(Ljava/lang/String;II)V", "bmp", "getBitmap", "()Landroid/graphics/Bitmap;", "setBitmap", "(Landroid/graphics/Bitmap;)V", "mBitmapHeight", "mBitmapWidth", "mPaint", "Landroid/graphics/Paint;", "getSrc", "()Ljava/lang/String;", "setSrc", "(Ljava/lang/String;)V", "draw", "", "canvas", "Landroid/graphics/Canvas;", "getIntrinsicHeight", "getIntrinsicWidth", "getOpacity", "invalidateBounds", "setAlpha", "alpha", "setBitmapDimens", "bitmapWidth", "bitmapHeight", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class AsyncBitmapDrawable extends Drawable {
    private Bitmap bitmap;
    private int mBitmapHeight;
    private int mBitmapWidth;
    private final Paint mPaint;
    private String src;

    public AsyncBitmapDrawable(String str, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "src");
        this.mPaint = new Paint(7);
        this.mBitmapWidth = -1;
        this.mBitmapHeight = -1;
        this.src = str;
        setBitmapDimens(i, i2);
    }

    public AsyncBitmapDrawable(String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? -1 : i, (i3 & 4) != 0 ? -1 : i2);
    }

    public AsyncBitmapDrawable(String str, Bitmap bitmap) {
        Intrinsics.checkParameterIsNotNull(str, "src");
        this.mPaint = new Paint(7);
        this.mBitmapWidth = -1;
        this.mBitmapHeight = -1;
        this.src = str;
        setBitmap(bitmap);
        if (bitmap != null) {
            setBitmapDimens(bitmap.getWidth(), bitmap.getHeight());
        }
    }

    private final void invalidateBounds() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            callback = null;
        }
        View view = (View) callback;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public void draw(Canvas canvas) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, getBounds(), this.mPaint);
        }
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    @Override
    public int getIntrinsicHeight() {
        return this.mBitmapHeight;
    }

    @Override
    public int getIntrinsicWidth() {
        return this.mBitmapWidth;
    }

    @Override
    public int getOpacity() {
        Bitmap bitmap = this.bitmap;
        return (bitmap == null || bitmap.hasAlpha() || this.mPaint.getAlpha() < 255) ? -3 : -1;
    }

    public final String getSrc() {
        return this.src;
    }

    @Override
    public void setAlpha(int alpha) {
        if (alpha != this.mPaint.getAlpha()) {
            this.mPaint.setAlpha(alpha);
            invalidateBounds();
        }
    }

    public final void setBitmap(Bitmap bitmap) {
        if (!Intrinsics.areEqual(this.bitmap, bitmap)) {
            this.bitmap = bitmap;
            if (bitmap != null) {
                setBitmapDimens(bitmap.getWidth(), bitmap.getHeight());
            }
            invalidateBounds();
        }
    }

    public final void setBitmapDimens(int bitmapWidth, int bitmapHeight) {
        this.mBitmapWidth = bitmapWidth;
        this.mBitmapHeight = bitmapHeight;
        setBounds(0, 0, bitmapWidth, bitmapHeight);
    }

    @Override
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
        invalidateBounds();
    }

    public final void setSrc(String str) {
        this.src = str;
    }
}
