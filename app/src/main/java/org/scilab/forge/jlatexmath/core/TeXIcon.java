package org.scilab.forge.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Color;

public class TeXIcon {
    private static final Integer defaultColor = Integer.valueOf(Color.rgb(0, 0, 0));
    public static float defaultSize = -1.0f;
    public static float magFactor = 0.0f;
    private Box box;
    private Integer fg;
    private Insets insets;
    public boolean isColored;
    private final float size;

    protected TeXIcon(Box box, float f) {
        this(box, f, false);
    }

    protected TeXIcon(Box box, float f, boolean z) {
        this.insets = new Insets(0, 0, 0, 0);
        this.fg = null;
        this.isColored = false;
        this.box = box;
        float f2 = defaultSize;
        f = f2 != -1.0f ? f2 : f;
        float f3 = magFactor;
        if (f3 != 0.0f) {
            this.size = Math.abs(f3) * f;
        } else {
            this.size = f;
        }
        if (z) {
            return;
        }
        int i = (int) (f * 0.18f);
        this.insets.top += i;
        this.insets.bottom += i;
        this.insets.left += i;
        this.insets.right += i;
    }

    public float getBaseLine() {
        return (float) ((((this.box.getHeight() * this.size) + 0.99d) + this.insets.top) / (((((this.box.getHeight() + this.box.getDepth()) * this.size) + 0.99d) + this.insets.top) + this.insets.bottom));
    }

    public Box getBox() {
        return this.box;
    }

    public int getIconDepth() {
        return (int) ((this.box.getDepth() * this.size) + 0.99d + this.insets.bottom);
    }

    public int getIconHeight() {
        return ((int) ((this.box.getHeight() * this.size) + 0.99d + this.insets.top)) + ((int) ((this.box.getDepth() * this.size) + 0.99d + this.insets.bottom));
    }

    public int getIconWidth() {
        return (int) ((this.box.getWidth() * this.size) + 0.99d + this.insets.left + this.insets.right);
    }

    public Insets getInsets() {
        return this.insets;
    }

    public float getTrueIconDepth() {
        return this.box.getDepth() * this.size;
    }

    public float getTrueIconHeight() {
        return (this.box.getHeight() + this.box.getDepth()) * this.size;
    }

    public float getTrueIconWidth() {
        return this.box.getWidth() * this.size;
    }

    public void paintIcon(Canvas canvas, int i, int i2) {
        if (canvas == null) {
            return;
        }
        float f = this.size;
        canvas.scale(f, f);
        this.box.draw(canvas, (i + this.insets.left) / this.size, ((i2 + this.insets.top) / this.size) + this.box.getHeight());
    }

    public void setForeground(Integer num) {
        this.fg = num;
    }

    public void setIconHeight(int i, int i2) {
        float iconHeight = i - getIconHeight();
        if (iconHeight > 0.0f) {
            this.box = new VerticalBox(this.box, iconHeight, i2);
        }
    }

    public void setIconWidth(int i, int i2) {
        float iconWidth = i - getIconWidth();
        if (iconWidth > 0.0f) {
            Box box = this.box;
            this.box = new HorizontalBox(box, box.getWidth() + iconWidth, i2);
        }
    }

    public void setInsets(Insets insets) {
        setInsets(insets, false);
    }

    public void setInsets(Insets insets, boolean z) {
        this.insets = insets;
        if (z) {
            return;
        }
        insets.top += (int) (this.size * 0.18f);
        this.insets.bottom += (int) (this.size * 0.18f);
        this.insets.left += (int) (this.size * 0.18f);
        this.insets.right += (int) (this.size * 0.18f);
    }
}
