package org.antlr.v4.runtime.atn;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.antlr.v4.runtime.NoViableAltException;
import org.antlr.v4.runtime.Parser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.RuleContext;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.VocabularyImpl;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.dfa.DFAState;
import org.antlr.v4.runtime.misc.DoubleKeyMap;
import org.antlr.v4.runtime.misc.IntervalSet;
import org.antlr.v4.runtime.misc.Pair;

public class ParserATNSimulator extends ATNSimulator {
    static final boolean $assertionsDisabled = false;
    public static final boolean TURN_OFF_LR_LOOP_ENTRY_BRANCH_OPT = Boolean.parseBoolean(System.getenv("TURN_OFF_LR_LOOP_ENTRY_BRANCH_OPT"));
    public static final boolean debug = false;
    public static final boolean debug_list_atn_decisions = false;
    public static final boolean dfa_debug = false;
    public static final boolean retry_debug = false;
    protected DFA _dfa;
    protected TokenStream _input;
    protected ParserRuleContext _outerContext;
    protected int _startIndex;
    public final DFA[] decisionToDFA;
    protected DoubleKeyMap<PredictionContext, PredictionContext, PredictionContext> mergeCache;
    private PredictionMode mode;
    protected final Parser parser;

    public ParserATNSimulator(Parser parser, ATN atn, DFA[] dfaArr, PredictionContextCache predictionContextCache) {
        super(atn, predictionContextCache);
        this.mode = PredictionMode.LL;
        this.parser = parser;
        this.decisionToDFA = dfaArr;
    }

    public ParserATNSimulator(ATN atn, DFA[] dfaArr, PredictionContextCache predictionContextCache) {
        this(null, atn, dfaArr, predictionContextCache);
    }

    protected static int getUniqueAlt(ATNConfigSet aTNConfigSet) {
        Iterator<ATNConfig> it = aTNConfigSet.iterator();
        int i = 0;
        while (it.hasNext()) {
            ATNConfig next = it.next();
            if (i == 0) {
                i = next.alt;
            } else if (next.alt != i) {
                return 0;
            }
        }
        return i;
    }

    protected ATNConfig actionTransition(ATNConfig aTNConfig, ActionTransition actionTransition) {
        return new ATNConfig(aTNConfig, actionTransition.target);
    }

    public int adaptivePredict(TokenStream tokenStream, int i, ParserRuleContext parserRuleContext) {
        this._input = tokenStream;
        this._startIndex = tokenStream.index();
        this._outerContext = parserRuleContext;
        DFA dfa = this.decisionToDFA[i];
        this._dfa = dfa;
        int iMark = tokenStream.mark();
        int i2 = this._startIndex;
        try {
            DFAState precedenceStartState = dfa.isPrecedenceDfa() ? dfa.getPrecedenceStartState(this.parser.getPrecedence()) : dfa.s0;
            if (precedenceStartState == null) {
                if (parserRuleContext == null) {
                    parserRuleContext = ParserRuleContext.EMPTY;
                }
                ATNConfigSet aTNConfigSetComputeStartState = computeStartState(dfa.atnStartState, ParserRuleContext.EMPTY, false);
                if (dfa.isPrecedenceDfa()) {
                    dfa.s0.configs = aTNConfigSetComputeStartState;
                    precedenceStartState = addDFAState(dfa, new DFAState(applyPrecedenceFilter(aTNConfigSetComputeStartState)));
                    dfa.setPrecedenceStartState(this.parser.getPrecedence(), precedenceStartState);
                } else {
                    precedenceStartState = addDFAState(dfa, new DFAState(aTNConfigSetComputeStartState));
                    dfa.s0 = precedenceStartState;
                }
            }
            return execATN(dfa, precedenceStartState, tokenStream, i2, parserRuleContext);
        } finally {
            this.mergeCache = null;
            this._dfa = null;
            tokenStream.seek(i2);
            tokenStream.release(iMark);
        }
    }

    protected DFAState addDFAEdge(DFA dfa, DFAState dFAState, int i, DFAState dFAState2) {
        if (dFAState2 == null) {
            return null;
        }
        DFAState dFAStateAddDFAState = addDFAState(dfa, dFAState2);
        if (dFAState == null || i < -1 || i > this.atn.maxTokenType) {
            return dFAStateAddDFAState;
        }
        synchronized (dFAState) {
            if (dFAState.edges == null) {
                dFAState.edges = new DFAState[this.atn.maxTokenType + 1 + 1];
            }
            dFAState.edges[i + 1] = dFAStateAddDFAState;
        }
        return dFAStateAddDFAState;
    }

