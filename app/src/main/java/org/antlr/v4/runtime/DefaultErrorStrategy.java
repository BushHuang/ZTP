package org.antlr.v4.runtime;

import org.antlr.v4.runtime.atn.ATN;
import org.antlr.v4.runtime.atn.ATNState;
import org.antlr.v4.runtime.atn.RuleTransition;
import org.antlr.v4.runtime.misc.IntSet;
import org.antlr.v4.runtime.misc.IntervalSet;
import org.antlr.v4.runtime.misc.Pair;

public class DefaultErrorStrategy implements ANTLRErrorStrategy {
    protected boolean errorRecoveryMode = false;
    protected int lastErrorIndex = -1;
    protected IntervalSet lastErrorStates;

    protected void beginErrorCondition(Parser parser) {
        this.errorRecoveryMode = true;
    }

    protected void consumeUntil(Parser parser, IntervalSet intervalSet) {
        int iLA = parser.getInputStream().LA(1);
        while (iLA != -1 && !intervalSet.contains(iLA)) {
            parser.consume();
            iLA = parser.getInputStream().LA(1);
        }
    }

    protected void endErrorCondition(Parser parser) {
        this.errorRecoveryMode = false;
        this.lastErrorStates = null;
        this.lastErrorIndex = -1;
    }

    protected String escapeWSAndQuote(String str) {
        return "'" + str.replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t") + "'";
    }

    protected IntervalSet getErrorRecoverySet(Parser parser) {
        ATN atn = parser.getInterpreter().atn;
        IntervalSet intervalSet = new IntervalSet(new int[0]);
        for (RuleContext ruleContext = parser._ctx; ruleContext != null && ruleContext.invokingState >= 0; ruleContext = ruleContext.parent) {
            intervalSet.addAll((IntSet) atn.nextTokens(((RuleTransition) atn.states.get(ruleContext.invokingState).transition(0)).followState));
        }
        intervalSet.remove(-2);
        return intervalSet;
    }

    protected IntervalSet getExpectedTokens(Parser parser) {
        return parser.getExpectedTokens();
    }

    protected Token getMissingSymbol(Parser parser) {
        String str;
        Token currentToken = parser.getCurrentToken();
        IntervalSet expectedTokens = getExpectedTokens(parser);
        int minElement = !expectedTokens.isNil() ? expectedTokens.getMinElement() : 0;
        if (minElement == -1) {
            str = "<missing EOF>";
        } else {
            str = "<missing " + parser.getVocabulary().getDisplayName(minElement) + ">";
        }
        String str2 = str;
        Token tokenLT = parser.getInputStream().LT(-1);
        if (currentToken.getType() == -1 && tokenLT != null) {
            currentToken = tokenLT;
        }
        return parser.getTokenFactory().create(new Pair<>(currentToken.getTokenSource(), currentToken.getTokenSource().getInputStream()), minElement, str2, 0, -1, -1, currentToken.getLine(), currentToken.getCharPositionInLine());
    }

    protected String getSymbolText(Token token) {
        return token.getText();
    }

    protected int getSymbolType(Token token) {
        return token.getType();
    }

    protected String getTokenErrorDisplay(Token token) {
        if (token == null) {
            return "<no token>";
        }
        String symbolText = getSymbolText(token);
        if (symbolText == null) {
            if (getSymbolType(token) == -1) {
                symbolText = "<EOF>";
            } else {
                symbolText = "<" + getSymbolType(token) + ">";
            }
        }
        return escapeWSAndQuote(symbolText);
    }

    @Override
    public boolean inErrorRecoveryMode(Parser parser) {
        return this.errorRecoveryMode;
    }

    @Override
    public void recover(Parser parser, RecognitionException recognitionException) {
        IntervalSet intervalSet;
        if (this.lastErrorIndex == parser.getInputStream().index() && (intervalSet = this.lastErrorStates) != null && intervalSet.contains(parser.getState())) {
            parser.consume();
        }
        this.lastErrorIndex = parser.getInputStream().index();
        if (this.lastErrorStates == null) {
            this.lastErrorStates = new IntervalSet(new int[0]);
        }
        this.lastErrorStates.add(parser.getState());
        consumeUntil(parser, getErrorRecoverySet(parser));
    }

    @Override
    public Token recoverInline(Parser parser) throws RecognitionException {
        Token tokenSingleTokenDeletion = singleTokenDeletion(parser);
        if (tokenSingleTokenDeletion != null) {
            parser.consume();
            return tokenSingleTokenDeletion;
        }
        if (singleTokenInsertion(parser)) {
            return getMissingSymbol(parser);
        }
        throw new InputMismatchException(parser);
    }

