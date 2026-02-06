package org.scilab.forge.jlatexmath.core;

import android.graphics.Typeface;

public class Char {
    private final char c;
    private final Typeface font;
    private final int fontCode;
    private final Metrics m;

    public Char(char c, Typeface typeface, int i, Metrics metrics) {
        this.font = typeface;
        this.fontCode = i;
        this.c = c;
        this.m = metrics;
    }

    public char getChar() {
        return this.c;
    }

    public CharFont getCharFont() {
        return new CharFont(this.c, this.fontCode);
    }

    public float getDepth() {
        return this.m.getDepth();
    }

    public Typeface getFont() {
        return this.font;
    }

    public int getFontCode() {
        return this.fontCode;
    }

    public float getHeight() {
        return this.m.getHeight();
    }

    public float getItalic() {
        return this.m.getItalic();
    }

    public Metrics getMetrics() {
        return this.m;
    }

    public float getWidth() {
        return this.m.getWidth();
    }
}
