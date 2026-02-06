package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.misc.IntervalSet;

public final class RangeTransition extends Transition {
    public final int from;
    public final int to;

    public RangeTransition(ATNState aTNState, int i, int i2) {
        super(aTNState);
        this.from = i;
        this.to = i2;
    }

    @Override
    public int getSerializationType() {
        return 2;
    }

    @Override
    public IntervalSet label() {
        return IntervalSet.of(this.from, this.to);
    }

    @Override
    public boolean matches(int i, int i2, int i3) {
        return i >= this.from && i <= this.to;
    }

    public String toString() {
        StringBuilder sbAppendCodePoint = new StringBuilder("'").appendCodePoint(this.from);
        sbAppendCodePoint.append("'..'");
        StringBuilder sbAppendCodePoint2 = sbAppendCodePoint.appendCodePoint(this.to);
        sbAppendCodePoint2.append("'");
        return sbAppendCodePoint2.toString();
    }
}
