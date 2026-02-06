package org.antlr.v4.runtime.tree.xpath;

import java.util.ArrayList;
import java.util.Collection;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.Tree;
import org.antlr.v4.runtime.tree.Trees;

public class XPathRuleElement extends XPathElement {
    protected int ruleIndex;

    public XPathRuleElement(String str, int i) {
        super(str);
        this.ruleIndex = i;
    }

    @Override
    public Collection<ParseTree> evaluate(ParseTree parseTree) {
        ArrayList arrayList = new ArrayList();
        for (Tree tree : Trees.getChildren(parseTree)) {
            if (tree instanceof ParserRuleContext) {
                ParserRuleContext parserRuleContext = (ParserRuleContext) tree;
                if ((parserRuleContext.getRuleIndex() == this.ruleIndex && !this.invert) || (parserRuleContext.getRuleIndex() != this.ruleIndex && this.invert)) {
                    arrayList.add(parserRuleContext);
                }
            }
        }
        return arrayList;
    }
}
