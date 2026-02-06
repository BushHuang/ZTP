package com.xh.module.taskrewardstu.widget.ptc.tag;

import com.oneday.text.tag.TagHandler;
import com.xh.basicliteracy.ptc.IQuestionAnswerConfig;
import com.xh.module.taskrewardstu.widget.ptc.ICustomSubSpanClickListener;
import org.jsoup.select.NodeFilter;

public abstract class CustomTagHandler<Config extends IQuestionAnswerConfig> extends TagHandler<Config> {
    public CustomTagHandler(String str) {
        super(str);
    }

    @Override
    public NodeFilter.FilterResult getFilterResult() {
        return super.getFilterResult();
    }

    public ICustomSubSpanClickListener getSubSpanClickListener() {
        return ((IQuestionAnswerConfig) this.mConfig).getSubSpanClickListener();
    }
}
