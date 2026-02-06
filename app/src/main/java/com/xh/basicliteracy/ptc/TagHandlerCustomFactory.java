package com.xh.basicliteracy.ptc;

import com.oneday.text.core.TagHandlerFactory;
import com.oneday.text.listener.ITagHandler;
import com.xh.basicliteracy.ptc.IQuestionAnswerConfig;
import com.xh.basicliteracy.ptc.tag.TagCustomAnswerHandler;
import com.xh.basicliteracy.ptc.tag.TagCustomBody;
import com.xh.basicliteracy.ptc.tag.TagCustomBr;
import com.xh.basicliteracy.ptc.tag.TagCustomImg;
import com.xh.basicliteracy.ptc.tag.TagCustomP;
import com.xh.basicliteracy.ptc.tag.TagCustomRt;
import com.xh.basicliteracy.ptc.tag.TagCustomRuby;
import com.xh.basicliteracy.ptc.tag.TagCustomSup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0014J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0014J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0014J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0014J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0014J\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/xh/basicliteracy/ptc/TagHandlerCustomFactory;", "Config", "Lcom/xh/basicliteracy/ptc/IQuestionAnswerConfig;", "Lcom/oneday/text/core/TagHandlerFactory;", "type", "", "(I)V", "getType", "()I", "setType", "createTagBodyHandler", "Lcom/oneday/text/listener/ITagHandler;", "createTagBrHandler", "createTagImgHandler", "createTagPHandler", "createTagSupHandler", "initSupplementHandler", "tagName", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class TagHandlerCustomFactory<Config extends IQuestionAnswerConfig> extends TagHandlerFactory<Config> {
    private int type;

    public TagHandlerCustomFactory(int i) {
        this.type = i;
    }

    @Override
    protected ITagHandler<Config> createTagBodyHandler() {
        int i = this.type;
        return i == 7 ? new TagCustomBody(i) : super.createTagBodyHandler();
    }

    @Override
    protected ITagHandler<Config> createTagBrHandler() {
        return this.type == 5 ? new TagCustomBr() : super.createTagBrHandler();
    }

    @Override
    protected ITagHandler<Config> createTagImgHandler() {
        return new TagCustomImg();
    }

    @Override
    protected ITagHandler<Config> createTagPHandler() {
        return new TagCustomP(this.type);
    }

    @Override
    protected ITagHandler<Config> createTagSupHandler() {
        return this.type == 4 ? new TagCustomSup() : super.createTagSupHandler();
    }

    public final int getType() {
        return this.type;
    }

    @Override
    protected ITagHandler<Config> initSupplementHandler(String tagName) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        if (StringsKt.equals("answer", tagName, true)) {
            return new TagCustomAnswerHandler(this.type);
        }
        if (StringsKt.equals("ruby", tagName, true)) {
            return new TagCustomRuby();
        }
        if (StringsKt.equals("rt", tagName, true)) {
            return new TagCustomRt();
        }
        return null;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
