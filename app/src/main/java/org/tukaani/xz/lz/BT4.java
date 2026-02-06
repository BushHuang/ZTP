package org.tukaani.xz.lz;

import org.tukaani.xz.ArrayCache;

final class BT4 extends LZEncoder {
    private int cyclicPos;
    private final int cyclicSize;
    private final int depthLimit;
    private final Hash234 hash;
    private int lzPos;
    private final Matches matches;
    private final int[] tree;

    BT4(int i, int i2, int i3, int i4, int i5, int i6, ArrayCache arrayCache) {
        super(i, i2, i3, i4, i5, arrayCache);
        this.cyclicPos = -1;
        int i7 = i + 1;
        this.cyclicSize = i7;
        this.lzPos = i7;
        this.hash = new Hash234(i, arrayCache);
        this.tree = arrayCache.getIntArray(this.cyclicSize * 2, false);
        this.matches = new Matches(i4 - 1);
        this.depthLimit = i6 <= 0 ? (i4 / 2) + 16 : i6;
    }

    static int getMemoryUsage(int i) {
        return Hash234.getMemoryUsage(i) + (i / 128) + 10;
    }

    private int movePos() {
        int iMovePos = movePos(this.niceLen, 4);
        if (iMovePos != 0) {
            int i = this.lzPos + 1;
            this.lzPos = i;
            if (i == Integer.MAX_VALUE) {
                int i2 = Integer.MAX_VALUE - this.cyclicSize;
                this.hash.normalize(i2);
                normalize(this.tree, this.cyclicSize * 2, i2);
                this.lzPos -= i2;
            }
            int i3 = this.cyclicPos + 1;
            this.cyclicPos = i3;
            if (i3 == this.cyclicSize) {
                this.cyclicPos = 0;
            }
        }
        return iMovePos;
    }

