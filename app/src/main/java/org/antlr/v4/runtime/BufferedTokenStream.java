package org.antlr.v4.runtime;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.antlr.v4.runtime.misc.Interval;

public class BufferedTokenStream implements TokenStream {
    static final boolean $assertionsDisabled = false;
    protected boolean fetchedEOF;
    protected TokenSource tokenSource;
    protected List<Token> tokens = new ArrayList(100);
    protected int p = -1;

    public BufferedTokenStream(TokenSource tokenSource) {
        if (tokenSource == null) {
            throw new NullPointerException("tokenSource cannot be null");
        }
        this.tokenSource = tokenSource;
    }

    @Override
    public int LA(int i) {
        return LT(i).getType();
    }

    protected Token LB(int i) {
        int i2 = this.p;
        if (i2 - i < 0) {
            return null;
        }
        return this.tokens.get(i2 - i);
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
        int i2 = (this.p + i) - 1;
        sync(i2);
        if (i2 < this.tokens.size()) {
            return this.tokens.get(i2);
        }
        return this.tokens.get(r2.size() - 1);
    }

    protected int adjustSeekIndex(int i) {
        return i;
    }

    @Override
    public void consume() {
        int i = this.p;
        boolean z = false;
        if (i >= 0 && (!this.fetchedEOF ? i < this.tokens.size() : i < this.tokens.size() - 1)) {
            z = true;
        }
        if (!z && LA(1) == -1) {
            throw new IllegalStateException("cannot consume EOF");
        }
        if (sync(this.p + 1)) {
            this.p = adjustSeekIndex(this.p + 1);
        }
    }

    protected int fetch(int i) {
        if (this.fetchedEOF) {
            return 0;
        }
        for (int i2 = 0; i2 < i; i2++) {
            Token tokenNextToken = this.tokenSource.nextToken();
            if (tokenNextToken instanceof WritableToken) {
                ((WritableToken) tokenNextToken).setTokenIndex(this.tokens.size());
            }
            this.tokens.add(tokenNextToken);
            if (tokenNextToken.getType() == -1) {
                this.fetchedEOF = true;
                return i2 + 1;
            }
        }
        return i;
    }

    public void fill() {
        lazyInit();
        while (fetch(1000) >= 1000) {
        }
    }

