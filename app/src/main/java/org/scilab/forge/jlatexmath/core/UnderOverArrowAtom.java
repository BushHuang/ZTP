package org.scilab.forge.jlatexmath.core;

public class UnderOverArrowAtom extends Atom {
    private String arrow;
    private Atom base;
    private boolean dble;
    private boolean left;
    private boolean over;

    public UnderOverArrowAtom(Atom atom, boolean z) {
        this.left = false;
        this.dble = false;
        this.base = atom;
        this.over = z;
        this.dble = true;
    }

    public UnderOverArrowAtom(Atom atom, boolean z, boolean z2) {
        this.left = false;
        this.dble = false;
        this.base = atom;
        this.arrow = z ? "leftarrow" : "rightarrow";
        this.left = z;
        this.over = z2;
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) {
        Box boxCreate;
        float f;
        teXEnvironment.getTeXFont();
        teXEnvironment.getStyle();
        Atom atom = this.base;
        Box boxCreateBox = atom != null ? atom.createBox(teXEnvironment) : new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
        float width = new SpaceAtom(3, 1.0f, 0.0f, 0.0f).createBox(teXEnvironment).getWidth();
        if (this.dble) {
            boxCreate = XLeftRightArrowFactory.create(teXEnvironment, boxCreateBox.getWidth());
            f = width * 4.0f;
        } else {
            boxCreate = XLeftRightArrowFactory.create(this.left, teXEnvironment, boxCreateBox.getWidth());
            f = -width;
        }
        VerticalBox verticalBox = new VerticalBox();
        if (this.over) {
            verticalBox.add(boxCreate);
            verticalBox.add(new HorizontalBox(boxCreateBox, boxCreate.getWidth(), 2));
            float depth = verticalBox.getDepth() + verticalBox.getHeight();
            verticalBox.setDepth(boxCreateBox.getDepth());
            verticalBox.setHeight(depth - boxCreateBox.getDepth());
        } else {
            verticalBox.add(new HorizontalBox(boxCreateBox, boxCreate.getWidth(), 2));
            verticalBox.add(new StrutBox(0.0f, f, 0.0f, 0.0f));
            verticalBox.add(boxCreate);
            verticalBox.setDepth((verticalBox.getDepth() + verticalBox.getHeight()) - boxCreateBox.getHeight());
            verticalBox.setHeight(boxCreateBox.getHeight());
        }
        return verticalBox;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Atom atom = this.base;
        Atom atom2 = ((UnderOverArrowAtom) obj).base;
        return atom != null ? atom.equals(atom2) : atom2 == null;
    }

    public int hashCode() {
        Atom atom = this.base;
        if (atom != null) {
            return atom.hashCode();
        }
        return 0;
    }
}
