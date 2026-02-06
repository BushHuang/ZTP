package org.apache.commons.compress.compressors.bzip2;

import java.util.BitSet;
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream;

class BlockSort {
    private static final int CLEARMASK = -2097153;
    private static final int DEPTH_THRESH = 10;
    private static final int FALLBACK_QSORT_SMALL_THRESH = 10;
    private static final int FALLBACK_QSORT_STACK_SIZE = 100;
    private static final int[] INCS = {1, 4, 13, 40, 121, 364, 1093, 3280, 9841, 29524, 88573, 265720, 797161, 2391484};
    private static final int QSORT_STACK_SIZE = 1000;
    private static final int SETMASK = 2097152;
    private static final int SMALL_THRESH = 20;
    private static final int STACK_SIZE = 1000;
    private static final int WORK_FACTOR = 30;
    private int[] eclass;
    private boolean firstAttempt;
    private final char[] quadrant;
    private int workDone;
    private int workLimit;
    private final int[] stack_ll = new int[1000];
    private final int[] stack_hh = new int[1000];
    private final int[] stack_dd = new int[1000];
    private final int[] mainSort_runningOrder = new int[256];
    private final int[] mainSort_copy = new int[256];
    private final boolean[] mainSort_bigDone = new boolean[256];
    private final int[] ftab = new int[65537];

    BlockSort(BZip2CompressorOutputStream.Data data) {
        this.quadrant = data.sfmap;
    }

    private void fallbackQSort3(int[] iArr, int[] iArr2, int i, int i2) {
        int i3;
        char c = 0;
        fpush(0, i, i2);
        long j = 0;
        int i4 = 1;
        long j2 = 0;
        int i5 = 1;
        while (i5 > 0) {
            i5--;
            int[] iArrFpop = fpop(i5);
            int i6 = iArrFpop[c];
            int i7 = iArrFpop[i4];
            if (i7 - i6 < 10) {
                fallbackSimpleSort(iArr, iArr2, i6, i7);
            } else {
                j2 = ((j2 * 7621) + 1) % 32768;
                long j3 = j2 % 3;
                long j4 = j3 == j ? iArr2[iArr[i6]] : j3 == 1 ? iArr2[iArr[(i6 + i7) >>> i4]] : iArr2[iArr[i7]];
                int i8 = i7;
                int i9 = i8;
                int i10 = i6;
                int i11 = i10;
                while (true) {
                    if (i11 <= i8) {
                        int i12 = iArr2[iArr[i11]] - ((int) j4);
                        if (i12 == 0) {
                            fswap(iArr, i11, i10);
                            i10++;
                            i11++;
                        } else if (i12 <= 0) {
                            i11++;
                        }
                    }
                    i3 = i9;
                    while (i11 <= i8) {
                        int i13 = iArr2[iArr[i8]] - ((int) j4);
                        if (i13 == 0) {
                            fswap(iArr, i8, i3);
                            i3--;
                        } else if (i13 < 0) {
                            break;
                        }
                        i8--;
                    }
                    if (i11 > i8) {
                        break;
                    }
                    fswap(iArr, i11, i8);
                    i11++;
                    i8--;
                    i9 = i3;
                }
                if (i3 >= i10) {
                    int iFmin = fmin(i10 - i6, i11 - i10);
                    fvswap(iArr, i6, i11 - iFmin, iFmin);
                    int i14 = i7 - i3;
                    int i15 = i3 - i8;
                    int iFmin2 = fmin(i14, i15);
                    fvswap(iArr, i8 + 1, (i7 - iFmin2) + 1, iFmin2);
                    int i16 = ((i11 + i6) - i10) - 1;
                    int i17 = (i7 - i15) + 1;
                    if (i16 - i6 > i7 - i17) {
                        int i18 = i5 + 1;
                        fpush(i5, i6, i16);
                        fpush(i18, i17, i7);
                        i5 = i18 + 1;
                    } else {
                        int i19 = i5 + 1;
                        fpush(i5, i17, i7);
                        fpush(i19, i6, i16);
                        i5 = i19 + 1;
                    }
                }
                c = 0;
                j = 0;
                i4 = 1;
            }
        }
    }

