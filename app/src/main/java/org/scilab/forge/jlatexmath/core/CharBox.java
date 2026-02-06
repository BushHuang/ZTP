package org.scilab.forge.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;

public class CharBox extends Box {
    private final char[] arr = new char[1];
    private final CharFont cf;
    private final float size;

    public CharBox(Char r2) {
        this.cf = r2.getCharFont();
        this.size = r2.getMetrics().getSize();
        this.width = r2.getWidth();
        this.height = r2.getHeight();
        this.depth = r2.getDepth();
    }

    @Override
    public void draw(Canvas canvas, float f, float f2) {
        drawDebug(canvas, f, f2);
        canvas.save();
        canvas.translate(f, f2);
        Typeface font = FontInfo.getFont(this.cf.fontId);
        float f3 = this.size;
        if (f3 != 1.0f) {
            canvas.scale(f3, f3);
        }
        Paint paint = AjLatexMath.getPaint();
        paint.setTextSize(TeXFormula.PIXELS_PER_POINT);
        paint.setTypeface(font);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(0.0f);
        this.arr[0] = this.cf.c;
        if (this.cf.fontId == 18 && this.cf.c == 173) {
            this.arr[0] = 937;
        }
        canvas.drawText(this.arr, 0, 1, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override
    public int getLastFontId() {
        return this.cf.fontId;
    }

    public String toString() {
        return super.toString() + "=" + this.cf.c;
    }
}
