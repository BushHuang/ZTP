package org.antlr.v4.runtime.atn;

public final class EpsilonTransition extends Transition {
    private final int outermostPrecedenceReturn;

    public EpsilonTransition(ATNState aTNState) {
        this(aTNState, -1);
    }

    public EpsilonTransition(ATNState aTNState, int i) {
        super(aTNState);
        this.outermostPrecedenceReturn = i;
    }

    @Override
    public int getSerializationType() {
        return 1;
    }

    @Override
    public boolean isEpsilon() {
        return true;
    }

    @Override
    public boolean matches(int i, int i2, int i3) {
        return false;
    }

    public int outermostPrecedenceReturn() {
        return this.outermostPrecedenceReturn;
    }

    public String toString() {
        return "epsilon";
    }
}
