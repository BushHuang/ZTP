package org.antlr.v4.runtime.atn;

public final class WildcardTransition extends Transition {
    public WildcardTransition(ATNState aTNState) {
        super(aTNState);
    }

    @Override
    public int getSerializationType() {
        return 9;
    }

    @Override
    public boolean matches(int i, int i2, int i3) {
        return i >= i2 && i <= i3;
    }

    public String toString() {
        return ".";
    }
}
