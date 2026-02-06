package org.antlr.v4.runtime.tree;

public abstract class AbstractParseTreeVisitor<T> implements ParseTreeVisitor<T> {
    protected T aggregateResult(T t, T t2) {
        return t2;
    }

    protected T defaultResult() {
        return null;
    }

    protected boolean shouldVisitNextChild(RuleNode ruleNode, T t) {
        return true;
    }

    @Override
    public T visit(ParseTree parseTree) {
        return (T) parseTree.accept(this);
    }

    @Override
    public T visitChildren(RuleNode ruleNode) {
        T t = (T) defaultResult();
        int childCount = ruleNode.getChildCount();
        for (int i = 0; i < childCount && shouldVisitNextChild(ruleNode, t); i++) {
            t = (T) aggregateResult(t, ruleNode.getChild(i).accept(this));
        }
        return t;
    }

    @Override
    public T visitErrorNode(ErrorNode errorNode) {
        return defaultResult();
    }

    @Override
    public T visitTerminal(TerminalNode terminalNode) {
        return defaultResult();
    }
}
