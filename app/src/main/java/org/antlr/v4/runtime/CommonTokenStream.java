package org.antlr.v4.runtime;

public class CommonTokenStream extends BufferedTokenStream {
    protected int channel;

    public CommonTokenStream(TokenSource tokenSource) {
        super(tokenSource);
        this.channel = 0;
    }

    public CommonTokenStream(TokenSource tokenSource, int i) {
        this(tokenSource);
        this.channel = i;
    }

    @Override
    protected Token LB(int i) {
        if (i == 0 || this.p - i < 0) {
            return null;
        }
        int iPreviousTokenOnChannel = this.p;
        for (int i2 = 1; i2 <= i && iPreviousTokenOnChannel > 0; i2++) {
            iPreviousTokenOnChannel = previousTokenOnChannel(iPreviousTokenOnChannel - 1, this.channel);
        }
        if (iPreviousTokenOnChannel < 0) {
            return null;
        }
        return this.tokens.get(iPreviousTokenOnChannel);
    }

    @Override
    public Token LT(int i) {
        lazyInit();
        if (i == 0) {
            return null;
        }
        if (i < 0) {
            return LB(-i);
        }
        int iNextTokenOnChannel = this.p;
        for (int i2 = 1; i2 < i; i2++) {
            int i3 = iNextTokenOnChannel + 1;
            if (sync(i3)) {
                iNextTokenOnChannel = nextTokenOnChannel(i3, this.channel);
            }
        }
        return this.tokens.get(iNextTokenOnChannel);
    }

    @Override
    protected int adjustSeekIndex(int i) {
        return nextTokenOnChannel(i, this.channel);
    }

    public int getNumberOfOnChannelTokens() {
        fill();
        int i = 0;
        for (int i2 = 0; i2 < this.tokens.size(); i2++) {
            Token token = this.tokens.get(i2);
            if (token.getChannel() == this.channel) {
                i++;
            }
            if (token.getType() == -1) {
                break;
            }
        }
        return i;
    }
}