    @Override
    public void reportError(Parser parser, RecognitionException recognitionException) {
        if (inErrorRecoveryMode(parser)) {
            return;
        }
        beginErrorCondition(parser);
        if (recognitionException instanceof NoViableAltException) {
            reportNoViableAlternative(parser, (NoViableAltException) recognitionException);
            return;
        }
        if (recognitionException instanceof InputMismatchException) {
            reportInputMismatch(parser, (InputMismatchException) recognitionException);
            return;
        }
        if (recognitionException instanceof FailedPredicateException) {
            reportFailedPredicate(parser, (FailedPredicateException) recognitionException);
            return;
        }
        System.err.println("unknown recognition error type: " + recognitionException.getClass().getName());
        parser.notifyErrorListeners(recognitionException.getOffendingToken(), recognitionException.getMessage(), recognitionException);
    }

    protected void reportFailedPredicate(Parser parser, FailedPredicateException failedPredicateException) {
        parser.notifyErrorListeners(failedPredicateException.getOffendingToken(), "rule " + parser.getRuleNames()[parser._ctx.getRuleIndex()] + " " + failedPredicateException.getMessage(), failedPredicateException);
    }

    protected void reportInputMismatch(Parser parser, InputMismatchException inputMismatchException) {
        parser.notifyErrorListeners(inputMismatchException.getOffendingToken(), "mismatched input " + getTokenErrorDisplay(inputMismatchException.getOffendingToken()) + " expecting " + inputMismatchException.getExpectedTokens().toString(parser.getVocabulary()), inputMismatchException);
    }

    @Override
    public void reportMatch(Parser parser) {
        endErrorCondition(parser);
    }

    protected void reportMissingToken(Parser parser) {
        if (inErrorRecoveryMode(parser)) {
            return;
        }
        beginErrorCondition(parser);
        Token currentToken = parser.getCurrentToken();
        parser.notifyErrorListeners(currentToken, "missing " + getExpectedTokens(parser).toString(parser.getVocabulary()) + " at " + getTokenErrorDisplay(currentToken), null);
    }

    protected void reportNoViableAlternative(Parser parser, NoViableAltException noViableAltException) {
        TokenStream inputStream = parser.getInputStream();
        parser.notifyErrorListeners(noViableAltException.getOffendingToken(), "no viable alternative at input " + escapeWSAndQuote(inputStream != null ? noViableAltException.getStartToken().getType() == -1 ? "<EOF>" : inputStream.getText(noViableAltException.getStartToken(), noViableAltException.getOffendingToken()) : "<unknown input>"), noViableAltException);
    }

    protected void reportUnwantedToken(Parser parser) {
        if (inErrorRecoveryMode(parser)) {
            return;
        }
        beginErrorCondition(parser);
        Token currentToken = parser.getCurrentToken();
        parser.notifyErrorListeners(currentToken, "extraneous input " + getTokenErrorDisplay(currentToken) + " expecting " + getExpectedTokens(parser).toString(parser.getVocabulary()), null);
    }

    @Override
    public void reset(Parser parser) {
        endErrorCondition(parser);
    }

    protected Token singleTokenDeletion(Parser parser) {
        if (!getExpectedTokens(parser).contains(parser.getInputStream().LA(2))) {
            return null;
        }
        reportUnwantedToken(parser);
        parser.consume();
        Token currentToken = parser.getCurrentToken();
        reportMatch(parser);
        return currentToken;
    }

    protected boolean singleTokenInsertion(Parser parser) {
        if (!parser.getInterpreter().atn.nextTokens(parser.getInterpreter().atn.states.get(parser.getState()).transition(0).target, parser._ctx).contains(parser.getInputStream().LA(1))) {
            return false;
        }
        reportMissingToken(parser);
        return true;
    }

    @Override
    public void sync(Parser parser) throws RecognitionException {
        ATNState aTNState = parser.getInterpreter().atn.states.get(parser.getState());
        if (inErrorRecoveryMode(parser)) {
            return;
        }
        int iLA = parser.getInputStream().LA(1);
        IntervalSet intervalSetNextTokens = parser.getATN().nextTokens(aTNState);
        if (intervalSetNextTokens.contains(-2) || intervalSetNextTokens.contains(iLA)) {
            return;
        }
        int stateType = aTNState.getStateType();
        if (stateType != 3 && stateType != 4 && stateType != 5) {
            switch (stateType) {
                case 9:
                case 11:
                    reportUnwantedToken(parser);
                    consumeUntil(parser, parser.getExpectedTokens().or((IntSet) getErrorRecoverySet(parser)));
                    return;
                case 10:
                    break;
                default:
                    return;
            }
        }
        if (singleTokenDeletion(parser) == null) {
            throw new InputMismatchException(parser);
        }
    }
}
