package org.antlr.v4.runtime.atn;

import java.util.BitSet;
import java.util.HashSet;
import java.util.Set;
import org.antlr.v4.runtime.RuleContext;
import org.antlr.v4.runtime.misc.IntSet;
import org.antlr.v4.runtime.misc.IntervalSet;

public class LL1Analyzer {
    public static final int HIT_PRED = 0;
    public final ATN atn;

    public LL1Analyzer(ATN atn) {
        this.atn = atn;
    }

    public IntervalSet LOOK(ATNState aTNState, RuleContext ruleContext) {
        return LOOK(aTNState, null, ruleContext);
    }

    public IntervalSet LOOK(ATNState aTNState, ATNState aTNState2, RuleContext ruleContext) throws Throwable {
        IntervalSet intervalSet = new IntervalSet(new int[0]);
        _LOOK(aTNState, aTNState2, ruleContext != null ? PredictionContext.fromRuleContext(aTNState.atn, ruleContext) : null, intervalSet, new HashSet(), new BitSet(), true, true);
        return intervalSet;
    }

    protected void _LOOK(ATNState aTNState, ATNState aTNState2, PredictionContext predictionContext, IntervalSet intervalSet, Set<ATNConfig> set, BitSet bitSet, boolean z, boolean z2) throws Throwable {
        int i;
        int i2;
        RuleTransition ruleTransition;
        if (set.add(new ATNConfig(aTNState, 0, predictionContext))) {
            if (aTNState == aTNState2) {
                if (predictionContext == null) {
                    intervalSet.add(-2);
                    return;
                } else if (predictionContext.isEmpty() && z2) {
                    intervalSet.add(-1);
                    return;
                }
            }
            if (aTNState instanceof RuleStopState) {
                if (predictionContext == null) {
                    intervalSet.add(-2);
                    return;
                }
                if (predictionContext.isEmpty() && z2) {
                    intervalSet.add(-1);
                    return;
                }
                if (predictionContext != PredictionContext.EMPTY) {
                    boolean z3 = bitSet.get(aTNState.ruleIndex);
                    try {
                        bitSet.clear(aTNState.ruleIndex);
                        for (int i3 = 0; i3 < predictionContext.size(); i3++) {
                            _LOOK(this.atn.states.get(predictionContext.getReturnState(i3)), aTNState2, predictionContext.getParent(i3), intervalSet, set, bitSet, z, z2);
                        }
                        if (z3) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        if (z3) {
                            bitSet.set(aTNState.ruleIndex);
                        }
                    }
                }
            }
            int i4 = 0;
            for (int numberOfTransitions = aTNState.getNumberOfTransitions(); i4 < numberOfTransitions; numberOfTransitions = i2) {
                Transition transition = aTNState.transition(i4);
                if (transition.getClass() == RuleTransition.class) {
                    RuleTransition ruleTransition2 = (RuleTransition) transition;
                    if (bitSet.get(ruleTransition2.target.ruleIndex)) {
                        i = i4;
                        i2 = numberOfTransitions;
                    } else {
                        SingletonPredictionContext singletonPredictionContextCreate = SingletonPredictionContext.create(predictionContext, ruleTransition2.followState.stateNumber);
                        try {
                            bitSet.set(((RuleTransition) transition).target.ruleIndex);
                            ruleTransition = ruleTransition2;
                            i = i4;
                            i2 = numberOfTransitions;
                            try {
                                _LOOK(transition.target, aTNState2, singletonPredictionContextCreate, intervalSet, set, bitSet, z, z2);
                                bitSet.clear(ruleTransition.target.ruleIndex);
                            } catch (Throwable th) {
                                th = th;
                                bitSet.clear(ruleTransition.target.ruleIndex);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            ruleTransition = ruleTransition2;
                        }
                    }
                } else {
                    i = i4;
                    i2 = numberOfTransitions;
                    if (transition instanceof AbstractPredicateTransition) {
                        if (z) {
                            _LOOK(transition.target, aTNState2, predictionContext, intervalSet, set, bitSet, z, z2);
                        } else {
                            intervalSet.add(0);
                        }
                    } else if (transition.isEpsilon()) {
                        _LOOK(transition.target, aTNState2, predictionContext, intervalSet, set, bitSet, z, z2);
                    } else if (transition.getClass() == WildcardTransition.class) {
                        intervalSet.addAll((IntSet) IntervalSet.of(1, this.atn.maxTokenType));
                    } else {
                        IntervalSet intervalSetLabel = transition.label();
                        if (intervalSetLabel != null) {
                            if (transition instanceof NotSetTransition) {
                                intervalSetLabel = intervalSetLabel.complement((IntSet) IntervalSet.of(1, this.atn.maxTokenType));
                            }
                            intervalSet.addAll((IntSet) intervalSetLabel);
                        }
                    }
                }
                i4 = i + 1;
            }
        }
    }

    public IntervalSet[] getDecisionLookahead(ATNState aTNState) throws Throwable {
        if (aTNState == null) {
            return null;
        }
        IntervalSet[] intervalSetArr = new IntervalSet[aTNState.getNumberOfTransitions()];
        for (int i = 0; i < aTNState.getNumberOfTransitions(); i++) {
            intervalSetArr[i] = new IntervalSet(new int[0]);
            _LOOK(aTNState.transition(i).target, null, PredictionContext.EMPTY, intervalSetArr[i], new HashSet(), new BitSet(), false, false);
            if (intervalSetArr[i].size() == 0 || intervalSetArr[i].contains(0)) {
                intervalSetArr[i] = null;
            }
        }
        return intervalSetArr;
    }
}
