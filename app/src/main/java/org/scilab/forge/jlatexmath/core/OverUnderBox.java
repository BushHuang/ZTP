package org.scilab.forge.jlatexmath.core;

import android.graphics.Canvas;

public class OverUnderBox extends Box {
    private final Box base;
    private final Box del;
    private final float kern;
    private final boolean over;
    private final Box script;

    public OverUnderBox(Box box, Box box2, Box box3, float f, boolean z) {
        this.base = box;
        this.del = box2;
        this.script = box3;
        this.kern = f;
        this.over = z;
        this.width = box.getWidth();
        float f2 = 0.0f;
        this.height = box.height + (z ? box2.getWidth() : 0.0f) + ((!z || box3 == null) ? 0.0f : box3.height + box3.depth + f);
        float width = box.depth + (z ? 0.0f : box2.getWidth());
        if (!z && box3 != null) {
            f2 = box3.height + box3.depth + f;
        }
        this.depth = width + f2;
    }

    @Override
    public void draw(Canvas canvas, float f, float f2) {
        canvas.save();
        drawDebug(canvas, f, f2);
        this.base.draw(canvas, f, f2);
        float width = (f2 - this.base.height) - this.del.getWidth();
        Box box = this.del;
        box.setDepth(box.getHeight() + this.del.getDepth());
        this.del.setHeight(0.0f);
        if (this.over) {
            canvas.translate((float) (f + ((this.del.height + this.del.depth) * 0.75d)), width);
            canvas.rotate((float) Math.toDegrees(1.5707963267948966d));
            this.del.draw(canvas, 0.0f, 0.0f);
            canvas.restore();
            Box box2 = this.script;
            if (box2 != null) {
                box2.draw(canvas, f, (width - this.kern) - box2.depth);
            }
        }
        float f3 = f2 + this.base.depth;
        if (this.over) {
            return;
        }
        canvas.translate((float) (f + ((this.del.getHeight() + this.del.depth) * 0.75d)), f3);
        canvas.rotate((float) Math.toDegrees(1.5707963705062866d));
        this.del.draw(canvas, 0.0f, 0.0f);
        canvas.restore();
        float width2 = f3 + this.del.getWidth();
        Box box3 = this.script;
        if (box3 != null) {
            box3.draw(canvas, f, width2 + this.kern + box3.height);
        }
    }

    @Override
    public int getLastFontId() {
        return this.base.getLastFontId();
    }
}
