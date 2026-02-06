package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.misc.IntervalSet;

public final class AtomTransition extends Transition {
    public final int label;

    public AtomTransition(ATNState aTNState, int i) {
        super(aTNState);
        this.label = i;
    }

    @Override
    public int getSerializationType() {
        return 5;
    }

    @Override
    public IntervalSet label() {
        return IntervalSet.of(this.label);
    }

    @Override
    public boolean matches(int i, int i2, int i3) {
        return this.label == i;
    }

    public String toString() {
        return String.valueOf(this.label);
    }
}
