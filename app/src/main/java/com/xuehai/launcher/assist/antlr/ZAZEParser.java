package com.xuehai.launcher.assist.antlr;

import java.util.List;
import org.antlr.v4.runtime.NoViableAltException;
import org.antlr.v4.runtime.Parser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.RuntimeMetaData;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.Vocabulary;
import org.antlr.v4.runtime.VocabularyImpl;
import org.antlr.v4.runtime.atn.ATN;
import org.antlr.v4.runtime.atn.ATNDeserializer;
import org.antlr.v4.runtime.atn.ParserATNSimulator;
import org.antlr.v4.runtime.atn.PredictionContextCache;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.tree.ParseTreeListener;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;
import org.antlr.v4.runtime.tree.TerminalNode;

public class ZAZEParser extends Parser {
    public static final int ASSIGN = 11;
    public static final int BooleanLiteral = 8;
    public static final int Comment = 14;
    public static final int INT = 7;
    public static final int Identifier = 9;
    public static final int LineComment = 13;
    public static final int NEWLINE = 15;
    public static final int RULE_argumentList = 7;
    public static final int RULE_assignStatement = 2;
    public static final int RULE_blockStatement = 3;
    public static final int RULE_expression = 8;
    public static final int RULE_functionStatement = 5;
    public static final int RULE_loopStatement = 4;
    public static final int RULE_prog = 0;
    public static final int RULE_quoteExpr = 6;
    public static final int RULE_statement = 1;
    public static final int RULE_variableExpression = 9;
    public static final int StringLiteral = 10;
    public static final int T__0 = 1;
    public static final int T__1 = 2;
    public static final int T__2 = 3;
    public static final int T__3 = 4;
    public static final int T__4 = 5;
    public static final int T__5 = 6;
    public static final Vocabulary VOCABULARY;
    public static final int WS = 12;
    public static final ATN _ATN;
    private static final String[] _LITERAL_NAMES;
    private static final String[] _SYMBOLIC_NAMES;
    protected static final DFA[] _decisionToDFA;
    public static final String _serializedATN = "\u0003悋Ꜫ脳맭䅼㯧瞆奤\u0003\u0011T\u0004\u0002\t\u0002\u0004\u0003\t\u0003\u0004\u0004\t\u0004\u0004\u0005\t\u0005\u0004\u0006\t\u0006\u0004\u0007\t\u0007\u0004\b\t\b\u0004\t\t\t\u0004\n\t\n\u0004\u000b\t\u000b\u0003\u0002\u0006\u0002\u0018\n\u0002\r\u0002\u000e\u0002\u0019\u0003\u0002\u0003\u0002\u0003\u0003\u0003\u0003\u0003\u0003\u0003\u0003\u0005\u0003\"\n\u0003\u0003\u0004\u0003\u0004\u0003\u0004\u0003\u0004\u0005\u0004(\n\u0004\u0003\u0004\u0005\u0004+\n\u0004\u0003\u0005\u0003\u0005\u0007\u0005/\n\u0005\f\u0005\u000e\u00052\u000b\u0005\u0003\u0005\u0003\u0005\u0003\u0006\u0003\u0006\u0003\u0006\u0003\u0006\u0003\u0007\u0003\u0007\u0003\u0007\u0007\u0007=\n\u0007\f\u0007\u000e\u0007@\u000b\u0007\u0003\b\u0003\b\u0005\bD\n\b\u0003\b\u0003\b\u0003\t\u0003\t\u0003\t\u0007\tK\n\t\f\t\u000e\tN\u000b\t\u0003\n\u0003\n\u0003\u000b\u0003\u000b\u0003\u000b\u0002\u0002\f\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0002\u0003\u0003\u0002\t\f\u0002S\u0002\u0017\u0003\u0002\u0002\u0002\u0004!\u0003\u0002\u0002\u0002\u0006*\u0003\u0002\u0002\u0002\b,\u0003\u0002\u0002\u0002\n5\u0003\u0002\u0002\u0002\f9\u0003\u0002\u0002\u0002\u000eA\u0003\u0002\u0002\u0002\u0010G\u0003\u0002\u0002\u0002\u0012O\u0003\u0002\u0002\u0002\u0014Q\u0003\u0002\u0002\u0002\u0016\u0018\u0005\u0004\u0003\u0002\u0017\u0016\u0003\u0002\u0002\u0002\u0018\u0019\u0003\u0002\u0002\u0002\u0019\u0017\u0003\u0002\u0002\u0002\u0019\u001a\u0003\u0002\u0002\u0002\u001a\u001b\u0003\u0002\u0002\u0002\u001b\u001c\u0007\u0002\u0002\u0003\u001c\u0003\u0003\u0002\u0002\u0002\u001d\"\u0005\u0006\u0004\u0002\u001e\"\u0005\b\u0005\u0002\u001f\"\u0005\n\u0006\u0002 \"\u0005\f\u0007\u0002!\u001d\u0003\u0002\u0002\u0002!\u001e\u0003\u0002\u0002\u0002!\u001f\u0003\u0002\u0002\u0002! \u0003\u0002\u0002\u0002\"\u0005\u0003\u0002\u0002\u0002#$\u0007\u000b\u0002\u0002$%\u0007\r\u0002\u0002%'\u0005\u0012\n\u0002&(\u0007\u0011\u0002\u0002'&\u0003\u0002\u0002\u0002'(\u0003\u0002\u0002\u0002(+\u0003\u0002\u0002\u0002)+\u0007\u0011\u0002\u0002*#\u0003\u0002\u0002\u0002*)\u0003\u0002\u0002\u0002+\u0007\u0003\u0002\u0002\u0002,0\u0007\u0003\u0002\u0002-/\u0005\u0004\u0003\u0002.-\u0003\u0002\u0002\u0002/2\u0003\u0002\u0002\u00020.\u0003\u0002\u0002\u000201\u0003\u0002\u0002\u000213\u0003\u0002\u0002\u000220\u0003\u0002\u0002\u000234\u0007\u0004\u0002\u00024\t\u0003\u0002\u0002\u000256\u0007\u0005\u0002\u000267\u0005\u000e\b\u000278\u0005\b\u0005\u00028\u000b\u0003\u0002\u0002\u00029:\u0007\u000b\u0002\u0002:>\u0005\u000e\b\u0002;=\u0005\b\u0005\u0002<;\u0003\u0002\u0002\u0002=@\u0003\u0002\u0002\u0002><\u0003\u0002\u0002\u0002>?\u0003\u0002\u0002\u0002?\r\u0003\u0002\u0002\u0002@>\u0003\u0002\u0002\u0002AC\u0007\u0006\u0002\u0002BD\u0005\u0010\t\u0002CB\u0003\u0002\u0002\u0002CD\u0003\u0002\u0002\u0002DE\u0003\u0002\u0002\u0002EF\u0007\u0007\u0002\u0002F\u000f\u0003\u0002\u0002\u0002GL\u0005\u0012\n\u0002HI\u0007\b\u0002\u0002IK\u0005\u0012\n\u0002JH\u0003\u0002\u0002\u0002KN\u0003\u0002\u0002\u0002LJ\u0003\u0002\u0002\u0002LM\u0003\u0002\u0002\u0002M\u0011\u0003\u0002\u0002\u0002NL\u0003\u0002\u0002\u0002OP\u0005\u0014\u000b\u0002P\u0013\u0003\u0002\u0002\u0002QR\t\u0002\u0002\u0002R\u0015\u0003\u0002\u0002\u0002\n\u0019!'*0>CL";
    protected static final PredictionContextCache _sharedContextCache;
    public static final String[] ruleNames;