    protected DFAState addDFAState(DFA dfa, DFAState dFAState) {
        if (dFAState == ERROR) {
            return dFAState;
        }
        synchronized (dfa.states) {
            DFAState dFAState2 = dfa.states.get(dFAState);
            if (dFAState2 != null) {
                return dFAState2;
            }
            dFAState.stateNumber = dfa.states.size();
            if (!dFAState.configs.isReadonly()) {
                dFAState.configs.optimizeConfigs(this);
                dFAState.configs.setReadonly(true);
            }
            dfa.states.put(dFAState, dFAState);
            return dFAState;
        }
    }

    protected ATNConfigSet applyPrecedenceFilter(ATNConfigSet aTNConfigSet) {
        PredictionContext predictionContext;
        SemanticContext semanticContextEvalPrecedence;
        HashMap map = new HashMap();
        ATNConfigSet aTNConfigSet2 = new ATNConfigSet(aTNConfigSet.fullCtx);
        Iterator<ATNConfig> it = aTNConfigSet.iterator();
        while (it.hasNext()) {
            ATNConfig next = it.next();
            if (next.alt == 1 && (semanticContextEvalPrecedence = next.semanticContext.evalPrecedence(this.parser, this._outerContext)) != null) {
                map.put(Integer.valueOf(next.state.stateNumber), next.context);
                if (semanticContextEvalPrecedence != next.semanticContext) {
                    aTNConfigSet2.add(new ATNConfig(next, semanticContextEvalPrecedence), this.mergeCache);
                } else {
                    aTNConfigSet2.add(next, this.mergeCache);
                }
            }
        }
        Iterator<ATNConfig> it2 = aTNConfigSet.iterator();
        while (it2.hasNext()) {
            ATNConfig next2 = it2.next();
            if (next2.alt != 1 && (next2.isPrecedenceFilterSuppressed() || (predictionContext = (PredictionContext) map.get(Integer.valueOf(next2.state.stateNumber))) == null || !predictionContext.equals(next2.context))) {
                aTNConfigSet2.add(next2, this.mergeCache);
            }
        }
        return aTNConfigSet2;
    }

