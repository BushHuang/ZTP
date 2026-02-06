package org.scilab.forge.jlatexmath.core;

public class ResizeAtom extends Atom {
    private Atom base;
    private float h;
    private int hunit;
    private boolean keepaspectratio;
    private float w;
    private int wunit;

    public ResizeAtom(Atom atom, String str, String str2, boolean z) {
        this.type = atom.type;
        this.base = atom;
        this.keepaspectratio = z;
        float[] length = SpaceAtom.getLength(str == null ? "" : str);
        float[] length2 = SpaceAtom.getLength(str2 == null ? "" : str2);
        if (length.length != 2) {
            this.wunit = -1;
        } else {
            this.wunit = (int) length[0];
            this.w = length[1];
        }
        if (length2.length != 2) {
            this.hunit = -1;
        } else {
            this.hunit = (int) length2[0];
            this.h = length2[1];
        }
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) {
        double dMin;
        double d;
        double d2;
        Box boxCreateBox = this.base.createBox(teXEnvironment);
        if (this.wunit == -1 && this.hunit == -1) {
            return boxCreateBox;
        }
        int i = this.wunit;
        if (i == -1 || this.hunit == -1) {
            dMin = (this.wunit == -1 || this.hunit != -1) ? (this.h * SpaceAtom.getFactor(this.hunit, teXEnvironment)) / boxCreateBox.height : (this.w * SpaceAtom.getFactor(r0, teXEnvironment)) / boxCreateBox.width;
        } else {
            double factor = (this.w * SpaceAtom.getFactor(i, teXEnvironment)) / boxCreateBox.width;
            double factor2 = (this.h * SpaceAtom.getFactor(this.hunit, teXEnvironment)) / boxCreateBox.height;
            if (!this.keepaspectratio) {
                d = factor2;
                d2 = factor;
                return new ScaleBox(boxCreateBox, d2, d);
            }
            dMin = Math.min(factor, factor2);
        }
        d2 = dMin;
        d = d2;
        return new ScaleBox(boxCreateBox, d2, d);
    }

    @Override
    public int getLeftType() {
        return this.base.getLeftType();
    }

    @Override
    public int getRightType() {
        return this.base.getRightType();
    }
}
