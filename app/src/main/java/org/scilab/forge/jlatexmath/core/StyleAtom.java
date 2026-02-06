package org.scilab.forge.jlatexmath.core;

public class StyleAtom extends Atom {
    private Atom at;
    private int style;

    public StyleAtom(int i, Atom atom) {
        this.style = i;
        this.at = atom;
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) {
        int style = teXEnvironment.getStyle();
        teXEnvironment.setStyle(this.style);
        Box boxCreateBox = this.at.createBox(teXEnvironment);
        teXEnvironment.setStyle(style);
        return boxCreateBox;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        StyleAtom styleAtom = (StyleAtom) obj;
        if (this.style != styleAtom.style) {
            return false;
        }
        Atom atom = this.at;
        Atom atom2 = styleAtom.at;
        return atom != null ? atom.equals(atom2) : atom2 == null;
    }
}
