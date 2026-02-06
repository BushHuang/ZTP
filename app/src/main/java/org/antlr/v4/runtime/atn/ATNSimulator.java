package org.antlr.v4.runtime.atn;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.UUID;
import org.antlr.v4.runtime.dfa.DFAState;
import org.antlr.v4.runtime.misc.IntervalSet;

public abstract class ATNSimulator {
    public static final DFAState ERROR;
    public final ATN atn;
    protected final PredictionContextCache sharedContextCache;

    @Deprecated
    public static final int SERIALIZED_VERSION = ATNDeserializer.SERIALIZED_VERSION;

    @Deprecated
    public static final UUID SERIALIZED_UUID = ATNDeserializer.SERIALIZED_UUID;

    static {
        DFAState dFAState = new DFAState(new ATNConfigSet());
        ERROR = dFAState;
        dFAState.stateNumber = Integer.MAX_VALUE;
    }

    public ATNSimulator(ATN atn, PredictionContextCache predictionContextCache) {
        this.atn = atn;
        this.sharedContextCache = predictionContextCache;
    }

    @Deprecated
    public static void checkCondition(boolean z) {
        new ATNDeserializer().checkCondition(z);
    }

    @Deprecated
    public static void checkCondition(boolean z, String str) {
        new ATNDeserializer().checkCondition(z, str);
    }

    @Deprecated
    public static ATN deserialize(char[] cArr) {
        return new ATNDeserializer().deserialize(cArr);
    }

    @Deprecated
    public static Transition edgeFactory(ATN atn, int i, int i2, int i3, int i4, int i5, int i6, List<IntervalSet> list) {
        return new ATNDeserializer().edgeFactory(atn, i, i2, i3, i4, i5, i6, list);
    }

    @Deprecated
    public static ATNState stateFactory(int i, int i2) {
        return new ATNDeserializer().stateFactory(i, i2);
    }

    @Deprecated
    public static int toInt(char c) {
        return ATNDeserializer.toInt(c);
    }

    @Deprecated
    public static int toInt32(char[] cArr, int i) {
        return ATNDeserializer.toInt32(cArr, i);
    }

    @Deprecated
    public static long toLong(char[] cArr, int i) {
        return ATNDeserializer.toLong(cArr, i);
    }

    @Deprecated
    public static UUID toUUID(char[] cArr, int i) {
        return ATNDeserializer.toUUID(cArr, i);
    }

    public void clearDFA() {
        throw new UnsupportedOperationException("This ATN simulator does not support clearing the DFA.");
    }

    public PredictionContext getCachedContext(PredictionContext predictionContext) {
        PredictionContext cachedContext;
        PredictionContextCache predictionContextCache = this.sharedContextCache;
        if (predictionContextCache == null) {
            return predictionContext;
        }
        synchronized (predictionContextCache) {
            cachedContext = PredictionContext.getCachedContext(predictionContext, this.sharedContextCache, new IdentityHashMap());
        }
        return cachedContext;
    }

    public PredictionContextCache getSharedContextCache() {
        return this.sharedContextCache;
    }

    public abstract void reset();
}
