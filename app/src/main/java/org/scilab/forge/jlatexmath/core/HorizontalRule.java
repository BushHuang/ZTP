package org.scilab.forge.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Paint;

public class HorizontalRule extends Box {
    private Integer color;
    private float speShift;

    public HorizontalRule(float f, float f2, float f3) {
        this.color = null;
        this.speShift = 0.0f;
        this.height = f;
        this.width = f2;
        this.shift = f3;
    }

    public HorizontalRule(float f, float f2, float f3, Integer num) {
        this.color = null;
        this.speShift = 0.0f;
        this.height = f;
        this.width = f2;
        this.color = num;
        this.shift = f3;
    }

    public HorizontalRule(float f, float f2, float f3, boolean z) {
        this.color = null;
        this.speShift = 0.0f;
        this.height = f;
        this.width = f2;
        if (z) {
            this.shift = f3;
        } else {
            this.shift = 0.0f;
            this.speShift = f3;
        }
    }

    @Override
    public void draw(Canvas canvas, float f, float f2) {
        Paint paint = AjLatexMath.getPaint();
        Paint.Style style = paint.getStyle();
        float strokeWidth = paint.getStrokeWidth();
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(0.0f);
        int color = paint.getColor();
        Integer num = this.color;
        if (num != null) {
            paint.setColor(num.intValue());
        }
        if (this.speShift == 0.0f) {
            canvas.drawRect(f, f2 - this.height, f + this.width, f2, paint);
        } else {
            canvas.drawRect(f, (f2 - this.height) + this.speShift, f + this.width, f2 + this.speShift, paint);
        }
        paint.setColor(color);
        paint.setStyle(style);
        paint.setStrokeWidth(strokeWidth);
    }

    @Override
    public int getLastFontId() {
        return -1;
    }
}
