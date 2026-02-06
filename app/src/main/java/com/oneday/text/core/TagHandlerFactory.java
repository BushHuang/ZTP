package com.oneday.text.core;

import com.oneday.text.listener.ITagHandler;
import com.oneday.text.listener.ITagHandlerConfig;
import com.oneday.text.tag.TagA;
import com.oneday.text.tag.TagB;
import com.oneday.text.tag.TagBLockQuote;
import com.oneday.text.tag.TagBig;
import com.oneday.text.tag.TagBody;
import com.oneday.text.tag.TagBr;
import com.oneday.text.tag.TagCite;
import com.oneday.text.tag.TagDfn;
import com.oneday.text.tag.TagDiv;
import com.oneday.text.tag.TagEm;
import com.oneday.text.tag.TagFont;
import com.oneday.text.tag.TagH;
import com.oneday.text.tag.TagI;
import com.oneday.text.tag.TagImg;
import com.oneday.text.tag.TagP;
import com.oneday.text.tag.TagSmall;
import com.oneday.text.tag.TagSpan;
import com.oneday.text.tag.TagSpotLine;
import com.oneday.text.tag.TagStrong;
import com.oneday.text.tag.TagSub;
import com.oneday.text.tag.TagSup;
import com.oneday.text.tag.TagTextNode;
import com.oneday.text.tag.TagTt;
import com.oneday.text.tag.TagU;
import com.oneday.text.tag.TagWavyLine;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0014J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020#H\u0014¨\u0006$"}, d2 = {"Lcom/oneday/text/core/TagHandlerFactory;", "Config", "Lcom/oneday/text/listener/ITagHandlerConfig;", "Lcom/oneday/text/core/AbsTagHandlerFactory;", "()V", "createTagAHandler", "Lcom/oneday/text/listener/ITagHandler;", "createTagBHandler", "createTagBigHandler", "createTagBlockQuoteHandler", "createTagBodyHandler", "createTagBrHandler", "createTagCiteHandler", "createTagDfnHandler", "createTagDivHandler", "createTagEmHandler", "createTagFontHandler", "createTagHHandler", "level", "", "createTagIHandler", "createTagImgHandler", "createTagPHandler", "createTagSmallHandler", "createTagSpanHandler", "createTagSpotLineHandler", "createTagStrongHandler", "createTagSubHandler", "createTagSupHandler", "createTagTextHandler", "createTagTtHandler", "createTagUHandler", "createTagWavyLineHandler", "initSupplementHandler", "tagName", "", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public class TagHandlerFactory<Config extends ITagHandlerConfig> extends AbsTagHandlerFactory<Config> {
    @Override
    protected ITagHandler<Config> createTagAHandler() {
        return new TagA();
    }

    @Override
    protected ITagHandler<Config> createTagBHandler() {
        return new TagB();
    }

    @Override
    protected ITagHandler<Config> createTagBigHandler() {
        return new TagBig();
    }

    @Override
    protected ITagHandler<Config> createTagBlockQuoteHandler() {
        return new TagBLockQuote();
    }

    @Override
    protected ITagHandler<Config> createTagBodyHandler() {
        return new TagBody();
    }

    @Override
    protected ITagHandler<Config> createTagBrHandler() {
        return new TagBr();
    }

    @Override
    protected ITagHandler<Config> createTagCiteHandler() {
        return new TagCite();
    }

    @Override
    protected ITagHandler<Config> createTagDfnHandler() {
        return new TagDfn();
    }

    @Override
    protected ITagHandler<Config> createTagDivHandler() {
        return new TagDiv();
    }

    @Override
    protected ITagHandler<Config> createTagEmHandler() {
        return new TagEm();
    }

    @Override
    protected ITagHandler<Config> createTagFontHandler() {
        return new TagFont();
    }

    @Override
    protected ITagHandler<Config> createTagHHandler(int level) {
        return new TagH(level);
    }

    @Override
    protected ITagHandler<Config> createTagIHandler() {
        return new TagI();
    }

    @Override
    protected ITagHandler<Config> createTagImgHandler() {
        return new TagImg();
    }

    @Override
    protected ITagHandler<Config> createTagPHandler() {
        return new TagP();
    }

    @Override
    protected ITagHandler<Config> createTagSmallHandler() {
        return new TagSmall();
    }

    @Override
    protected ITagHandler<Config> createTagSpanHandler() {
        return new TagSpan();
    }

    @Override
    protected ITagHandler<Config> createTagSpotLineHandler() {
        return new TagSpotLine();
    }

    @Override
    protected ITagHandler<Config> createTagStrongHandler() {
        return new TagStrong();
    }

    @Override
    protected ITagHandler<Config> createTagSubHandler() {
        return new TagSub();
    }

    @Override
    protected ITagHandler<Config> createTagSupHandler() {
        return new TagSup();
    }

    @Override
    protected ITagHandler<Config> createTagTextHandler() {
        return new TagTextNode();
    }

    @Override
    protected ITagHandler<Config> createTagTtHandler() {
        return new TagTt();
    }

    @Override
    protected ITagHandler<Config> createTagUHandler() {
        return new TagU();
    }

    @Override
    protected ITagHandler<Config> createTagWavyLineHandler() {
        return new TagWavyLine();
    }

    @Override
    protected ITagHandler<Config> initSupplementHandler(String tagName) {
        Intrinsics.checkParameterIsNotNull(tagName, "tagName");
        return null;
    }
}
