package org.antlr.v4.runtime.atn;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.antlr.v4.runtime.RuleContext;
import org.antlr.v4.runtime.misc.IntSet;
import org.antlr.v4.runtime.misc.IntervalSet;

public class ATN {
    public static final int INVALID_ALT_NUMBER = 0;
    public final ATNType grammarType;
    public LexerAction[] lexerActions;
    public final int maxTokenType;
    public RuleStartState[] ruleToStartState;
    public RuleStopState[] ruleToStopState;
    public int[] ruleToTokenType;
    public final List<ATNState> states = new ArrayList();
    public final List<DecisionState> decisionToState = new ArrayList();
    public final Map<String, TokensStartState> modeNameToStartState = new LinkedHashMap();
    public final List<TokensStartState> modeToStartState = new ArrayList();

    public ATN(ATNType aTNType, int i) {
        this.grammarType = aTNType;
        this.maxTokenType = i;
    }

    public void addState(ATNState aTNState) {
        if (aTNState != null) {
            aTNState.atn = this;
            aTNState.stateNumber = this.states.size();
        }
        this.states.add(aTNState);
    }

    public int defineDecisionState(DecisionState decisionState) {
        this.decisionToState.add(decisionState);
        decisionState.decision = this.decisionToState.size() - 1;
        return decisionState.decision;
    }

    public DecisionState getDecisionState(int i) {
        if (this.decisionToState.isEmpty()) {
            return null;
        }
        return this.decisionToState.get(i);
    }

    public IntervalSet getExpectedTokens(int i, RuleContext ruleContext) {
        if (i < 0 || i >= this.states.size()) {
            throw new IllegalArgumentException("Invalid state number.");
        }
        IntervalSet intervalSetNextTokens = nextTokens(this.states.get(i));
        if (!intervalSetNextTokens.contains(-2)) {
            return intervalSetNextTokens;
        }
        IntervalSet intervalSet = new IntervalSet(new int[0]);
        intervalSet.addAll((IntSet) intervalSetNextTokens);
        intervalSet.remove(-2);
        while (ruleContext != null && ruleContext.invokingState >= 0 && intervalSetNextTokens.contains(-2)) {
            intervalSetNextTokens = nextTokens(((RuleTransition) this.states.get(ruleContext.invokingState).transition(0)).followState);
            intervalSet.addAll((IntSet) intervalSetNextTokens);
            intervalSet.remove(-2);
            ruleContext = ruleContext.parent;
        }
        if (intervalSetNextTokens.contains(-2)) {
            intervalSet.add(-1);
        }
        return intervalSet;
    }

    public int getNumberOfDecisions() {
        return this.decisionToState.size();
    }

    public IntervalSet nextTokens(ATNState aTNState) {
        if (aTNState.nextTokenWithinRule != null) {
            return aTNState.nextTokenWithinRule;
        }
        aTNState.nextTokenWithinRule = nextTokens(aTNState, null);
        aTNState.nextTokenWithinRule.setReadonly(true);
        return aTNState.nextTokenWithinRule;
    }

    public IntervalSet nextTokens(ATNState aTNState, RuleContext ruleContext) {
        return new LL1Analyzer(this).LOOK(aTNState, ruleContext);
    }

    public void removeState(ATNState aTNState) {
        this.states.set(aTNState.stateNumber, null);
    }
}
