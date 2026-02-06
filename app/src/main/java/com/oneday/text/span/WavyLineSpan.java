package com.oneday.text.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import com.oneday.text.PowerTextCore;
import com.oneday.text.utils.SizeUtils;
import com.oneday.text.utils.TextSpanUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJP\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J2\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010!H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/oneday/text/span/WavyLineSpan;", "Landroid/text/style/ReplacementSpan;", "mContent", "", "mWidth", "", "mTextColor", "", "(Ljava/lang/String;FI)V", "mBounds", "Landroid/graphics/RectF;", "mOffsetY", "mWavyNum", "mWavyPath", "Landroid/graphics/Path;", "mWavyStrokeWidth", "mWavyWidth", "draw", "", "canvas", "Landroid/graphics/Canvas;", "text", "", "start", "end", "x", "top", "y", "bottom", "paint", "Landroid/graphics/Paint;", "getSize", "fm", "Landroid/graphics/Paint$FontMetricsInt;", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class WavyLineSpan extends ReplacementSpan {
    private RectF mBounds;
    private final String mContent;
    private final float mOffsetY;
    private final int mTextColor;
    private final int mWavyNum;
    private final Path mWavyPath;
    private final float mWavyStrokeWidth;
    private final float mWavyWidth;
    private final float mWidth;

    public WavyLineSpan(String str, float f, int i) {
        Intrinsics.checkParameterIsNotNull(str, "mContent");
        this.mContent = str;
        this.mWidth = f;
        this.mTextColor = i;
        this.mBounds = new RectF();
        this.mOffsetY = SizeUtils.INSTANCE.dp2px(10.0f);
        this.mWavyWidth = SizeUtils.INSTANCE.dp2px(8.0f);
        this.mWavyStrokeWidth = SizeUtils.INSTANCE.dp2px(2.0f);
        this.mWavyPath = new Path();
        this.mWavyNum = MathKt.roundToInt(this.mWidth / this.mWavyWidth);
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
        float f = 0.0f;
        canvas.translate(x, 0.0f);
        if (!TextUtils.isEmpty(this.mContent)) {
            float f2 = y;
            canvas.drawText(this.mContent, 0.0f, f2, paint);
            this.mWavyPath.reset();
            int i = paint.getFontMetricsInt().bottom + y;
            int i2 = this.mWavyNum;
            for (int i3 = 0; i3 < i2; i3++) {
                float f3 = i;
                this.mWavyPath.moveTo(f, f3);
                float f4 = this.mWavyWidth + f;
                if ((i3 & 1) == 0) {
                    this.mWavyPath.quadTo((f + f4) / 2, f2, f4, f3);
                } else {
                    float f5 = 2;
                    this.mWavyPath.quadTo((f + f4) / f5, (this.mOffsetY / f5) + f3, f4, f3);
                }
                f += this.mWavyWidth;
            }
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.mWavyStrokeWidth);
            canvas.drawPath(this.mWavyPath, paint);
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
