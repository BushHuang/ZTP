package org.scilab.forge.jlatexmath.core;

public class TtAtom extends Atom {
    private Atom base;

    public TtAtom(Atom atom) {
        this.base = atom;
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) {
        TeXEnvironment teXEnvironmentCopy = teXEnvironment.copy(teXEnvironment.getTeXFont().copy());
        teXEnvironmentCopy.getTeXFont().setTt(true);
        Box boxCreateBox = this.base.createBox(teXEnvironmentCopy);
        teXEnvironmentCopy.getTeXFont().setTt(false);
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
        Atom atom2 = ((TtAtom) obj).base;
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
