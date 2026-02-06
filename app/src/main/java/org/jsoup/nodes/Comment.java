package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.nodes.Document;

public class Comment extends LeafNode {
    private static final String COMMENT_KEY = "comment";

    public Comment(String str) {
        this.value = str;
    }

    public Comment(String str, String str2) {
        this(str);
    }

    @Override
    public String absUrl(String str) {
        return super.absUrl(str);
    }

    @Override
    public String attr(String str) {
        return super.attr(str);
    }

    @Override
    public Node attr(String str, String str2) {
        return super.attr(str, str2);
    }

    @Override
    public String baseUri() {
        return super.baseUri();
    }

    @Override
    public int childNodeSize() {
        return super.childNodeSize();
    }

    public String getData() {
        return coreValue();
    }

    @Override
    public boolean hasAttr(String str) {
        return super.hasAttr(str);
    }

    @Override
    public String nodeName() {
        return "#comment";
    }

    @Override
    void outerHtmlHead(Appendable appendable, int i, Document.OutputSettings outputSettings) throws IOException {
        if (outputSettings.prettyPrint()) {
            indent(appendable, i, outputSettings);
        }
        appendable.append("<!--").append(getData()).append("-->");
    }

    @Override
    void outerHtmlTail(Appendable appendable, int i, Document.OutputSettings outputSettings) {
    }

    @Override
    public Node removeAttr(String str) {
        return super.removeAttr(str);
    }

    @Override
    public String toString() {
        return outerHtml();
    }
}
