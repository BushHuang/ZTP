package org.scilab.forge.jlatexmath.core;

import java.util.HashMap;
import java.util.Map;

public class SpaceAtom extends Atom {
    private static Map<String, Integer> sUnits;
    private static UnitConversion[] unitConversions;
    private boolean blankSpace;
    private int blankType;
    private int dUnit;
    private float depth;
    private int hUnit;
    private float height;
    private int wUnit;
    private float width;

    private static class BPUnitConversion implements UnitConversion {
        private BPUnitConversion() {
        }

        @Override
        public float getPixelConversion(TeXEnvironment teXEnvironment) {
            return TeXFormula.PIXELS_PER_POINT / teXEnvironment.getSize();
        }
    }

    private static class CCUnitConversion implements UnitConversion {
        private CCUnitConversion() {
        }

        @Override
        public float getPixelConversion(TeXEnvironment teXEnvironment) {
            return (TeXFormula.PIXELS_PER_POINT * 12.792419f) / teXEnvironment.getSize();
        }
    }

    private static class CMUnitConversion implements UnitConversion {
        private CMUnitConversion() {
        }

        @Override
        public float getPixelConversion(TeXEnvironment teXEnvironment) {
            return (TeXFormula.PIXELS_PER_POINT * 28.346457f) / teXEnvironment.getSize();
        }
    }

    private static class DDUnitConversion implements UnitConversion {
        private DDUnitConversion() {
        }

        @Override
        public float getPixelConversion(TeXEnvironment teXEnvironment) {
            return (TeXFormula.PIXELS_PER_POINT * 1.0660349f) / teXEnvironment.getSize();
        }
    }

    private static class EMUnitConversion implements UnitConversion {
        private EMUnitConversion() {
        }

        @Override
        public float getPixelConversion(TeXEnvironment teXEnvironment) {
            return teXEnvironment.getTeXFont().getEM(teXEnvironment.getStyle());
        }
    }

    private static class EXUnitConversion implements UnitConversion {
        private EXUnitConversion() {
        }

        @Override
        public float getPixelConversion(TeXEnvironment teXEnvironment) {
            return teXEnvironment.getTeXFont().getXHeight(teXEnvironment.getStyle(), teXEnvironment.getLastFontId());
        }
    }

    private static class INUnitConversion implements UnitConversion {
        private INUnitConversion() {
        }

        @Override
        public float getPixelConversion(TeXEnvironment teXEnvironment) {
            return (TeXFormula.PIXELS_PER_POINT * 72.0f) / teXEnvironment.getSize();
        }
    }

    private static class MMUnitConversion implements UnitConversion {
        private MMUnitConversion() {
        }

        @Override
        public float getPixelConversion(TeXEnvironment teXEnvironment) {
            return (TeXFormula.PIXELS_PER_POINT * 2.8346457f) / teXEnvironment.getSize();
        }
    }

    private static class MUUnitConversion implements UnitConversion {
        private MUUnitConversion() {
        }

        @Override
        public float getPixelConversion(TeXEnvironment teXEnvironment) {
            TeXFont teXFont = teXEnvironment.getTeXFont();
            return teXFont.getQuad(teXEnvironment.getStyle(), teXFont.getMuFontId()) / 18.0f;
        }
    }

    private static class PICAUnitConversion implements UnitConversion {
        private PICAUnitConversion() {
        }

        @Override
        public float getPixelConversion(TeXEnvironment teXEnvironment) {
            return (TeXFormula.PIXELS_PER_POINT * 12.0f) / teXEnvironment.getSize();
        }
    }

    private static class PIXELUnitConversion implements UnitConversion {
        private PIXELUnitConversion() {
        }

        @Override
        public float getPixelConversion(TeXEnvironment teXEnvironment) {
            return 1.0f / teXEnvironment.getSize();
        }
    }

    private static class PTUnitConversion implements UnitConversion {
        private PTUnitConversion() {
        }

        @Override
        public float getPixelConversion(TeXEnvironment teXEnvironment) {
            return (TeXFormula.PIXELS_PER_POINT * 0.996264f) / teXEnvironment.getSize();
        }
    }

