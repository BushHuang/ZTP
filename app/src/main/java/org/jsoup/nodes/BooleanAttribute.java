package org.jsoup.nodes;

public class BooleanAttribute extends Attribute {
    public BooleanAttribute(String str) {
        super(str, null);
    }

    @Override
    protected boolean isBooleanAttribute() {
        return true;
    }
}
