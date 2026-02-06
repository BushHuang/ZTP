package com.oneday.text.listener;

import android.text.SpannableStringBuilder;
import com.oneday.text.listener.ITagHandlerConfig;
import kotlin.Metadata;
import org.jsoup.nodes.Node;
import org.jsoup.select.NodeFilter;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0012"}, d2 = {"Lcom/oneday/text/listener/ITagHandler;", "Config", "Lcom/oneday/text/listener/ITagHandlerConfig;", "", "addConfig", "", "config", "(Lcom/oneday/text/listener/ITagHandlerConfig;)V", "end", "text", "Landroid/text/SpannableStringBuilder;", "node", "Lorg/jsoup/nodes/Node;", "getFilterResult", "Lorg/jsoup/select/NodeFilter$FilterResult;", "start", "tagName", "", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public interface ITagHandler<Config extends ITagHandlerConfig> {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    public static final class DefaultImpls {
        public static <Config extends ITagHandlerConfig> NodeFilter.FilterResult getFilterResult(ITagHandler<Config> iTagHandler) {
            return NodeFilter.FilterResult.CONTINUE;
        }
    }

    void addConfig(Config config);

    void end(SpannableStringBuilder text, Node node);

    NodeFilter.FilterResult getFilterResult();

    void start(SpannableStringBuilder text, Node node);

    String tagName();
}
