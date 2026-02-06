package org.antlr.v4.runtime.atn;

public final class RuleStartState extends ATNState {
    public boolean isLeftRecursiveRule;
    public RuleStopState stopState;

    @Override
    public int getStateType() {
        return 2;
    }
}
