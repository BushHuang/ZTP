package org.antlr.v4.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.ErrorNodeImpl;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeListener;
import org.antlr.v4.runtime.tree.TerminalNode;
import org.antlr.v4.runtime.tree.TerminalNodeImpl;

public class ParserRuleContext extends RuleContext {
    public List<ParseTree> children;
    public RecognitionException exception;
    public Token start;
    public Token stop;

    public ParserRuleContext() {
    }

    public ParserRuleContext(ParserRuleContext parserRuleContext, int i) {
        super(parserRuleContext, i);
    }

    public <T extends ParseTree> T addAnyChild(T t) {
        if (this.children == null) {
            this.children = new ArrayList();
        }
        this.children.add(t);
        return t;
    }

    public RuleContext addChild(RuleContext ruleContext) {
        return (RuleContext) addAnyChild(ruleContext);
    }

    @Deprecated
    public TerminalNode addChild(Token token) {
        TerminalNodeImpl terminalNodeImpl = new TerminalNodeImpl(token);
        addAnyChild(terminalNodeImpl);
        terminalNodeImpl.setParent(this);
        return terminalNodeImpl;
    }

    public TerminalNode addChild(TerminalNode terminalNode) {
        terminalNode.setParent(this);
        return (TerminalNode) addAnyChild(terminalNode);
    }

    @Deprecated
    public ErrorNode addErrorNode(Token token) {
        ErrorNodeImpl errorNodeImpl = new ErrorNodeImpl(token);
        addAnyChild(errorNodeImpl);
        errorNodeImpl.setParent(this);
        return errorNodeImpl;
    }

    public ErrorNode addErrorNode(ErrorNode errorNode) {
        errorNode.setParent(this);
        return (ErrorNode) addAnyChild(errorNode);
    }

    public void copyFrom(ParserRuleContext parserRuleContext) {
        this.parent = parserRuleContext.parent;
        this.invokingState = parserRuleContext.invokingState;
        this.start = parserRuleContext.start;
        this.stop = parserRuleContext.stop;
        if (parserRuleContext.children != null) {
            this.children = new ArrayList();
            for (ParseTree parseTree : parserRuleContext.children) {
                if (parseTree instanceof ErrorNode) {
                    addChild((ErrorNode) parseTree);
                }
            }
        }
    }

    public void enterRule(ParseTreeListener parseTreeListener) {
    }

    public void exitRule(ParseTreeListener parseTreeListener) {
    }

    @Override
    public ParseTree getChild(int i) {
        List<ParseTree> list = this.children;
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return this.children.get(i);
    }

    public <T extends ParseTree> T getChild(Class<? extends T> cls, int i) {
        List<ParseTree> list = this.children;
        if (list != null && i >= 0 && i < list.size()) {
            int i2 = -1;
            for (ParseTree parseTree : this.children) {
                if (cls.isInstance(parseTree) && (i2 = i2 + 1) == i) {
                    return cls.cast(parseTree);
                }
            }
        }
        return null;
    }

    @Override
    public int getChildCount() {
        List<ParseTree> list = this.children;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override
    public ParserRuleContext getParent() {
        return (ParserRuleContext) super.getParent();
    }

    public <T extends ParserRuleContext> T getRuleContext(Class<? extends T> cls, int i) {
        return (T) getChild(cls, i);
    }

    public <T extends ParserRuleContext> List<T> getRuleContexts(Class<? extends T> cls) {
        List<ParseTree> list = this.children;
        if (list == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = null;
        for (ParseTree parseTree : list) {
            if (cls.isInstance(parseTree)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(cls.cast(parseTree));
            }
        }
        return arrayList == null ? Collections.emptyList() : arrayList;
    }

    @Override
    public Interval getSourceInterval() {
        if (this.start == null) {
            return Interval.INVALID;
        }
        Token token = this.stop;
        return (token == null || token.getTokenIndex() < this.start.getTokenIndex()) ? Interval.of(this.start.getTokenIndex(), this.start.getTokenIndex() - 1) : Interval.of(this.start.getTokenIndex(), this.stop.getTokenIndex());
    }

    public Token getStart() {
        return this.start;
    }

    public Token getStop() {
        return this.stop;
    }

    public TerminalNode getToken(int i, int i2) {
        List<ParseTree> list = this.children;
        if (list != null && i2 >= 0 && i2 < list.size()) {
            int i3 = -1;
            for (ParseTree parseTree : this.children) {
                if (parseTree instanceof TerminalNode) {
                    TerminalNode terminalNode = (TerminalNode) parseTree;
                    if (terminalNode.getSymbol().getType() == i && (i3 = i3 + 1) == i2) {
                        return terminalNode;
                    }
                }
            }
        }
        return null;
    }

    public List<TerminalNode> getTokens(int i) {
        List<ParseTree> list = this.children;
        if (list == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = null;
        for (ParseTree parseTree : list) {
            if (parseTree instanceof TerminalNode) {
                TerminalNode terminalNode = (TerminalNode) parseTree;
                if (terminalNode.getSymbol().getType() == i) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(terminalNode);
                }
            }
        }
        return arrayList == null ? Collections.emptyList() : arrayList;
    }

    public void removeLastChild() {
        List<ParseTree> list = this.children;
        if (list != null) {
            list.remove(list.size() - 1);
        }
    }

    public String toInfoString(Parser parser) {
        List<String> ruleInvocationStack = parser.getRuleInvocationStack(this);
        Collections.reverse(ruleInvocationStack);
        return "ParserRuleContext" + ruleInvocationStack + "{start=" + this.start + ", stop=" + this.stop + '}';
    }
}
