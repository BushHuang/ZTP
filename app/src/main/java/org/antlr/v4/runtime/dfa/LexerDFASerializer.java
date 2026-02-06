package org.antlr.v4.runtime.dfa;

import org.antlr.v4.runtime.VocabularyImpl;

public class LexerDFASerializer extends DFASerializer {
    public LexerDFASerializer(DFA dfa) {
        super(dfa, VocabularyImpl.EMPTY_VOCABULARY);
    }

    @Override
    protected String getEdgeLabel(int i) {
        StringBuilder sbAppendCodePoint = new StringBuilder("'").appendCodePoint(i);
        sbAppendCodePoint.append("'");
        return sbAppendCodePoint.toString();
    }
}
