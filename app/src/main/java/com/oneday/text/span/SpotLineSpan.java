package com.oneday.text.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import com.oneday.text.PowerTextCore;
import com.oneday.text.utils.SizeUtils;
import com.oneday.text.utils.TextSpanUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJP\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J2\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/oneday/text/span/SpotLineSpan;", "Landroid/text/style/ReplacementSpan;", "mContent", "", "mWidth", "", "mTextColor", "", "(Ljava/lang/String;FI)V", "mBounds", "Landroid/graphics/RectF;", "mSpotRadius", "draw", "", "canvas", "Landroid/graphics/Canvas;", "text", "", "start", "end", "x", "top", "y", "bottom", "paint", "Landroid/graphics/Paint;", "getSize", "fm", "Landroid/graphics/Paint$FontMetricsInt;", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class SpotLineSpan extends ReplacementSpan {
    private RectF mBounds;
    private final String mContent;
    private final float mSpotRadius;
    private final int mTextColor;
    private final float mWidth;

    public SpotLineSpan(String str, float f, int i) {
        Intrinsics.checkParameterIsNotNull(str, "mContent");
        this.mContent = str;
        this.mWidth = f;
        this.mTextColor = i;
        this.mBounds = new RectF();
        this.mSpotRadius = SizeUtils.INSTANCE.dp2px(2.0f);
    }

    @Override
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, Paint paint) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        this.mBounds.set(x, top, this.mWidth + x, bottom);
        if (PowerTextCore.INSTANCE.getIS_DEBUG_DRAW()) {
            TextSpanUtils.INSTANCE.drawRange(canvas, paint, this.mBounds, x, top, y, bottom);
        }
        paint.setColor(this.mTextColor);
        canvas.save();
        canvas.clipRect(this.mBounds);
        canvas.translate(x, 0.0f);
        if (!TextUtils.isEmpty(this.mContent)) {
            int i = 0;
            while (i < this.mContent.length()) {
                int i2 = i + 1;
                float fMeasureText = paint.measureText(this.mContent, i, i2);
                canvas.drawText(this.mContent, i, i2, 0.0f, y, paint);
                canvas.drawCircle(fMeasureText / 2, paint.getFontMetricsInt().bottom + y, this.mSpotRadius, paint);
                canvas.translate(fMeasureText, 0.0f);
                i = i2;
            }
        }
        canvas.restore();
    }

    @Override
    public int getSize(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm) {
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        Intrinsics.checkParameterIsNotNull(text, "text");
        return (int) this.mWidth;
    }
}
