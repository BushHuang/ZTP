package org.antlr.v4.runtime.atn;

import java.util.BitSet;
import org.antlr.v4.runtime.TokenStream;

public class AmbiguityInfo extends DecisionEventInfo {
    public BitSet ambigAlts;

    public AmbiguityInfo(int i, ATNConfigSet aTNConfigSet, BitSet bitSet, TokenStream tokenStream, int i2, int i3, boolean z) {
        super(i, aTNConfigSet, tokenStream, i2, i3, z);
        this.ambigAlts = bitSet;
    }
}
