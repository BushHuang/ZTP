package org.antlr.v4.runtime.tree;

public interface ParseTreeVisitor<T> {
    T visit(ParseTree parseTree);

    T visitChildren(RuleNode ruleNode);

    T visitErrorNode(ErrorNode errorNode);

    T visitTerminal(TerminalNode terminalNode);
}
