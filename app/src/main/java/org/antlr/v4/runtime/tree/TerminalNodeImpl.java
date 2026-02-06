package org.antlr.v4.runtime.tree;

import org.antlr.v4.runtime.Parser;
import org.antlr.v4.runtime.RuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.misc.Interval;

public class TerminalNodeImpl implements TerminalNode {
    public ParseTree parent;
    public Token symbol;

    public TerminalNodeImpl(Token token) {
        this.symbol = token;
    }

    @Override
    public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
        return parseTreeVisitor.visitTerminal(this);
    }

    @Override
    public ParseTree getChild(int i) {
        return null;
    }

    @Override
    public int getChildCount() {
        return 0;
    }

    @Override
    public ParseTree getParent() {
        return this.parent;
    }

    @Override
    public Token getPayload() {
        return this.symbol;
    }

    @Override
    public Interval getSourceInterval() {
        Token token = this.symbol;
        if (token == null) {
            return Interval.INVALID;
        }
        int tokenIndex = token.getTokenIndex();
        return new Interval(tokenIndex, tokenIndex);
    }

    @Override
    public Token getSymbol() {
        return this.symbol;
    }

    @Override
    public String getText() {
        return this.symbol.getText();
    }

    @Override
    public void setParent(RuleContext ruleContext) {
        this.parent = ruleContext;
    }

    public String toString() {
        return this.symbol.getType() == -1 ? "<EOF>" : this.symbol.getText();
    }

    @Override
    public String toStringTree() {
        return toString();
    }

    @Override
    public String toStringTree(Parser parser) {
        return toString();
    }
}
