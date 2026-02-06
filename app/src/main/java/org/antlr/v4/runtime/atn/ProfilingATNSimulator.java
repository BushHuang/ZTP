package org.antlr.v4.runtime.atn;

import java.util.BitSet;
import org.antlr.v4.runtime.Parser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.atn.SemanticContext;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.dfa.DFAState;

public class ProfilingATNSimulator extends ParserATNSimulator {
    protected int _llStopIndex;
    protected int _sllStopIndex;
    protected int conflictingAltResolvedBySLL;
    protected int currentDecision;
    protected DFAState currentState;
    protected final DecisionInfo[] decisions;
    protected int numDecisions;

    public ProfilingATNSimulator(Parser parser) {
        super(parser, parser.getInterpreter().atn, parser.getInterpreter().decisionToDFA, parser.getInterpreter().sharedContextCache);
        int size = this.atn.decisionToState.size();
        this.numDecisions = size;
        this.decisions = new DecisionInfo[size];
        for (int i = 0; i < this.numDecisions; i++) {
            this.decisions[i] = new DecisionInfo(i);
        }
    }

    @Override
    public int adaptivePredict(TokenStream tokenStream, int i, ParserRuleContext parserRuleContext) {
        try {
            this._sllStopIndex = -1;
            this._llStopIndex = -1;
            this.currentDecision = i;
            long jNanoTime = System.nanoTime();
            int iAdaptivePredict = super.adaptivePredict(tokenStream, i, parserRuleContext);
            long jNanoTime2 = System.nanoTime();
            this.decisions[i].timeInPrediction += jNanoTime2 - jNanoTime;
            this.decisions[i].invocations++;
            int i2 = (this._sllStopIndex - this._startIndex) + 1;
            long j = i2;
            this.decisions[i].SLL_TotalLook += j;
            this.decisions[i].SLL_MinLook = this.decisions[i].SLL_MinLook == 0 ? j : Math.min(this.decisions[i].SLL_MinLook, j);
            if (j > this.decisions[i].SLL_MaxLook) {
                this.decisions[i].SLL_MaxLook = j;
                this.decisions[i].SLL_MaxLookEvent = new LookaheadEventInfo(i, null, iAdaptivePredict, tokenStream, this._startIndex, this._sllStopIndex, false);
            }
            if (this._llStopIndex >= 0) {
                int i3 = (this._llStopIndex - this._startIndex) + 1;
                long j2 = i3;
                this.decisions[i].LL_TotalLook += j2;
                this.decisions[i].LL_MinLook = this.decisions[i].LL_MinLook == 0 ? j2 : Math.min(this.decisions[i].LL_MinLook, j2);
                if (j2 > this.decisions[i].LL_MaxLook) {
                    this.decisions[i].LL_MaxLook = j2;
                    this.decisions[i].LL_MaxLookEvent = new LookaheadEventInfo(i, null, iAdaptivePredict, tokenStream, this._startIndex, this._llStopIndex, true);
                }
            }
            return iAdaptivePredict;
        } finally {
            this.currentDecision = -1;
        }
    }

    @Override
    protected ATNConfigSet computeReachSet(ATNConfigSet aTNConfigSet, int i, boolean z) {
        if (z) {
            this._llStopIndex = this._input.index();
        }
        ATNConfigSet aTNConfigSetComputeReachSet = super.computeReachSet(aTNConfigSet, i, z);
        if (z) {
            this.decisions[this.currentDecision].LL_ATNTransitions++;
            if (aTNConfigSetComputeReachSet == null) {
                this.decisions[this.currentDecision].errors.add(new ErrorInfo(this.currentDecision, aTNConfigSet, this._input, this._startIndex, this._llStopIndex, true));
            }
        } else {
            this.decisions[this.currentDecision].SLL_ATNTransitions++;
            if (aTNConfigSetComputeReachSet == null) {
                this.decisions[this.currentDecision].errors.add(new ErrorInfo(this.currentDecision, aTNConfigSet, this._input, this._startIndex, this._sllStopIndex, false));
            }
        }
        return aTNConfigSetComputeReachSet;
    }

