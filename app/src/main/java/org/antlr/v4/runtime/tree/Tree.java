package org.antlr.v4.runtime.tree;

public interface Tree {
    Tree getChild(int i);

    int getChildCount();

    Tree getParent();

    Object getPayload();

    String toStringTree();
}
