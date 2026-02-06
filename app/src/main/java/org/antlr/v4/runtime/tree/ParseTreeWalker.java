package org.antlr.v4.runtime.tree;

import org.antlr.v4.runtime.ParserRuleContext;

public class ParseTreeWalker {
    public static final ParseTreeWalker DEFAULT = new ParseTreeWalker();

    protected void enterRule(ParseTreeListener parseTreeListener, RuleNode ruleNode) {
        ParserRuleContext parserRuleContext = (ParserRuleContext) ruleNode.getRuleContext();
        parseTreeListener.enterEveryRule(parserRuleContext);
        parserRuleContext.enterRule(parseTreeListener);
    }

    protected void exitRule(ParseTreeListener parseTreeListener, RuleNode ruleNode) {
        ParserRuleContext parserRuleContext = (ParserRuleContext) ruleNode.getRuleContext();
        parserRuleContext.exitRule(parseTreeListener);
        parseTreeListener.exitEveryRule(parserRuleContext);
    }

    public void walk(ParseTreeListener parseTreeListener, ParseTree parseTree) {
        if (parseTree instanceof ErrorNode) {
            parseTreeListener.visitErrorNode((ErrorNode) parseTree);
            return;
        }
        if (parseTree instanceof TerminalNode) {
            parseTreeListener.visitTerminal((TerminalNode) parseTree);
            return;
        }
        RuleNode ruleNode = (RuleNode) parseTree;
        enterRule(parseTreeListener, ruleNode);
        int childCount = ruleNode.getChildCount();
        for (int i = 0; i < childCount; i++) {
            walk(parseTreeListener, ruleNode.getChild(i));
        }
        exitRule(parseTreeListener, ruleNode);
    }
}