    @Override
    protected DFAState computeTargetState(DFA dfa, DFAState dFAState, int i) {
        DFAState dFAStateComputeTargetState = super.computeTargetState(dfa, dFAState, i);
        this.currentState = dFAStateComputeTargetState;
        return dFAStateComputeTargetState;
    }

    @Override
    protected boolean evalSemanticContext(SemanticContext semanticContext, ParserRuleContext parserRuleContext, int i, boolean z) {
        boolean zEvalSemanticContext = super.evalSemanticContext(semanticContext, parserRuleContext, i, z);
        if (!(semanticContext instanceof SemanticContext.PrecedencePredicate)) {
            this.decisions[this.currentDecision].predicateEvals.add(new PredicateEvalInfo(this.currentDecision, this._input, this._startIndex, this._llStopIndex >= 0 ? this._llStopIndex : this._sllStopIndex, semanticContext, zEvalSemanticContext, i, z));
        }
        return zEvalSemanticContext;
    }

    public DFAState getCurrentState() {
        return this.currentState;
    }

    public DecisionInfo[] getDecisionInfo() {
        return this.decisions;
    }

    @Override
    protected DFAState getExistingTargetState(DFAState dFAState, int i) {
        this._sllStopIndex = this._input.index();
        DFAState existingTargetState = super.getExistingTargetState(dFAState, i);
        if (existingTargetState != null) {
            this.decisions[this.currentDecision].SLL_DFATransitions++;
            if (existingTargetState == ERROR) {
                this.decisions[this.currentDecision].errors.add(new ErrorInfo(this.currentDecision, dFAState.configs, this._input, this._startIndex, this._sllStopIndex, false));
            }
        }
        this.currentState = existingTargetState;
        return existingTargetState;
    }

    @Override
    protected void reportAmbiguity(DFA dfa, DFAState dFAState, int i, int i2, boolean z, BitSet bitSet, ATNConfigSet aTNConfigSet) {
        int iNextSetBit = bitSet != null ? bitSet.nextSetBit(0) : aTNConfigSet.getAlts().nextSetBit(0);
        if (aTNConfigSet.fullCtx && iNextSetBit != this.conflictingAltResolvedBySLL) {
            this.decisions[this.currentDecision].contextSensitivities.add(new ContextSensitivityInfo(this.currentDecision, aTNConfigSet, this._input, i, i2));
        }
        this.decisions[this.currentDecision].ambiguities.add(new AmbiguityInfo(this.currentDecision, aTNConfigSet, bitSet, this._input, i, i2, aTNConfigSet.fullCtx));
        super.reportAmbiguity(dfa, dFAState, i, i2, z, bitSet, aTNConfigSet);
    }

    @Override
    protected void reportAttemptingFullContext(DFA dfa, BitSet bitSet, ATNConfigSet aTNConfigSet, int i, int i2) {
        if (bitSet != null) {
            this.conflictingAltResolvedBySLL = bitSet.nextSetBit(0);
        } else {
            this.conflictingAltResolvedBySLL = aTNConfigSet.getAlts().nextSetBit(0);
        }
        this.decisions[this.currentDecision].LL_Fallback++;
        super.reportAttemptingFullContext(dfa, bitSet, aTNConfigSet, i, i2);
    }

    @Override
    protected void reportContextSensitivity(DFA dfa, int i, ATNConfigSet aTNConfigSet, int i2, int i3) {
        if (i != this.conflictingAltResolvedBySLL) {
            this.decisions[this.currentDecision].contextSensitivities.add(new ContextSensitivityInfo(this.currentDecision, aTNConfigSet, this._input, i2, i3));
        }
        super.reportContextSensitivity(dfa, i, aTNConfigSet, i2, i3);
    }
}
