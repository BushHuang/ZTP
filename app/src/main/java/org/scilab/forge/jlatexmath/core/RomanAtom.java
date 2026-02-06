package org.scilab.forge.jlatexmath.core;

public class RomanAtom extends Atom {
    protected Atom base;

    public RomanAtom(Atom atom) {
        this.base = atom;
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) {
        if (this.base == null) {
            return new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
        }
        TeXEnvironment teXEnvironmentCopy = teXEnvironment.copy(teXEnvironment.getTeXFont().copy());
        teXEnvironmentCopy.getTeXFont().setRoman(true);
        return this.base.createBox(teXEnvironmentCopy);
    }

    public boolean equals(Object obj) {
        Atom atom;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RomanAtom romanAtom = (RomanAtom) obj;
        Atom atom2 = this.base;
        return (atom2 == null || (atom = romanAtom.base) == null) ? super.equals(obj) : atom2.equals(atom);
    }
}
