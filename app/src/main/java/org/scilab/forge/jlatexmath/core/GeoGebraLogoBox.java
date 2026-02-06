package org.scilab.forge.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;

public class GeoGebraLogoBox extends Box {
    private static final Integer gray = Integer.valueOf(Color.rgb(102, 102, 102));
    private static final Integer blue = Integer.valueOf(Color.rgb(153, 153, 255));

    public GeoGebraLogoBox(float f, float f2) {
        this.depth = 0.0f;
        this.height = f2;
        this.width = f;
        this.shift = 0.0f;
    }

    private static void drawCircle(Paint paint, Canvas canvas, float f, float f2) {
        paint.setColor(blue.intValue());
        canvas.translate(f, f2);
        canvas.drawCircle(0.0f, 0.0f, 8.0f, paint);
        paint.setColor(-16777216);
        paint.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(0.0f, 0.0f, 8.0f, paint);
        canvas.translate(-f, -f2);
    }

    @Override
    public void draw(Canvas canvas, float f, float f2) {
        canvas.save();
        Paint paint = AjLatexMath.getPaint();
        int color = paint.getColor();
        Paint.Style style = paint.getStyle();
        float strokeWidth = paint.getStrokeWidth();
        canvas.translate(f + ((this.height * 0.25f) / 2.15f), f2 - (this.height * 0.81395346f));
        paint.setColor(gray.intValue());
        paint.setStrokeWidth(3.8f);
        canvas.scale((this.height * 0.05f) / 2.15f, (this.height * 0.05f) / 2.15f);
        canvas.rotate((float) Math.toDegrees(-0.4537856055185257d), 20.5f, 17.5f);
        canvas.drawArc(new RectF(0.0f, 0.0f, 43.0f, 32.0f), 0.0f, 360.0f, false, paint);
        canvas.rotate((float) Math.toDegrees(0.4537856055185257d), 20.5f, 17.5f);
        paint.setStyle(Paint.Style.STROKE);
        drawCircle(paint, canvas, 16.0f, -5.0f);
        drawCircle(paint, canvas, -1.0f, 7.0f);
        drawCircle(paint, canvas, 5.0f, 28.0f);
        drawCircle(paint, canvas, 27.0f, 24.0f);
        drawCircle(paint, canvas, 36.0f, 3.0f);
        paint.setColor(color);
        paint.setStyle(style);
        paint.setStrokeWidth(strokeWidth);
        canvas.restore();
    }

    @Override
    public int getLastFontId() {
        return 0;
    }
}
