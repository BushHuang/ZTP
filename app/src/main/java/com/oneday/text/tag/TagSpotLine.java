package com.oneday.text.tag;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import com.oneday.text.listener.ITagHandlerConfig;
import com.oneday.text.span.SpotLineDrawSpan;
import com.oneday.text.span.SpotLineMarkSpan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\f"}, d2 = {"Lcom/oneday/text/tag/TagSpotLine;", "Config", "Lcom/oneday/text/listener/ITagHandlerConfig;", "Lcom/oneday/text/tag/TagHandler;", "()V", "end", "", "text", "Landroid/text/SpannableStringBuilder;", "node", "Lorg/jsoup/nodes/Node;", "start", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public class TagSpotLine<Config extends ITagHandlerConfig> extends TagHandler<Config> {
    public TagSpotLine() {
        super("spotline");
    }

    @Override
    public void end(SpannableStringBuilder text, Node node) {
        TextView targetView;
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
        if (TextUtils.isEmpty(((Element) node).html()) || (targetView = getTargetView()) == null) {
            return;
        }
        appendSpan(text, new SpotLineDrawSpan(targetView, getTextColor()));
    }

    @Override
    public void start(SpannableStringBuilder text, Node node) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
        if (TextUtils.isEmpty(((Element) node).html())) {
            return;
        }
        appendSpan(text, new SpotLineMarkSpan());
    }
}
