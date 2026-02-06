package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.misc.IntervalSet;

public class SetTransition extends Transition {
    public final IntervalSet set;

    public SetTransition(ATNState aTNState, IntervalSet intervalSet) {
        super(aTNState);
        this.set = intervalSet == null ? IntervalSet.of(0) : intervalSet;
    }

    @Override
    public int getSerializationType() {
        return 7;
    }

    @Override
    public IntervalSet label() {
        return this.set;
    }

    @Override
    public boolean matches(int i, int i2, int i3) {
        return this.set.contains(i);
    }

    public String toString() {
        return this.set.toString();
    }
}
