package org.antlr.v4.runtime.atn;

public final class StarLoopEntryState extends DecisionState {
    public boolean isPrecedenceDecision;
    public StarLoopbackState loopBackState;

    @Override
    public int getStateType() {
        return 10;
    }
}
