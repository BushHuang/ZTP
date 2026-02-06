package org.scilab.forge.jlatexmath.core;

import android.graphics.Canvas;

public class ScaleBox extends Box {
    private Box box;
    private float factor;
    private double xscl;
    private double yscl;

    public ScaleBox(Box box, double d, double d2) {
        this.factor = 1.0f;
        this.box = box;
        this.xscl = (Double.isNaN(d) || Double.isInfinite(d)) ? 0.0d : d;
        this.yscl = (Double.isNaN(d2) || Double.isInfinite(d2)) ? 0.0d : d2;
        this.width = box.width * ((float) Math.abs(this.xscl));
        this.height = (this.yscl > 0.0d ? box.height : -box.depth) * ((float) this.yscl);
        this.depth = (this.yscl > 0.0d ? box.depth : -box.height) * ((float) this.yscl);
        this.shift = box.shift * ((float) this.yscl);
    }

    public ScaleBox(Box box, float f) {
        double d = f;
        this(box, d, d);
        this.factor = f;
    }

    @Override
    public void draw(Canvas canvas, float f, float f2) {
        drawDebug(canvas, f, f2);
        double d = this.xscl;
        if (d == 0.0d || this.yscl == 0.0d) {
            return;
        }
        float f3 = d < 0.0d ? this.width : 0.0f;
        canvas.translate(f + f3, f2);
        canvas.scale((float) this.xscl, (float) this.yscl);
        this.box.draw(canvas, 0.0f, 0.0f);
        canvas.scale((float) (1.0d / this.xscl), (float) (1.0d / this.yscl));
        canvas.translate((-f) - f3, -f2);
    }

    @Override
    public int getLastFontId() {
        return this.box.getLastFontId();
    }
}
