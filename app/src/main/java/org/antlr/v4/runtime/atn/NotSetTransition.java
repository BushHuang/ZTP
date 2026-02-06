package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.misc.IntervalSet;

public final class NotSetTransition extends SetTransition {
    public NotSetTransition(ATNState aTNState, IntervalSet intervalSet) {
        super(aTNState, intervalSet);
    }

    @Override
    public int getSerializationType() {
        return 8;
    }

    @Override
    public boolean matches(int i, int i2, int i3) {
        return i >= i2 && i <= i3 && !super.matches(i, i2, i3);
    }

    @Override
    public String toString() {
        return '~' + super.toString();
    }
}
