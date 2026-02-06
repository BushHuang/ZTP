package org.antlr.v4.runtime;

import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import org.antlr.v4.runtime.atn.ATNConfigSet;
import org.antlr.v4.runtime.dfa.DFA;

public class ProxyErrorListener implements ANTLRErrorListener {
    private final Collection<? extends ANTLRErrorListener> delegates;

    public ProxyErrorListener(Collection<? extends ANTLRErrorListener> collection) {
        if (collection == null) {
            throw new NullPointerException("delegates");
        }
        this.delegates = collection;
    }

    @Override
    public void reportAmbiguity(Parser parser, DFA dfa, int i, int i2, boolean z, BitSet bitSet, ATNConfigSet aTNConfigSet) {
        Iterator<? extends ANTLRErrorListener> it = this.delegates.iterator();
        while (it.hasNext()) {
            it.next().reportAmbiguity(parser, dfa, i, i2, z, bitSet, aTNConfigSet);
        }
    }

    @Override
    public void reportAttemptingFullContext(Parser parser, DFA dfa, int i, int i2, BitSet bitSet, ATNConfigSet aTNConfigSet) {
        Iterator<? extends ANTLRErrorListener> it = this.delegates.iterator();
        while (it.hasNext()) {
            it.next().reportAttemptingFullContext(parser, dfa, i, i2, bitSet, aTNConfigSet);
        }
    }

    @Override
    public void reportContextSensitivity(Parser parser, DFA dfa, int i, int i2, int i3, ATNConfigSet aTNConfigSet) {
        Iterator<? extends ANTLRErrorListener> it = this.delegates.iterator();
        while (it.hasNext()) {
            it.next().reportContextSensitivity(parser, dfa, i, i2, i3, aTNConfigSet);
        }
    }

    @Override
    public void syntaxError(Recognizer<?, ?> recognizer, Object obj, int i, int i2, String str, RecognitionException recognitionException) {
        Iterator<? extends ANTLRErrorListener> it = this.delegates.iterator();
        while (it.hasNext()) {
            it.next().syntaxError(recognizer, obj, i, i2, str, recognitionException);
        }
    }
}
