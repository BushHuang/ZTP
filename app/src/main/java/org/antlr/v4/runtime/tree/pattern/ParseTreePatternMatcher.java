package org.antlr.v4.runtime.tree.pattern;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.antlr.v4.runtime.ANTLRInputStream;
import org.antlr.v4.runtime.BailErrorStrategy;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.ListTokenSource;
import org.antlr.v4.runtime.Parser;
import org.antlr.v4.runtime.ParserInterpreter;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.misc.MultiMap;
import org.antlr.v4.runtime.misc.ParseCancellationException;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.RuleNode;
import org.antlr.v4.runtime.tree.TerminalNode;

public class ParseTreePatternMatcher {
    private final Lexer lexer;
    private final Parser parser;
    protected String start = "<";
    protected String stop = ">";
    protected String escape = "\\";

    public static class CannotInvokeStartRule extends RuntimeException {
        public CannotInvokeStartRule(Throwable th) {
            super(th);
        }
    }

    public static class StartRuleDoesNotConsumeFullPattern extends RuntimeException {
    }

    public ParseTreePatternMatcher(Lexer lexer, Parser parser) {
        this.lexer = lexer;
        this.parser = parser;
    }

    public ParseTreePattern compile(String str, int i) {
        CommonTokenStream commonTokenStream = new CommonTokenStream(new ListTokenSource(tokenize(str)));
        ParserInterpreter parserInterpreter = new ParserInterpreter(this.parser.getGrammarFileName(), this.parser.getVocabulary(), Arrays.asList(this.parser.getRuleNames()), this.parser.getATNWithBypassAlts(), commonTokenStream);
        try {
            parserInterpreter.setErrorHandler(new BailErrorStrategy());
            ParserRuleContext parserRuleContext = parserInterpreter.parse(i);
            if (commonTokenStream.LA(1) == -1) {
                return new ParseTreePattern(this, str, i, parserRuleContext);
            }
            throw new StartRuleDoesNotConsumeFullPattern();
        } catch (RecognitionException e) {
            throw e;
        } catch (ParseCancellationException e2) {
            throw ((RecognitionException) e2.getCause());
        } catch (Exception e3) {
            throw new CannotInvokeStartRule(e3);
        }
    }

    public Lexer getLexer() {
        return this.lexer;
    }

    public Parser getParser() {
        return this.parser;
    }

    protected RuleTagToken getRuleTagToken(ParseTree parseTree) {
        if (!(parseTree instanceof RuleNode)) {
            return null;
        }
        RuleNode ruleNode = (RuleNode) parseTree;
        if (ruleNode.getChildCount() != 1 || !(ruleNode.getChild(0) instanceof TerminalNode)) {
            return null;
        }
        TerminalNode terminalNode = (TerminalNode) ruleNode.getChild(0);
        if (terminalNode.getSymbol() instanceof RuleTagToken) {
            return (RuleTagToken) terminalNode.getSymbol();
        }
        return null;
    }

    public ParseTreeMatch match(ParseTree parseTree, String str, int i) {
        return match(parseTree, compile(str, i));
    }

    public ParseTreeMatch match(ParseTree parseTree, ParseTreePattern parseTreePattern) {
        MultiMap<String, ParseTree> multiMap = new MultiMap<>();
        return new ParseTreeMatch(parseTree, parseTreePattern, multiMap, matchImpl(parseTree, parseTreePattern.getPatternTree(), multiMap));
    }

