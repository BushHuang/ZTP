package org.antlr.v4.runtime.tree.xpath;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.Tree;
import org.antlr.v4.runtime.tree.Trees;

public class XPathWildcardElement extends XPathElement {
    public XPathWildcardElement() {
        super("*");
    }

    @Override
    public Collection<ParseTree> evaluate(ParseTree parseTree) {
        if (this.invert) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Tree> it = Trees.getChildren(parseTree).iterator();
        while (it.hasNext()) {
            arrayList.add((ParseTree) it.next());
        }
        return arrayList;
    }
}
