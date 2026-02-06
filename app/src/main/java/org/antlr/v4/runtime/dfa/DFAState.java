package org.antlr.v4.runtime.dfa;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.antlr.v4.runtime.atn.ATNConfig;
import org.antlr.v4.runtime.atn.ATNConfigSet;
import org.antlr.v4.runtime.atn.LexerActionExecutor;
import org.antlr.v4.runtime.atn.SemanticContext;
import org.antlr.v4.runtime.misc.MurmurHash;

public class DFAState {
    public ATNConfigSet configs;
    public DFAState[] edges;
    public boolean isAcceptState;
    public LexerActionExecutor lexerActionExecutor;
    public PredPrediction[] predicates;
    public int prediction;
    public boolean requiresFullContext;
    public int stateNumber;

    public static class PredPrediction {
        public int alt;
        public SemanticContext pred;

        public PredPrediction(SemanticContext semanticContext, int i) {
            this.alt = i;
            this.pred = semanticContext;
        }

        public String toString() {
            return "(" + this.pred + ", " + this.alt + ")";
        }
    }

    public DFAState() {
        this.stateNumber = -1;
        this.configs = new ATNConfigSet();
        this.isAcceptState = false;
    }

    public DFAState(int i) {
        this.stateNumber = -1;
        this.configs = new ATNConfigSet();
        this.isAcceptState = false;
        this.stateNumber = i;
    }

    public DFAState(ATNConfigSet aTNConfigSet) {
        this.stateNumber = -1;
        this.configs = new ATNConfigSet();
        this.isAcceptState = false;
        this.configs = aTNConfigSet;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DFAState) {
            return this.configs.equals(((DFAState) obj).configs);
        }
        return false;
    }

    public Set<Integer> getAltSet() {
        HashSet hashSet = new HashSet();
        ATNConfigSet aTNConfigSet = this.configs;
        if (aTNConfigSet != null) {
            Iterator<ATNConfig> it = aTNConfigSet.iterator();
            while (it.hasNext()) {
                hashSet.add(Integer.valueOf(it.next().alt));
            }
        }
        if (hashSet.isEmpty()) {
            return null;
        }
        return hashSet;
    }

    public int hashCode() {
        return MurmurHash.finish(MurmurHash.update(MurmurHash.initialize(7), this.configs.hashCode()), 1);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.stateNumber);
        sb.append(":");
        sb.append(this.configs);
        if (this.isAcceptState) {
            sb.append("=>");
            PredPrediction[] predPredictionArr = this.predicates;
            if (predPredictionArr != null) {
                sb.append(Arrays.toString(predPredictionArr));
            } else {
                sb.append(this.prediction);
            }
        }
        return sb.toString();
    }
}
