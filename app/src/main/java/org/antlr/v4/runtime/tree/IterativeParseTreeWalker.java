package org.antlr.v4.runtime.tree;

import java.util.ArrayDeque;
import org.antlr.v4.runtime.misc.IntegerStack;

public class IterativeParseTreeWalker extends ParseTreeWalker {
    @Override
    public void walk(ParseTreeListener parseTreeListener, ParseTree parseTree) {
        ArrayDeque arrayDeque = new ArrayDeque();
        IntegerStack integerStack = new IntegerStack();
        while (true) {
            int iPop = 0;
            while (parseTree != null) {
                if (parseTree instanceof ErrorNode) {
                    parseTreeListener.visitErrorNode((ErrorNode) parseTree);
                } else if (parseTree instanceof TerminalNode) {
                    parseTreeListener.visitTerminal((TerminalNode) parseTree);
                } else {
                    enterRule(parseTreeListener, (RuleNode) parseTree);
                }
                if (parseTree.getChildCount() > 0) {
                    arrayDeque.push(parseTree);
                    integerStack.push(iPop);
                    parseTree = parseTree.getChild(0);
                } else {
                    do {
                        if (parseTree instanceof RuleNode) {
                            exitRule(parseTreeListener, (RuleNode) parseTree);
                        }
                        if (arrayDeque.isEmpty()) {
                            parseTree = null;
                        } else {
                            iPop++;
                            parseTree = ((ParseTree) arrayDeque.peek()).getChild(iPop);
                            if (parseTree != null) {
                                break;
                            }
                            parseTree = (ParseTree) arrayDeque.pop();
                            iPop = integerStack.pop();
                        }
                    } while (parseTree != null);
                }
            }
            return;
        }
    }
}
