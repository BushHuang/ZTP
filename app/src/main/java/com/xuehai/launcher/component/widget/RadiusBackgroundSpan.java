package com.xuehai.launcher.component.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;

public class RadiusBackgroundSpan extends ReplacementSpan {
    private final int bgColor;
    private int fontSize;
    private boolean isSp = true;
    private final int margin;
    private final int paddingLR;
    private final int paddingTB;
    private final int radius;
    private final int textColor;

    public RadiusBackgroundSpan(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.fontSize = -1;
        this.fontSize = i;
        this.margin = i2;
        this.paddingLR = i3;
        this.paddingTB = i4;
        this.radius = i5;
        this.textColor = i6;
        this.bgColor = i7;
    }

    private TextPaint getCustomTextPaint(Paint paint) {
        TextPaint textPaint = new TextPaint(paint);
        int i = this.fontSize;
        if (i != -1) {
            float f = i;
            if (this.isSp) {
                f *= textPaint.density;
            }
            textPaint.setTextSize(f);
        }
        return textPaint;
    }

    @Override
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint customTextPaint = getCustomTextPaint(paint);
        int iMeasureText = (int) customTextPaint.measureText(charSequence, i, i2);
        RectF rectF = new RectF();
        rectF.top = (i3 + this.margin) - this.paddingTB;
        rectF.bottom = (i5 - this.margin) + this.paddingTB;
        rectF.left = (int) (f + this.margin);
        rectF.right = rectF.left + iMeasureText + (this.paddingLR * 2);
        paint.setColor(this.bgColor);
        int i6 = this.radius;
        canvas.drawRoundRect(rectF, i6, i6, paint);
        customTextPaint.setColor(this.textColor);
        Paint.FontMetrics fontMetrics = customTextPaint.getFontMetrics();
        float f2 = i4;
        canvas.drawText(charSequence, i, i2, rectF.left + this.paddingLR, i4 - ((int) (((((fontMetrics.ascent + f2) + f2) + fontMetrics.descent) / 2.0f) - ((i3 + i5) / 2.0f))), customTextPaint);
    }

    @Override
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return ((int) getCustomTextPaint(paint).measureText(charSequence, i, i2)) + (this.margin * 2) + (this.paddingLR * 2);
    }
}
