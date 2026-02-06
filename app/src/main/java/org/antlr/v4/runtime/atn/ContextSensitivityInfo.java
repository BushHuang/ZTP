package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.TokenStream;

public class ContextSensitivityInfo extends DecisionEventInfo {
    public ContextSensitivityInfo(int i, ATNConfigSet aTNConfigSet, TokenStream tokenStream, int i2, int i3) {
        super(i, aTNConfigSet, tokenStream, i2, i3, true);
    }
}
