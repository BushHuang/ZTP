package org.antlr.v4.runtime.atn;

import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.antlr.v4.runtime.misc.AbstractEqualityComparator;
import org.antlr.v4.runtime.misc.FlexibleHashMap;
import org.antlr.v4.runtime.misc.MurmurHash;

public enum PredictionMode {
    SLL,
    LL,
    LL_EXACT_AMBIG_DETECTION;

    private static final class AltAndContextConfigEqualityComparator extends AbstractEqualityComparator<ATNConfig> {
        public static final AltAndContextConfigEqualityComparator INSTANCE = new AltAndContextConfigEqualityComparator();

        private AltAndContextConfigEqualityComparator() {
        }

        @Override
        public boolean equals(ATNConfig aTNConfig, ATNConfig aTNConfig2) {
            if (aTNConfig == aTNConfig2) {
                return true;
            }
            return aTNConfig != null && aTNConfig2 != null && aTNConfig.state.stateNumber == aTNConfig2.state.stateNumber && aTNConfig.context.equals(aTNConfig2.context);
        }

        @Override
        public int hashCode(ATNConfig aTNConfig) {
            return MurmurHash.finish(MurmurHash.update(MurmurHash.update(MurmurHash.initialize(7), aTNConfig.state.stateNumber), aTNConfig.context), 2);
        }
    }

    static class AltAndContextMap extends FlexibleHashMap<ATNConfig, BitSet> {
        public AltAndContextMap() {
            super(AltAndContextConfigEqualityComparator.INSTANCE);
        }
    }

    public static boolean allConfigsInRuleStopStates(ATNConfigSet aTNConfigSet) {
        Iterator<ATNConfig> it = aTNConfigSet.iterator();
        while (it.hasNext()) {
            if (!(it.next().state instanceof RuleStopState)) {
                return false;
            }
        }
        return true;
    }

    public static boolean allSubsetsConflict(Collection<BitSet> collection) {
        return !hasNonConflictingAltSet(collection);
    }

    public static boolean allSubsetsEqual(Collection<BitSet> collection) {
        Iterator<BitSet> it = collection.iterator();
        BitSet next = it.next();
        while (it.hasNext()) {
            if (!it.next().equals(next)) {
                return false;
            }
        }
        return true;
    }

    public static BitSet getAlts(Collection<BitSet> collection) {
        BitSet bitSet = new BitSet();
        Iterator<BitSet> it = collection.iterator();
        while (it.hasNext()) {
            bitSet.or(it.next());
        }
        return bitSet;
    }

    public static BitSet getAlts(ATNConfigSet aTNConfigSet) {
        BitSet bitSet = new BitSet();
        Iterator<ATNConfig> it = aTNConfigSet.iterator();
        while (it.hasNext()) {
            bitSet.set(it.next().alt);
        }
        return bitSet;
    }

    public static Collection<BitSet> getConflictingAltSubsets(ATNConfigSet aTNConfigSet) {
        AltAndContextMap altAndContextMap = new AltAndContextMap();
        Iterator<ATNConfig> it = aTNConfigSet.iterator();
        while (it.hasNext()) {
            ATNConfig next = it.next();
            BitSet bitSet = (BitSet) altAndContextMap.get(next);
            if (bitSet == null) {
                bitSet = new BitSet();
                altAndContextMap.put(next, bitSet);
            }
            bitSet.set(next.alt);
        }
        return altAndContextMap.values();
    }

    public static int getSingleViableAlt(Collection<BitSet> collection) {
        BitSet bitSet = new BitSet();
        Iterator<BitSet> it = collection.iterator();
        while (it.hasNext()) {
            bitSet.set(it.next().nextSetBit(0));
            if (bitSet.cardinality() > 1) {
                return 0;
            }
        }
        return bitSet.nextSetBit(0);
    }

    public static Map<ATNState, BitSet> getStateToAltMap(ATNConfigSet aTNConfigSet) {
        HashMap map = new HashMap();
        Iterator<ATNConfig> it = aTNConfigSet.iterator();
        while (it.hasNext()) {
            ATNConfig next = it.next();
            BitSet bitSet = (BitSet) map.get(next.state);
            if (bitSet == null) {
                bitSet = new BitSet();
                map.put(next.state, bitSet);
            }
            bitSet.set(next.alt);
        }
        return map;
    }

    public static int getUniqueAlt(Collection<BitSet> collection) {
        BitSet alts = getAlts(collection);
        if (alts.cardinality() == 1) {
            return alts.nextSetBit(0);
        }
        return 0;
    }

    public static boolean hasConfigInRuleStopState(ATNConfigSet aTNConfigSet) {
        Iterator<ATNConfig> it = aTNConfigSet.iterator();
        while (it.hasNext()) {
            if (it.next().state instanceof RuleStopState) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasConflictingAltSet(Collection<BitSet> collection) {
        Iterator<BitSet> it = collection.iterator();
        while (it.hasNext()) {
            if (it.next().cardinality() > 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasNonConflictingAltSet(Collection<BitSet> collection) {
        Iterator<BitSet> it = collection.iterator();
        while (it.hasNext()) {
            if (it.next().cardinality() == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean hasSLLConflictTerminatingPrediction(PredictionMode predictionMode, ATNConfigSet aTNConfigSet) {
        if (allConfigsInRuleStopStates(aTNConfigSet)) {
            return true;
        }
        if (predictionMode == SLL && aTNConfigSet.hasSemanticContext) {
            ATNConfigSet aTNConfigSet2 = new ATNConfigSet();
            Iterator<ATNConfig> it = aTNConfigSet.iterator();
            while (it.hasNext()) {
                aTNConfigSet2.add(new ATNConfig(it.next(), SemanticContext.NONE));
            }
            aTNConfigSet = aTNConfigSet2;
        }
        return hasConflictingAltSet(getConflictingAltSubsets(aTNConfigSet)) && !hasStateAssociatedWithOneAlt(aTNConfigSet);
    }

    public static boolean hasStateAssociatedWithOneAlt(ATNConfigSet aTNConfigSet) {
        Iterator<BitSet> it = getStateToAltMap(aTNConfigSet).values().iterator();
        while (it.hasNext()) {
            if (it.next().cardinality() == 1) {
                return true;
            }
        }
        return false;
    }

    public static int resolvesToJustOneViableAlt(Collection<BitSet> collection) {
        return getSingleViableAlt(collection);
    }
}
