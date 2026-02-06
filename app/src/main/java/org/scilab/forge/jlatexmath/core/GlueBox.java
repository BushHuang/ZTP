package org.scilab.forge.jlatexmath.core;

import android.graphics.Canvas;

public class GlueBox extends Box {
    protected float shrink;
    protected float stretch;

    public GlueBox(float f, float f2, float f3) {
        this.stretch = 0.0f;
        this.shrink = 0.0f;
        this.width = f;
        this.stretch = f2;
        this.shrink = f3;
    }

    @Override
    public void draw(Canvas canvas, float f, float f2) {
    }

    @Override
    public int getLastFontId() {
        return -1;
    }
}
