package com.oneday.text.utils;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¨\u0006\u0011"}, d2 = {"Lcom/oneday/text/utils/TextSpanUtils;", "", "()V", "drawRange", "", "canvas", "Landroid/graphics/Canvas;", "paint", "Landroid/graphics/Paint;", "bounds", "Landroid/graphics/RectF;", "x", "", "top", "", "y", "bottom", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class TextSpanUtils {
    public static final TextSpanUtils INSTANCE = new TextSpanUtils();

    private TextSpanUtils() {
    }

    public final void drawRange(Canvas canvas, Paint paint, RectF bounds, float x, int top, int y, int bottom) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        Intrinsics.checkParameterIsNotNull(bounds, "bounds");
        float fWidth = bounds.width() + x;
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        paint.setColor(-3355444);
        canvas.drawRect(bounds, paint);
        float f = fontMetricsInt.top + y;
        paint.setColor(-65536);
        canvas.drawLine(x, f, fWidth, f, paint);
        float f2 = fontMetricsInt.ascent + y;
        paint.setColor(-16711681);
        canvas.drawLine(x, f2, fWidth, f2, paint);
        paint.setColor(-16711936);
        float f3 = y;
        canvas.drawLine(x, f3, fWidth, f3, paint);
        float f4 = fontMetricsInt.descent + y;
        paint.setColor(-16776961);
        canvas.drawLine(x, f4, fWidth, f4, paint);
        float f5 = y + fontMetricsInt.bottom;
        paint.setColor(-65281);
        canvas.drawLine(x, f5, fWidth, f5, paint);
    }
}
