package org.antlr.v4.runtime.tree.xpath;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CommonToken;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.LexerNoViableAltException;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.Vocabulary;
import org.antlr.v4.runtime.VocabularyImpl;
import org.antlr.v4.runtime.atn.ATN;
import org.antlr.v4.runtime.misc.Interval;

public class XPathLexer extends Lexer {
    public static final int ANYWHERE = 3;
    public static final int BANG = 6;
    public static final int ID = 7;
    public static final int ROOT = 4;
    public static final int RULE_REF = 2;
    public static final int STRING = 8;
    public static final int TOKEN_REF = 1;
    public static final int WILDCARD = 5;
    protected int charPositionInLine;
    protected int line;
    public static String[] modeNames = {"DEFAULT_MODE"};
    public static final String[] ruleNames = {"ANYWHERE", "ROOT", "WILDCARD", "BANG", "ID", "NameChar", "NameStartChar", "STRING"};
    private static final String[] _LITERAL_NAMES = {null, null, null, "'//'", "'/'", "'*'", "'!'"};
    private static final String[] _SYMBOLIC_NAMES = {null, "TOKEN_REF", "RULE_REF", "ANYWHERE", "ROOT", "WILDCARD", "BANG", "ID", "STRING"};
    public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

    @Deprecated
    public static final String[] tokenNames = new String[_SYMBOLIC_NAMES.length];

    static {
        int i = 0;
        while (true) {
            String[] strArr = tokenNames;
            if (i >= strArr.length) {
                return;
            }
            strArr[i] = VOCABULARY.getLiteralName(i);
            String[] strArr2 = tokenNames;
            if (strArr2[i] == null) {
                strArr2[i] = VOCABULARY.getSymbolicName(i);
            }
            String[] strArr3 = tokenNames;
            if (strArr3[i] == null) {
                strArr3[i] = "<INVALID>";
            }
            i++;
        }
    }

    public XPathLexer(CharStream charStream) {
        super(charStream);
        this.line = 1;
        this.charPositionInLine = 0;
    }

    public void consume() {
        if (this._input.LA(1) == 10) {
            this.line++;
            this.charPositionInLine = 0;
        } else {
            this.charPositionInLine++;
        }
        this._input.consume();
    }

    @Override
    public ATN getATN() {
        return null;
    }

    @Override
    public int getCharPositionInLine() {
        return this.charPositionInLine;
    }

    @Override
    public String getGrammarFileName() {
        return "XPathLexer.g4";
    }

    @Override
    public String[] getModeNames() {
        return modeNames;
    }

    @Override
    public String[] getRuleNames() {
        return ruleNames;
    }

    @Override
    @Deprecated
    public String[] getTokenNames() {
        return tokenNames;
    }

    @Override
    public Vocabulary getVocabulary() {
        return VOCABULARY;
    }

    public boolean isNameChar(int i) {
        return Character.isUnicodeIdentifierPart(i);
    }

    public boolean isNameStartChar(int i) {
        return Character.isUnicodeIdentifierStart(i);
    }

    public String matchID() {
        int iIndex = this._input.index();
        consume();
        while (isNameChar(this._input.LA(1))) {
            consume();
        }
        return this._input.getText(Interval.of(iIndex, this._input.index() - 1));
    }

    public String matchString() {
        int iIndex = this._input.index();
        consume();
        while (this._input.LA(1) != 39) {
            consume();
        }
        consume();
        return this._input.getText(Interval.of(iIndex, this._input.index() - 1));
    }

    @Override
    public Token nextToken() {
        CommonToken commonToken;
        this._tokenStartCharIndex = this._input.index();
        CommonToken commonToken2 = null;
        while (commonToken2 == null) {
            int iLA = this._input.LA(1);
            if (iLA == -1) {
                return new CommonToken(-1, "<EOF>");
            }
            if (iLA != 33) {
                if (iLA == 39) {
                    commonToken = new CommonToken(8, matchString());
                } else if (iLA == 42) {
                    consume();
                    commonToken2 = new CommonToken(5, "*");
                } else if (iLA == 47) {
                    consume();
                    if (this._input.LA(1) == 47) {
                        consume();
                        commonToken2 = new CommonToken(3, "//");
                    } else {
                        commonToken2 = new CommonToken(4, "/");
                    }
                } else {
                    if (!isNameStartChar(this._input.LA(1))) {
                        throw new LexerNoViableAltException(this, this._input, this._tokenStartCharIndex, null);
                    }
                    String strMatchID = matchID();
                    if (Character.isUpperCase(strMatchID.charAt(0))) {
                        commonToken2 = new CommonToken(1, strMatchID);
                    } else {
                        commonToken = new CommonToken(2, strMatchID);
                    }
                }
                commonToken2 = commonToken;
            } else {
                consume();
                commonToken2 = new CommonToken(6, "!");
            }
        }
        commonToken2.setStartIndex(this._tokenStartCharIndex);
        commonToken2.setCharPositionInLine(this._tokenStartCharIndex);
        commonToken2.setLine(this.line);
        return commonToken2;
    }
}
