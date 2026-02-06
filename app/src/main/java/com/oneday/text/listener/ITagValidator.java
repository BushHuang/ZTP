package com.oneday.text.listener;

import com.oneday.text.listener.ITagHandlerConfig;
import kotlin.Metadata;
import org.jsoup.nodes.Node;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J%\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oneday/text/listener/ITagValidator;", "Config", "Lcom/oneday/text/listener/ITagHandlerConfig;", "", "validateTag", "", "config", "node", "Lorg/jsoup/nodes/Node;", "isOpening", "", "(Lcom/oneday/text/listener/ITagHandlerConfig;Lorg/jsoup/nodes/Node;Z)V", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public interface ITagValidator<Config extends ITagHandlerConfig> {
    void validateTag(Config config, Node node, boolean isOpening);
}
