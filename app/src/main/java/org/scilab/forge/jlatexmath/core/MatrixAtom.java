package org.scilab.forge.jlatexmath.core;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class MatrixAtom extends Atom {
    public static final int ALIGN = 2;
    public static final int ALIGNAT = 3;
    public static final int ALIGNED = 6;
    public static final int ALIGNEDAT = 7;
    public static final int ARRAY = 0;
    public static final int FLALIGN = 4;
    public static final int MATRIX = 1;
    public static final int SMALLMATRIX = 5;
    private boolean isAlign;
    private boolean isAlignat;
    private boolean isFl;
    private boolean isPartial;
    private ArrayOfAtoms matrix;
    private int[] position;
    private boolean spaceAround;
    private int type;
    private Map<Integer, VlineAtom> vlines;
    public static SpaceAtom hsep = new SpaceAtom(0, 1.0f, 0.0f, 0.0f);
    public static SpaceAtom semihsep = new SpaceAtom(0, 0.5f, 0.0f, 0.0f);
    public static SpaceAtom vsep_in = new SpaceAtom(1, 0.0f, 1.0f, 0.0f);
    public static SpaceAtom vsep_ext_top = new SpaceAtom(1, 0.0f, 0.4f, 0.0f);
    public static SpaceAtom vsep_ext_bot = new SpaceAtom(1, 0.0f, 0.4f, 0.0f);
    private static final Box nullBox = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
    private static SpaceAtom align = new SpaceAtom(2);

    public MatrixAtom(ArrayOfAtoms arrayOfAtoms, int i) {
        this(false, arrayOfAtoms, i);
    }

    public MatrixAtom(ArrayOfAtoms arrayOfAtoms, String str) {
        this(false, arrayOfAtoms, str);
    }

    public MatrixAtom(boolean z, ArrayOfAtoms arrayOfAtoms, int i) {
        this(z, arrayOfAtoms, i, false);
    }

    public MatrixAtom(boolean z, ArrayOfAtoms arrayOfAtoms, int i, int i2) {
        this(z, arrayOfAtoms, i, i2, true);
    }

    public MatrixAtom(boolean z, ArrayOfAtoms arrayOfAtoms, int i, int i2, boolean z2) {
        this.vlines = new HashMap();
        this.isPartial = z;
        this.matrix = arrayOfAtoms;
        this.type = i;
        this.spaceAround = z2;
        this.position = new int[arrayOfAtoms.col];
        for (int i3 = 0; i3 < this.matrix.col; i3++) {
            this.position[i3] = i2;
        }
    }

    public MatrixAtom(boolean z, ArrayOfAtoms arrayOfAtoms, int i, boolean z2) {
        this.vlines = new HashMap();
        this.isPartial = z;
        this.matrix = arrayOfAtoms;
        this.type = i;
        this.spaceAround = z2;
        if (i == 1 || i == 5) {
            this.position = new int[this.matrix.col];
            for (int i2 = 0; i2 < this.matrix.col; i2++) {
                this.position[i2] = 2;
            }
            return;
        }
        this.position = new int[arrayOfAtoms.col];
        for (int i3 = 0; i3 < this.matrix.col; i3 += 2) {
            this.position[i3] = 1;
            int i4 = i3 + 1;
            if (i4 < this.matrix.col) {
                this.position[i4] = 0;
            }
        }
    }

    public MatrixAtom(boolean z, ArrayOfAtoms arrayOfAtoms, String str) {
        this(z, arrayOfAtoms, str, false);
    }

    public MatrixAtom(boolean z, ArrayOfAtoms arrayOfAtoms, String str, boolean z2) throws ParseException, NumberFormatException {
        this.vlines = new HashMap();
        this.isPartial = z;
        this.matrix = arrayOfAtoms;
        this.type = 0;
        this.spaceAround = z2;
        parsePositions(new StringBuffer(str));
    }

    private Box generateMulticolumn(TeXEnvironment teXEnvironment, Box[] boxArr, float[] fArr, int i, int i2) {
        MulticolumnAtom multicolumnAtom = (MulticolumnAtom) this.matrix.array.get(i).get(i2);
        int skipped = multicolumnAtom.getSkipped();
        int i3 = i2;
        float width = 0.0f;
        while (i3 < (i2 + skipped) - 1) {
            float f = fArr[i3];
            i3++;
            width += f + boxArr[i3].getWidth();
            if (this.vlines.get(Integer.valueOf(i3)) != null) {
                width += this.vlines.get(Integer.valueOf(i3)).getWidth(teXEnvironment);
            }
        }
        float f2 = width + fArr[i3];
        multicolumnAtom.setWidth(multicolumnAtom.createBox(teXEnvironment).getWidth() <= f2 ? f2 : 0.0f);
        return multicolumnAtom.createBox(teXEnvironment);
    }

    private void parsePositions(StringBuffer stringBuffer) throws ParseException, NumberFormatException {
        int pos;
        int length = stringBuffer.length();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < length) {
            char cCharAt = stringBuffer.charAt(i);
            if (cCharAt != '\t' && cCharAt != ' ') {
                if (cCharAt == '*') {
                    int i2 = i + 1;
                    TeXParser teXParser = new TeXParser(this.isPartial, stringBuffer.substring(i2), new TeXFormula(), false);
                    String[] optsArgs = teXParser.getOptsArgs(2, 0);
                    pos = i2 + teXParser.getPos();
                    int i3 = Integer.parseInt(optsArgs[1]);
                    String str = "";
                    for (int i4 = 0; i4 < i3; i4++) {
                        str = str + optsArgs[2];
                    }
                    stringBuffer.insert(pos, str);
                    length = stringBuffer.length();
                } else if (cCharAt == '@') {
                    int i5 = i + 1;
                    TeXParser teXParser2 = new TeXParser(this.isPartial, stringBuffer.substring(i5), new TeXFormula(), false);
                    Atom argument = teXParser2.getArgument();
                    this.matrix.col++;
                    for (int i6 = 0; i6 < this.matrix.row; i6++) {
                        this.matrix.array.get(i6).add(arrayList.size(), argument);
                    }
                    arrayList.add(5);
                    pos = i5 + teXParser2.getPos();
                } else if (cCharAt == 'c') {
                    arrayList.add(2);
                } else if (cCharAt == 'l') {
                    arrayList.add(0);
                } else if (cCharAt == 'r') {
                    arrayList.add(1);
                } else if (cCharAt != '|') {
                    arrayList.add(2);
                } else {
                    int i7 = 1;
                    while (true) {
                        i++;
                        if (i >= length) {
                            break;
                        }
                        if (stringBuffer.charAt(i) != '|') {
                            i--;
                            break;
                        }
                        i7++;
                    }
                    this.vlines.put(Integer.valueOf(arrayList.size()), new VlineAtom(i7));
                }
                i = pos - 1;
            }
            i++;
        }
        for (int size = arrayList.size(); size < this.matrix.col; size++) {
            arrayList.add(2);
        }
        if (arrayList.size() == 0) {
            this.position = new int[]{2};
            return;
        }
        Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[0]);
        this.position = new int[numArr.length];
        for (int i8 = 0; i8 < numArr.length; i8++) {
            this.position[i8] = numArr[i8].intValue();
        }
    }

    @Override
    public Box createBox(TeXEnvironment teXEnvironment) {
        TeXEnvironment teXEnvironment2;
        VerticalBox verticalBox;
        float f;
        Box box;
        HorizontalBox horizontalBox;
        int i;
        Box box2;
        Integer num;
        TeXEnvironment teXEnvironment3;
        float[] fArr;
        boolean zHasRightVline;
        int i2;
        int i3;
        Atom atom;
        int i4 = this.matrix.row;
        int i5 = this.matrix.col;
        Integer num2 = 0;
        Box[][] boxArr = (Box[][]) Array.newInstance((Class<?>) Box.class, i4, i5);
        float[] fArr2 = new float[i4];
        float[] fArr3 = new float[i4];
        float[] fArr4 = new float[i5];
        float defaultRuleThickness = teXEnvironment.getTeXFont().getDefaultRuleThickness(teXEnvironment.getStyle());
        if (this.type == 5) {
            TeXEnvironment teXEnvironmentCopy = teXEnvironment.copy();
            teXEnvironmentCopy.setStyle(4);
            teXEnvironment2 = teXEnvironmentCopy;
        } else {
            teXEnvironment2 = teXEnvironment;
        }
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < i4; i6++) {
            fArr2[i6] = 0.0f;
            fArr3[i6] = 0.0f;
            int i7 = 0;
            while (i7 < i5) {
                try {
                    atom = this.matrix.array.get(i6).get(i7);
                } catch (Exception unused) {
                    boxArr[i6][i7 - 1].type = 11;
                    i7 = i5 - 1;
                    atom = null;
                }
                boxArr[i6][i7] = atom == null ? nullBox : atom.createBox(teXEnvironment2);
                fArr2[i6] = Math.max(boxArr[i6][i7].getDepth(), fArr2[i6]);
                fArr3[i6] = Math.max(boxArr[i6][i7].getHeight(), fArr3[i6]);
                if (boxArr[i6][i7].type != 12) {
                    fArr4[i7] = Math.max(boxArr[i6][i7].getWidth(), fArr4[i7]);
                } else {
                    MulticolumnAtom multicolumnAtom = (MulticolumnAtom) atom;
                    multicolumnAtom.setRowColumn(i6, i7);
                    arrayList.add(multicolumnAtom);
                }
                i7++;
            }
        }
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            MulticolumnAtom multicolumnAtom2 = (MulticolumnAtom) arrayList.get(i8);
            int col = multicolumnAtom2.getCol();
            int row = multicolumnAtom2.getRow();
            int skipped = multicolumnAtom2.getSkipped();
            int i9 = col;
            float f2 = 0.0f;
            while (true) {
                i3 = col + skipped;
                if (i9 >= i3) {
                    break;
                }
                f2 += fArr4[i9];
                i9++;
            }
            if (boxArr[row][col].getWidth() > f2) {
                float width = (boxArr[row][col].getWidth() - f2) / skipped;
                while (col < i3) {
                    fArr4[col] = fArr4[col] + width;
                    col++;
                }
            }
        }
        float f3 = 0.0f;
        for (int i10 = 0; i10 < i5; i10++) {
            f3 += fArr4[i10];
        }
        Box[] columnSep = getColumnSep(teXEnvironment2, f3);
        float width2 = f3;
        for (int i11 = 0; i11 < i5 + 1; i11++) {
            width2 += columnSep[i11].getWidth();
            if (this.vlines.get(Integer.valueOf(i11)) != null) {
                width2 += this.vlines.get(Integer.valueOf(i11)).getWidth(teXEnvironment2);
            }
        }
        VerticalBox verticalBox2 = new VerticalBox();
        Box boxCreateBox = vsep_in.createBox(teXEnvironment2);
        verticalBox2.add(vsep_ext_top.createBox(teXEnvironment2));
        boxCreateBox.getHeight();
        int i12 = 0;
        while (i12 < i4) {
            HorizontalBox horizontalBox2 = new HorizontalBox();
            int i13 = 0;
            while (i13 < i5) {
                int i14 = i4;
                int i15 = boxArr[i12][i13].type;
                VerticalBox verticalBox3 = verticalBox2;
                if (i15 != -1) {
                    switch (i15) {
                        case 11:
                            f = width2;
                            float textwidth = teXEnvironment2.getTextwidth();
                            if (textwidth == Float.POSITIVE_INFINITY) {
                                textwidth = fArr4[i13];
                            }
                            HorizontalBox horizontalBox3 = new HorizontalBox(boxArr[i12][i13], textwidth, 0);
                            i13 = i5 - 1;
                            i = i12;
                            box2 = boxCreateBox;
                            fArr = fArr4;
                            horizontalBox2 = horizontalBox3;
                            num = num2;
                            i2 = 1;
                            teXEnvironment3 = teXEnvironment2;
                            break;
                        case 12:
                            f = width2;
                            if (i13 != 0) {
                                box = boxCreateBox;
                            } else if (this.vlines.get(num2) != null) {
                                VlineAtom vlineAtom = this.vlines.get(num2);
                                vlineAtom.setHeight(fArr3[i12] + fArr2[i12] + boxCreateBox.getHeight());
                                vlineAtom.setShift(fArr2[i12] + (boxCreateBox.getHeight() / 2.0f));
                                Box boxCreateBox2 = vlineAtom.createBox(teXEnvironment2);
                                box = boxCreateBox;
                                horizontalBox2.add(new HorizontalBox(boxCreateBox2, columnSep[0].getWidth() + boxCreateBox2.getWidth(), 0));
                            } else {
                                box = boxCreateBox;
                                horizontalBox2.add(columnSep[0]);
                            }
                            if (boxArr[i12][i13].type == -1) {
                                horizontalBox2.add(new HorizontalBox(boxArr[i12][i13], fArr4[i13], this.position[i13]));
                                horizontalBox = horizontalBox2;
                                i = i12;
                                fArr = fArr4;
                                box2 = box;
                                zHasRightVline = true;
                                num = num2;
                                teXEnvironment3 = teXEnvironment2;
                            } else {
                                int i16 = i13;
                                horizontalBox = horizontalBox2;
                                i = i12;
                                box2 = box;
                                num = num2;
                                teXEnvironment3 = teXEnvironment2;
                                fArr = fArr4;
                                Box boxGenerateMulticolumn = generateMulticolumn(teXEnvironment2, columnSep, fArr4, i, i16);
                                MulticolumnAtom multicolumnAtom3 = (MulticolumnAtom) this.matrix.array.get(i).get(i16);
                                int skipped2 = (multicolumnAtom3.getSkipped() - 1) + i16;
                                horizontalBox.add(boxGenerateMulticolumn);
                                zHasRightVline = multicolumnAtom3.hasRightVline();
                                i13 = skipped2;
                            }
                            if (zHasRightVline) {
                                int i17 = i13 + 1;
                                if (this.vlines.get(Integer.valueOf(i17)) != null) {
                                    VlineAtom vlineAtom2 = this.vlines.get(Integer.valueOf(i17));
                                    vlineAtom2.setHeight(fArr3[i] + fArr2[i] + box2.getHeight());
                                    vlineAtom2.setShift(fArr2[i] + (box2.getHeight() / 2.0f));
                                    Box boxCreateBox3 = vlineAtom2.createBox(teXEnvironment3);
                                    if (i13 < i5 - 1) {
                                        horizontalBox.add(new HorizontalBox(boxCreateBox3, columnSep[i17].getWidth() + boxCreateBox3.getWidth(), 2));
                                    } else {
                                        horizontalBox.add(new HorizontalBox(boxCreateBox3, columnSep[i17].getWidth() + boxCreateBox3.getWidth(), 1));
                                    }
                                } else {
                                    horizontalBox.add(columnSep[i13 + 1]);
                                }
                                horizontalBox2 = horizontalBox;
                                i2 = 1;
                                break;
                            }
                        case 13:
                            HlineAtom hlineAtom = (HlineAtom) this.matrix.array.get(i12).get(i13);
                            hlineAtom.setWidth(width2);
                            if (i12 >= 1) {
                                f = width2;
                                if (this.matrix.array.get(i12 - 1).get(i13) instanceof HlineAtom) {
                                    horizontalBox2.add(new StrutBox(0.0f, defaultRuleThickness * 2.0f, 0.0f, 0.0f));
                                    hlineAtom.setShift(((-boxCreateBox.getHeight()) / 2.0f) + defaultRuleThickness);
                                }
                                horizontalBox2.add(hlineAtom.createBox(teXEnvironment2));
                                i = i12;
                                box2 = boxCreateBox;
                                fArr = fArr4;
                                i13 = i5;
                                num = num2;
                                i2 = 1;
                                teXEnvironment3 = teXEnvironment2;
                                break;
                            } else {
                                f = width2;
                            }
                            hlineAtom.setShift((-boxCreateBox.getHeight()) / 2.0f);
                            horizontalBox2.add(hlineAtom.createBox(teXEnvironment2));
                            i = i12;
                            box2 = boxCreateBox;
                            fArr = fArr4;
                            i13 = i5;
                            num = num2;
                            i2 = 1;
                            teXEnvironment3 = teXEnvironment2;
                        default:
                            i = i12;
                            box2 = boxCreateBox;
                            fArr = fArr4;
                            f = width2;
                            num = num2;
                            i2 = 1;
                            teXEnvironment3 = teXEnvironment2;
                            break;
                    }
                }
                i13 += i2;
                i12 = i;
                teXEnvironment2 = teXEnvironment3;
                verticalBox2 = verticalBox3;
                i4 = i14;
                width2 = f;
                boxCreateBox = box2;
                num2 = num;
                fArr4 = fArr;
            }
            Box box3 = boxCreateBox;
            float[] fArr5 = fArr4;
            int i18 = i4;
            float f4 = width2;
            VerticalBox verticalBox4 = verticalBox2;
            Integer num3 = num2;
            HorizontalBox horizontalBox4 = horizontalBox2;
            int i19 = i12;
            TeXEnvironment teXEnvironment4 = teXEnvironment2;
            if (boxArr[i19][0].type != 13) {
                horizontalBox4.setHeight(fArr3[i19]);
                horizontalBox4.setDepth(fArr2[i19]);
                verticalBox = verticalBox4;
                verticalBox.add(horizontalBox4);
                boxCreateBox = box3;
                if (i19 < i18 - 1) {
                    verticalBox.add(boxCreateBox);
                }
            } else {
                verticalBox = verticalBox4;
                boxCreateBox = box3;
                verticalBox.add(horizontalBox4);
            }
            int i20 = i19 + 1;
            verticalBox2 = verticalBox;
            i12 = i20;
            teXEnvironment2 = teXEnvironment4;
            i4 = i18;
            width2 = f4;
            num2 = num3;
            fArr4 = fArr5;
        }
        TeXEnvironment teXEnvironment5 = teXEnvironment2;
        VerticalBox verticalBox5 = verticalBox2;
        verticalBox5.add(vsep_ext_bot.createBox(teXEnvironment5));
        float height = verticalBox5.getHeight() + verticalBox5.getDepth();
        float axisHeight = teXEnvironment5.getTeXFont().getAxisHeight(teXEnvironment5.getStyle());
        float f5 = height / 2.0f;
        verticalBox5.setHeight(f5 + axisHeight);
        verticalBox5.setDepth(f5 - axisHeight);
        return verticalBox5;
    }

    public boolean equals(Object obj) {
        ArrayOfAtoms arrayOfAtoms;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MatrixAtom matrixAtom = (MatrixAtom) obj;
        ArrayOfAtoms arrayOfAtoms2 = this.matrix;
        return (arrayOfAtoms2 == null || (arrayOfAtoms = matrixAtom.matrix) == null) ? super.equals(obj) : arrayOfAtoms2.equals(arrayOfAtoms);
    }

    public Box[] getColumnSep(TeXEnvironment teXEnvironment, float f) {
        int i = this.matrix.row;
        int i2 = this.matrix.col;
        Box[] boxArr = new Box[i2 + 1];
        float textwidth = teXEnvironment.getTextwidth();
        int i3 = this.type;
        if (i3 == 6 || i3 == 7) {
            textwidth = Float.POSITIVE_INFINITY;
        }
        int i4 = 2;
        int i5 = 1;
        switch (this.type) {
            case 0:
                if (this.position[0] == 5) {
                    boxArr[1] = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    i4 = 1;
                }
                if (this.spaceAround) {
                    boxArr[0] = semihsep.createBox(teXEnvironment);
                } else {
                    boxArr[0] = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
                }
                boxArr[i2] = boxArr[0];
                Box boxCreateBox = hsep.createBox(teXEnvironment);
                while (i4 < i2) {
                    if (this.position[i4] == 5) {
                        boxArr[i4] = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
                        int i6 = i4 + 1;
                        boxArr[i6] = boxArr[i4];
                        i4 = i6;
                    } else {
                        boxArr[i4] = boxCreateBox;
                    }
                    i4++;
                }
                return boxArr;
            case 1:
            case 5:
                boxArr[0] = nullBox;
                boxArr[i2] = boxArr[0];
                Box boxCreateBox2 = hsep.createBox(teXEnvironment);
                while (i5 < i2) {
                    boxArr[i5] = boxCreateBox2;
                    i5++;
                }
                return boxArr;
            case 2:
            case 6:
                Box boxCreateBox3 = align.createBox(teXEnvironment);
                Box strutBox = textwidth != Float.POSITIVE_INFINITY ? new StrutBox(Math.max(((textwidth - f) - ((i2 / 2) * boxCreateBox3.getWidth())) / ((float) Math.floor((i2 + 3) / 2)), 0.0f), 0.0f, 0.0f, 0.0f) : hsep.createBox(teXEnvironment);
                boxArr[i2] = strutBox;
                for (int i7 = 0; i7 < i2; i7++) {
                    if (i7 % 2 == 0) {
                        boxArr[i7] = strutBox;
                    } else {
                        boxArr[i7] = boxCreateBox3;
                    }
                }
                break;
            case 3:
            case 7:
                float fMax = textwidth != Float.POSITIVE_INFINITY ? Math.max((textwidth - f) / 2.0f, 0.0f) : 0.0f;
                Box boxCreateBox4 = align.createBox(teXEnvironment);
                Box box = nullBox;
                boxArr[0] = new StrutBox(fMax, 0.0f, 0.0f, 0.0f);
                boxArr[i2] = boxArr[0];
                while (i5 < i2) {
                    if (i5 % 2 == 0) {
                        boxArr[i5] = box;
                    } else {
                        boxArr[i5] = boxCreateBox4;
                    }
                    i5++;
                }
                break;
            case 4:
                Box boxCreateBox5 = align.createBox(teXEnvironment);
                Box strutBox2 = textwidth != Float.POSITIVE_INFINITY ? new StrutBox(Math.max(((textwidth - f) - ((i2 / 2) * boxCreateBox5.getWidth())) / ((float) Math.floor((i2 - 1) / 2)), 0.0f), 0.0f, 0.0f, 0.0f) : hsep.createBox(teXEnvironment);
                boxArr[0] = nullBox;
                boxArr[i2] = boxArr[0];
                while (i5 < i2) {
                    if (i5 % 2 == 0) {
                        boxArr[i5] = strutBox2;
                    } else {
                        boxArr[i5] = boxCreateBox5;
                    }
                    i5++;
                }
                break;
        }
        if (textwidth == Float.POSITIVE_INFINITY) {
            boxArr[0] = nullBox;
            boxArr[i2] = boxArr[0];
        }
        return boxArr;
    }
}