    private void fallbackSimpleSort(int[] iArr, int[] iArr2, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 - i > 3) {
            for (int i3 = i2 - 4; i3 >= i; i3--) {
                int i4 = iArr[i3];
                int i5 = iArr2[i4];
                int i6 = i3 + 4;
                while (i6 <= i2 && i5 > iArr2[iArr[i6]]) {
                    iArr[i6 - 4] = iArr[i6];
                    i6 += 4;
                }
                iArr[i6 - 4] = i4;
            }
        }
        for (int i7 = i2 - 1; i7 >= i; i7--) {
            int i8 = iArr[i7];
            int i9 = iArr2[i8];
            int i10 = i7 + 1;
            while (i10 <= i2 && i9 > iArr2[iArr[i10]]) {
                iArr[i10 - 1] = iArr[i10];
                i10++;
            }
            iArr[i10 - 1] = i8;
        }
    }

    private int fmin(int i, int i2) {
        return i < i2 ? i : i2;
    }

    private int[] fpop(int i) {
        return new int[]{this.stack_ll[i], this.stack_hh[i]};
    }

    private void fpush(int i, int i2, int i3) {
        this.stack_ll[i] = i2;
        this.stack_hh[i] = i3;
    }

    private void fswap(int[] iArr, int i, int i2) {
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
    }

    private void fvswap(int[] iArr, int i, int i2, int i3) {
        while (i3 > 0) {
            fswap(iArr, i, i2);
            i++;
            i2++;
            i3--;
        }
    }

    private int[] getEclass() {
        if (this.eclass == null) {
            this.eclass = new int[this.quadrant.length / 2];
        }
        return this.eclass;
    }

    private void mainQSort3(BZip2CompressorOutputStream.Data data, int i, int i2, int i3, int i4) {
        int i5;
        int[] iArr = this.stack_ll;
        int[] iArr2 = this.stack_hh;
        int[] iArr3 = this.stack_dd;
        int[] iArr4 = data.fmap;
        byte[] bArr = data.block;
        iArr[0] = i;
        iArr2[0] = i2;
        iArr3[0] = i3;
        int i6 = 1;
        int i7 = 1;
        while (true) {
            int i8 = i7 - 1;
            if (i8 < 0) {
                return;
            }
            int i9 = iArr[i8];
            int i10 = iArr2[i8];
            int i11 = iArr3[i8];
            if (i10 - i9 >= 20 && i11 <= 10) {
                int i12 = i11 + 1;
                int iMed3 = med3(bArr[iArr4[i9] + i12], bArr[iArr4[i10] + i12], bArr[iArr4[(i9 + i10) >>> i6] + i12]) & 255;
                int i13 = i9;
                int i14 = i13;
                int i15 = i10;
                int i16 = i15;
                while (true) {
                    if (i13 > i15) {
                        i5 = i16;
                        while (i13 <= i15) {
                            int i17 = (bArr[iArr4[i15] + i12] & 255) - iMed3;
                            if (i17 != 0) {
                                if (i17 <= 0) {
                                    break;
                                } else {
                                    i15--;
                                }
                            } else {
                                int i18 = iArr4[i15];
                                iArr4[i15] = iArr4[i5];
                                iArr4[i5] = i18;
                                i5--;
                                i15--;
                            }
                        }
                        if (i13 > i15) {
                            break;
                        }
                        int i19 = iArr4[i13];
                        iArr4[i13] = iArr4[i15];
                        iArr4[i15] = i19;
                        i15--;
                        i13++;
                        i16 = i5;
                    } else {
                        int i20 = (bArr[iArr4[i13] + i12] & 255) - iMed3;
                        if (i20 == 0) {
                            int i21 = iArr4[i13];
                            iArr4[i13] = iArr4[i14];
                            iArr4[i14] = i21;
                            i14++;
                            i13++;
                        } else if (i20 < 0) {
                            i13++;
                        }
                    }
                    i6 = 1;
                }
                if (i5 < i14) {
                    iArr[i8] = i9;
                    iArr2[i8] = i10;
                    iArr3[i8] = i12;
                    i7 = i8 + 1;
                    i6 = 1;
                } else {
                    int i22 = i14 - i9;
                    int i23 = i13 - i14;
                    if (i22 >= i23) {
                        i22 = i23;
                    }
                    vswap(iArr4, i9, i13 - i22, i22);
                    int i24 = i10 - i5;
                    int i25 = i5 - i15;
                    if (i24 >= i25) {
                        i24 = i25;
                    }
                    vswap(iArr4, i13, (i10 - i24) + 1, i24);
                    int i26 = ((i13 + i9) - i14) - 1;
                    int i27 = (i10 - i25) + 1;
                    iArr[i8] = i9;
                    iArr2[i8] = i26;
                    iArr3[i8] = i11;
                    int i28 = i8 + 1;
                    iArr[i28] = i26 + 1;
                    iArr2[i28] = i27 - 1;
                    iArr3[i28] = i12;
                    int i29 = i28 + 1;
                    iArr[i29] = i27;
                    iArr2[i29] = i10;
                    iArr3[i29] = i11;
                    i8 = i29 + 1;
                }
            } else if (mainSimpleSort(data, i9, i10, i11, i4)) {
                return;
            }
            i7 = i8;
            i6 = 1;
        }
    }

    private boolean mainSimpleSort(BZip2CompressorOutputStream.Data data, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = (i2 - i) + 1;
        if (i11 < 2) {
            return this.firstAttempt && this.workDone > this.workLimit;
        }
        int i12 = 0;
        while (INCS[i12] < i11) {
            i12++;
        }
        int[] iArr = data.fmap;
        char[] cArr = this.quadrant;
        byte[] bArr = data.block;
        int i13 = i4 + 1;
        boolean z = this.firstAttempt;
        int i14 = this.workLimit;
        int i15 = this.workDone;
        loop1: while (true) {
            i12--;
            if (i12 < 0) {
                break;
            }
            int i16 = INCS[i12];
            int i17 = i + i16;
            int i18 = i17 - 1;
            while (i17 <= i2) {
                int i19 = 3;
                while (i17 <= i2) {
                    int i20 = i19 - 1;
                    if (i20 < 0) {
                        break;
                    }
                    int i21 = iArr[i17];
                    int i22 = i21 + i3;
                    int i23 = i17;
                    boolean z2 = false;
                    int i24 = 0;
                    while (true) {
                        if (z2) {
                            iArr[i23] = i24;
                            i9 = i23 - i16;
                            if (i9 <= i18) {
                                i8 = i12;
                                i7 = i16;
                                i6 = i18;
                                i5 = i20;
                                break;
                            }
                            i23 = i9;
                        } else {
                            z2 = true;
                        }
                        int i25 = iArr[i23 - i16];
                        int i26 = i25 + i3;
                        int i27 = i26 + 1;
                        int i28 = i22 + 1;
                        if (bArr[i27] == bArr[i28]) {
                            int i29 = i26 + 2;
                            int i30 = i22 + 2;
                            i8 = i12;
                            if (bArr[i29] == bArr[i30]) {
                                int i31 = i26 + 3;
                                int i32 = i22 + 3;
                                i10 = i15;
                                if (bArr[i31] == bArr[i32]) {
                                    int i33 = i26 + 4;
                                    int i34 = i22 + 4;
                                    if (bArr[i33] == bArr[i34]) {
                                        int i35 = i26 + 5;
                                        int i36 = i22 + 5;
                                        if (bArr[i35] == bArr[i36]) {
                                            int i37 = i26 + 6;
                                            int i38 = i22 + 6;
                                            if (bArr[i37] == bArr[i38]) {
                                                int i39 = i4;
                                                i15 = i10;
                                                while (true) {
                                                    if (i39 <= 0) {
                                                        i7 = i16;
                                                        i6 = i18;
                                                        i5 = i20;
                                                        break;
                                                    }
                                                    int i40 = i39 - 4;
                                                    int i41 = i37 + 1;
                                                    int i42 = i38 + 1;
                                                    i7 = i16;
                                                    if (bArr[i41] != bArr[i42]) {
                                                        i6 = i18;
                                                        i5 = i20;
                                                        if ((bArr[i41] & 255) <= (bArr[i42] & 255)) {
                                                            break;
                                                        }
                                                    } else if (cArr[i37] != cArr[i38]) {
                                                        i6 = i18;
                                                        i5 = i20;
                                                        if (cArr[i37] <= cArr[i38]) {
                                                            break;
                                                        }
                                                    } else {
                                                        int i43 = i37 + 2;
                                                        int i44 = i38 + 2;
                                                        i6 = i18;
                                                        if (bArr[i43] != bArr[i44]) {
                                                            i5 = i20;
                                                            if ((bArr[i43] & 255) <= (bArr[i44] & 255)) {
                                                                break;
                                                            }
                                                        } else if (cArr[i41] != cArr[i42]) {
                                                            i5 = i20;
                                                            if (cArr[i41] <= cArr[i42]) {
                                                                break;
                                                            }
                                                        } else {
                                                            int i45 = i37 + 3;
                                                            int i46 = i38 + 3;
                                                            i5 = i20;
                                                            if (bArr[i45] != bArr[i46]) {
                                                                if ((bArr[i45] & 255) <= (bArr[i46] & 255)) {
                                                                    break;
                                                                }
                                                            } else if (cArr[i43] != cArr[i44]) {
                                                                if (cArr[i43] <= cArr[i44]) {
                                                                    break;
                                                                }
                                                            } else {
                                                                int i47 = i37 + 4;
                                                                i38 += 4;
                                                                if (bArr[i47] != bArr[i38]) {
                                                                    if ((bArr[i47] & 255) <= (bArr[i38] & 255)) {
                                                                        break;
                                                                    }
                                                                } else if (cArr[i45] != cArr[i46]) {
                                                                    if (cArr[i45] <= cArr[i46]) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    if (i47 >= i13) {
                                                                        i47 -= i13;
                                                                    }
                                                                    i37 = i47;
                                                                    if (i38 >= i13) {
                                                                        i38 -= i13;
                                                                    }
                                                                    i15++;
                                                                    i39 = i40;
                                                                    i16 = i7;
                                                                    i18 = i6;
                                                                    i20 = i5;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                i7 = i16;
                                                i6 = i18;
                                                i5 = i20;
                                                if ((bArr[i37] & 255) <= (bArr[i38] & 255)) {
                                                    break;
                                                }
                                                i24 = i25;
                                                i12 = i8;
                                                i15 = i10;
                                                i16 = i7;
                                                i18 = i6;
                                                i20 = i5;
                                            }
                                        } else {
                                            i7 = i16;
                                            i6 = i18;
                                            i5 = i20;
                                            if ((bArr[i35] & 255) <= (bArr[i36] & 255)) {
                                                break;
                                            }
                                            i24 = i25;
                                            i12 = i8;
                                            i15 = i10;
                                            i16 = i7;
                                            i18 = i6;
                                            i20 = i5;
                                        }
                                    } else {
                                        i7 = i16;
                                        i6 = i18;
                                        i5 = i20;
                                        if ((bArr[i33] & 255) <= (bArr[i34] & 255)) {
                                            break;
                                        }
                                        i24 = i25;
                                        i12 = i8;
                                        i15 = i10;
                                        i16 = i7;
                                        i18 = i6;
                                        i20 = i5;
                                    }
                                } else {
                                    i7 = i16;
                                    i6 = i18;
                                    i5 = i20;
                                    if ((bArr[i31] & 255) <= (bArr[i32] & 255)) {
                                        break;
                                    }
                                    i24 = i25;
                                    i12 = i8;
                                    i15 = i10;
                                    i16 = i7;
                                    i18 = i6;
                                    i20 = i5;
                                }
                            } else {
                                i10 = i15;
                                i7 = i16;
                                i6 = i18;
                                i5 = i20;
                                if ((bArr[i29] & 255) <= (bArr[i30] & 255)) {
                                    break;
                                }
                                i24 = i25;
                                i12 = i8;
                                i15 = i10;
                                i16 = i7;
                                i18 = i6;
                                i20 = i5;
                            }
                        } else {
                            i8 = i12;
                            i10 = i15;
                            i7 = i16;
                            i6 = i18;
                            i5 = i20;
                            if ((bArr[i27] & 255) <= (bArr[i28] & 255)) {
                                break;
                            }
                            i24 = i25;
                            i12 = i8;
                            i15 = i10;
                            i16 = i7;
                            i18 = i6;
                            i20 = i5;
                        }
                    }
                    i9 = i23;
                    i15 = i10;
                    iArr[i9] = i21;
                    i17++;
                    i12 = i8;
                    i16 = i7;
                    i18 = i6;
                    i19 = i5;
                }
                int i48 = i12;
                int i49 = i16;
                int i50 = i18;
                if (z && i17 <= i2 && i15 > i14) {
                    break loop1;
                }
                i12 = i48;
                i16 = i49;
                i18 = i50;
            }
        }
        this.workDone = i15;
        return z && i15 > i14;
    }

    private static byte med3(byte b, byte b2, byte b3) {
        if (b < b2) {
            if (b2 >= b3) {
                if (b >= b3) {
                    return b;
                }
                return b3;
            }
            return b2;
        }
        if (b2 <= b3) {
            if (b <= b3) {
                return b;
            }
            return b3;
        }
        return b2;
    }

    private static void vswap(int[] iArr, int i, int i2, int i3) {
        int i4 = i3 + i;
        while (i < i4) {
            int i5 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i5;
            i2++;
            i++;
        }
    }

    void blockSort(BZip2CompressorOutputStream.Data data, int i) {
        this.workLimit = i * 30;
        this.workDone = 0;
        this.firstAttempt = true;
        if (i + 1 < 10000) {
            fallbackSort(data, i);
        } else {
            mainSort(data, i);
            if (this.firstAttempt && this.workDone > this.workLimit) {
                fallbackSort(data, i);
            }
        }
        int[] iArr = data.fmap;
        data.origPtr = -1;
        for (int i2 = 0; i2 <= i; i2++) {
            if (iArr[i2] == 0) {
                data.origPtr = i2;
                return;
            }
        }
    }

    final void fallbackSort(BZip2CompressorOutputStream.Data data, int i) {
        int i2 = i + 1;
        data.block[0] = data.block[i2];
        fallbackSort(data.fmap, data.block, i2);
        for (int i3 = 0; i3 < i2; i3++) {
            data.fmap[i3] = r1[i3] - 1;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            if (data.fmap[i4] == -1) {
                data.fmap[i4] = i;
                return;
            }
        }
    }

    final void fallbackSort(int[] iArr, byte[] bArr, int i) {
        int i2;
        int[] iArr2 = new int[257];
        int[] eclass = getEclass();
        for (int i3 = 0; i3 < i; i3++) {
            eclass[i3] = 0;
        }
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = bArr[i4] & 255;
            iArr2[i5] = iArr2[i5] + 1;
        }
        for (int i6 = 1; i6 < 257; i6++) {
            iArr2[i6] = iArr2[i6] + iArr2[i6 - 1];
        }
        for (int i7 = 0; i7 < i; i7++) {
            int i8 = bArr[i7] & 255;
            int i9 = iArr2[i8] - 1;
            iArr2[i8] = i9;
            iArr[i9] = i7;
        }
        BitSet bitSet = new BitSet(i + 64);
        for (int i10 = 0; i10 < 256; i10++) {
            bitSet.set(iArr2[i10]);
        }
        for (int i11 = 0; i11 < 32; i11++) {
            int i12 = (i11 * 2) + i;
            bitSet.set(i12);
            bitSet.clear(i12 + 1);
        }
        int i13 = 1;
        do {
            int i14 = 0;
            for (int i15 = 0; i15 < i; i15++) {
                if (bitSet.get(i15)) {
                    i14 = i15;
                }
                int i16 = iArr[i15] - i13;
                if (i16 < 0) {
                    i16 += i;
                }
                eclass[i16] = i14;
            }
            int iNextSetBit = -1;
            i2 = 0;
            while (true) {
                int iNextClearBit = bitSet.nextClearBit(iNextSetBit + 1);
                int i17 = iNextClearBit - 1;
                if (i17 >= i || (iNextSetBit = bitSet.nextSetBit(iNextClearBit + 1) - 1) >= i) {
                    break;
                }
                if (iNextSetBit > i17) {
                    i2 += (iNextSetBit - i17) + 1;
                    fallbackQSort3(iArr, eclass, i17, iNextSetBit);
                    int i18 = -1;
                    while (i17 <= iNextSetBit) {
                        int i19 = eclass[iArr[i17]];
                        if (i18 != i19) {
                            bitSet.set(i17);
                            i18 = i19;
                        }
                        i17++;
                    }
                }
            }
            i13 *= 2;
            if (i13 > i) {
                return;
            }
        } while (i2 != 0);
    }

    final void mainSort(BZip2CompressorOutputStream.Data data, int i) {
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        int i6;
        int[] iArr2 = this.mainSort_runningOrder;
        int[] iArr3 = this.mainSort_copy;
        boolean[] zArr = this.mainSort_bigDone;
        int[] iArr4 = this.ftab;
        byte[] bArr = data.block;
        int[] iArr5 = data.fmap;
        char[] cArr = this.quadrant;
        int i7 = this.workLimit;
        boolean z = this.firstAttempt;
        int i8 = 65537;
        while (true) {
            i8--;
            if (i8 < 0) {
                break;
            } else {
                iArr4[i8] = 0;
            }
        }
        for (int i9 = 0; i9 < 20; i9++) {
            bArr[i + i9 + 2] = bArr[(i9 % (i + 1)) + 1];
        }
        int i10 = i + 20 + 1;
        while (true) {
            i10--;
            if (i10 < 0) {
                break;
            } else {
                cArr[i10] = 0;
            }
        }
        int i11 = i + 1;
        bArr[0] = bArr[i11];
        int i12 = 255;
        int i13 = bArr[0] & 255;
        int i14 = 0;
        while (i14 <= i) {
            i14++;
            int i15 = bArr[i14] & 255;
            int i16 = (i13 << 8) + i15;
            iArr4[i16] = iArr4[i16] + 1;
            i13 = i15;
        }
        for (int i17 = 1; i17 <= 65536; i17++) {
            iArr4[i17] = iArr4[i17] + iArr4[i17 - 1];
        }
        int i18 = bArr[1] & 255;
        int i19 = 0;
        while (i19 < i) {
            int i20 = bArr[i19 + 2] & 255;
            int i21 = (i18 << 8) + i20;
            int i22 = iArr4[i21] - 1;
            iArr4[i21] = i22;
            iArr5[i22] = i19;
            i19++;
            i18 = i20;
        }
        int i23 = ((bArr[i11] & 255) << 8) + (bArr[1] & 255);
        int i24 = iArr4[i23] - 1;
        iArr4[i23] = i24;
        iArr5[i24] = i;
        int i25 = 256;
        while (true) {
            i25--;
            if (i25 < 0) {
                break;
            }
            zArr[i25] = false;
            iArr2[i25] = i25;
        }
        int i26 = 364;
        while (i26 != 1) {
            i26 /= 3;
            int i27 = i26;
            while (i27 <= i12) {
                int i28 = iArr2[i27];
                int i29 = iArr4[(i28 + 1) << 8] - iArr4[i28 << 8];
                int i30 = i26 - 1;
                int i31 = iArr2[i27 - i26];
                int i32 = i27;
                while (true) {
                    i6 = i7;
                    if (iArr4[(i31 + 1) << 8] - iArr4[i31 << 8] <= i29) {
                        break;
                    }
                    iArr2[i32] = i31;
                    int i33 = i32 - i26;
                    if (i33 <= i30) {
                        i32 = i33;
                        break;
                    } else {
                        i31 = iArr2[i33 - i26];
                        i32 = i33;
                        i7 = i6;
                    }
                }
                iArr2[i32] = i28;
                i27++;
                i7 = i6;
                i12 = 255;
            }
        }
        int i34 = i7;
        int i35 = 0;
        while (i35 <= i12) {
            int i36 = iArr2[i35];
            int i37 = 0;
            while (i37 <= i12) {
                int i38 = (i36 << 8) + i37;
                int i39 = iArr4[i38];
                if ((i39 & 2097152) != 2097152) {
                    int i40 = i39 & (-2097153);
                    int i41 = (iArr4[i38 + 1] & (-2097153)) - 1;
                    if (i41 > i40) {
                        i5 = 2097152;
                        i2 = i37;
                        i3 = i34;
                        iArr = iArr2;
                        i4 = i35;
                        mainQSort3(data, i40, i41, 2, i);
                        if (z && this.workDone > i3) {
                            return;
                        }
                    } else {
                        i2 = i37;
                        i3 = i34;
                        i5 = 2097152;
                        iArr = iArr2;
                        i4 = i35;
                    }
                    iArr4[i38] = i39 | i5;
                } else {
                    i2 = i37;
                    i3 = i34;
                    iArr = iArr2;
                    i4 = i35;
                }
                i37 = i2 + 1;
                i35 = i4;
                iArr2 = iArr;
                i12 = 255;
                i34 = i3;
            }
            int i42 = i34;
            int[] iArr6 = iArr2;
            int i43 = i35;
            for (int i44 = 0; i44 <= 255; i44++) {
                iArr3[i44] = iArr4[(i44 << 8) + i36] & (-2097153);
            }
            int i45 = i36 << 8;
            int i46 = iArr4[i45] & (-2097153);
            int i47 = (i36 + 1) << 8;
            int i48 = iArr4[i47] & (-2097153);
            while (i46 < i48) {
                int i49 = iArr5[i46];
                int i50 = i48;
                int i51 = bArr[i49] & 255;
                if (!zArr[i51]) {
                    iArr5[iArr3[i51]] = i49 == 0 ? i : i49 - 1;
                    iArr3[i51] = iArr3[i51] + 1;
                }
                i46++;
                i48 = i50;
            }
            int i52 = 256;
            while (true) {
                i52--;
                if (i52 < 0) {
                    break;
                }
                int i53 = (i52 << 8) + i36;
                iArr4[i53] = iArr4[i53] | 2097152;
            }
            zArr[i36] = true;
            if (i43 < 255) {
                int i54 = iArr4[i45] & (-2097153);
                int i55 = ((-2097153) & iArr4[i47]) - i54;
                int i56 = 0;
                while ((i55 >> i56) > 65534) {
                    i56++;
                }
                int i57 = 0;
                while (i57 < i55) {
                    int i58 = iArr5[i54 + i57];
                    char c = (char) (i57 >> i56);
                    cArr[i58] = c;
                    int i59 = i54;
                    if (i58 < 20) {
                        cArr[i58 + i + 1] = c;
                    }
                    i57++;
                    i54 = i59;
                }
            }
            i35 = i43 + 1;
            iArr2 = iArr6;
            i12 = 255;
            i34 = i42;
        }
    }
}