    protected boolean canDropLoopEntryEdgeInLeftRecursiveRule(ATNConfig aTNConfig) {
        if (TURN_OFF_LR_LOOP_ENTRY_BRANCH_OPT) {
            return false;
        }
        ATNState aTNState = aTNConfig.state;
        if (aTNState.getStateType() != 10 || !((StarLoopEntryState) aTNState).isPrecedenceDecision || aTNConfig.context.isEmpty() || aTNConfig.context.hasEmptyPath()) {
            return false;
        }
        int size = aTNConfig.context.size();
        for (int i = 0; i < size; i++) {
            if (this.atn.states.get(aTNConfig.context.getReturnState(i)).ruleIndex != aTNState.ruleIndex) {
                return false;
            }
        }
        BlockEndState blockEndState = (BlockEndState) this.atn.states.get(((BlockStartState) aTNState.transition(0).target).endState.stateNumber);
        for (int i2 = 0; i2 < size; i2++) {
            ATNState aTNState2 = this.atn.states.get(aTNConfig.context.getReturnState(i2));
            if (aTNState2.getNumberOfTransitions() == 1 && aTNState2.transition(0).isEpsilon()) {
                ATNState aTNState3 = aTNState2.transition(0).target;
                if ((aTNState2.getStateType() == 8 && aTNState3 == aTNState) || aTNState2 == blockEndState || aTNState3 == blockEndState || (aTNState3.getStateType() == 8 && aTNState3.getNumberOfTransitions() == 1 && aTNState3.transition(0).isEpsilon() && aTNState3.transition(0).target == aTNState)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public void clearDFA() {
        int i = 0;
        while (true) {
            DFA[] dfaArr = this.decisionToDFA;
            if (i >= dfaArr.length) {
                return;
            }
            dfaArr[i] = new DFA(this.atn.getDecisionState(i), i);
            i++;
        }
    }

    protected void closure(ATNConfig aTNConfig, ATNConfigSet aTNConfigSet, Set<ATNConfig> set, boolean z, boolean z2, boolean z3) {
        closureCheckingStopState(aTNConfig, aTNConfigSet, set, z, z2, 0, z3);
    }

    protected void closureCheckingStopState(ATNConfig aTNConfig, ATNConfigSet aTNConfigSet, Set<ATNConfig> set, boolean z, boolean z2, int i, boolean z3) {
        if (aTNConfig.state instanceof RuleStopState) {
            if (!aTNConfig.context.isEmpty()) {
                for (int i2 = 0; i2 < aTNConfig.context.size(); i2++) {
                    if (aTNConfig.context.getReturnState(i2) != Integer.MAX_VALUE) {
                        ATNConfig aTNConfig2 = new ATNConfig(this.atn.states.get(aTNConfig.context.getReturnState(i2)), aTNConfig.alt, aTNConfig.context.getParent(i2), aTNConfig.semanticContext);
                        aTNConfig2.reachesIntoOuterContext = aTNConfig.reachesIntoOuterContext;
                        closureCheckingStopState(aTNConfig2, aTNConfigSet, set, z, z2, i - 1, z3);
                    } else if (z2) {
                        aTNConfigSet.add(new ATNConfig(aTNConfig, aTNConfig.state, PredictionContext.EMPTY), this.mergeCache);
                    } else {
                        closure_(aTNConfig, aTNConfigSet, set, z, z2, i, z3);
                    }
                }
                return;
            }
            if (z2) {
                aTNConfigSet.add(aTNConfig, this.mergeCache);
                return;
            }
        }
        closure_(aTNConfig, aTNConfigSet, set, z, z2, i, z3);
    }

    protected void closure_(ATNConfig aTNConfig, ATNConfigSet aTNConfigSet, Set<ATNConfig> set, boolean z, boolean z2, int i, boolean z3) {
        int i2;
        int i3;
        ATNState aTNState = aTNConfig.state;
        if (!aTNState.onlyHasEpsilonTransitions()) {
            aTNConfigSet.add(aTNConfig, this.mergeCache);
        }
        for (int i4 = 0; i4 < aTNState.getNumberOfTransitions(); i4++) {
            if (i4 != 0 || !canDropLoopEntryEdgeInLeftRecursiveRule(aTNConfig)) {
                Transition transition = aTNState.transition(i4);
                boolean z4 = !(transition instanceof ActionTransition) && z;
                ATNConfig epsilonTarget = getEpsilonTarget(aTNConfig, transition, z4, i == 0, z2, z3);
                if (epsilonTarget != null && (transition.isEpsilon() || set.add(epsilonTarget))) {
                    if (aTNConfig.state instanceof RuleStopState) {
                        if (set.add(epsilonTarget)) {
                            DFA dfa = this._dfa;
                            if (dfa != null && dfa.isPrecedenceDfa() && ((EpsilonTransition) transition).outermostPrecedenceReturn() == this._dfa.atnStartState.ruleIndex) {
                                epsilonTarget.setPrecedenceFilterSuppressed(true);
                            }
                            epsilonTarget.reachesIntoOuterContext++;
                            aTNConfigSet.dipsIntoOuterContext = true;
                            i3 = i - 1;
                        }
                    } else if (!(transition instanceof RuleTransition) || i < 0) {
                        i2 = i;
                        closureCheckingStopState(epsilonTarget, aTNConfigSet, set, z4, z2, i2, z3);
                    } else {
                        i3 = i + 1;
                    }
                    i2 = i3;
                    closureCheckingStopState(epsilonTarget, aTNConfigSet, set, z4, z2, i2, z3);
                }
            }
        }
    }

    protected ATNConfigSet computeReachSet(ATNConfigSet aTNConfigSet, int i, boolean z) {
        if (this.mergeCache == null) {
            this.mergeCache = new DoubleKeyMap<>();
        }
        ATNConfigSet aTNConfigSet2 = new ATNConfigSet(z);
        Iterator<ATNConfig> it = aTNConfigSet.iterator();
        ArrayList arrayList = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ATNConfig next = it.next();
            if (!(next.state instanceof RuleStopState)) {
                int numberOfTransitions = next.state.getNumberOfTransitions();
                for (int i2 = 0; i2 < numberOfTransitions; i2++) {
                    ATNState reachableTarget = getReachableTarget(next.state.transition(i2), i);
                    if (reachableTarget != null) {
                        aTNConfigSet2.add(new ATNConfig(next, reachableTarget), this.mergeCache);
                    }
                }
            } else if (z || i == -1) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(next);
            }
        }
        ATNConfigSet aTNConfigSetRemoveAllConfigsNotInRuleStopState = (arrayList != null || i == -1 || (aTNConfigSet2.size() != 1 && getUniqueAlt(aTNConfigSet2) == 0)) ? null : aTNConfigSet2;
        if (aTNConfigSetRemoveAllConfigsNotInRuleStopState == null) {
            ATNConfigSet aTNConfigSet3 = new ATNConfigSet(z);
            HashSet hashSet = new HashSet();
            boolean z2 = i == -1;
            Iterator<ATNConfig> it2 = aTNConfigSet2.iterator();
            while (it2.hasNext()) {
                closure(it2.next(), aTNConfigSet3, hashSet, false, z, z2);
                aTNConfigSet3 = aTNConfigSet3;
            }
            aTNConfigSetRemoveAllConfigsNotInRuleStopState = aTNConfigSet3;
        }
        if (i == -1) {
            aTNConfigSetRemoveAllConfigsNotInRuleStopState = removeAllConfigsNotInRuleStopState(aTNConfigSetRemoveAllConfigsNotInRuleStopState, aTNConfigSetRemoveAllConfigsNotInRuleStopState == aTNConfigSet2);
        }
        if (arrayList != null && (!z || !PredictionMode.hasConfigInRuleStopState(aTNConfigSetRemoveAllConfigsNotInRuleStopState))) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                aTNConfigSetRemoveAllConfigsNotInRuleStopState.add((ATNConfig) it3.next(), this.mergeCache);
            }
        }
        if (aTNConfigSetRemoveAllConfigsNotInRuleStopState.isEmpty()) {
            return null;
        }
        return aTNConfigSetRemoveAllConfigsNotInRuleStopState;
    }

