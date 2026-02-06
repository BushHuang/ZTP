package org.antlr.v4.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.antlr.v4.runtime.atn.ATN;
import org.antlr.v4.runtime.atn.ATNDeserializationOptions;
import org.antlr.v4.runtime.atn.ATNDeserializer;
import org.antlr.v4.runtime.atn.ParseInfo;
import org.antlr.v4.runtime.atn.ParserATNSimulator;
import org.antlr.v4.runtime.atn.PredictionMode;
import org.antlr.v4.runtime.atn.ProfilingATNSimulator;
import org.antlr.v4.runtime.atn.RuleTransition;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.IntegerStack;
import org.antlr.v4.runtime.misc.IntervalSet;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.ErrorNodeImpl;
import org.antlr.v4.runtime.tree.ParseTreeListener;
import org.antlr.v4.runtime.tree.TerminalNode;
import org.antlr.v4.runtime.tree.TerminalNodeImpl;
import org.antlr.v4.runtime.tree.pattern.ParseTreePattern;
import org.antlr.v4.runtime.tree.pattern.ParseTreePatternMatcher;

public abstract class Parser extends Recognizer<Token, ParserATNSimulator> {
    private static final Map<String, ATN> bypassAltsAtnCache = new WeakHashMap();
    protected boolean _buildParseTrees;
    protected ParserRuleContext _ctx;
    protected ANTLRErrorStrategy _errHandler = new DefaultErrorStrategy();
    protected TokenStream _input;
    protected List<ParseTreeListener> _parseListeners;
    protected final IntegerStack _precedenceStack;
    protected int _syntaxErrors;
    private TraceListener _tracer;
    protected boolean matchedEOF;

    public class TraceListener implements ParseTreeListener {
        public TraceListener() {
        }

        @Override
        public void enterEveryRule(ParserRuleContext parserRuleContext) {
            System.out.println("enter   " + Parser.this.getRuleNames()[parserRuleContext.getRuleIndex()] + ", LT(1)=" + Parser.this._input.LT(1).getText());
        }

        @Override
        public void exitEveryRule(ParserRuleContext parserRuleContext) {
            System.out.println("exit    " + Parser.this.getRuleNames()[parserRuleContext.getRuleIndex()] + ", LT(1)=" + Parser.this._input.LT(1).getText());
        }

        @Override
        public void visitErrorNode(ErrorNode errorNode) {
        }

        @Override
        public void visitTerminal(TerminalNode terminalNode) {
            System.out.println("consume " + terminalNode.getSymbol() + " rule " + Parser.this.getRuleNames()[Parser.this._ctx.getRuleIndex()]);
        }
    }

    public static class TrimToSizeListener implements ParseTreeListener {
        public static final TrimToSizeListener INSTANCE = new TrimToSizeListener();

        @Override
        public void enterEveryRule(ParserRuleContext parserRuleContext) {
        }

        @Override
        public void exitEveryRule(ParserRuleContext parserRuleContext) {
            if (parserRuleContext.children instanceof ArrayList) {
                ((ArrayList) parserRuleContext.children).trimToSize();
            }
        }

        @Override
        public void visitErrorNode(ErrorNode errorNode) {
        }

        @Override
        public void visitTerminal(TerminalNode terminalNode) {
        }
    }

    public Parser(TokenStream tokenStream) {
        IntegerStack integerStack = new IntegerStack();
        this._precedenceStack = integerStack;
        integerStack.push(0);
        this._buildParseTrees = true;
        setInputStream(tokenStream);
    }

    protected void addContextToParseTree() {
        ParserRuleContext parserRuleContext = (ParserRuleContext) this._ctx.parent;
        if (parserRuleContext != null) {
            parserRuleContext.addChild(this._ctx);
        }
    }

    public void addParseListener(ParseTreeListener parseTreeListener) {
        if (parseTreeListener == null) {
            throw new NullPointerException("listener");
        }
        if (this._parseListeners == null) {
            this._parseListeners = new ArrayList();
        }
        this._parseListeners.add(parseTreeListener);
    }

