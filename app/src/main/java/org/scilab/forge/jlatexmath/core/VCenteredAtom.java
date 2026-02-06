package org.scilab.forge.jlatexmath.core;

public class VCenteredAtom extends Atom {
    private final Atom atom;

    public VCenteredAtom(Atom atom) {
        this.atom = atom;
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) {
        Box boxCreateBox = this.atom.createBox(teXEnvironment);
        boxCreateBox.setShift((-((boxCreateBox.getHeight() + boxCreateBox.getDepth()) / 2.0f)) - teXEnvironment.getTeXFont().getAxisHeight(teXEnvironment.getStyle()));
        return new HorizontalBox(boxCreateBox);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Atom atom = this.atom;
        Atom atom2 = ((VCenteredAtom) obj).atom;
        return atom != null ? atom.equals(atom2) : atom2 == null;
    }

    public int hashCode() {
        Atom atom = this.atom;
        if (atom != null) {
            return atom.hashCode();
        }
        return 0;
    }
}