    @Deprecated
    public static final String[] tokenNames;

    public static class ArgumentListContext extends ParserRuleContext {
        public ArgumentListContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        @Override
        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof ZAZEVisitor ? (T) ((ZAZEVisitor) parseTreeVisitor).visitArgumentList(this) : parseTreeVisitor.visitChildren(this);
        }

        @Override
        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).enterArgumentList(this);
            }
        }

        @Override
        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).exitArgumentList(this);
            }
        }

        public ExpressionContext expression(int i) {
            return (ExpressionContext) getRuleContext(ExpressionContext.class, i);
        }

        public List<ExpressionContext> expression() {
            return getRuleContexts(ExpressionContext.class);
        }

        @Override
        public int getRuleIndex() {
            return 7;
        }
    }

    public static class AssignStatementContext extends ParserRuleContext {
        public AssignStatementContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public TerminalNode ASSIGN() {
            return getToken(11, 0);
        }

        public TerminalNode Identifier() {
            return getToken(9, 0);
        }

        public TerminalNode NEWLINE() {
            return getToken(15, 0);
        }

        @Override
        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof ZAZEVisitor ? (T) ((ZAZEVisitor) parseTreeVisitor).visitAssignStatement(this) : parseTreeVisitor.visitChildren(this);
        }

        @Override
        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).enterAssignStatement(this);
            }
        }

        @Override
        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).exitAssignStatement(this);
            }
        }

        public ExpressionContext expression() {
            return (ExpressionContext) getRuleContext(ExpressionContext.class, 0);
        }

        @Override
        public int getRuleIndex() {
            return 2;
        }
    }

    public static class BlockStatementContext extends ParserRuleContext {
        public BlockStatementContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        @Override
        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof ZAZEVisitor ? (T) ((ZAZEVisitor) parseTreeVisitor).visitBlockStatement(this) : parseTreeVisitor.visitChildren(this);
        }

        @Override
        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).enterBlockStatement(this);
            }
        }

        @Override
        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).exitBlockStatement(this);
            }
        }

        @Override
        public int getRuleIndex() {
            return 3;
        }

        public StatementContext statement(int i) {
            return (StatementContext) getRuleContext(StatementContext.class, i);
        }

        public List<StatementContext> statement() {
            return getRuleContexts(StatementContext.class);
        }
    }

    public static class ExpressionContext extends ParserRuleContext {
        public ExpressionContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        @Override
        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof ZAZEVisitor ? (T) ((ZAZEVisitor) parseTreeVisitor).visitExpression(this) : parseTreeVisitor.visitChildren(this);
        }

        @Override
        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).enterExpression(this);
            }
        }

        @Override
        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).exitExpression(this);
            }
        }

        @Override
        public int getRuleIndex() {
            return 8;
        }

        public VariableExpressionContext variableExpression() {
            return (VariableExpressionContext) getRuleContext(VariableExpressionContext.class, 0);
        }
    }

    public static class FunctionStatementContext extends ParserRuleContext {
        public FunctionStatementContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public TerminalNode Identifier() {
            return getToken(9, 0);
        }

        @Override
        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof ZAZEVisitor ? (T) ((ZAZEVisitor) parseTreeVisitor).visitFunctionStatement(this) : parseTreeVisitor.visitChildren(this);
        }

        public BlockStatementContext blockStatement(int i) {
            return (BlockStatementContext) getRuleContext(BlockStatementContext.class, i);
        }

        public List<BlockStatementContext> blockStatement() {
            return getRuleContexts(BlockStatementContext.class);
        }

        @Override
        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).enterFunctionStatement(this);
            }
        }

        @Override
        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).exitFunctionStatement(this);
            }
        }

        @Override
        public int getRuleIndex() {
            return 5;
        }

        public QuoteExprContext quoteExpr() {
            return (QuoteExprContext) getRuleContext(QuoteExprContext.class, 0);
        }
    }

    public static class LoopStatementContext extends ParserRuleContext {
        public LoopStatementContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        @Override
        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof ZAZEVisitor ? (T) ((ZAZEVisitor) parseTreeVisitor).visitLoopStatement(this) : parseTreeVisitor.visitChildren(this);
        }

        public BlockStatementContext blockStatement() {
            return (BlockStatementContext) getRuleContext(BlockStatementContext.class, 0);
        }

        @Override
        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).enterLoopStatement(this);
            }
        }

        @Override
        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).exitLoopStatement(this);
            }
        }

        @Override
        public int getRuleIndex() {
            return 4;
        }

        public QuoteExprContext quoteExpr() {
            return (QuoteExprContext) getRuleContext(QuoteExprContext.class, 0);
        }
    }

    public static class ProgContext extends ParserRuleContext {
        public ProgContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public TerminalNode EOF() {
            return getToken(-1, 0);
        }

        @Override
        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof ZAZEVisitor ? (T) ((ZAZEVisitor) parseTreeVisitor).visitProg(this) : parseTreeVisitor.visitChildren(this);
        }

        @Override
        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).enterProg(this);
            }
        }

        @Override
        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).exitProg(this);
            }
        }

        @Override
        public int getRuleIndex() {
            return 0;
        }

        public StatementContext statement(int i) {
            return (StatementContext) getRuleContext(StatementContext.class, i);
        }

        public List<StatementContext> statement() {
            return getRuleContexts(StatementContext.class);
        }
    }

    public static class QuoteExprContext extends ParserRuleContext {
        public QuoteExprContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        @Override
        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof ZAZEVisitor ? (T) ((ZAZEVisitor) parseTreeVisitor).visitQuoteExpr(this) : parseTreeVisitor.visitChildren(this);
        }

        public ArgumentListContext argumentList() {
            return (ArgumentListContext) getRuleContext(ArgumentListContext.class, 0);
        }

        @Override
        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).enterQuoteExpr(this);
            }
        }

        @Override
        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).exitQuoteExpr(this);
            }
        }

        @Override
        public int getRuleIndex() {
            return 6;
        }
    }

    public static class StatementContext extends ParserRuleContext {
        public StatementContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        @Override
        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof ZAZEVisitor ? (T) ((ZAZEVisitor) parseTreeVisitor).visitStatement(this) : parseTreeVisitor.visitChildren(this);
        }

        public AssignStatementContext assignStatement() {
            return (AssignStatementContext) getRuleContext(AssignStatementContext.class, 0);
        }

        public BlockStatementContext blockStatement() {
            return (BlockStatementContext) getRuleContext(BlockStatementContext.class, 0);
        }

        @Override
        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).enterStatement(this);
            }
        }

        @Override
        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).exitStatement(this);
            }
        }

        public FunctionStatementContext functionStatement() {
            return (FunctionStatementContext) getRuleContext(FunctionStatementContext.class, 0);
        }

        @Override
        public int getRuleIndex() {
            return 1;
        }

        public LoopStatementContext loopStatement() {
            return (LoopStatementContext) getRuleContext(LoopStatementContext.class, 0);
        }
    }

    public static class VariableExpressionContext extends ParserRuleContext {
        public VariableExpressionContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public TerminalNode BooleanLiteral() {
            return getToken(8, 0);
        }

        public TerminalNode INT() {
            return getToken(7, 0);
        }

        public TerminalNode Identifier() {
            return getToken(9, 0);
        }

        public TerminalNode StringLiteral() {
            return getToken(10, 0);
        }

        @Override
        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof ZAZEVisitor ? (T) ((ZAZEVisitor) parseTreeVisitor).visitVariableExpression(this) : parseTreeVisitor.visitChildren(this);
        }

        @Override
        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).enterVariableExpression(this);
            }
        }

        @Override
        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof ZAZEListener) {
                ((ZAZEListener) parseTreeListener).exitVariableExpression(this);
            }
        }

        @Override
        public int getRuleIndex() {
            return 9;
        }
    }

    static {
        RuntimeMetaData.checkVersion("4.7.2", "4.7");
        _sharedContextCache = new PredictionContextCache();
        ruleNames = makeRuleNames();
        _LITERAL_NAMES = makeLiteralNames();
        String[] strArrMakeSymbolicNames = makeSymbolicNames();
        _SYMBOLIC_NAMES = strArrMakeSymbolicNames;
        VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, strArrMakeSymbolicNames);
        tokenNames = new String[_SYMBOLIC_NAMES.length];
        int i = 0;
        while (true) {
            String[] strArr = tokenNames;
            if (i >= strArr.length) {
                break;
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
        ATN atnDeserialize = new ATNDeserializer().deserialize("\u0003悋Ꜫ脳맭䅼㯧瞆奤\u0003\u0011T\u0004\u0002\t\u0002\u0004\u0003\t\u0003\u0004\u0004\t\u0004\u0004\u0005\t\u0005\u0004\u0006\t\u0006\u0004\u0007\t\u0007\u0004\b\t\b\u0004\t\t\t\u0004\n\t\n\u0004\u000b\t\u000b\u0003\u0002\u0006\u0002\u0018\n\u0002\r\u0002\u000e\u0002\u0019\u0003\u0002\u0003\u0002\u0003\u0003\u0003\u0003\u0003\u0003\u0003\u0003\u0005\u0003\"\n\u0003\u0003\u0004\u0003\u0004\u0003\u0004\u0003\u0004\u0005\u0004(\n\u0004\u0003\u0004\u0005\u0004+\n\u0004\u0003\u0005\u0003\u0005\u0007\u0005/\n\u0005\f\u0005\u000e\u00052\u000b\u0005\u0003\u0005\u0003\u0005\u0003\u0006\u0003\u0006\u0003\u0006\u0003\u0006\u0003\u0007\u0003\u0007\u0003\u0007\u0007\u0007=\n\u0007\f\u0007\u000e\u0007@\u000b\u0007\u0003\b\u0003\b\u0005\bD\n\b\u0003\b\u0003\b\u0003\t\u0003\t\u0003\t\u0007\tK\n\t\f\t\u000e\tN\u000b\t\u0003\n\u0003\n\u0003\u000b\u0003\u000b\u0003\u000b\u0002\u0002\f\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0002\u0003\u0003\u0002\t\f\u0002S\u0002\u0017\u0003\u0002\u0002\u0002\u0004!\u0003\u0002\u0002\u0002\u0006*\u0003\u0002\u0002\u0002\b,\u0003\u0002\u0002\u0002\n5\u0003\u0002\u0002\u0002\f9\u0003\u0002\u0002\u0002\u000eA\u0003\u0002\u0002\u0002\u0010G\u0003\u0002\u0002\u0002\u0012O\u0003\u0002\u0002\u0002\u0014Q\u0003\u0002\u0002\u0002\u0016\u0018\u0005\u0004\u0003\u0002\u0017\u0016\u0003\u0002\u0002\u0002\u0018\u0019\u0003\u0002\u0002\u0002\u0019\u0017\u0003\u0002\u0002\u0002\u0019\u001a\u0003\u0002\u0002\u0002\u001a\u001b\u0003\u0002\u0002\u0002\u001b\u001c\u0007\u0002\u0002\u0003\u001c\u0003\u0003\u0002\u0002\u0002\u001d\"\u0005\u0006\u0004\u0002\u001e\"\u0005\b\u0005\u0002\u001f\"\u0005\n\u0006\u0002 \"\u0005\f\u0007\u0002!\u001d\u0003\u0002\u0002\u0002!\u001e\u0003\u0002\u0002\u0002!\u001f\u0003\u0002\u0002\u0002! \u0003\u0002\u0002\u0002\"\u0005\u0003\u0002\u0002\u0002#$\u0007\u000b\u0002\u0002$%\u0007\r\u0002\u0002%'\u0005\u0012\n\u0002&(\u0007\u0011\u0002\u0002'&\u0003\u0002\u0002\u0002'(\u0003\u0002\u0002\u0002(+\u0003\u0002\u0002\u0002)+\u0007\u0011\u0002\u0002*#\u0003\u0002\u0002\u0002*)\u0003\u0002\u0002\u0002+\u0007\u0003\u0002\u0002\u0002,0\u0007\u0003\u0002\u0002-/\u0005\u0004\u0003\u0002.-\u0003\u0002\u0002\u0002/2\u0003\u0002\u0002\u00020.\u0003\u0002\u0002\u000201\u0003\u0002\u0002\u000213\u0003\u0002\u0002\u000220\u0003\u0002\u0002\u000234\u0007\u0004\u0002\u00024\t\u0003\u0002\u0002\u000256\u0007\u0005\u0002\u000267\u0005\u000e\b\u000278\u0005\b\u0005\u00028\u000b\u0003\u0002\u0002\u00029:\u0007\u000b\u0002\u0002:>\u0005\u000e\b\u0002;=\u0005\b\u0005\u0002<;\u0003\u0002\u0002\u0002=@\u0003\u0002\u0002\u0002><\u0003\u0002\u0002\u0002>?\u0003\u0002\u0002\u0002?\r\u0003\u0002\u0002\u0002@>\u0003\u0002\u0002\u0002AC\u0007\u0006\u0002\u0002BD\u0005\u0010\t\u0002CB\u0003\u0002\u0002\u0002CD\u0003\u0002\u0002\u0002DE\u0003\u0002\u0002\u0002EF\u0007\u0007\u0002\u0002F\u000f\u0003\u0002\u0002\u0002GL\u0005\u0012\n\u0002HI\u0007\b\u0002\u0002IK\u0005\u0012\n\u0002JH\u0003\u0002\u0002\u0002KN\u0003\u0002\u0002\u0002LJ\u0003\u0002\u0002\u0002LM\u0003\u0002\u0002\u0002M\u0011\u0003\u0002\u0002\u0002NL\u0003\u0002\u0002\u0002OP\u0005\u0014\u000b\u0002P\u0013\u0003\u0002\u0002\u0002QR\t\u0002\u0002\u0002R\u0015\u0003\u0002\u0002\u0002\n\u0019!'*0>CL".toCharArray());
        _ATN = atnDeserialize;
        _decisionToDFA = new DFA[atnDeserialize.getNumberOfDecisions()];
        for (int i2 = 0; i2 < _ATN.getNumberOfDecisions(); i2++) {
            _decisionToDFA[i2] = new DFA(_ATN.getDecisionState(i2), i2);
        }
    }

    public ZAZEParser(TokenStream tokenStream) {
        super(tokenStream);
        this._interp = new ParserATNSimulator(this, _ATN, _decisionToDFA, _sharedContextCache);
    }

    private static String[] makeLiteralNames() {
        return new String[]{null, "'{'", "'}'", "'loop'", "'('", "')'", "','", null, null, null, null, "'='"};
    }

    private static String[] makeRuleNames() {
        return new String[]{"prog", "statement", "assignStatement", "blockStatement", "loopStatement", "functionStatement", "quoteExpr", "argumentList", "expression", "variableExpression"};
    }

    private static String[] makeSymbolicNames() {
        return new String[]{null, null, null, null, null, null, null, "INT", "BooleanLiteral", "Identifier", "StringLiteral", "ASSIGN", "WS", "LineComment", "Comment", "NEWLINE"};
    }

    public final ArgumentListContext argumentList() throws RecognitionException {
        ArgumentListContext argumentListContext = new ArgumentListContext(this._ctx, getState());
        enterRule(argumentListContext, 14, 7);
        try {
            try {
                enterOuterAlt(argumentListContext, 1);
                setState(69);
                expression();
                setState(74);
                this._errHandler.sync(this);
                int iLA = this._input.LA(1);
                while (iLA == 6) {
                    setState(70);
                    match(6);
                    setState(71);
                    expression();
                    setState(76);
                    this._errHandler.sync(this);
                    iLA = this._input.LA(1);
                }
            } catch (RecognitionException e) {
                argumentListContext.exception = e;
                this._errHandler.reportError(this, e);
                this._errHandler.recover(this, e);
            }
            return argumentListContext;
        } finally {
            exitRule();
        }
    }

    public final AssignStatementContext assignStatement() throws RecognitionException {
        AssignStatementContext assignStatementContext = new AssignStatementContext(this._ctx, getState());
        enterRule(assignStatementContext, 4, 2);
        try {
            try {
                setState(40);
                this._errHandler.sync(this);
                int iLA = this._input.LA(1);
                if (iLA == 9) {
                    enterOuterAlt(assignStatementContext, 1);
                    setState(33);
                    match(9);
                    setState(34);
                    match(11);
                    setState(35);
                    expression();
                    setState(37);
                    this._errHandler.sync(this);
                    if (((ParserATNSimulator) getInterpreter()).adaptivePredict(this._input, 2, this._ctx) == 1) {
                        setState(36);
                        match(15);
                    }
                } else {
                    if (iLA != 15) {
                        throw new NoViableAltException(this);
                    }
                    enterOuterAlt(assignStatementContext, 2);
                    setState(39);
                    match(15);
                }
            } catch (RecognitionException e) {
                assignStatementContext.exception = e;
                this._errHandler.reportError(this, e);
                this._errHandler.recover(this, e);
            }
            return assignStatementContext;
        } finally {
            exitRule();
        }
    }

    public final BlockStatementContext blockStatement() throws RecognitionException {
        BlockStatementContext blockStatementContext = new BlockStatementContext(this._ctx, getState());
        enterRule(blockStatementContext, 6, 3);
        try {
            try {
                enterOuterAlt(blockStatementContext, 1);
                setState(42);
                match(1);
                setState(46);
                this._errHandler.sync(this);
                int iLA = this._input.LA(1);
                while ((iLA & (-64)) == 0 && ((1 << iLA) & 33290) != 0) {
                    setState(43);
                    statement();
                    setState(48);
                    this._errHandler.sync(this);
                    iLA = this._input.LA(1);
                }
                setState(49);
                match(2);
            } catch (RecognitionException e) {
                blockStatementContext.exception = e;
                this._errHandler.reportError(this, e);
                this._errHandler.recover(this, e);
            }
            return blockStatementContext;
        } finally {
            exitRule();
        }
    }

    public final ExpressionContext expression() throws RecognitionException {
        ExpressionContext expressionContext = new ExpressionContext(this._ctx, getState());
        enterRule(expressionContext, 16, 8);
        try {
            try {
                enterOuterAlt(expressionContext, 1);
                setState(77);
                variableExpression();
            } catch (RecognitionException e) {
                expressionContext.exception = e;
                this._errHandler.reportError(this, e);
                this._errHandler.recover(this, e);
            }
            return expressionContext;
        } finally {
            exitRule();
        }
    }

    public final FunctionStatementContext functionStatement() throws RecognitionException {
        FunctionStatementContext functionStatementContext = new FunctionStatementContext(this._ctx, getState());
        enterRule(functionStatementContext, 10, 5);
        try {
            try {
                enterOuterAlt(functionStatementContext, 1);
                setState(55);
                match(9);
                setState(56);
                quoteExpr();
                setState(60);
                this._errHandler.sync(this);
                int iAdaptivePredict = ((ParserATNSimulator) getInterpreter()).adaptivePredict(this._input, 5, this._ctx);
                while (iAdaptivePredict != 2 && iAdaptivePredict != 0) {
                    if (iAdaptivePredict == 1) {
                        setState(57);
                        blockStatement();
                    }
                    setState(62);
                    this._errHandler.sync(this);
                    iAdaptivePredict = ((ParserATNSimulator) getInterpreter()).adaptivePredict(this._input, 5, this._ctx);
                }
            } catch (RecognitionException e) {
                functionStatementContext.exception = e;
                this._errHandler.reportError(this, e);
                this._errHandler.recover(this, e);
            }
            return functionStatementContext;
        } finally {
            exitRule();
        }
    }

    @Override
    public ATN getATN() {
        return _ATN;
    }

    @Override
    public String getGrammarFileName() {
        return "ZAZE.g4";
    }

    @Override
    public String[] getRuleNames() {
        return ruleNames;
    }

    @Override
    public String getSerializedATN() {
        return "\u0003悋Ꜫ脳맭䅼㯧瞆奤\u0003\u0011T\u0004\u0002\t\u0002\u0004\u0003\t\u0003\u0004\u0004\t\u0004\u0004\u0005\t\u0005\u0004\u0006\t\u0006\u0004\u0007\t\u0007\u0004\b\t\b\u0004\t\t\t\u0004\n\t\n\u0004\u000b\t\u000b\u0003\u0002\u0006\u0002\u0018\n\u0002\r\u0002\u000e\u0002\u0019\u0003\u0002\u0003\u0002\u0003\u0003\u0003\u0003\u0003\u0003\u0003\u0003\u0005\u0003\"\n\u0003\u0003\u0004\u0003\u0004\u0003\u0004\u0003\u0004\u0005\u0004(\n\u0004\u0003\u0004\u0005\u0004+\n\u0004\u0003\u0005\u0003\u0005\u0007\u0005/\n\u0005\f\u0005\u000e\u00052\u000b\u0005\u0003\u0005\u0003\u0005\u0003\u0006\u0003\u0006\u0003\u0006\u0003\u0006\u0003\u0007\u0003\u0007\u0003\u0007\u0007\u0007=\n\u0007\f\u0007\u000e\u0007@\u000b\u0007\u0003\b\u0003\b\u0005\bD\n\b\u0003\b\u0003\b\u0003\t\u0003\t\u0003\t\u0007\tK\n\t\f\t\u000e\tN\u000b\t\u0003\n\u0003\n\u0003\u000b\u0003\u000b\u0003\u000b\u0002\u0002\f\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0002\u0003\u0003\u0002\t\f\u0002S\u0002\u0017\u0003\u0002\u0002\u0002\u0004!\u0003\u0002\u0002\u0002\u0006*\u0003\u0002\u0002\u0002\b,\u0003\u0002\u0002\u0002\n5\u0003\u0002\u0002\u0002\f9\u0003\u0002\u0002\u0002\u000eA\u0003\u0002\u0002\u0002\u0010G\u0003\u0002\u0002\u0002\u0012O\u0003\u0002\u0002\u0002\u0014Q\u0003\u0002\u0002\u0002\u0016\u0018\u0005\u0004\u0003\u0002\u0017\u0016\u0003\u0002\u0002\u0002\u0018\u0019\u0003\u0002\u0002\u0002\u0019\u0017\u0003\u0002\u0002\u0002\u0019\u001a\u0003\u0002\u0002\u0002\u001a\u001b\u0003\u0002\u0002\u0002\u001b\u001c\u0007\u0002\u0002\u0003\u001c\u0003\u0003\u0002\u0002\u0002\u001d\"\u0005\u0006\u0004\u0002\u001e\"\u0005\b\u0005\u0002\u001f\"\u0005\n\u0006\u0002 \"\u0005\f\u0007\u0002!\u001d\u0003\u0002\u0002\u0002!\u001e\u0003\u0002\u0002\u0002!\u001f\u0003\u0002\u0002\u0002! \u0003\u0002\u0002\u0002\"\u0005\u0003\u0002\u0002\u0002#$\u0007\u000b\u0002\u0002$%\u0007\r\u0002\u0002%'\u0005\u0012\n\u0002&(\u0007\u0011\u0002\u0002'&\u0003\u0002\u0002\u0002'(\u0003\u0002\u0002\u0002(+\u0003\u0002\u0002\u0002)+\u0007\u0011\u0002\u0002*#\u0003\u0002\u0002\u0002*)\u0003\u0002\u0002\u0002+\u0007\u0003\u0002\u0002\u0002,0\u0007\u0003\u0002\u0002-/\u0005\u0004\u0003\u0002.-\u0003\u0002\u0002\u0002/2\u0003\u0002\u0002\u00020.\u0003\u0002\u0002\u000201\u0003\u0002\u0002\u000213\u0003\u0002\u0002\u000220\u0003\u0002\u0002\u000234\u0007\u0004\u0002\u00024\t\u0003\u0002\u0002\u000256\u0007\u0005\u0002\u000267\u0005\u000e\b\u000278\u0005\b\u0005\u00028\u000b\u0003\u0002\u0002\u00029:\u0007\u000b\u0002\u0002:>\u0005\u000e\b\u0002;=\u0005\b\u0005\u0002<;\u0003\u0002\u0002\u0002=@\u0003\u0002\u0002\u0002><\u0003\u0002\u0002\u0002>?\u0003\u0002\u0002\u0002?\r\u0003\u0002\u0002\u0002@>\u0003\u0002\u0002\u0002AC\u0007\u0006\u0002\u0002BD\u0005\u0010\t\u0002CB\u0003\u0002\u0002\u0002CD\u0003\u0002\u0002\u0002DE\u0003\u0002\u0002\u0002EF\u0007\u0007\u0002\u0002F\u000f\u0003\u0002\u0002\u0002GL\u0005\u0012\n\u0002HI\u0007\b\u0002\u0002IK\u0005\u0012\n\u0002JH\u0003\u0002\u0002\u0002KN\u0003\u0002\u0002\u0002LJ\u0003\u0002\u0002\u0002LM\u0003\u0002\u0002\u0002M\u0011\u0003\u0002\u0002\u0002NL\u0003\u0002\u0002\u0002OP\u0005\u0014\u000b\u0002P\u0013\u0003\u0002\u0002\u0002QR\t\u0002\u0002\u0002R\u0015\u0003\u0002\u0002\u0002\n\u0019!'*0>CL";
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

    public final LoopStatementContext loopStatement() throws RecognitionException {
        LoopStatementContext loopStatementContext = new LoopStatementContext(this._ctx, getState());
        enterRule(loopStatementContext, 8, 4);
        try {
            try {
                enterOuterAlt(loopStatementContext, 1);
                setState(51);
                match(3);
                setState(52);
                quoteExpr();
                setState(53);
                blockStatement();
            } catch (RecognitionException e) {
                loopStatementContext.exception = e;
                this._errHandler.reportError(this, e);
                this._errHandler.recover(this, e);
            }
            return loopStatementContext;
        } finally {
            exitRule();
        }
    }

    public final ProgContext prog() throws RecognitionException {
        int iLA;
        ProgContext progContext = new ProgContext(this._ctx, getState());
        enterRule(progContext, 0, 0);
        try {
            try {
                enterOuterAlt(progContext, 1);
                setState(21);
                this._errHandler.sync(this);
                this._input.LA(1);
                do {
                    setState(20);
                    statement();
                    setState(23);
                    this._errHandler.sync(this);
                    iLA = this._input.LA(1);
                    if ((iLA & (-64)) != 0) {
                        break;
                    }
                } while (((1 << iLA) & 33290) != 0);
                setState(25);
                match(-1);
            } catch (RecognitionException e) {
                progContext.exception = e;
                this._errHandler.reportError(this, e);
                this._errHandler.recover(this, e);
            }
            return progContext;
        } finally {
            exitRule();
        }
    }

    public final QuoteExprContext quoteExpr() throws RecognitionException {
        QuoteExprContext quoteExprContext = new QuoteExprContext(this._ctx, getState());
        enterRule(quoteExprContext, 12, 6);
        try {
            try {
                enterOuterAlt(quoteExprContext, 1);
                setState(63);
                match(4);
                setState(65);
                this._errHandler.sync(this);
                int iLA = this._input.LA(1);
                if ((iLA & (-64)) == 0 && ((1 << iLA) & 1920) != 0) {
                    setState(64);
                    argumentList();
                }
                setState(67);
                match(5);
            } catch (RecognitionException e) {
                quoteExprContext.exception = e;
                this._errHandler.reportError(this, e);
                this._errHandler.recover(this, e);
            }
            return quoteExprContext;
        } finally {
            exitRule();
        }
    }

    public final StatementContext statement() throws RecognitionException {
        StatementContext statementContext = new StatementContext(this._ctx, getState());
        enterRule(statementContext, 2, 1);
        try {
            try {
                setState(31);
                this._errHandler.sync(this);
                int iAdaptivePredict = ((ParserATNSimulator) getInterpreter()).adaptivePredict(this._input, 1, this._ctx);
                if (iAdaptivePredict == 1) {
                    enterOuterAlt(statementContext, 1);
                    setState(27);
                    assignStatement();
                } else if (iAdaptivePredict == 2) {
                    enterOuterAlt(statementContext, 2);
                    setState(28);
                    blockStatement();
                } else if (iAdaptivePredict == 3) {
                    enterOuterAlt(statementContext, 3);
                    setState(29);
                    loopStatement();
                } else if (iAdaptivePredict == 4) {
                    enterOuterAlt(statementContext, 4);
                    setState(30);
                    functionStatement();
                }
            } catch (RecognitionException e) {
                statementContext.exception = e;
                this._errHandler.reportError(this, e);
                this._errHandler.recover(this, e);
            }
            return statementContext;
        } finally {
            exitRule();
        }
    }

    public final VariableExpressionContext variableExpression() throws RecognitionException {
        VariableExpressionContext variableExpressionContext = new VariableExpressionContext(this._ctx, getState());
        enterRule(variableExpressionContext, 18, 9);
        try {
            try {
                enterOuterAlt(variableExpressionContext, 1);
                setState(79);
                int iLA = this._input.LA(1);
                if ((iLA & (-64)) != 0 || ((1 << iLA) & 1920) == 0) {
                    this._errHandler.recoverInline(this);
                } else {
                    if (this._input.LA(1) == -1) {
                        this.matchedEOF = true;
                    }
                    this._errHandler.reportMatch(this);
                    consume();
                }
            } catch (RecognitionException e) {
                variableExpressionContext.exception = e;
                this._errHandler.reportError(this, e);
                this._errHandler.recover(this, e);
            }
            return variableExpressionContext;
        } finally {
            exitRule();
        }
    }
}
