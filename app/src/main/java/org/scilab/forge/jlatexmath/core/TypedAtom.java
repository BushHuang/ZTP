package org.scilab.forge.jlatexmath.core;

public class TypedAtom extends Atom {
    private final Atom atom;
    private final int leftType;
    private final int rightType;

    public TypedAtom(int i, int i2, Atom atom) {
        this.leftType = i;
        this.rightType = i2;
        this.atom = atom;
        this.type_limits = atom.type_limits;
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) {
        return this.atom.createBox(teXEnvironment);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Atom atom = this.atom;
        Atom atom2 = ((TypedAtom) obj).atom;
        return atom != null ? atom.equals(atom2) : atom2 == null;
    }

    public Atom getBase() {
        this.atom.type_limits = this.type_limits;
        return this.atom;
    }

    @Override
    public int getLeftType() {
        return this.leftType;
    }

    @Override
    public int getRightType() {
        return this.rightType;
    }
}
