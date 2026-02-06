package com.xuehai.launcher.assist.antlr;

import com.xuehai.launcher.assist.antlr.ZAZEParser;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

public interface ZAZEVisitor<T> extends ParseTreeVisitor<T> {
    T visitArgumentList(ZAZEParser.ArgumentListContext argumentListContext);

    T visitAssignStatement(ZAZEParser.AssignStatementContext assignStatementContext);

    T visitBlockStatement(ZAZEParser.BlockStatementContext blockStatementContext);

    T visitExpression(ZAZEParser.ExpressionContext expressionContext);

    T visitFunctionStatement(ZAZEParser.FunctionStatementContext functionStatementContext);

    T visitLoopStatement(ZAZEParser.LoopStatementContext loopStatementContext);

    T visitProg(ZAZEParser.ProgContext progContext);

    T visitQuoteExpr(ZAZEParser.QuoteExprContext quoteExprContext);

    T visitStatement(ZAZEParser.StatementContext statementContext);

    T visitVariableExpression(ZAZEParser.VariableExpressionContext variableExpressionContext);
}
