package org.antlr.v4.runtime.atn;

import java.util.ArrayList;
import java.util.List;
import org.antlr.v4.runtime.dfa.DFA;

public class ParseInfo {
    protected final ProfilingATNSimulator atnSimulator;

    public ParseInfo(ProfilingATNSimulator profilingATNSimulator) {
        this.atnSimulator = profilingATNSimulator;
    }

    public int getDFASize() {
        DFA[] dfaArr = this.atnSimulator.decisionToDFA;
        int dFASize = 0;
        for (int i = 0; i < dfaArr.length; i++) {
            dFASize += getDFASize(i);
        }
        return dFASize;
    }

    public int getDFASize(int i) {
        return this.atnSimulator.decisionToDFA[i].states.size();
    }

    public DecisionInfo[] getDecisionInfo() {
        return this.atnSimulator.getDecisionInfo();
    }

    public List<Integer> getLLDecisions() {
        DecisionInfo[] decisionInfo = this.atnSimulator.getDecisionInfo();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < decisionInfo.length; i++) {
            if (decisionInfo[i].LL_Fallback > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    public long getTotalATNLookaheadOps() {
        DecisionInfo[] decisionInfo = this.atnSimulator.getDecisionInfo();
        long j = 0;
        for (int i = 0; i < decisionInfo.length; i++) {
            j = j + decisionInfo[i].SLL_ATNTransitions + decisionInfo[i].LL_ATNTransitions;
        }
        return j;
    }

    public long getTotalLLATNLookaheadOps() {
        long j = 0;
        for (DecisionInfo decisionInfo : this.atnSimulator.getDecisionInfo()) {
            j += decisionInfo.LL_ATNTransitions;
        }
        return j;
    }

    public long getTotalLLLookaheadOps() {
        long j = 0;
        for (DecisionInfo decisionInfo : this.atnSimulator.getDecisionInfo()) {
            j += decisionInfo.LL_TotalLook;
        }
        return j;
    }

    public long getTotalSLLATNLookaheadOps() {
        long j = 0;
        for (DecisionInfo decisionInfo : this.atnSimulator.getDecisionInfo()) {
            j += decisionInfo.SLL_ATNTransitions;
        }
        return j;
    }

    public long getTotalSLLLookaheadOps() {
        long j = 0;
        for (DecisionInfo decisionInfo : this.atnSimulator.getDecisionInfo()) {
            j += decisionInfo.SLL_TotalLook;
        }
        return j;
    }

    public long getTotalTimeInPrediction() {
        long j = 0;
        for (DecisionInfo decisionInfo : this.atnSimulator.getDecisionInfo()) {
            j += decisionInfo.timeInPrediction;
        }
        return j;
    }
}
