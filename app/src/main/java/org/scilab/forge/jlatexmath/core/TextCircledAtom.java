package org.scilab.forge.jlatexmath.core;

public class TextCircledAtom extends Atom {
    private Atom at;

    public TextCircledAtom(Atom atom) {
        this.at = atom;
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) throws SymbolMappingNotFoundException {
        Box boxCreateBox = SymbolAtom.get("bigcirc").createBox(teXEnvironment);
        boxCreateBox.setShift(SpaceAtom.getFactor(1, teXEnvironment) * (-0.07f));
        HorizontalBox horizontalBox = new HorizontalBox(this.at.createBox(teXEnvironment), boxCreateBox.getWidth(), 2);
        horizontalBox.add(new StrutBox(-horizontalBox.getWidth(), 0.0f, 0.0f, 0.0f));
        horizontalBox.add(boxCreateBox);
        return horizontalBox;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Atom atom = this.at;
        Atom atom2 = ((TextCircledAtom) obj).at;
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
