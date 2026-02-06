package com.oneday.text.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ReplacementSpan;
import android.widget.TextView;
import com.oneday.text.utils.SizeUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006JP\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J0\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\bH\u0002J2\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u001a\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\u0011\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020\u0005H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/oneday/text/span/WavyLineDrawSpan;", "Landroid/text/style/ReplacementSpan;", "targetView", "Landroid/widget/TextView;", "wavyLineColor", "", "(Landroid/widget/TextView;I)V", "mOffsetY", "", "mWavyPath", "Landroid/graphics/Path;", "mWavyStrokeWidth", "mWavyWidth", "draw", "", "canvas", "Landroid/graphics/Canvas;", "text", "", "start", "end", "x", "top", "y", "bottom", "paint", "Landroid/graphics/Paint;", "drawWavyLine", "wavyLineStartX", "wavyLineEndX", "wavyLineY", "getSize", "fm", "Landroid/graphics/Paint$FontMetricsInt;", "getWavyLineMarkSpan", "Lcom/oneday/text/span/WavyLineMarkSpan;", "Landroid/text/Spanned;", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class WavyLineDrawSpan extends ReplacementSpan {
    private final float mOffsetY;
    private final Path mWavyPath;
    private final float mWavyStrokeWidth;
    private final float mWavyWidth;
    private final TextView targetView;
    private final int wavyLineColor;

    public WavyLineDrawSpan(TextView textView, int i) {
        Intrinsics.checkParameterIsNotNull(textView, "targetView");
        this.targetView = textView;
        this.wavyLineColor = i;
        this.mOffsetY = SizeUtils.INSTANCE.dp2px(10.0f);
        this.mWavyWidth = SizeUtils.INSTANCE.dp2px(8.0f);
        this.mWavyStrokeWidth = SizeUtils.INSTANCE.dp2px(2.0f);
        this.mWavyPath = new Path();
    }

    private final void drawWavyLine(Canvas canvas, Paint paint, float wavyLineStartX, float wavyLineEndX, float wavyLineY) {
        int iRoundToInt = MathKt.roundToInt((wavyLineEndX - wavyLineStartX) / this.mWavyWidth);
        canvas.save();
        canvas.translate(wavyLineStartX, wavyLineY);
        this.mWavyPath.reset();
        paint.setColor(this.wavyLineColor);
        int i = paint.getFontMetricsInt().bottom;
        float f = 0.0f;
        for (int i2 = 0; i2 < iRoundToInt; i2++) {
            float f2 = i;
            this.mWavyPath.moveTo(f, f2);
            float f3 = this.mWavyWidth + f;
            if ((i2 & 1) == 0) {
                this.mWavyPath.quadTo((f + f3) / 2, 0.0f, f3, f2);
            } else {
                float f4 = 2;
                this.mWavyPath.quadTo((f + f3) / f4, (this.mOffsetY / f4) + f2, f3, f2);
            }
            f += this.mWavyWidth;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.mWavyStrokeWidth);
        canvas.drawPath(this.mWavyPath, paint);
        canvas.restore();
    }

    private final WavyLineMarkSpan getWavyLineMarkSpan(Spanned text, int end) {
        WavyLineMarkSpan[] wavyLineMarkSpanArr = (WavyLineMarkSpan[]) text.getSpans(0, end, WavyLineMarkSpan.class);
        Intrinsics.checkExpressionValueIsNotNull(wavyLineMarkSpanArr, "objs");
        if (wavyLineMarkSpanArr.length == 0) {
            return null;
        }
        return wavyLineMarkSpanArr[wavyLineMarkSpanArr.length - 1];
    }

    @Override
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, Paint paint) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        WavyLineMarkSpan wavyLineMarkSpan = getWavyLineMarkSpan((Spanned) text, start);
        if (wavyLineMarkSpan != null) {
            if (wavyLineMarkSpan.getTop() == top) {
                drawWavyLine(canvas, paint, wavyLineMarkSpan.getX(), x, y);
                return;
            }
            Layout layout = this.targetView.getLayout();
            int top2 = wavyLineMarkSpan.getTop();
            float x2 = wavyLineMarkSpan.getX();
            float y2 = wavyLineMarkSpan.getY();
            int lineForVertical = layout.getLineForVertical(top2);
            float lineBaseline = y2;
            float f = x2;
            while (top >= top2) {
                drawWavyLine(canvas, paint, f, top == top2 ? x : layout.getLineRight(lineForVertical), lineBaseline);
                if (top <= top2) {
                    return;
                }
                lineForVertical++;
                top2 = layout.getLineTop(lineForVertical);
                f = 0.0f;
                lineBaseline = layout.getLineBaseline(lineForVertical);
            }
        }
    }

    @Override
    public int getSize(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm) {
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        Intrinsics.checkParameterIsNotNull(text, "text");
        return 0;
    }
}
