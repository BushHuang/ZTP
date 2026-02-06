package org.scilab.forge.jlatexmath.core;

public class TextStyleAtom extends Atom {
    private Atom at;
    private String style;

    public TextStyleAtom(Atom atom, String str) {
        this.style = str;
        this.at = atom;
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) {
        String textStyle = teXEnvironment.getTextStyle();
        teXEnvironment.setTextStyle(this.style);
        Box boxCreateBox = this.at.createBox(teXEnvironment);
        teXEnvironment.setTextStyle(textStyle);
        return boxCreateBox;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Atom atom = this.at;
        Atom atom2 = ((TextStyleAtom) obj).at;
        return atom != null ? atom.equals(atom2) : atom2 == null;
    }

    public int hashCode() {
        Atom atom = this.at;
        if (atom != null) {
            return atom.hashCode();
        }
        return 0;
    }
}
