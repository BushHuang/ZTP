package com.xh.basicliteracy.ptc.tag;

import android.text.SpannableStringBuilder;
import com.oneday.text.listener.ITagHandlerConfig;
import com.oneday.text.tag.TagHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jsoup.nodes.Node;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\f"}, d2 = {"Lcom/xh/basicliteracy/ptc/tag/TagCustomBr;", "Config", "Lcom/oneday/text/listener/ITagHandlerConfig;", "Lcom/oneday/text/tag/TagHandler;", "()V", "end", "", "text", "Landroid/text/SpannableStringBuilder;", "node", "Lorg/jsoup/nodes/Node;", "start", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TagCustomBr<Config extends ITagHandlerConfig> extends TagHandler<Config> {
    public TagCustomBr() {
        super("br");
    }

    @Override
    public void end(SpannableStringBuilder text, Node node) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(node, "node");
        super.end(text, node);
    }

    @Override
    public void start(SpannableStringBuilder text, Node node) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(node, "node");
        super.start(text, node);
    }
}
