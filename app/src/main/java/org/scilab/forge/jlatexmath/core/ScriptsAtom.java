package org.scilab.forge.jlatexmath.core;

public class ScriptsAtom extends Atom {
    private static final SpaceAtom SCRIPT_SPACE = new SpaceAtom(3, 0.5f, 0.0f, 0.0f);
    private int align;
    private final Atom base;
    private final Atom subscript;
    private final Atom superscript;

    public ScriptsAtom(Atom atom, Atom atom2, Atom atom3) {
        this.align = 0;
        this.base = atom;
        this.subscript = atom2;
        this.superscript = atom3;
    }

    public ScriptsAtom(Atom atom, Atom atom2, Atom atom3, boolean z) {
        this(atom, atom2, atom3);
        if (z) {
            return;
        }
        this.align = 1;
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) throws SymbolMappingNotFoundException {
        float height;
        float depth;
        float subDrop;
        HorizontalBox horizontalBox;
        float f;
        StrutBox strutBox;
        float f2;
        float depth2;
        Atom atom;
        Atom atom2 = this.base;
        Box strutBox2 = atom2 == null ? new StrutBox(0.0f, 0.0f, 0.0f, 0.0f) : atom2.createBox(teXEnvironment);
        StrutBox strutBox3 = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
        if (this.subscript == null && this.superscript == null) {
            return strutBox2;
        }
        TeXFont teXFont = teXEnvironment.getTeXFont();
        int style = teXEnvironment.getStyle();
        if (this.base.type_limits == 2 || (this.base.type_limits == 0 && style == 0)) {
            return new UnderOverAtom(new UnderOverAtom(this.base, this.subscript, 3, 0.3f, true, false), this.superscript, 3, 3.0f, true, true).createBox(teXEnvironment);
        }
        HorizontalBox horizontalBox2 = new HorizontalBox(strutBox2);
        int lastFontId = strutBox2.getLastFontId();
        if (lastFontId == -1) {
            lastFontId = teXFont.getMuFontId();
        }
        TeXEnvironment teXEnvironmentSubStyle = teXEnvironment.subStyle();
        TeXEnvironment teXEnvironmentSupStyle = teXEnvironment.supStyle();
        Atom atom3 = this.base;
        if (!(atom3 instanceof AccentedAtom)) {
            if ((atom3 instanceof SymbolAtom) && atom3.type == 1) {
                Char nextLarger = teXFont.getChar(((SymbolAtom) this.base).getName(), style);
                if (style < 2 && teXFont.hasNextLarger(nextLarger)) {
                    nextLarger = teXFont.getNextLarger(nextLarger, style);
                }
                CharBox charBox = new CharBox(nextLarger);
                charBox.setShift(((-(charBox.getHeight() + charBox.getDepth())) / 2.0f) - teXEnvironment.getTeXFont().getAxisHeight(teXEnvironment.getStyle()));
                HorizontalBox horizontalBox3 = new HorizontalBox(charBox);
                float italic = nextLarger.getItalic();
                ?? CreateBox = new SpaceAtom(2).createBox(teXEnvironment);
                if (italic > 1.0E-7f && this.subscript == null) {
                    horizontalBox3.add(new StrutBox(italic, 0.0f, 0.0f, 0.0f));
                }
                float height2 = horizontalBox3.getHeight() - teXFont.getSupDrop(teXEnvironmentSupStyle.getStyle());
                f2 = italic;
                depth2 = horizontalBox3.getDepth() + teXFont.getSubDrop(teXEnvironmentSubStyle.getStyle());
                f = height2;
                horizontalBox = horizontalBox3;
                strutBox = CreateBox;
            } else {
                Atom atom4 = this.base;
                if (atom4 instanceof CharSymbol) {
                    CharFont charFont = ((CharSymbol) atom4).getCharFont(teXFont);
                    float italic2 = (((CharSymbol) this.base).isMarkedAsTextSymbol() && teXFont.hasSpace(charFont.fontId)) ? 0.0f : teXFont.getChar(charFont, style).getItalic();
                    if (italic2 > 1.0E-7f && this.subscript == null) {
                        horizontalBox2.add(new StrutBox(italic2, 0.0f, 0.0f, 0.0f));
                        italic2 = 0.0f;
                    }
                    horizontalBox = horizontalBox2;
                    f = 0.0f;
                    strutBox = strutBox3;
                    f2 = italic2;
                    depth2 = 0.0f;
                } else {
                    height = strutBox2.getHeight() - teXFont.getSupDrop(teXEnvironmentSupStyle.getStyle());
                    depth = strutBox2.getDepth();
                    subDrop = teXFont.getSubDrop(teXEnvironmentSubStyle.getStyle());
                }
            }
            atom = this.superscript;
            if (atom != null) {
                Box boxCreateBox = this.subscript.createBox(teXEnvironmentSubStyle);
                boxCreateBox.setShift(Math.max(Math.max(depth2, teXFont.getSub1(style)), boxCreateBox.getHeight() - ((Math.abs(teXFont.getXHeight(style, lastFontId)) * 4.0f) / 5.0f)));
                horizontalBox.add(boxCreateBox);
                horizontalBox.add(strutBox);
                return horizontalBox;
            }
            Box boxCreateBox2 = atom.createBox(teXEnvironmentSupStyle);
            float width = boxCreateBox2.getWidth();
            Atom atom5 = this.subscript;
            if (atom5 != null && this.align == 1) {
                width = Math.max(width, atom5.createBox(teXEnvironmentSubStyle).getWidth());
            }
            HorizontalBox horizontalBox4 = new HorizontalBox(boxCreateBox2, width, this.align);
            horizontalBox4.add(SCRIPT_SPACE.createBox(teXEnvironment));
            float fMax = Math.max(Math.max(f, style == 0 ? teXFont.getSup1(style) : teXEnvironment.crampStyle().getStyle() == style ? teXFont.getSup3(style) : teXFont.getSup2(style)), boxCreateBox2.getDepth() + (Math.abs(teXFont.getXHeight(style, lastFontId)) / 4.0f));
            Atom atom6 = this.subscript;
            if (atom6 == null) {
                horizontalBox4.setShift(-fMax);
                horizontalBox.add(horizontalBox4);
            } else {
                Box boxCreateBox3 = atom6.createBox(teXEnvironmentSubStyle);
                HorizontalBox horizontalBox5 = new HorizontalBox(boxCreateBox3, width, this.align);
                horizontalBox5.add(SCRIPT_SPACE.createBox(teXEnvironment));
                float fMax2 = Math.max(depth2, teXFont.getSub2(style));
                float defaultRuleThickness = teXFont.getDefaultRuleThickness(style);
                float depth3 = ((fMax - boxCreateBox2.getDepth()) + fMax2) - boxCreateBox3.getHeight();
                float f3 = defaultRuleThickness * 4.0f;
                if (depth3 < f3) {
                    fMax += f3 - depth3;
                    float fAbs = ((Math.abs(teXFont.getXHeight(style, lastFontId)) * 4.0f) / 5.0f) - (fMax - boxCreateBox2.getDepth());
                    if (fAbs > 0.0f) {
                        fMax += fAbs;
                        fMax2 -= fAbs;
                    }
                }
                VerticalBox verticalBox = new VerticalBox();
                horizontalBox4.setShift(f2);
                verticalBox.add(horizontalBox4);
                verticalBox.add(new StrutBox(0.0f, ((fMax - boxCreateBox2.getDepth()) + fMax2) - boxCreateBox3.getHeight(), 0.0f, 0.0f));
                verticalBox.add(horizontalBox5);
                verticalBox.setHeight(fMax + boxCreateBox2.getHeight());
                verticalBox.setDepth(fMax2 + boxCreateBox3.getDepth());
                horizontalBox.add(verticalBox);
            }
            horizontalBox.add(strutBox);
            return horizontalBox;
        }
        Box boxCreateBox4 = ((AccentedAtom) atom3).base.createBox(teXEnvironment.crampStyle());
        height = boxCreateBox4.getHeight() - teXFont.getSupDrop(teXEnvironmentSupStyle.getStyle());
        depth = boxCreateBox4.getDepth();
        subDrop = teXFont.getSubDrop(teXEnvironmentSubStyle.getStyle());
        depth2 = depth + subDrop;
        f = height;
        horizontalBox = horizontalBox2;
        strutBox = strutBox3;
        f2 = 0.0f;
        atom = this.superscript;
        if (atom != null) {
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ScriptsAtom scriptsAtom = (ScriptsAtom) obj;
        if (this.align != scriptsAtom.align) {
            return false;
        }
        Atom atom = this.base;
        if (atom == null ? scriptsAtom.base != null : !atom.equals(scriptsAtom.base)) {
            return false;
        }
        Atom atom2 = this.subscript;
        if (atom2 == null ? scriptsAtom.subscript != null : !atom2.equals(scriptsAtom.subscript)) {
            return false;
        }
        Atom atom3 = this.superscript;
        Atom atom4 = scriptsAtom.superscript;
        return atom3 != null ? atom3.equals(atom4) : atom4 == null;
    }

    @Override
    public int getLeftType() {
        return this.base.getLeftType();
    }

    @Override
    public int getRightType() {
        return this.base.getRightType();
    }
}
