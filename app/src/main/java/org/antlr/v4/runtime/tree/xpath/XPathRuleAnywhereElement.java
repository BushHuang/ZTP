package org.antlr.v4.runtime.tree.xpath;

import java.util.Collection;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.Trees;

public class XPathRuleAnywhereElement extends XPathElement {
    protected int ruleIndex;

    public XPathRuleAnywhereElement(String str, int i) {
        super(str);
        this.ruleIndex = i;
    }

    @Override
    public Collection<ParseTree> evaluate(ParseTree parseTree) {
        return Trees.findAllRuleNodes(parseTree, this.ruleIndex);
    }
}
