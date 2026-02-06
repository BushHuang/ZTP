package com.xuehai.launcher.assist.antlr;

import com.xuehai.launcher.assist.antlr.ZAZEParser;
import org.antlr.v4.runtime.tree.AbstractParseTreeVisitor;

public class ZAZEBaseVisitor<T> extends AbstractParseTreeVisitor<T> implements ZAZEVisitor<T> {
    public T visitArgumentList(ZAZEParser.ArgumentListContext argumentListContext) {
        return visitChildren(argumentListContext);
    }

    public T visitAssignStatement(ZAZEParser.AssignStatementContext assignStatementContext) {
        return visitChildren(assignStatementContext);
    }

    public T visitBlockStatement(ZAZEParser.BlockStatementContext blockStatementContext) {
        return visitChildren(blockStatementContext);
    }

    public T visitExpression(ZAZEParser.ExpressionContext expressionContext) {
        return visitChildren(expressionContext);
    }

    public T visitFunctionStatement(ZAZEParser.FunctionStatementContext functionStatementContext) {
        return visitChildren(functionStatementContext);
    }

    public T visitLoopStatement(ZAZEParser.LoopStatementContext loopStatementContext) {
        return visitChildren(loopStatementContext);
    }

    public T visitProg(ZAZEParser.ProgContext progContext) {
        return visitChildren(progContext);
    }

    public T visitQuoteExpr(ZAZEParser.QuoteExprContext quoteExprContext) {
        return visitChildren(quoteExprContext);
    }

    @Override
    public T visitStatement(ZAZEParser.StatementContext statementContext) {
        return visitChildren(statementContext);
    }

    public T visitVariableExpression(ZAZEParser.VariableExpressionContext variableExpressionContext) {
        return visitChildren(variableExpressionContext);
    }
}