    public ParseTreePattern compileParseTreePattern(String str, int i) {
        if (getTokenStream() != null) {
            TokenSource tokenSource = getTokenStream().getTokenSource();
            if (tokenSource instanceof Lexer) {
                return compileParseTreePattern(str, i, (Lexer) tokenSource);
            }
        }
        throw new UnsupportedOperationException("Parser can't discover a lexer to use");
    }

    public ParseTreePattern compileParseTreePattern(String str, int i, Lexer lexer) {
        return new ParseTreePatternMatcher(lexer, this).compile(str, i);
    }

    public Token consume() {
        Token currentToken = getCurrentToken();
        if (currentToken.getType() != -1) {
            getInputStream().consume();
        }
        List<ParseTreeListener> list = this._parseListeners;
        boolean z = (list == null || list.isEmpty()) ? false : true;
        if (this._buildParseTrees || z) {
            if (this._errHandler.inErrorRecoveryMode(this)) {
                ParserRuleContext parserRuleContext = this._ctx;
                ErrorNode errorNodeAddErrorNode = parserRuleContext.addErrorNode(createErrorNode(parserRuleContext, currentToken));
                List<ParseTreeListener> list2 = this._parseListeners;
                if (list2 != null) {
                    Iterator<ParseTreeListener> it = list2.iterator();
                    while (it.hasNext()) {
                        it.next().visitErrorNode(errorNodeAddErrorNode);
                    }
                }
            } else {
                ParserRuleContext parserRuleContext2 = this._ctx;
                TerminalNode terminalNodeAddChild = parserRuleContext2.addChild(createTerminalNode(parserRuleContext2, currentToken));
                List<ParseTreeListener> list3 = this._parseListeners;
                if (list3 != null) {
                    Iterator<ParseTreeListener> it2 = list3.iterator();
                    while (it2.hasNext()) {
                        it2.next().visitTerminal(terminalNodeAddChild);
                    }
                }
            }
        }
        return currentToken;
    }

    public ErrorNode createErrorNode(ParserRuleContext parserRuleContext, Token token) {
        return new ErrorNodeImpl(token);
    }

    public TerminalNode createTerminalNode(ParserRuleContext parserRuleContext, Token token) {
        return new TerminalNodeImpl(token);
    }

    public void dumpDFA() {
        synchronized (((ParserATNSimulator) this._interp).decisionToDFA) {
            boolean z = false;
            for (int i = 0; i < ((ParserATNSimulator) this._interp).decisionToDFA.length; i++) {
                DFA dfa = ((ParserATNSimulator) this._interp).decisionToDFA[i];
                if (!dfa.states.isEmpty()) {
                    if (z) {
                        System.out.println();
                    }
                    System.out.println("Decision " + dfa.decision + ":");
                    System.out.print(dfa.toString(getVocabulary()));
                    z = true;
                }
            }
        }
    }

    public void enterOuterAlt(ParserRuleContext parserRuleContext, int i) {
        ParserRuleContext parserRuleContext2;
        ParserRuleContext parserRuleContext3;
        parserRuleContext.setAltNumber(i);
        if (this._buildParseTrees && (parserRuleContext2 = this._ctx) != parserRuleContext && (parserRuleContext3 = (ParserRuleContext) parserRuleContext2.parent) != null) {
            parserRuleContext3.removeLastChild();
            parserRuleContext3.addChild(parserRuleContext);
        }
        this._ctx = parserRuleContext;
    }

    @Deprecated
    public void enterRecursionRule(ParserRuleContext parserRuleContext, int i) {
        enterRecursionRule(parserRuleContext, getATN().ruleToStartState[i].stateNumber, i, 0);
    }

    public void enterRecursionRule(ParserRuleContext parserRuleContext, int i, int i2, int i3) {
        setState(i);
        this._precedenceStack.push(i3);
        this._ctx = parserRuleContext;
        parserRuleContext.start = this._input.LT(1);
        if (this._parseListeners != null) {
            triggerEnterRuleEvent();
        }
    }

