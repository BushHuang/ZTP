package org.antlr.v4.runtime.atn;

import org.antlr.v4.runtime.TokenStream;

public class PredicateEvalInfo extends DecisionEventInfo {
    public final boolean evalResult;
    public final int predictedAlt;
    public final SemanticContext semctx;

    public PredicateEvalInfo(int i, TokenStream tokenStream, int i2, int i3, SemanticContext semanticContext, boolean z, int i4, boolean z2) {
        super(i, new ATNConfigSet(), tokenStream, i2, i3, z2);
        this.semctx = semanticContext;
        this.evalResult = z;
        this.predictedAlt = i4;
    }
}