    protected ATNConfigSet computeStartState(ATNState aTNState, RuleContext ruleContext, boolean z) {
        PredictionContext predictionContextFromRuleContext = PredictionContext.fromRuleContext(this.atn, ruleContext);
        ATNConfigSet aTNConfigSet = new ATNConfigSet(z);
        int i = 0;
        while (i < aTNState.getNumberOfTransitions()) {
            int i2 = i + 1;
            closure(new ATNConfig(aTNState.transition(i).target, i2, predictionContextFromRuleContext), aTNConfigSet, new HashSet(), true, z, false);
            i = i2;
        }
        return aTNConfigSet;
    }

    protected DFAState computeTargetState(DFA dfa, DFAState dFAState, int i) {
        ATNConfigSet aTNConfigSetComputeReachSet = computeReachSet(dFAState.configs, i, false);
        if (aTNConfigSetComputeReachSet == null) {
            addDFAEdge(dfa, dFAState, i, ERROR);
            return ERROR;
        }
        DFAState dFAState2 = new DFAState(aTNConfigSetComputeReachSet);
        int uniqueAlt = getUniqueAlt(aTNConfigSetComputeReachSet);
        if (uniqueAlt != 0) {
            dFAState2.isAcceptState = true;
            dFAState2.configs.uniqueAlt = uniqueAlt;
            dFAState2.prediction = uniqueAlt;
        } else if (PredictionMode.hasSLLConflictTerminatingPrediction(this.mode, aTNConfigSetComputeReachSet)) {
            dFAState2.configs.conflictingAlts = getConflictingAlts(aTNConfigSetComputeReachSet);
            dFAState2.requiresFullContext = true;
            dFAState2.isAcceptState = true;
            dFAState2.prediction = dFAState2.configs.conflictingAlts.nextSetBit(0);
        }
        if (dFAState2.isAcceptState && dFAState2.configs.hasSemanticContext) {
            predicateDFAState(dFAState2, this.atn.getDecisionState(dfa.decision));
            if (dFAState2.predicates != null) {
                dFAState2.prediction = 0;
            }
        }
        return addDFAEdge(dfa, dFAState, i, dFAState2);
    }

    public void dumpDeadEndConfigs(NoViableAltException noViableAltException) {
        String string;
        System.err.println("dead end configs: ");
        Iterator<ATNConfig> it = noViableAltException.getDeadEndConfigs().iterator();
        while (it.hasNext()) {
            ATNConfig next = it.next();
            if (next.state.getNumberOfTransitions() > 0) {
                Transition transition = next.state.transition(0);
                if (transition instanceof AtomTransition) {
                    string = "Atom " + getTokenName(((AtomTransition) transition).label);
                } else if (transition instanceof SetTransition) {
                    SetTransition setTransition = (SetTransition) transition;
                    boolean z = setTransition instanceof NotSetTransition;
                    StringBuilder sb = new StringBuilder();
                    sb.append(z ? "~" : "");
                    sb.append("Set ");
                    sb.append(setTransition.set.toString());
                    string = sb.toString();
                } else {
                    string = "no edges";
                }
            }
            System.err.println(next.toString(this.parser, true) + ":" + string);
        }
    }

