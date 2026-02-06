package org.antlr.v4.runtime;

import java.util.List;
import org.antlr.v4.runtime.misc.Pair;

public class ListTokenSource implements TokenSource {
    private TokenFactory<?> _factory;
    protected Token eofToken;
    protected int i;
    private final String sourceName;
    protected final List<? extends Token> tokens;

    public ListTokenSource(List<? extends Token> list) {
        this(list, null);
    }

    public ListTokenSource(List<? extends Token> list, String str) {
        this._factory = CommonTokenFactory.DEFAULT;
        if (list == null) {
            throw new NullPointerException("tokens cannot be null");
        }
        this.tokens = list;
        this.sourceName = str;
    }

    @Override
    public int getCharPositionInLine() {
        int iLastIndexOf;
        if (this.i < this.tokens.size()) {
            return this.tokens.get(this.i).getCharPositionInLine();
        }
        Token token = this.eofToken;
        if (token != null) {
            return token.getCharPositionInLine();
        }
        if (this.tokens.size() <= 0) {
            return 0;
        }
        Token token2 = this.tokens.get(r0.size() - 1);
        String text = token2.getText();
        return (text == null || (iLastIndexOf = text.lastIndexOf(10)) < 0) ? ((token2.getCharPositionInLine() + token2.getStopIndex()) - token2.getStartIndex()) + 1 : (text.length() - iLastIndexOf) - 1;
    }

    @Override
    public CharStream getInputStream() {
        if (this.i < this.tokens.size()) {
            return this.tokens.get(this.i).getInputStream();
        }
        Token token = this.eofToken;
        if (token != null) {
            return token.getInputStream();
        }
        if (this.tokens.size() <= 0) {
            return null;
        }
        return this.tokens.get(r0.size() - 1).getInputStream();
    }

    @Override
    public int getLine() {
        if (this.i < this.tokens.size()) {
            return this.tokens.get(this.i).getLine();
        }
        Token token = this.eofToken;
        if (token != null) {
            return token.getLine();
        }
        int line = 1;
        if (this.tokens.size() > 0) {
            List<? extends Token> list = this.tokens;
            Token token2 = list.get(list.size() - 1);
            line = token2.getLine();
            String text = token2.getText();
            if (text != null) {
                for (int i = 0; i < text.length(); i++) {
                    if (text.charAt(i) == '\n') {
                        line++;
                    }
                }
            }
        }
        return line;
    }

    @Override
    public String getSourceName() {
        String str = this.sourceName;
        if (str != null) {
            return str;
        }
        CharStream inputStream = getInputStream();
        return inputStream != null ? inputStream.getSourceName() : "List";
    }

    @Override
    public TokenFactory<?> getTokenFactory() {
        return this._factory;
    }

    @Override
    public Token nextToken() {
        if (this.i < this.tokens.size()) {
            Token token = this.tokens.get(this.i);
            if (this.i == this.tokens.size() - 1 && token.getType() == -1) {
                this.eofToken = token;
            }
            this.i++;
            return token;
        }
        if (this.eofToken == null) {
            if (this.tokens.size() > 0) {
                int stopIndex = this.tokens.get(r0.size() - 1).getStopIndex();
                int i = stopIndex != -1 ? stopIndex + 1 : -1;
                this.eofToken = this._factory.create(new Pair<>(this, getInputStream()), -1, "EOF", 0, i, Math.max(-1, i - 1), getLine(), getCharPositionInLine());
            }
        }
        return this.eofToken;
    }

    @Override
    public void setTokenFactory(TokenFactory<?> tokenFactory) {
        this._factory = tokenFactory;
    }
}
