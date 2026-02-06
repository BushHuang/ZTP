package com.xuehai.launcher.assist.antlr;

import com.xuehai.launcher.assist.antlr.ZAZEParser;
import org.antlr.v4.runtime.tree.ParseTreeListener;

public interface ZAZEListener extends ParseTreeListener {
    void enterArgumentList(ZAZEParser.ArgumentListContext argumentListContext);

    void enterAssignStatement(ZAZEParser.AssignStatementContext assignStatementContext);

    void enterBlockStatement(ZAZEParser.BlockStatementContext blockStatementContext);

    void enterExpression(ZAZEParser.ExpressionContext expressionContext);

    void enterFunctionStatement(ZAZEParser.FunctionStatementContext functionStatementContext);

    void enterLoopStatement(ZAZEParser.LoopStatementContext loopStatementContext);

    void enterProg(ZAZEParser.ProgContext progContext);

    void enterQuoteExpr(ZAZEParser.QuoteExprContext quoteExprContext);

    void enterStatement(ZAZEParser.StatementContext statementContext);

    void enterVariableExpression(ZAZEParser.VariableExpressionContext variableExpressionContext);

    void exitArgumentList(ZAZEParser.ArgumentListContext argumentListContext);

    void exitAssignStatement(ZAZEParser.AssignStatementContext assignStatementContext);

    void exitBlockStatement(ZAZEParser.BlockStatementContext blockStatementContext);

    void exitExpression(ZAZEParser.ExpressionContext expressionContext);

    void exitFunctionStatement(ZAZEParser.FunctionStatementContext functionStatementContext);

    void exitLoopStatement(ZAZEParser.LoopStatementContext loopStatementContext);

    void exitProg(ZAZEParser.ProgContext progContext);

    void exitQuoteExpr(ZAZEParser.QuoteExprContext quoteExprContext);

    void exitStatement(ZAZEParser.StatementContext statementContext);

    void exitVariableExpression(ZAZEParser.VariableExpressionContext variableExpressionContext);
}
