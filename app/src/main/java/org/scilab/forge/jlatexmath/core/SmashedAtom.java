package org.scilab.forge.jlatexmath.core;

public class SmashedAtom extends Atom {
    private Atom at;
    private boolean d;
    private boolean h;

    public SmashedAtom(Atom atom, String str) {
        this.h = true;
        this.d = true;
        this.at = atom;
        if ("t".equals(str)) {
            this.d = false;
        } else if ("b".equals(str)) {
            this.h = false;
        }
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) {
        Box boxCreateBox = this.at.createBox(teXEnvironment);
        if (this.h) {
            boxCreateBox.setHeight(0.0f);
        }
        if (this.d) {
            boxCreateBox.setDepth(0.0f);
        }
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
        Atom atom2 = ((SmashedAtom) obj).at;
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
