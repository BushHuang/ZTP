package org.antlr.v4.runtime;

import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.misc.Pair;

public interface TokenFactory<Symbol extends Token> {
    Symbol create(int i, String str);

    Symbol create(Pair<TokenSource, CharStream> pair, int i, String str, int i2, int i3, int i4, int i5, int i6);
}