    private void skip(int i, int i2) {
        int i3;
        int i4 = this.depthLimit;
        int i5 = this.cyclicPos;
        int i6 = (i5 << 1) + 1;
        int i7 = i5 << 1;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int i10 = this.lzPos - i2;
            int i11 = i4 - 1;
            if (i4 == 0 || i10 >= (i3 = this.cyclicSize)) {
                break;
            }
            int i12 = this.cyclicPos;
            int i13 = i12 - i10;
            if (i10 <= i12) {
                i3 = 0;
            }
            int i14 = (i13 + i3) << 1;
            int iMin = Math.min(i8, i9);
            if (this.buf[(this.readPos + iMin) - i10] == this.buf[this.readPos + iMin]) {
                do {
                    iMin++;
                    if (iMin == i) {
                        int[] iArr = this.tree;
                        iArr[i7] = iArr[i14];
                        iArr[i6] = iArr[i14 + 1];
                        return;
                    }
                } while (this.buf[(this.readPos + iMin) - i10] == this.buf[this.readPos + iMin]);
            }
            if ((this.buf[(this.readPos + iMin) - i10] & 255) < (this.buf[this.readPos + iMin] & 255)) {
                int[] iArr2 = this.tree;
                iArr2[i7] = i2;
                int i15 = i14 + 1;
                i2 = iArr2[i15];
                i7 = i15;
                i9 = iMin;
            } else {
                int[] iArr3 = this.tree;
                iArr3[i6] = i2;
                i2 = iArr3[i14];
                i6 = i14;
                i8 = iMin;
            }
            i4 = i11;
        }
    }

    @Override
    public Matches getMatches() {
        int i;
        this.matches.count = 0;
        int i2 = this.matchLenMax;
        int i3 = this.niceLen;
        int iMovePos = movePos();
        if (iMovePos < i2) {
            if (iMovePos == 0) {
                return this.matches;
            }
            i2 = iMovePos;
            if (i3 > iMovePos) {
                i3 = i2;
            }
        }
        this.hash.calcHashes(this.buf, this.readPos);
        int hash2Pos = this.lzPos - this.hash.getHash2Pos();
        int hash3Pos = this.lzPos - this.hash.getHash3Pos();
        int hash4Pos = this.hash.getHash4Pos();
        this.hash.updateTables(this.lzPos);
        int i4 = 2;
        if (hash2Pos >= this.cyclicSize || this.buf[this.readPos - hash2Pos] != this.buf[this.readPos]) {
            i4 = 0;
        } else {
            this.matches.len[0] = 2;
            this.matches.dist[0] = hash2Pos - 1;
            this.matches.count = 1;
        }
        if (hash2Pos != hash3Pos && hash3Pos < this.cyclicSize && this.buf[this.readPos - hash3Pos] == this.buf[this.readPos]) {
            int[] iArr = this.matches.dist;
            Matches matches = this.matches;
            int i5 = matches.count;
            matches.count = i5 + 1;
            iArr[i5] = hash3Pos - 1;
            hash2Pos = hash3Pos;
            i4 = 3;
        }
        if (this.matches.count > 0) {
            while (i4 < i2 && this.buf[(this.readPos + i4) - hash2Pos] == this.buf[this.readPos + i4]) {
                i4++;
            }
            this.matches.len[this.matches.count - 1] = i4;
            if (i4 >= i3) {
                skip(i3, hash4Pos);
            } else {
                int i6 = i4 >= 3 ? i4 : 3;
                int i7 = this.depthLimit;
                int i8 = this.cyclicPos;
                int i9 = (i8 << 1) + 1;
                int i10 = i8 << 1;
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    int i13 = this.lzPos - hash4Pos;
                    int i14 = i7 - 1;
                    if (i7 == 0 || i13 >= (i = this.cyclicSize)) {
                        break;
                    }
                    int i15 = this.cyclicPos;
                    int i16 = i15 - i13;
                    if (i13 <= i15) {
                        i = 0;
                    }
                    int i17 = (i16 + i) << 1;
                    int iMin = Math.min(i11, i12);
                    if (this.buf[(this.readPos + iMin) - i13] == this.buf[this.readPos + iMin]) {
                        do {
                            iMin++;
                            if (iMin >= i2) {
                                break;
                            }
                        } while (this.buf[(this.readPos + iMin) - i13] == this.buf[this.readPos + iMin]);
                        if (iMin > i6) {
                            this.matches.len[this.matches.count] = iMin;
                            this.matches.dist[this.matches.count] = i13 - 1;
                            this.matches.count++;
                            if (iMin >= i3) {
                                int[] iArr2 = this.tree;
                                iArr2[i10] = iArr2[i17];
                                iArr2[i9] = iArr2[i17 + 1];
                                break;
                            }
                            i6 = iMin;
                        }
                    }
                    if ((this.buf[(this.readPos + iMin) - i13] & 255) < (this.buf[this.readPos + iMin] & 255)) {
                        int[] iArr3 = this.tree;
                        iArr3[i10] = hash4Pos;
                        int i18 = i17 + 1;
                        hash4Pos = iArr3[i18];
                        i10 = i18;
                        i12 = iMin;
                    } else {
                        int[] iArr4 = this.tree;
                        iArr4[i9] = hash4Pos;
                        hash4Pos = iArr4[i17];
                        i9 = i17;
                        i11 = iMin;
                    }
                    i7 = i14;
                }
            }
        }
        return this.matches;
    }

    @Override
    public void putArraysToCache(ArrayCache arrayCache) {
        arrayCache.putArray(this.tree);
        this.hash.putArraysToCache(arrayCache);
        super.putArraysToCache(arrayCache);
    }

    @Override
    public void skip(int i) {
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                return;
            }
            int i3 = this.niceLen;
            int iMovePos = movePos();
            if (iMovePos >= i3) {
                this.hash.calcHashes(this.buf, this.readPos);
                int hash4Pos = this.hash.getHash4Pos();
                this.hash.updateTables(this.lzPos);
                skip(i3, hash4Pos);
            } else if (iMovePos != 0) {
                i3 = iMovePos;
                this.hash.calcHashes(this.buf, this.readPos);
                int hash4Pos2 = this.hash.getHash4Pos();
                this.hash.updateTables(this.lzPos);
                skip(i3, hash4Pos2);
            }
            i = i2;
        }
    }
}
