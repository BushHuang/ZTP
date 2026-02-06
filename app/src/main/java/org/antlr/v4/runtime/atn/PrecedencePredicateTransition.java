package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.atn.SemanticContext;

public final class PrecedencePredicateTransition extends AbstractPredicateTransition {
    public final int precedence;

    public PrecedencePredicateTransition(ATNState aTNState, int i) {
        super(aTNState);
        this.precedence = i;
    }

    public SemanticContext.PrecedencePredicate getPredicate() {
        return new SemanticContext.PrecedencePredicate(this.precedence);
    }

    @Override
    public int getSerializationType() {
        return 10;
    }

    @Override
    public boolean isEpsilon() {
        return true;
    }

    @Override
    public boolean matches(int i, int i2, int i3) {
        return false;
    }

    public String toString() {
        return this.precedence + " >= _p";
    }
}
