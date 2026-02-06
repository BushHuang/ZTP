package com.xuehai.launcher.common.widget;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J\u0012\u0010\u0013\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/common/widget/CircleBitmapDrawable;", "Landroid/graphics/drawable/Drawable;", "mBitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;)V", "getMBitmap", "()Landroid/graphics/Bitmap;", "setMBitmap", "mBitmapPaint", "Landroid/graphics/Paint;", "mShapePaint", "draw", "", "canvas", "Landroid/graphics/Canvas;", "getOpacity", "", "setAlpha", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CircleBitmapDrawable extends Drawable {
    private Bitmap mBitmap;
    private final Paint mBitmapPaint;
    private final Paint mShapePaint;

    public CircleBitmapDrawable(Bitmap bitmap) {
        this.mBitmap = bitmap;
        Paint paint = new Paint(1);
        this.mBitmapPaint = paint;
        paint.setFilterBitmap(true);
        this.mBitmapPaint.setAntiAlias(true);
        Paint paint2 = new Paint(1);
        this.mShapePaint = paint2;
        paint2.setColor(Color.parseColor("#DDDDDD"));
        this.mShapePaint.setStrokeWidth(2.0f);
        this.mShapePaint.setStyle(Paint.Style.STROKE);
    }

    @Override
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.mBitmap;
        if (bitmap == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(getBounds(), "bounds");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int iSave = canvas.save();
        canvas.scale((r1.width() * 1.0f) / width, (r1.height() * 1.0f) / height);
        int iCoerceAtMost = RangesKt.coerceAtMost(width, height) / 2;
        this.mBitmapPaint.setShader(new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
        RectF rectF = new RectF(1.0f, 1.0f, width - 1, height - 1);
        float f = iCoerceAtMost;
        canvas.drawRoundRect(rectF, f, f, this.mBitmapPaint);
        canvas.drawRoundRect(rectF, f, f, this.mShapePaint);
        canvas.restoreToCount(iSave);
    }

    public final Bitmap getMBitmap() {
        return this.mBitmap;
    }

    @Override
    public int getOpacity() {
        return -1;
    }

    @Override
    public void setAlpha(int alpha) {
    }

    @Override
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public final void setMBitmap(Bitmap bitmap) {
        this.mBitmap = bitmap;
    }
}
