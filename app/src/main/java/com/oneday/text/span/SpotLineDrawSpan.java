package com.oneday.text.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ReplacementSpan;
import android.widget.TextView;
import com.oneday.text.utils.SizeUtils;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006JR\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J4\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\r\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u0005H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/oneday/text/span/SpotLineDrawSpan;", "Landroid/text/style/ReplacementSpan;", "targetView", "Landroid/widget/TextView;", "spotLineColor", "", "(Landroid/widget/TextView;I)V", "mSpotRadius", "", "draw", "", "canvas", "Landroid/graphics/Canvas;", "text", "", "start", "end", "x", "top", "y", "bottom", "paint", "Landroid/graphics/Paint;", "getSize", "fm", "Landroid/graphics/Paint$FontMetricsInt;", "getSpotLineMarkSpan", "Lcom/oneday/text/span/SpotLineMarkSpan;", "Landroid/text/Spanned;", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class SpotLineDrawSpan extends ReplacementSpan {
    private final float mSpotRadius;
    private final int spotLineColor;
    private final TextView targetView;

    public SpotLineDrawSpan(TextView textView, int i) {
        Intrinsics.checkParameterIsNotNull(textView, "targetView");
        this.targetView = textView;
        this.spotLineColor = i;
        this.mSpotRadius = SizeUtils.INSTANCE.dp2px(2.0f);
    }

    private final SpotLineMarkSpan getSpotLineMarkSpan(Spanned text, int end) {
        SpotLineMarkSpan[] spotLineMarkSpanArr = (SpotLineMarkSpan[]) text.getSpans(0, end, SpotLineMarkSpan.class);
        Intrinsics.checkExpressionValueIsNotNull(spotLineMarkSpanArr, "objs");
        if (spotLineMarkSpanArr.length == 0) {
            return null;
        }
        SpotLineMarkSpan spotLineMarkSpan = spotLineMarkSpanArr[spotLineMarkSpanArr.length - 1];
        Intrinsics.checkExpressionValueIsNotNull(spotLineMarkSpan, "objs[objs.size - 1]");
        int end2 = spotLineMarkSpan.getEnd();
        for (SpotLineMarkSpan spotLineMarkSpan2 : spotLineMarkSpanArr) {
            if (spotLineMarkSpan2.getEnd() > end2) {
                int end3 = spotLineMarkSpan2.getEnd();
                Intrinsics.checkExpressionValueIsNotNull(spotLineMarkSpan2, "it");
                end2 = end3;
                spotLineMarkSpan = spotLineMarkSpan2;
            }
        }
        return spotLineMarkSpan;
    }

    @Override
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, Paint paint) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        if (text == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.text.Spanned");
        }
        SpotLineMarkSpan spotLineMarkSpan = getSpotLineMarkSpan((Spanned) text, start);
        if (spotLineMarkSpan == null || spotLineMarkSpan.getEnd() >= start) {
            return;
        }
        paint.setColor(this.spotLineColor);
        Layout layout = this.targetView.getLayout();
        int end2 = spotLineMarkSpan.getEnd();
        int lineForOffset = layout.getLineForOffset(end2);
        float primaryHorizontal = layout.getPrimaryHorizontal(end2);
        int lineBaseline = layout.getLineBaseline(lineForOffset);
        while (end2 < start) {
            int i = end2 + 1;
            float fMeasureText = paint.measureText(text, end2, i);
            canvas.save();
            canvas.translate(primaryHorizontal, lineBaseline);
            canvas.drawCircle(fMeasureText / 2, paint.getFontMetricsInt().bottom, this.mSpotRadius, paint);
            canvas.restore();
            int lineForOffset2 = layout.getLineForOffset(i);
            if (lineForOffset != lineForOffset2) {
                lineBaseline = layout.getLineBaseline(lineForOffset2);
                lineForOffset = lineForOffset2;
                primaryHorizontal = 0.0f;
            } else {
                primaryHorizontal += fMeasureText;
            }
            end2 = i;
        }
    }

    @Override
    public int getSize(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm) {
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        return 0;
    }
}
