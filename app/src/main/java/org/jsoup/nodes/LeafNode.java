package org.jsoup.nodes;

import java.util.Collections;
import java.util.List;
import org.jsoup.helper.Validate;

abstract class LeafNode extends Node {
    private static final List<Node> EmptyNodes = Collections.emptyList();
    Object value;

    LeafNode() {
    }

    private void ensureAttributes() {
        if (hasAttributes()) {
            return;
        }
        Object obj = this.value;
        Attributes attributes = new Attributes();
        this.value = attributes;
        if (obj != null) {
            attributes.put(nodeName(), (String) obj);
        }
    }

    @Override
    public String absUrl(String str) {
        ensureAttributes();
        return super.absUrl(str);
    }

    @Override
    public String attr(String str) {
        Validate.notNull(str);
        return !hasAttributes() ? str.equals(nodeName()) ? (String) this.value : "" : super.attr(str);
    }

    @Override
    public Node attr(String str, String str2) {
        if (hasAttributes() || !str.equals(nodeName())) {
            ensureAttributes();
            super.attr(str, str2);
        } else {
            this.value = str2;
        }
        return this;
    }

    @Override
    public final Attributes attributes() {
        ensureAttributes();
        return (Attributes) this.value;
    }

    @Override
    public String baseUri() {
        return hasParent() ? parent().baseUri() : "";
    }

    @Override
    public int childNodeSize() {
        return 0;
    }

    String coreValue() {
        return attr(nodeName());
    }

    void coreValue(String str) {
        attr(nodeName(), str);
    }

    @Override
    protected void doSetBaseUri(String str) {
    }

    @Override
    protected List<Node> ensureChildNodes() {
        return EmptyNodes;
    }

    @Override
    public boolean hasAttr(String str) {
        ensureAttributes();
        return super.hasAttr(str);
    }

    @Override
    protected final boolean hasAttributes() {
        return this.value instanceof Attributes;
    }

    @Override
    public Node removeAttr(String str) {
        ensureAttributes();
        return super.removeAttr(str);
    }
}
