package org.antlr.v4.runtime.tree.xpath;

import java.util.ArrayList;
import java.util.Collection;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;
import org.antlr.v4.runtime.tree.Tree;
import org.antlr.v4.runtime.tree.Trees;

public class XPathTokenElement extends XPathElement {
    protected int tokenType;

    public XPathTokenElement(String str, int i) {
        super(str);
        this.tokenType = i;
    }

    @Override
    public Collection<ParseTree> evaluate(ParseTree parseTree) {
        ArrayList arrayList = new ArrayList();
        for (Tree tree : Trees.getChildren(parseTree)) {
            if (tree instanceof TerminalNode) {
                TerminalNode terminalNode = (TerminalNode) tree;
                if ((terminalNode.getSymbol().getType() == this.tokenType && !this.invert) || (terminalNode.getSymbol().getType() != this.tokenType && this.invert)) {
                    arrayList.add(terminalNode);
                }
            }
        }
        return arrayList;
    }
}