    protected ParseTree matchImpl(ParseTree parseTree, ParseTree parseTree2, MultiMap<String, ParseTree> multiMap) {
        if (parseTree == null) {
            throw new IllegalArgumentException("tree cannot be null");
        }
        if (parseTree2 == null) {
            throw new IllegalArgumentException("patternTree cannot be null");
        }
        if ((parseTree instanceof TerminalNode) && (parseTree2 instanceof TerminalNode)) {
            TerminalNode terminalNode = (TerminalNode) parseTree;
            TerminalNode terminalNode2 = (TerminalNode) parseTree2;
            if (terminalNode.getSymbol().getType() == terminalNode2.getSymbol().getType()) {
                if (terminalNode2.getSymbol() instanceof TokenTagToken) {
                    TokenTagToken tokenTagToken = (TokenTagToken) terminalNode2.getSymbol();
                    multiMap.map(tokenTagToken.getTokenName(), parseTree);
                    if (tokenTagToken.getLabel() == null) {
                        return null;
                    }
                    multiMap.map(tokenTagToken.getLabel(), parseTree);
                    return null;
                }
                if (terminalNode.getText().equals(terminalNode2.getText())) {
                    return null;
                }
            }
            return terminalNode;
        }
        if (!(parseTree instanceof ParserRuleContext) || !(parseTree2 instanceof ParserRuleContext)) {
            return parseTree;
        }
        ParserRuleContext parserRuleContext = (ParserRuleContext) parseTree;
        ParserRuleContext parserRuleContext2 = (ParserRuleContext) parseTree2;
        RuleTagToken ruleTagToken = getRuleTagToken(parserRuleContext2);
        if (ruleTagToken != null) {
            if (parserRuleContext.getRuleContext().getRuleIndex() != parserRuleContext2.getRuleContext().getRuleIndex()) {
                return parserRuleContext;
            }
            multiMap.map(ruleTagToken.getRuleName(), parseTree);
            if (ruleTagToken.getLabel() == null) {
                return null;
            }
            multiMap.map(ruleTagToken.getLabel(), parseTree);
            return null;
        }
        if (parserRuleContext.getChildCount() != parserRuleContext2.getChildCount()) {
            return parserRuleContext;
        }
        int childCount = parserRuleContext.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ParseTree parseTreeMatchImpl = matchImpl(parserRuleContext.getChild(i), parseTree2.getChild(i), multiMap);
            if (parseTreeMatchImpl != null) {
                return parseTreeMatchImpl;
            }
        }
        return null;
    }

    public boolean matches(ParseTree parseTree, String str, int i) {
        return matches(parseTree, compile(str, i));
    }

    public boolean matches(ParseTree parseTree, ParseTreePattern parseTreePattern) {
        return matchImpl(parseTree, parseTreePattern.getPatternTree(), new MultiMap<>()) == null;
    }

    public void setDelimiters(String str, String str2, String str3) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("start cannot be null or empty");
        }
        if (str2 == null || str2.isEmpty()) {
            throw new IllegalArgumentException("stop cannot be null or empty");
        }
        this.start = str;
        this.stop = str2;
        this.escape = str3;
    }

    public List<Chunk> split(String str) {
        int iIntValue;
        int length;
        int length2;
        int length3;
        int length4 = str.length();
        ArrayList arrayList = new ArrayList();
        new StringBuilder();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        while (i < length4) {
            if (i == str.indexOf(this.escape + this.start, i)) {
                length = this.escape.length();
                length2 = this.start.length();
            } else {
                if (i == str.indexOf(this.escape + this.stop, i)) {
                    length = this.escape.length();
                    length2 = this.stop.length();
                } else {
                    if (i == str.indexOf(this.start, i)) {
                        arrayList2.add(Integer.valueOf(i));
                        length3 = this.start.length();
                    } else if (i == str.indexOf(this.stop, i)) {
                        arrayList3.add(Integer.valueOf(i));
                        length3 = this.stop.length();
                    } else {
                        i++;
                    }
                    i += length3;
                }
            }
            length3 = length + length2;
            i += length3;
        }
        if (arrayList2.size() > arrayList3.size()) {
            throw new IllegalArgumentException("unterminated tag in pattern: " + str);
        }
        if (arrayList2.size() < arrayList3.size()) {
            throw new IllegalArgumentException("missing start tag in pattern: " + str);
        }
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((Integer) arrayList2.get(i2)).intValue() >= ((Integer) arrayList3.get(i2)).intValue()) {
                throw new IllegalArgumentException("tag delimiters out of order in pattern: " + str);
            }
        }
        if (size == 0) {
            arrayList.add(new TextChunk(str.substring(0, length4)));
        }
        if (size > 0 && ((Integer) arrayList2.get(0)).intValue() > 0) {
            arrayList.add(new TextChunk(str.substring(0, ((Integer) arrayList2.get(0)).intValue())));
        }
        int i3 = 0;
        while (i3 < size) {
            String strSubstring = str.substring(((Integer) arrayList2.get(i3)).intValue() + this.start.length(), ((Integer) arrayList3.get(i3)).intValue());
            String strSubstring2 = null;
            int iIndexOf = strSubstring.indexOf(58);
            if (iIndexOf >= 0) {
                strSubstring2 = strSubstring.substring(0, iIndexOf);
                strSubstring = strSubstring.substring(iIndexOf + 1, strSubstring.length());
            }
            arrayList.add(new TagChunk(strSubstring2, strSubstring));
            int i4 = i3 + 1;
            if (i4 < size) {
                arrayList.add(new TextChunk(str.substring(((Integer) arrayList3.get(i3)).intValue() + this.stop.length(), ((Integer) arrayList2.get(i4)).intValue())));
            }
            i3 = i4;
        }
        if (size > 0 && (iIntValue = ((Integer) arrayList3.get(size - 1)).intValue() + this.stop.length()) < length4) {
            arrayList.add(new TextChunk(str.substring(iIntValue, length4)));
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            Chunk chunk = (Chunk) arrayList.get(i5);
            if (chunk instanceof TextChunk) {
                TextChunk textChunk = (TextChunk) chunk;
                String strReplace = textChunk.getText().replace(this.escape, "");
                if (strReplace.length() < textChunk.getText().length()) {
                    arrayList.set(i5, new TextChunk(strReplace));
                }
            }
        }
        return arrayList;
    }

    public List<? extends Token> tokenize(String str) {
        List<Chunk> listSplit = split(str);
        ArrayList arrayList = new ArrayList();
        for (Chunk chunk : listSplit) {
            if (chunk instanceof TagChunk) {
                TagChunk tagChunk = (TagChunk) chunk;
                if (Character.isUpperCase(tagChunk.getTag().charAt(0))) {
                    Integer numValueOf = Integer.valueOf(this.parser.getTokenType(tagChunk.getTag()));
                    if (numValueOf.intValue() == 0) {
                        throw new IllegalArgumentException("Unknown token " + tagChunk.getTag() + " in pattern: " + str);
                    }
                    arrayList.add(new TokenTagToken(tagChunk.getTag(), numValueOf.intValue(), tagChunk.getLabel()));
                } else {
                    if (!Character.isLowerCase(tagChunk.getTag().charAt(0))) {
                        throw new IllegalArgumentException("invalid tag: " + tagChunk.getTag() + " in pattern: " + str);
                    }
                    int ruleIndex = this.parser.getRuleIndex(tagChunk.getTag());
                    if (ruleIndex == -1) {
                        throw new IllegalArgumentException("Unknown rule " + tagChunk.getTag() + " in pattern: " + str);
                    }
                    arrayList.add(new RuleTagToken(tagChunk.getTag(), this.parser.getATNWithBypassAlts().ruleToTokenType[ruleIndex], tagChunk.getLabel()));
                }
            } else {
                this.lexer.setInputStream(new ANTLRInputStream(((TextChunk) chunk).getText()));
                Token tokenNextToken = this.lexer.nextToken();
                while (tokenNextToken.getType() != -1) {
                    arrayList.add(tokenNextToken);
                    tokenNextToken = this.lexer.nextToken();
                }
            }
        }
        return arrayList;
    }
}
