package com.oneday.text.core;

import com.oneday.text.listener.ITagHandler;
import com.oneday.text.listener.ITagHandlerConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0012\u001a\u00020\u0013H$J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H$J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020#H$J\u001d\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020#H\u0000¢\u0006\u0002\b%¨\u0006&"}, d2 = {"Lcom/oneday/text/core/AbsTagHandlerFactory;", "Config", "Lcom/oneday/text/listener/ITagHandlerConfig;", "", "()V", "createTagAHandler", "Lcom/oneday/text/listener/ITagHandler;", "createTagBHandler", "createTagBigHandler", "createTagBlockQuoteHandler", "createTagBodyHandler", "createTagBrHandler", "createTagCiteHandler", "createTagDfnHandler", "createTagDivHandler", "createTagEmHandler", "createTagFontHandler", "createTagHHandler", "level", "", "createTagIHandler", "createTagImgHandler", "createTagPHandler", "createTagSmallHandler", "createTagSpanHandler", "createTagSpotLineHandler", "createTagStrongHandler", "createTagSubHandler", "createTagSupHandler", "createTagTextHandler", "createTagTtHandler", "createTagUHandler", "createTagWavyLineHandler", "initSupplementHandler", "tagName", "", "initTagHandler", "initTagHandler$power_text_core_release", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public abstract class AbsTagHandlerFactory<Config extends ITagHandlerConfig> {
    protected abstract ITagHandler<Config> createTagAHandler();

    protected abstract ITagHandler<Config> createTagBHandler();

    protected abstract ITagHandler<Config> createTagBigHandler();

    protected abstract ITagHandler<Config> createTagBlockQuoteHandler();

    protected abstract ITagHandler<Config> createTagBodyHandler();

    protected abstract ITagHandler<Config> createTagBrHandler();

    protected abstract ITagHandler<Config> createTagCiteHandler();

    protected abstract ITagHandler<Config> createTagDfnHandler();

    protected abstract ITagHandler<Config> createTagDivHandler();

    protected abstract ITagHandler<Config> createTagEmHandler();

    protected abstract ITagHandler<Config> createTagFontHandler();

    protected abstract ITagHandler<Config> createTagHHandler(int level);

    protected abstract ITagHandler<Config> createTagIHandler();

    protected abstract ITagHandler<Config> createTagImgHandler();

    protected abstract ITagHandler<Config> createTagPHandler();

    protected abstract ITagHandler<Config> createTagSmallHandler();

    protected abstract ITagHandler<Config> createTagSpanHandler();

    protected abstract ITagHandler<Config> createTagSpotLineHandler();

    protected abstract ITagHandler<Config> createTagStrongHandler();

    protected abstract ITagHandler<Config> createTagSubHandler();

    protected abstract ITagHandler<Config> createTagSupHandler();

    protected abstract ITagHandler<Config> createTagTextHandler();

    protected abstract ITagHandler<Config> createTagTtHandler();

    protected abstract ITagHandler<Config> createTagUHandler();

    protected abstract ITagHandler<Config> createTagWavyLineHandler();

    protected abstract ITagHandler<Config> initSupplementHandler(String tagName);

    public final ITagHandler<Config> initTagHandler$power_text_core_release(String tagName) {
        Intrinsics.checkParameterIsNotNull(tagName, "tagName");
        return StringsKt.equals(tagName, "body", true) ? createTagBodyHandler() : StringsKt.equals(tagName, "p", true) ? createTagPHandler() : StringsKt.equals(tagName, "#text", true) ? createTagTextHandler() : StringsKt.equals(tagName, "img", true) ? createTagImgHandler() : StringsKt.equals(tagName, "span", true) ? createTagSpanHandler() : StringsKt.equals(tagName, "br", true) ? createTagBrHandler() : StringsKt.equals(tagName, "spotline", true) ? createTagSpotLineHandler() : StringsKt.equals(tagName, "wavyline", true) ? createTagWavyLineHandler() : StringsKt.equals(tagName, "div", true) ? createTagDivHandler() : StringsKt.equals(tagName, "strong", true) ? createTagStrongHandler() : StringsKt.equals(tagName, "sub", true) ? createTagSubHandler() : StringsKt.equals(tagName, "sup", true) ? createTagSupHandler() : StringsKt.equals(tagName, "b", true) ? createTagBHandler() : StringsKt.equals(tagName, "em", true) ? createTagEmHandler() : StringsKt.equals(tagName, "cite", true) ? createTagCiteHandler() : StringsKt.equals(tagName, "dfn", true) ? createTagDfnHandler() : StringsKt.equals(tagName, "i", true) ? createTagIHandler() : StringsKt.equals(tagName, "big", true) ? createTagBigHandler() : StringsKt.equals(tagName, "small", true) ? createTagSmallHandler() : StringsKt.equals(tagName, "font", true) ? createTagFontHandler() : StringsKt.equals(tagName, "blockquote", true) ? createTagBlockQuoteHandler() : StringsKt.equals(tagName, "tt", true) ? createTagTtHandler() : StringsKt.equals(tagName, "a", true) ? createTagAHandler() : StringsKt.equals(tagName, "u", true) ? createTagUHandler() : (tagName.length() != 2 || Character.toLowerCase(tagName.charAt(0)) != 'h' || tagName.charAt(1) <= '0' || tagName.charAt(1) >= '7') ? initSupplementHandler(tagName) : createTagHHandler(tagName.charAt(1) - '0');
    }
}
