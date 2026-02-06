package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.nodes.Document;

public class DataNode extends LeafNode {
    public DataNode(String str) {
        this.value = str;
    }

    public DataNode(String str, String str2) {
        this(str);
    }

    public static DataNode createFromEncoded(String str, String str2) {
        return new DataNode(Entities.unescape(str));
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

    public String getWholeData() {
        return coreValue();
    }

    @Override
    public boolean hasAttr(String str) {
        return super.hasAttr(str);
    }

    @Override
    public String nodeName() {
        return "#data";
    }

    @Override
    void outerHtmlHead(Appendable appendable, int i, Document.OutputSettings outputSettings) throws IOException {
        appendable.append(getWholeData());
    }

    @Override
    void outerHtmlTail(Appendable appendable, int i, Document.OutputSettings outputSettings) {
    }

    @Override
    public Node removeAttr(String str) {
        return super.removeAttr(str);
    }

    public DataNode setWholeData(String str) {
        coreValue(str);
        return this;
    }

    @Override
    public String toString() {
        return outerHtml();
    }
}
