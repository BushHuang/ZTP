package org.antlr.v4.runtime;

import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.misc.Pair;

public class CommonTokenFactory implements TokenFactory<CommonToken> {
    public static final TokenFactory<CommonToken> DEFAULT = new CommonTokenFactory();
    protected final boolean copyText;

    public CommonTokenFactory() {
        this(false);
    }

    public CommonTokenFactory(boolean z) {
        this.copyText = z;
    }

    @Override
    public CommonToken create(int i, String str) {
        return new CommonToken(i, str);
    }

    @Override
    public CommonToken create(Pair<TokenSource, CharStream> pair, int i, String str, int i2, int i3, int i4, int i5, int i6) {
        CommonToken commonToken = new CommonToken(pair, i, i2, i3, i4);
        commonToken.setLine(i5);
        commonToken.setCharPositionInLine(i6);
        if (str != null) {
            commonToken.setText(str);
        } else if (this.copyText && pair.b != null) {
            commonToken.setText(pair.b.getText(Interval.of(i3, i4)));
        }
        return commonToken;
    }

    @Override
    public Token create(Pair pair, int i, String str, int i2, int i3, int i4, int i5, int i6) {
        return create((Pair<TokenSource, CharStream>) pair, i, str, i2, i3, i4, i5, i6);
    }
}
