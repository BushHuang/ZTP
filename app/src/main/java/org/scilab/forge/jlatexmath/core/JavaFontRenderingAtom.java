package org.scilab.forge.jlatexmath.core;

import org.scilab.forge.jlatexmath.core.TeXFormula;

public class JavaFontRenderingAtom extends Atom {
    private TeXFormula.FontInfos fontInfos;
    private String str;
    private int type;

    public JavaFontRenderingAtom(String str, int i) {
        this.str = str;
        this.type = i;
    }

    public JavaFontRenderingAtom(String str, TeXFormula.FontInfos fontInfos) {
        this(str, 0);
        this.fontInfos = fontInfos;
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) {
        return new JavaFontRenderingBox(this.str, DefaultTeXFont.getSizeFactor(teXEnvironment.getStyle()), (DefaultTeXFont) teXEnvironment.getTeXFont());
    }
}