    protected List<Token> filterForChannel(int i, int i2, int i3) {
        ArrayList arrayList = new ArrayList();
        while (i <= i2) {
            Token token = this.tokens.get(i);
            if (i3 == -1) {
                if (token.getChannel() != 0) {
                    arrayList.add(token);
                }
            } else if (token.getChannel() == i3) {
                arrayList.add(token);
            }
            i++;
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return arrayList;
    }

    public List<Token> get(int i, int i2) {
        if (i < 0 || i2 < 0) {
            return null;
        }
        lazyInit();
        ArrayList arrayList = new ArrayList();
        if (i2 >= this.tokens.size()) {
            i2 = this.tokens.size() - 1;
        }
        while (i <= i2) {
            Token token = this.tokens.get(i);
            if (token.getType() == -1) {
                break;
            }
            arrayList.add(token);
            i++;
        }
        return arrayList;
    }

    @Override
    public Token get(int i) {
        if (i >= 0 && i < this.tokens.size()) {
            return this.tokens.get(i);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("token index ");
        sb.append(i);
        sb.append(" out of range 0..");
        sb.append(this.tokens.size() - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public List<Token> getHiddenTokensToLeft(int i) {
        return getHiddenTokensToLeft(i, -1);
    }

    public List<Token> getHiddenTokensToLeft(int i, int i2) {
        int i3;
        int iPreviousTokenOnChannel;
        lazyInit();
        if (i >= 0 && i < this.tokens.size()) {
            if (i == 0 || (iPreviousTokenOnChannel = previousTokenOnChannel(i - 1, 0)) == i3) {
                return null;
            }
            return filterForChannel(iPreviousTokenOnChannel + 1, i3, i2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(" not in 0..");
        sb.append(this.tokens.size() - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public List<Token> getHiddenTokensToRight(int i) {
        return getHiddenTokensToRight(i, -1);
    }

    public List<Token> getHiddenTokensToRight(int i, int i2) {
        lazyInit();
        if (i < 0 || i >= this.tokens.size()) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append(" not in 0..");
            sb.append(this.tokens.size() - 1);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        int i3 = i + 1;
        int iNextTokenOnChannel = nextTokenOnChannel(i3, 0);
        if (iNextTokenOnChannel == -1) {
            iNextTokenOnChannel = size() - 1;
        }
        return filterForChannel(i3, iNextTokenOnChannel, i2);
    }

    @Override
    public String getSourceName() {
        return this.tokenSource.getSourceName();
    }

    @Override
    public String getText() {
        return getText(Interval.of(0, size() - 1));
    }

    @Override
    public String getText(RuleContext ruleContext) {
        return getText(ruleContext.getSourceInterval());
    }

    @Override
    public String getText(Token token, Token token2) {
        return (token == null || token2 == null) ? "" : getText(Interval.of(token.getTokenIndex(), token2.getTokenIndex()));
    }

    @Override
    public String getText(Interval interval) {
        int i = interval.a;
        int size = interval.b;
        if (i < 0 || size < 0) {
            return "";
        }
        fill();
        if (size >= this.tokens.size()) {
            size = this.tokens.size() - 1;
        }
        StringBuilder sb = new StringBuilder();
        while (i <= size) {
            Token token = this.tokens.get(i);
            if (token.getType() == -1) {
                break;
            }
            sb.append(token.getText());
            i++;
        }
        return sb.toString();
    }

    @Override
    public TokenSource getTokenSource() {
        return this.tokenSource;
    }

    public List<Token> getTokens() {
        return this.tokens;
    }

    public List<Token> getTokens(int i, int i2) {
        return getTokens(i, i2, (Set<Integer>) null);
    }

    public List<Token> getTokens(int i, int i2, int i3) {
        HashSet hashSet = new HashSet(i3);
        hashSet.add(Integer.valueOf(i3));
        return getTokens(i, i2, hashSet);
    }

    public List<Token> getTokens(int i, int i2, Set<Integer> set) {
        lazyInit();
        if (i < 0 || i2 >= this.tokens.size() || i2 < 0 || i >= this.tokens.size()) {
            StringBuilder sb = new StringBuilder();
            sb.append("start ");
            sb.append(i);
            sb.append(" or stop ");
            sb.append(i2);
            sb.append(" not in 0..");
            sb.append(this.tokens.size() - 1);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i > i2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (i <= i2) {
            Token token = this.tokens.get(i);
            if (set == null || set.contains(Integer.valueOf(token.getType()))) {
                arrayList.add(token);
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @Override
    public int index() {
        return this.p;
    }

    protected final void lazyInit() {
        if (this.p == -1) {
            setup();
        }
    }

    @Override
    public int mark() {
        return 0;
    }

    protected int nextTokenOnChannel(int i, int i2) {
        sync(i);
        if (i >= size()) {
            return size() - 1;
        }
        Token token = this.tokens.get(i);
        while (true) {
            Token token2 = token;
            if (token2.getChannel() == i2 || token2.getType() == -1) {
                return i;
            }
            i++;
            sync(i);
            token = this.tokens.get(i);
        }
    }

    protected int previousTokenOnChannel(int i, int i2) {
        sync(i);
        if (i >= size()) {
            return size() - 1;
        }
        while (i >= 0) {
            Token token = this.tokens.get(i);
            if (token.getType() == -1 || token.getChannel() == i2) {
                break;
            }
            i--;
        }
        return i;
    }

    @Override
    public void release(int i) {
    }

    @Deprecated
    public void reset() {
        seek(0);
    }

    @Override
    public void seek(int i) {
        lazyInit();
        this.p = adjustSeekIndex(i);
    }

    public void setTokenSource(TokenSource tokenSource) {
        this.tokenSource = tokenSource;
        this.tokens.clear();
        this.p = -1;
        this.fetchedEOF = false;
    }

    protected void setup() {
        sync(0);
        this.p = adjustSeekIndex(0);
    }

    @Override
    public int size() {
        return this.tokens.size();
    }

    protected boolean sync(int i) {
        int size = (i - this.tokens.size()) + 1;
        return size <= 0 || fetch(size) >= size;
    }
}
