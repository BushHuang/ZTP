package org.antlr.v4.runtime;

import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;
import org.antlr.v4.runtime.atn.LexerATNSimulator;
import org.antlr.v4.runtime.misc.IntegerStack;
import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.misc.Pair;

public abstract class Lexer extends Recognizer<Integer, LexerATNSimulator> implements TokenSource {
    public static final int DEFAULT_MODE = 0;
    public static final int DEFAULT_TOKEN_CHANNEL = 0;
    public static final int HIDDEN = 1;
    public static final int MAX_CHAR_VALUE = 1114111;
    public static final int MIN_CHAR_VALUE = 0;
    public static final int MORE = -2;
    public static final int SKIP = -3;
    public int _channel;
    public boolean _hitEOF;
    public CharStream _input;
    public String _text;
    public Token _token;
    protected Pair<TokenSource, CharStream> _tokenFactorySourcePair;
    public int _tokenStartCharPositionInLine;
    public int _tokenStartLine;
    public int _type;
    protected TokenFactory<?> _factory = CommonTokenFactory.DEFAULT;
    public int _tokenStartCharIndex = -1;
    public final IntegerStack _modeStack = new IntegerStack();
    public int _mode = 0;

    public Lexer() {
    }

    public Lexer(CharStream charStream) {
        this._input = charStream;
        this._tokenFactorySourcePair = new Pair<>(this, charStream);
    }

    public Token emit() {
        Token tokenCreate = this._factory.create(this._tokenFactorySourcePair, this._type, this._text, this._channel, this._tokenStartCharIndex, getCharIndex() - 1, this._tokenStartLine, this._tokenStartCharPositionInLine);
        emit(tokenCreate);
        return tokenCreate;
    }

    public void emit(Token token) {
        this._token = token;
    }

    public Token emitEOF() {
        Token tokenCreate = this._factory.create(this._tokenFactorySourcePair, -1, null, 0, this._input.index(), this._input.index() - 1, getLine(), getCharPositionInLine());
        emit(tokenCreate);
        return tokenCreate;
    }

    public List<? extends Token> getAllTokens() {
        ArrayList arrayList = new ArrayList();
        Token tokenNextToken = nextToken();
        while (tokenNextToken.getType() != -1) {
            arrayList.add(tokenNextToken);
            tokenNextToken = nextToken();
        }
        return arrayList;
    }

    public int getChannel() {
        return this._channel;
    }

    public String[] getChannelNames() {
        return null;
    }

    public String getCharErrorDisplay(int i) {
        return "'" + getErrorDisplay(i) + "'";
    }

    public int getCharIndex() {
        return this._input.index();
    }

    @Override
    public int getCharPositionInLine() {
        return getInterpreter().getCharPositionInLine();
    }

    public String getErrorDisplay(int i) {
        return i != -1 ? i != 13 ? i != 9 ? i != 10 ? String.valueOf((char) i) : "\\n" : "\\t" : "\\r" : "<EOF>";
    }

    public String getErrorDisplay(String str) {
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            sb.append(getErrorDisplay(c));
        }
        return sb.toString();
    }

    @Override
    public CharStream getInputStream() {
        return this._input;
    }

    @Override
    public int getLine() {
        return getInterpreter().getLine();
    }

    public String[] getModeNames() {
        return null;
    }

    @Override
    public String getSourceName() {
        return this._input.getSourceName();
    }

    public String getText() {
        String str = this._text;
        return str != null ? str : getInterpreter().getText(this._input);
    }

    public Token getToken() {
        return this._token;
    }

    @Override
    public TokenFactory<? extends Token> getTokenFactory() {
        return this._factory;
    }

    @Override
    @Deprecated
    public String[] getTokenNames() {
        return null;
    }

    public int getType() {
        return this._type;
    }

    public void mode(int i) {
        this._mode = i;
    }

    public void more() {
        this._type = -2;
    }

    @Override
    public Token nextToken() {
        Token token;
        int iMatch;
        CharStream charStream = this._input;
        if (charStream == null) {
            throw new IllegalStateException("nextToken requires a non-null input stream.");
        }
        int iMark = charStream.mark();
        while (true) {
            try {
                if (this._hitEOF) {
                    emitEOF();
                    token = this._token;
                    break;
                }
                this._token = null;
                this._channel = 0;
                this._tokenStartCharIndex = this._input.index();
                this._tokenStartCharPositionInLine = getInterpreter().getCharPositionInLine();
                this._tokenStartLine = getInterpreter().getLine();
                this._text = null;
                do {
                    this._type = 0;
                    try {
                        iMatch = getInterpreter().match(this._input, this._mode);
                    } catch (LexerNoViableAltException e) {
                        notifyListeners(e);
                        recover(e);
                        iMatch = -3;
                    }
                    if (this._input.LA(1) == -1) {
                        this._hitEOF = true;
                    }
                    if (this._type == 0) {
                        this._type = iMatch;
                    }
                    if (this._type == -3) {
                        break;
                    }
                } while (this._type == -2);
                if (this._token == null) {
                    emit();
                }
                token = this._token;
            } finally {
                this._input.release(iMark);
            }
        }
        return token;
    }

    public void notifyListeners(LexerNoViableAltException lexerNoViableAltException) {
        CharStream charStream = this._input;
        getErrorListenerDispatch().syntaxError(this, null, this._tokenStartLine, this._tokenStartCharPositionInLine, "token recognition error at: '" + getErrorDisplay(charStream.getText(Interval.of(this._tokenStartCharIndex, charStream.index()))) + "'", lexerNoViableAltException);
    }

    public int popMode() {
        if (this._modeStack.isEmpty()) {
            throw new EmptyStackException();
        }
        mode(this._modeStack.pop());
        return this._mode;
    }

    public void pushMode(int i) {
        this._modeStack.push(this._mode);
        mode(i);
    }

    public void recover(LexerNoViableAltException lexerNoViableAltException) {
        if (this._input.LA(1) != -1) {
            getInterpreter().consume(this._input);
        }
    }

    public void recover(RecognitionException recognitionException) {
        this._input.consume();
    }

    public void reset() {
        CharStream charStream = this._input;
        if (charStream != null) {
            charStream.seek(0);
        }
        this._token = null;
        this._type = 0;
        this._channel = 0;
        this._tokenStartCharIndex = -1;
        this._tokenStartCharPositionInLine = -1;
        this._tokenStartLine = -1;
        this._text = null;
        this._hitEOF = false;
        this._mode = 0;
        this._modeStack.clear();
        getInterpreter().reset();
    }

    public void setChannel(int i) {
        this._channel = i;
    }

    public void setCharPositionInLine(int i) {
        getInterpreter().setCharPositionInLine(i);
    }

    @Override
    public void setInputStream(IntStream intStream) {
        this._input = null;
        this._tokenFactorySourcePair = new Pair<>(this, null);
        reset();
        CharStream charStream = (CharStream) intStream;
        this._input = charStream;
        this._tokenFactorySourcePair = new Pair<>(this, charStream);
    }

    public void setLine(int i) {
        getInterpreter().setLine(i);
    }

    public void setText(String str) {
        this._text = str;
    }

    public void setToken(Token token) {
        this._token = token;
    }

    @Override
    public void setTokenFactory(TokenFactory<?> tokenFactory) {
        this._factory = tokenFactory;
    }

    public void setType(int i) {
        this._type = i;
    }

    public void skip() {
        this._type = -3;
    }
}