    private static class SPUnitConversion implements UnitConversion {
        private SPUnitConversion() {
        }

        @Override
        public float getPixelConversion(TeXEnvironment teXEnvironment) {
            return (TeXFormula.PIXELS_PER_POINT * 65536.0f) / teXEnvironment.getSize();
        }
    }

    private interface UnitConversion {
        float getPixelConversion(TeXEnvironment teXEnvironment);
    }

    static {
        unitConversions = new UnitConversion[]{new EMUnitConversion(), new EXUnitConversion(), new PIXELUnitConversion(), new BPUnitConversion(), new PICAUnitConversion(), new MUUnitConversion(), new CMUnitConversion(), new MMUnitConversion(), new INUnitConversion(), new SPUnitConversion(), new PTUnitConversion(), new DDUnitConversion(), new CCUnitConversion()};
        HashMap map = new HashMap();
        sUnits = map;
        map.put("em", 0);
        sUnits.put("ex", 1);
        sUnits.put("px", 2);
        sUnits.put("pix", 2);
        sUnits.put("pixel", 2);
        sUnits.put("pt", 10);
        sUnits.put("bp", 3);
        sUnits.put("pica", 4);
        sUnits.put("pc", 4);
        sUnits.put("mu", 5);
        sUnits.put("cm", 6);
        sUnits.put("mm", 7);
        sUnits.put("in", 8);
        sUnits.put("sp", 9);
        sUnits.put("dd", 11);
        sUnits.put("cc", 12);
    }

    public SpaceAtom() {
        this.blankSpace = true;
    }

    public SpaceAtom(int i) {
        this.blankSpace = true;
        this.blankType = i;
    }

    public SpaceAtom(int i, float f, float f2, float f3) throws InvalidUnitException {
        checkUnit(i);
        this.wUnit = i;
        this.hUnit = i;
        this.dUnit = i;
        this.width = f;
        this.height = f2;
        this.depth = f3;
    }

    public SpaceAtom(int i, float f, int i2, float f2, int i3, float f3) throws InvalidUnitException {
        checkUnit(i);
        checkUnit(i2);
        checkUnit(i3);
        this.wUnit = i;
        this.hUnit = i2;
        this.dUnit = i3;
        this.width = f;
        this.height = f2;
        this.depth = f3;
    }

    public static void checkUnit(int i) throws InvalidUnitException {
        if (i < 0 || i >= unitConversions.length) {
            throw new InvalidUnitException();
        }
    }

    public static float getFactor(int i, TeXEnvironment teXEnvironment) {
        return unitConversions[i].getPixelConversion(teXEnvironment);
    }

    public static float[] getLength(String str) {
        if (str == null) {
            return new float[]{2.0f, 0.0f};
        }
        int i = 0;
        while (i < str.length() && !Character.isLetter(str.charAt(i))) {
            i++;
        }
        try {
            return new float[]{i != str.length() ? getUnit(str.substring(i).toLowerCase()) : 2, Float.parseFloat(str.substring(0, i))};
        } catch (NumberFormatException unused) {
            return new float[]{Float.NaN};
        }
    }

    public static int getUnit(String str) {
        Integer num = sUnits.get(str);
        if (num == null) {
            return 2;
        }
        return num.intValue();
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) {
        if (!this.blankSpace) {
            return new StrutBox(this.width * getFactor(this.wUnit, teXEnvironment), this.height * getFactor(this.hUnit, teXEnvironment), this.depth * getFactor(this.dUnit, teXEnvironment), 0.0f);
        }
        int i = this.blankType;
        if (i == 0) {
            return new StrutBox(teXEnvironment.getSpace(), 0.0f, 0.0f, 0.0f);
        }
        if (i < 0) {
            i = -i;
        }
        Box box = i == 1 ? Glue.get(7, 1, teXEnvironment) : i == 2 ? Glue.get(2, 1, teXEnvironment) : Glue.get(3, 1, teXEnvironment);
        if (this.blankType < 0) {
            box.negWidth();
        }
        return box;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SpaceAtom spaceAtom = (SpaceAtom) obj;
        return (this.blankSpace && spaceAtom.blankSpace) ? this.blankType == spaceAtom.blankType : super.equals(obj);
    }
}