    public void enterRule(ParserRuleContext parserRuleContext, int i, int i2) {
        setState(i);
        this._ctx = parserRuleContext;
        parserRuleContext.start = this._input.LT(1);
        if (this._buildParseTrees) {
            addContextToParseTree();
        }
        if (this._parseListeners != null) {
            triggerEnterRuleEvent();
        }
    }

    public void exitRule() {
        if (this.matchedEOF) {
            this._ctx.stop = this._input.LT(1);
        } else {
            this._ctx.stop = this._input.LT(-1);
        }
        if (this._parseListeners != null) {
            triggerExitRuleEvent();
        }
        setState(this._ctx.invokingState);
        this._ctx = (ParserRuleContext) this._ctx.parent;
    }

    public ATN getATNWithBypassAlts() {
        ATN atnDeserialize;
        String serializedATN = getSerializedATN();
        if (serializedATN == null) {
            throw new UnsupportedOperationException("The current parser does not support an ATN with bypass alternatives.");
        }
        synchronized (bypassAltsAtnCache) {
            atnDeserialize = bypassAltsAtnCache.get(serializedATN);
            if (atnDeserialize == null) {
                ATNDeserializationOptions aTNDeserializationOptions = new ATNDeserializationOptions();
                aTNDeserializationOptions.setGenerateRuleBypassTransitions(true);
                atnDeserialize = new ATNDeserializer(aTNDeserializationOptions).deserialize(serializedATN.toCharArray());
                bypassAltsAtnCache.put(serializedATN, atnDeserialize);
            }
        }
        return atnDeserialize;
    }

    public boolean getBuildParseTree() {
        return this._buildParseTrees;
    }

    public ParserRuleContext getContext() {
        return this._ctx;
    }

    public Token getCurrentToken() {
        return this._input.LT(1);
    }

    public List<String> getDFAStrings() {
        ArrayList arrayList;
        synchronized (((ParserATNSimulator) this._interp).decisionToDFA) {
            arrayList = new ArrayList();
            for (int i = 0; i < ((ParserATNSimulator) this._interp).decisionToDFA.length; i++) {
                arrayList.add(((ParserATNSimulator) this._interp).decisionToDFA[i].toString(getVocabulary()));
            }
        }
        return arrayList;
    }

    public ANTLRErrorStrategy getErrorHandler() {
        return this._errHandler;
    }

    public IntervalSet getExpectedTokens() {
        return getATN().getExpectedTokens(getState(), getContext());
    }

    public IntervalSet getExpectedTokensWithinCurrentRule() {
        ATN atn = getInterpreter().atn;
        return atn.nextTokens(atn.states.get(getState()));
    }

    @Override
    public TokenStream getInputStream() {
        return getTokenStream();
    }

    public ParserRuleContext getInvokingContext(int i) {
        for (ParserRuleContext parserRuleContext = this._ctx; parserRuleContext != null; parserRuleContext = (ParserRuleContext) parserRuleContext.parent) {
            if (parserRuleContext.getRuleIndex() == i) {
                return parserRuleContext;
            }
        }
        return null;
    }

    public int getNumberOfSyntaxErrors() {
        return this._syntaxErrors;
    }

    @Override
    public ParseInfo getParseInfo() {
        ParserATNSimulator interpreter = getInterpreter();
        if (interpreter instanceof ProfilingATNSimulator) {
            return new ParseInfo((ProfilingATNSimulator) interpreter);
        }
        return null;
    }

    public List<ParseTreeListener> getParseListeners() {
        List<ParseTreeListener> list = this._parseListeners;
        return list == null ? Collections.emptyList() : list;
    }

    public final int getPrecedence() {
        if (this._precedenceStack.isEmpty()) {
            return -1;
        }
        return this._precedenceStack.peek();
    }

    public ParserRuleContext getRuleContext() {
        return this._ctx;
    }