    protected BitSet evalSemanticContext(DFAState.PredPrediction[] predPredictionArr, ParserRuleContext parserRuleContext, boolean z) {
        BitSet bitSet = new BitSet();
        for (DFAState.PredPrediction predPrediction : predPredictionArr) {
            if (predPrediction.pred == SemanticContext.NONE) {
                bitSet.set(predPrediction.alt);
                if (!z) {
                    break;
                }
            } else {
                if (evalSemanticContext(predPrediction.pred, parserRuleContext, predPrediction.alt, false)) {
                    bitSet.set(predPrediction.alt);
                    if (!z) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        return bitSet;
    }

    protected boolean evalSemanticContext(SemanticContext semanticContext, ParserRuleContext parserRuleContext, int i, boolean z) {
        return semanticContext.eval(this.parser, parserRuleContext);
    }

    protected int execATN(DFA dfa, DFAState dFAState, TokenStream tokenStream, int i, ParserRuleContext parserRuleContext) {
        BitSet bitSetEvalSemanticContext;
        int iLA = tokenStream.LA(1);
        DFAState dFAState2 = dFAState;
        while (true) {
            DFAState existingTargetState = getExistingTargetState(dFAState2, iLA);
            if (existingTargetState == null) {
                existingTargetState = computeTargetState(dfa, dFAState2, iLA);
            }
            DFAState dFAState3 = existingTargetState;
            if (dFAState3 == ERROR) {
                NoViableAltException noViableAltExceptionNoViableAlt = noViableAlt(tokenStream, parserRuleContext, dFAState2.configs, i);
                tokenStream.seek(i);
                int synValidOrSemInvalidAltThatFinishedDecisionEntryRule = getSynValidOrSemInvalidAltThatFinishedDecisionEntryRule(dFAState2.configs, parserRuleContext);
                if (synValidOrSemInvalidAltThatFinishedDecisionEntryRule != 0) {
                    return synValidOrSemInvalidAltThatFinishedDecisionEntryRule;
                }
                throw noViableAltExceptionNoViableAlt;
            }
            if (dFAState3.requiresFullContext && this.mode != PredictionMode.SLL) {
                BitSet bitSet = dFAState3.configs.conflictingAlts;
                if (dFAState3.predicates != null) {
                    int iIndex = tokenStream.index();
                    if (iIndex != i) {
                        tokenStream.seek(i);
                    }
                    bitSetEvalSemanticContext = evalSemanticContext(dFAState3.predicates, parserRuleContext, true);
                    if (bitSetEvalSemanticContext.cardinality() == 1) {
                        return bitSetEvalSemanticContext.nextSetBit(0);
                    }
                    if (iIndex != i) {
                        tokenStream.seek(iIndex);
                    }
                } else {
                    bitSetEvalSemanticContext = bitSet;
                }
                ATNConfigSet aTNConfigSetComputeStartState = computeStartState(dfa.atnStartState, parserRuleContext, true);
                reportAttemptingFullContext(dfa, bitSetEvalSemanticContext, dFAState3.configs, i, tokenStream.index());
                return execATNWithFullContext(dfa, dFAState3, aTNConfigSetComputeStartState, tokenStream, i, parserRuleContext);
            }
            if (dFAState3.isAcceptState) {
                if (dFAState3.predicates == null) {
                    return dFAState3.prediction;
                }
                int iIndex2 = tokenStream.index();
                tokenStream.seek(i);
                BitSet bitSetEvalSemanticContext2 = evalSemanticContext(dFAState3.predicates, parserRuleContext, true);
                int iCardinality = bitSetEvalSemanticContext2.cardinality();
                if (iCardinality == 0) {
                    throw noViableAlt(tokenStream, parserRuleContext, dFAState3.configs, i);
                }
                if (iCardinality == 1) {
                    return bitSetEvalSemanticContext2.nextSetBit(0);
                }
                reportAmbiguity(dfa, dFAState3, i, iIndex2, false, bitSetEvalSemanticContext2, dFAState3.configs);
                return bitSetEvalSemanticContext2.nextSetBit(0);
            }
            if (iLA != -1) {
                tokenStream.consume();
                iLA = tokenStream.LA(1);
            }
            dFAState2 = dFAState3;
        }
    }

    protected int execATNWithFullContext(DFA dfa, DFAState dFAState, ATNConfigSet aTNConfigSet, TokenStream tokenStream, int i, ParserRuleContext parserRuleContext) {
        ATNConfigSet aTNConfigSetComputeReachSet;
        int singleViableAlt;
        boolean z;
        tokenStream.seek(i);
        int iLA = tokenStream.LA(1);
        ATNConfigSet aTNConfigSet2 = aTNConfigSet;
        while (true) {
            aTNConfigSetComputeReachSet = computeReachSet(aTNConfigSet2, iLA, true);
            if (aTNConfigSetComputeReachSet == null) {
                NoViableAltException noViableAltExceptionNoViableAlt = noViableAlt(tokenStream, parserRuleContext, aTNConfigSet2, i);
                tokenStream.seek(i);
                int synValidOrSemInvalidAltThatFinishedDecisionEntryRule = getSynValidOrSemInvalidAltThatFinishedDecisionEntryRule(aTNConfigSet2, parserRuleContext);
                if (synValidOrSemInvalidAltThatFinishedDecisionEntryRule != 0) {
                    return synValidOrSemInvalidAltThatFinishedDecisionEntryRule;
                }
                throw noViableAltExceptionNoViableAlt;
            }
            Collection<BitSet> conflictingAltSubsets = PredictionMode.getConflictingAltSubsets(aTNConfigSetComputeReachSet);
            aTNConfigSetComputeReachSet.uniqueAlt = getUniqueAlt(aTNConfigSetComputeReachSet);
            if (aTNConfigSetComputeReachSet.uniqueAlt != 0) {
                singleViableAlt = aTNConfigSetComputeReachSet.uniqueAlt;
                break;
            }
            if (this.mode == PredictionMode.LL_EXACT_AMBIG_DETECTION) {
                if (PredictionMode.allSubsetsConflict(conflictingAltSubsets) && PredictionMode.allSubsetsEqual(conflictingAltSubsets)) {
                    singleViableAlt = PredictionMode.getSingleViableAlt(conflictingAltSubsets);
                    z = true;
                    break;
                }
            } else {
                int iResolvesToJustOneViableAlt = PredictionMode.resolvesToJustOneViableAlt(conflictingAltSubsets);
                if (iResolvesToJustOneViableAlt != 0) {
                    singleViableAlt = iResolvesToJustOneViableAlt;
                    break;
                }
            }
            if (iLA != -1) {
                tokenStream.consume();
                iLA = tokenStream.LA(1);
            }
            aTNConfigSet2 = aTNConfigSetComputeReachSet;
        }
        if (aTNConfigSetComputeReachSet.uniqueAlt != 0) {
            reportContextSensitivity(dfa, singleViableAlt, aTNConfigSetComputeReachSet, i, tokenStream.index());
            return singleViableAlt;
        }
        reportAmbiguity(dfa, dFAState, i, tokenStream.index(), z, aTNConfigSetComputeReachSet.getAlts(), aTNConfigSetComputeReachSet);
        return singleViableAlt;
    }

    protected int getAltThatFinishedDecisionEntryRule(ATNConfigSet aTNConfigSet) {
        IntervalSet intervalSet = new IntervalSet(new int[0]);
        Iterator<ATNConfig> it = aTNConfigSet.iterator();
        while (it.hasNext()) {
            ATNConfig next = it.next();
            if (next.getOuterContextDepth() > 0 || ((next.state instanceof RuleStopState) && next.context.hasEmptyPath())) {
                intervalSet.add(next.alt);
            }
        }
        if (intervalSet.size() == 0) {
            return 0;
        }
        return intervalSet.getMinElement();
    }

    protected BitSet getConflictingAlts(ATNConfigSet aTNConfigSet) {
        return PredictionMode.getAlts(PredictionMode.getConflictingAltSubsets(aTNConfigSet));
    }

    protected BitSet getConflictingAltsOrUniqueAlt(ATNConfigSet aTNConfigSet) {
        if (aTNConfigSet.uniqueAlt == 0) {
            return aTNConfigSet.conflictingAlts;
        }
        BitSet bitSet = new BitSet();
        bitSet.set(aTNConfigSet.uniqueAlt);
        return bitSet;
    }

    protected ATNConfig getEpsilonTarget(ATNConfig aTNConfig, Transition transition, boolean z, boolean z2, boolean z3, boolean z4) {
        int serializationType = transition.getSerializationType();
        if (serializationType == 10) {
            return precedenceTransition(aTNConfig, (PrecedencePredicateTransition) transition, z, z2, z3);
        }
        switch (serializationType) {
            case 1:
                return new ATNConfig(aTNConfig, transition.target);
            case 2:
            case 5:
            case 7:
                if (z4 && transition.matches(-1, 0, 1)) {
                    return new ATNConfig(aTNConfig, transition.target);
                }
                return null;
            case 3:
                return ruleTransition(aTNConfig, (RuleTransition) transition);
            case 4:
                return predTransition(aTNConfig, (PredicateTransition) transition, z, z2, z3);
            case 6:
                return actionTransition(aTNConfig, (ActionTransition) transition);
            default:
                return null;
        }
    }

    protected DFAState getExistingTargetState(DFAState dFAState, int i) {
        int i2;
        DFAState[] dFAStateArr = dFAState.edges;
        if (dFAStateArr == null || (i2 = i + 1) < 0 || i2 >= dFAStateArr.length) {
            return null;
        }
        return dFAStateArr[i2];
    }

    public String getLookaheadName(TokenStream tokenStream) {
        return getTokenName(tokenStream.LA(1));
    }

    public Parser getParser() {
        return this.parser;
    }

    protected DFAState.PredPrediction[] getPredicatePredictions(BitSet bitSet, SemanticContext[] semanticContextArr) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (int i = 1; i < semanticContextArr.length; i++) {
            SemanticContext semanticContext = semanticContextArr[i];
            if (bitSet != null && bitSet.get(i)) {
                arrayList.add(new DFAState.PredPrediction(semanticContext, i));
            }
            if (semanticContext != SemanticContext.NONE) {
                z = true;
            }
        }
        if (z) {
            return (DFAState.PredPrediction[]) arrayList.toArray(new DFAState.PredPrediction[arrayList.size()]);
        }
        return null;
    }

    public final PredictionMode getPredictionMode() {
        return this.mode;
    }

    protected SemanticContext[] getPredsForAmbigAlts(BitSet bitSet, ATNConfigSet aTNConfigSet, int i) {
        SemanticContext[] semanticContextArr = new SemanticContext[i + 1];
        Iterator<ATNConfig> it = aTNConfigSet.iterator();
        while (it.hasNext()) {
            ATNConfig next = it.next();
            if (bitSet.get(next.alt)) {
                semanticContextArr[next.alt] = SemanticContext.or(semanticContextArr[next.alt], next.semanticContext);
            }
        }
        int i2 = 0;
        for (int i3 = 1; i3 <= i; i3++) {
            if (semanticContextArr[i3] == null) {
                semanticContextArr[i3] = SemanticContext.NONE;
            } else if (semanticContextArr[i3] != SemanticContext.NONE) {
                i2++;
            }
        }
        if (i2 == 0) {
            return null;
        }
        return semanticContextArr;
    }

    protected ATNState getReachableTarget(Transition transition, int i) {
        if (transition.matches(i, 0, this.atn.maxTokenType)) {
            return transition.target;
        }
        return null;
    }

    public String getRuleName(int i) {
        Parser parser = this.parser;
        if (parser != null && i >= 0) {
            return parser.getRuleNames()[i];
        }
        return "<rule " + i + ">";
    }

    protected int getSynValidOrSemInvalidAltThatFinishedDecisionEntryRule(ATNConfigSet aTNConfigSet, ParserRuleContext parserRuleContext) {
        int altThatFinishedDecisionEntryRule;
        Pair<ATNConfigSet, ATNConfigSet> pairSplitAccordingToSemanticValidity = splitAccordingToSemanticValidity(aTNConfigSet, parserRuleContext);
        ATNConfigSet aTNConfigSet2 = pairSplitAccordingToSemanticValidity.a;
        ATNConfigSet aTNConfigSet3 = pairSplitAccordingToSemanticValidity.b;
        int altThatFinishedDecisionEntryRule2 = getAltThatFinishedDecisionEntryRule(aTNConfigSet2);
        if (altThatFinishedDecisionEntryRule2 != 0) {
            return altThatFinishedDecisionEntryRule2;
        }
        if (aTNConfigSet3.size() <= 0 || (altThatFinishedDecisionEntryRule = getAltThatFinishedDecisionEntryRule(aTNConfigSet3)) == 0) {
            return 0;
        }
        return altThatFinishedDecisionEntryRule;
    }

    public String getTokenName(int i) {
        if (i == -1) {
            return "EOF";
        }
        Parser parser = this.parser;
        String displayName = (parser != null ? parser.getVocabulary() : VocabularyImpl.EMPTY_VOCABULARY).getDisplayName(i);
        if (displayName.equals(Integer.toString(i))) {
            return displayName;
        }
        return displayName + "<" + i + ">";
    }

    protected NoViableAltException noViableAlt(TokenStream tokenStream, ParserRuleContext parserRuleContext, ATNConfigSet aTNConfigSet, int i) {
        return new NoViableAltException(this.parser, tokenStream, tokenStream.get(i), tokenStream.LT(1), aTNConfigSet, parserRuleContext);
    }

    public ATNConfig precedenceTransition(ATNConfig aTNConfig, PrecedencePredicateTransition precedencePredicateTransition, boolean z, boolean z2, boolean z3) {
        if (!z || !z2) {
            return new ATNConfig(aTNConfig, precedencePredicateTransition.target);
        }
        if (!z3) {
            return new ATNConfig(aTNConfig, precedencePredicateTransition.target, SemanticContext.and(aTNConfig.semanticContext, precedencePredicateTransition.getPredicate()));
        }
        int iIndex = this._input.index();
        this._input.seek(this._startIndex);
        boolean zEvalSemanticContext = evalSemanticContext(precedencePredicateTransition.getPredicate(), this._outerContext, aTNConfig.alt, z3);
        this._input.seek(iIndex);
        if (zEvalSemanticContext) {
            return new ATNConfig(aTNConfig, precedencePredicateTransition.target);
        }
        return null;
    }

    protected ATNConfig predTransition(ATNConfig aTNConfig, PredicateTransition predicateTransition, boolean z, boolean z2, boolean z3) {
        if (!z || (predicateTransition.isCtxDependent && !(predicateTransition.isCtxDependent && z2))) {
            return new ATNConfig(aTNConfig, predicateTransition.target);
        }
        if (!z3) {
            return new ATNConfig(aTNConfig, predicateTransition.target, SemanticContext.and(aTNConfig.semanticContext, predicateTransition.getPredicate()));
        }
        int iIndex = this._input.index();
        this._input.seek(this._startIndex);
        boolean zEvalSemanticContext = evalSemanticContext(predicateTransition.getPredicate(), this._outerContext, aTNConfig.alt, z3);
        this._input.seek(iIndex);
        if (zEvalSemanticContext) {
            return new ATNConfig(aTNConfig, predicateTransition.target);
        }
        return null;
    }

    protected void predicateDFAState(DFAState dFAState, DecisionState decisionState) {
        int numberOfTransitions = decisionState.getNumberOfTransitions();
        BitSet conflictingAltsOrUniqueAlt = getConflictingAltsOrUniqueAlt(dFAState.configs);
        SemanticContext[] predsForAmbigAlts = getPredsForAmbigAlts(conflictingAltsOrUniqueAlt, dFAState.configs, numberOfTransitions);
        if (predsForAmbigAlts == null) {
            dFAState.prediction = conflictingAltsOrUniqueAlt.nextSetBit(0);
        } else {
            dFAState.predicates = getPredicatePredictions(conflictingAltsOrUniqueAlt, predsForAmbigAlts);
            dFAState.prediction = 0;
        }
    }

    protected ATNConfigSet removeAllConfigsNotInRuleStopState(ATNConfigSet aTNConfigSet, boolean z) {
        if (PredictionMode.allConfigsInRuleStopStates(aTNConfigSet)) {
            return aTNConfigSet;
        }
        ATNConfigSet aTNConfigSet2 = new ATNConfigSet(aTNConfigSet.fullCtx);
        Iterator<ATNConfig> it = aTNConfigSet.iterator();
        while (it.hasNext()) {
            ATNConfig next = it.next();
            if (next.state instanceof RuleStopState) {
                aTNConfigSet2.add(next, this.mergeCache);
            } else if (z && next.state.onlyHasEpsilonTransitions() && this.atn.nextTokens(next.state).contains(-2)) {
                aTNConfigSet2.add(new ATNConfig(next, this.atn.ruleToStopState[next.state.ruleIndex]), this.mergeCache);
            }
        }
        return aTNConfigSet2;
    }

    protected void reportAmbiguity(DFA dfa, DFAState dFAState, int i, int i2, boolean z, BitSet bitSet, ATNConfigSet aTNConfigSet) {
        Parser parser = this.parser;
        if (parser != null) {
            parser.getErrorListenerDispatch().reportAmbiguity(this.parser, dfa, i, i2, z, bitSet, aTNConfigSet);
        }
    }

    protected void reportAttemptingFullContext(DFA dfa, BitSet bitSet, ATNConfigSet aTNConfigSet, int i, int i2) {
        Parser parser = this.parser;
        if (parser != null) {
            parser.getErrorListenerDispatch().reportAttemptingFullContext(this.parser, dfa, i, i2, bitSet, aTNConfigSet);
        }
    }

    protected void reportContextSensitivity(DFA dfa, int i, ATNConfigSet aTNConfigSet, int i2, int i3) {
        Parser parser = this.parser;
        if (parser != null) {
            parser.getErrorListenerDispatch().reportContextSensitivity(this.parser, dfa, i2, i3, i, aTNConfigSet);
        }
    }

    @Override
    public void reset() {
    }

    protected ATNConfig ruleTransition(ATNConfig aTNConfig, RuleTransition ruleTransition) {
        return new ATNConfig(aTNConfig, ruleTransition.target, SingletonPredictionContext.create(aTNConfig.context, ruleTransition.followState.stateNumber));
    }

    public final void setPredictionMode(PredictionMode predictionMode) {
        this.mode = predictionMode;
    }

    protected Pair<ATNConfigSet, ATNConfigSet> splitAccordingToSemanticValidity(ATNConfigSet aTNConfigSet, ParserRuleContext parserRuleContext) {
        ATNConfigSet aTNConfigSet2 = new ATNConfigSet(aTNConfigSet.fullCtx);
        ATNConfigSet aTNConfigSet3 = new ATNConfigSet(aTNConfigSet.fullCtx);
        Iterator<ATNConfig> it = aTNConfigSet.iterator();
        while (it.hasNext()) {
            ATNConfig next = it.next();
            if (next.semanticContext == SemanticContext.NONE) {
                aTNConfigSet2.add(next);
            } else if (evalSemanticContext(next.semanticContext, parserRuleContext, next.alt, aTNConfigSet.fullCtx)) {
                aTNConfigSet2.add(next);
            } else {
                aTNConfigSet3.add(next);
            }
        }
        return new Pair<>(aTNConfigSet2, aTNConfigSet3);
    }
}
