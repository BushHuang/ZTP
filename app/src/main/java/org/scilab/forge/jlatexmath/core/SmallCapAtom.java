package org.scilab.forge.jlatexmath.core;

public class SmallCapAtom extends Atom {
    protected Atom base;

    public SmallCapAtom(Atom atom) {
        this.base = atom;
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) {
        boolean smallCap = teXEnvironment.getSmallCap();
        teXEnvironment.setSmallCap(true);
        Box boxCreateBox = this.base.createBox(teXEnvironment);
        teXEnvironment.setSmallCap(smallCap);
        return boxCreateBox;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Atom atom = this.base;
        Atom atom2 = ((SmallCapAtom) obj).base;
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
