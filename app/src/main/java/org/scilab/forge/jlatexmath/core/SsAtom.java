package org.scilab.forge.jlatexmath.core;

public class SsAtom extends Atom {
    private Atom base;

    public SsAtom(Atom atom) {
        this.base = atom;
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) {
        TeXEnvironment teXEnvironmentCopy = teXEnvironment.copy(teXEnvironment.getTeXFont().copy());
        teXEnvironmentCopy.getTeXFont().setSs(true);
        Box boxCreateBox = this.base.createBox(teXEnvironmentCopy);
        teXEnvironmentCopy.getTeXFont().setSs(false);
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
        Atom atom2 = ((SsAtom) obj).base;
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
