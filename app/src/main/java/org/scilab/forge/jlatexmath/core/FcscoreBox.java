package org.scilab.forge.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Paint;

public class FcscoreBox extends Box {
    private int N;
    private float space;
    private boolean strike;
    private float thickness;

    public FcscoreBox(int i, float f, float f2, float f3, boolean z) {
        this.N = i;
        this.width = (i * (f2 + f3)) + (2.0f * f3);
        this.height = f;
        this.depth = 0.0f;
        this.strike = z;
        this.space = f3;
        this.thickness = f2;
    }

    @Override
    public void draw(Canvas canvas, float f, float f2) {
        Paint paint = AjLatexMath.getPaint();
        float strokeWidth = paint.getStrokeWidth();
        Paint.Style style = paint.getStyle();
        paint.setStrokeWidth(this.thickness * 1.0f);
        paint.setStyle(Paint.Style.STROKE);
        float f3 = this.thickness;
        float f4 = f3 / 2.0f;
        float f5 = this.space;
        int iRound = Math.round((f5 + f3) * 1.0f);
        float f6 = ((f + f5) * 1.0f) + ((f5 / 2.0f) * 1.0f);
        for (int i = 0; i < this.N; i++) {
            float f7 = f6 + (f4 * 1.0f);
            canvas.drawLine(f7, (f2 - this.height) * 1.0f, f7, f2 * 1.0f, paint);
            f6 += iRound;
        }
        if (this.strike) {
            canvas.drawLine((f + this.space) * 1.0f, (f2 - (this.height / 2.0f)) * 1.0f, f6 - ((this.space * 1.0f) / 2.0f), (f2 - (this.height / 2.0f)) * 1.0f, paint);
        }
        paint.setStrokeWidth(strokeWidth);
        paint.setStyle(style);
    }

    @Override
    public int getLastFontId() {
        return -1;
    }
}