    public int getRuleIndex(String str) {
        Integer num = getRuleIndexMap().get(str);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public List<String> getRuleInvocationStack() {
        return getRuleInvocationStack(this._ctx);
    }

    public List<String> getRuleInvocationStack(RuleContext ruleContext) {
        String[] ruleNames = getRuleNames();
        ArrayList arrayList = new ArrayList();
        while (ruleContext != null) {
            int ruleIndex = ruleContext.getRuleIndex();
            if (ruleIndex < 0) {
                arrayList.add("n/a");
            } else {
                arrayList.add(ruleNames[ruleIndex]);
            }
            ruleContext = ruleContext.parent;
        }
        return arrayList;
    }

    public String getSourceName() {
        return this._input.getSourceName();
    }

    @Override
    public TokenFactory<?> getTokenFactory() {
        return this._input.getTokenSource().getTokenFactory();
    }

    public TokenStream getTokenStream() {
        return this._input;
    }

    public boolean getTrimParseTree() {
        return getParseListeners().contains(TrimToSizeListener.INSTANCE);
    }

    public boolean inContext(String str) {
        return false;
    }

    public boolean isExpectedToken(int i) {
        ATN atn = getInterpreter().atn;
        IntervalSet intervalSetNextTokens = atn.nextTokens(atn.states.get(getState()));
        if (intervalSetNextTokens.contains(i)) {
            return true;
        }
        if (!intervalSetNextTokens.contains(-2)) {
            return false;
        }
        for (ParserRuleContext parserRuleContext = this._ctx; parserRuleContext != null && parserRuleContext.invokingState >= 0 && intervalSetNextTokens.contains(-2); parserRuleContext = (ParserRuleContext) parserRuleContext.parent) {
            intervalSetNextTokens = atn.nextTokens(((RuleTransition) atn.states.get(parserRuleContext.invokingState).transition(0)).followState);
            if (intervalSetNextTokens.contains(i)) {
                return true;
            }
        }
        return intervalSetNextTokens.contains(-2) && i == -1;
    }

    public boolean isMatchedEOF() {
        return this.matchedEOF;
    }

    public boolean isTrace() {
        return this._tracer != null;
    }

    public Token match(int i) throws RecognitionException {
        Token currentToken = getCurrentToken();
        if (currentToken.getType() == i) {
            if (i == -1) {
                this.matchedEOF = true;
            }
            this._errHandler.reportMatch(this);
            consume();
        } else {
            currentToken = this._errHandler.recoverInline(this);
            if (this._buildParseTrees && currentToken.getTokenIndex() == -1) {
                ParserRuleContext parserRuleContext = this._ctx;
                parserRuleContext.addErrorNode(createErrorNode(parserRuleContext, currentToken));
            }
        }
        return currentToken;
    }

    public Token matchWildcard() throws RecognitionException {
        Token currentToken = getCurrentToken();
        if (currentToken.getType() > 0) {
            this._errHandler.reportMatch(this);
            consume();
        } else {
            currentToken = this._errHandler.recoverInline(this);
            if (this._buildParseTrees && currentToken.getTokenIndex() == -1) {
                ParserRuleContext parserRuleContext = this._ctx;
                parserRuleContext.addErrorNode(createErrorNode(parserRuleContext, currentToken));
            }
        }
        return currentToken;
    }

    public final void notifyErrorListeners(String str) {
        notifyErrorListeners(getCurrentToken(), str, null);
    }

    public void notifyErrorListeners(Token token, String str, RecognitionException recognitionException) {
        this._syntaxErrors++;
        getErrorListenerDispatch().syntaxError(this, token, token.getLine(), token.getCharPositionInLine(), str, recognitionException);
    }

    @Override
    public boolean precpred(RuleContext ruleContext, int i) {
        return i >= this._precedenceStack.peek();
    }

    public void pushNewRecursionContext(ParserRuleContext parserRuleContext, int i, int i2) {
        ParserRuleContext parserRuleContext2 = this._ctx;
        parserRuleContext2.parent = parserRuleContext;
        parserRuleContext2.invokingState = i;
        parserRuleContext2.stop = this._input.LT(-1);
        this._ctx = parserRuleContext;
        parserRuleContext.start = parserRuleContext2.start;
        if (this._buildParseTrees) {
            this._ctx.addChild(parserRuleContext2);
        }
        if (this._parseListeners != null) {
            triggerEnterRuleEvent();
        }
    }

    public void removeParseListener(ParseTreeListener parseTreeListener) {
        List<ParseTreeListener> list = this._parseListeners;
        if (list != null && list.remove(parseTreeListener) && this._parseListeners.isEmpty()) {
            this._parseListeners = null;
        }
    }

    public void removeParseListeners() {
        this._parseListeners = null;
    }

    public void reset() {
        if (getInputStream() != null) {
            getInputStream().seek(0);
        }
        this._errHandler.reset(this);
        this._ctx = null;
        this._syntaxErrors = 0;
        this.matchedEOF = false;
        setTrace(false);
        this._precedenceStack.clear();
        this._precedenceStack.push(0);
        ParserATNSimulator interpreter = getInterpreter();
        if (interpreter != null) {
            interpreter.reset();
        }
    }

    public void setBuildParseTree(boolean z) {
        this._buildParseTrees = z;
    }

    public void setContext(ParserRuleContext parserRuleContext) {
        this._ctx = parserRuleContext;
    }

    public void setErrorHandler(ANTLRErrorStrategy aNTLRErrorStrategy) {
        this._errHandler = aNTLRErrorStrategy;
    }

    @Override
    public final void setInputStream(IntStream intStream) {
        setTokenStream((TokenStream) intStream);
    }

    public void setProfile(boolean z) {
        ParserATNSimulator interpreter = getInterpreter();
        PredictionMode predictionMode = interpreter.getPredictionMode();
        if (z) {
            if (!(interpreter instanceof ProfilingATNSimulator)) {
                setInterpreter(new ProfilingATNSimulator(this));
            }
        } else if (interpreter instanceof ProfilingATNSimulator) {
            setInterpreter(new ParserATNSimulator(this, getATN(), interpreter.decisionToDFA, interpreter.getSharedContextCache()));
        }
        getInterpreter().setPredictionMode(predictionMode);
    }

    @Override
    public void setTokenFactory(TokenFactory<?> tokenFactory) {
        this._input.getTokenSource().setTokenFactory(tokenFactory);
    }

    public void setTokenStream(TokenStream tokenStream) {
        this._input = null;
        reset();
        this._input = tokenStream;
    }

    public void setTrace(boolean z) {
        if (!z) {
            removeParseListener(this._tracer);
            this._tracer = null;
            return;
        }
        TraceListener traceListener = this._tracer;
        if (traceListener != null) {
            removeParseListener(traceListener);
        } else {
            this._tracer = new TraceListener();
        }
        addParseListener(this._tracer);
    }

    public void setTrimParseTree(boolean z) {
        if (!z) {
            removeParseListener(TrimToSizeListener.INSTANCE);
        } else {
            if (getTrimParseTree()) {
                return;
            }
            addParseListener(TrimToSizeListener.INSTANCE);
        }
    }

    protected void triggerEnterRuleEvent() {
        for (ParseTreeListener parseTreeListener : this._parseListeners) {
            parseTreeListener.enterEveryRule(this._ctx);
            this._ctx.enterRule(parseTreeListener);
        }
    }

    protected void triggerExitRuleEvent() {
        for (int size = this._parseListeners.size() - 1; size >= 0; size--) {
            ParseTreeListener parseTreeListener = this._parseListeners.get(size);
            this._ctx.exitRule(parseTreeListener);
            parseTreeListener.exitEveryRule(this._ctx);
        }
    }

    public void unrollRecursionContexts(ParserRuleContext parserRuleContext) {
        this._precedenceStack.pop();
        this._ctx.stop = this._input.LT(-1);
        ParserRuleContext parserRuleContext2 = this._ctx;
        if (this._parseListeners != null) {
            while (this._ctx != parserRuleContext) {
                triggerExitRuleEvent();
                this._ctx = (ParserRuleContext) this._ctx.parent;
            }
        } else {
            this._ctx = parserRuleContext;
        }
        parserRuleContext2.parent = parserRuleContext;
        if (!this._buildParseTrees || parserRuleContext == null) {
            return;
        }
        parserRuleContext.addChild(parserRuleContext2);
    }
}
