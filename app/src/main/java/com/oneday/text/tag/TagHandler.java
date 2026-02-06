package com.oneday.text.tag;

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.widget.TextView;
import com.oneday.text.listener.ITagHandler;
import com.oneday.text.listener.ITagHandlerConfig;
import com.oneday.text.span.AlignCenterImageSpan;
import com.oneday.text.utils.TextPaintUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jsoup.nodes.Node;
import org.jsoup.select.NodeFilter;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\t9:;<=>?@AB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000bJ\u0018\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0004J$\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00182\u0006\u0010\u0019\u001a\u00020\u0015H\u0004J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J0\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0004J\b\u0010$\u001a\u00020!H\u0014J\b\u0010%\u001a\u00020\u001dH\u0016J\b\u0010&\u001a\u00020\u001dH\u0004J\b\u0010'\u001a\u00020!H\u0016J\u001e\u0010(\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020)2\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0004J\b\u0010*\u001a\u00020!H\u0014J\b\u0010+\u001a\u00020!H\u0014J\b\u0010,\u001a\u00020\u0013H\u0004J\n\u0010-\u001a\u0004\u0018\u00010.H\u0004J\b\u0010/\u001a\u00020\u001dH\u0016J\b\u00100\u001a\u00020!H\u0016J\b\u00101\u001a\u000202H\u0014J\u0018\u00103\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00104\u001a\u000205H\u0004J\u0010\u00106\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0004J\u0010\u00107\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0004J\u0018\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u0015H\u0004J\u0018\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016R\u001c\u0010\u0007\u001a\u00028\u0000X\u0084.¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/oneday/text/tag/TagHandler;", "Config", "Lcom/oneday/text/listener/ITagHandlerConfig;", "Lcom/oneday/text/listener/ITagHandler;", "tagName", "", "(Ljava/lang/String;)V", "mConfig", "getMConfig", "()Lcom/oneday/text/listener/ITagHandlerConfig;", "setMConfig", "(Lcom/oneday/text/listener/ITagHandlerConfig;)V", "Lcom/oneday/text/listener/ITagHandlerConfig;", "mTagName", "addConfig", "", "config", "appendSpan", "text", "Landroid/text/SpannableStringBuilder;", "span", "", "end", "kind", "Ljava/lang/Class;", "repl", "node", "Lorg/jsoup/nodes/Node;", "getAtMostNum", "", "content", "start", "maxWidth", "", "measuredWidth", "", "getDensity", "getFormulaColor", "getImgAlpha", "getImgScale", "getLast", "Landroid/text/Spanned;", "getMaxShownHeight", "getMaxShownWidth", "getSpannableBuilder", "getTargetView", "Landroid/widget/TextView;", "getTextColor", "getTextSize", "getTypeFace", "Landroid/graphics/Typeface;", "handleAlignCenterImageSpan", "imageSpan", "Lcom/oneday/text/span/AlignCenterImageSpan;", "handleBr", "handleP", "mark", "Big", "Blockquote", "Bold", "Italic", "Monospace", "Small", "Sub", "Super", "Underline", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public abstract class TagHandler<Config extends ITagHandlerConfig> implements ITagHandler<Config> {
    protected Config mConfig;
    private final String mTagName;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/oneday/text/tag/TagHandler$Big;", "", "()V", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
    public static final class Big {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/oneday/text/tag/TagHandler$Blockquote;", "", "()V", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
    public static final class Blockquote {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/oneday/text/tag/TagHandler$Bold;", "", "()V", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
    public static final class Bold {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/oneday/text/tag/TagHandler$Italic;", "", "()V", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
    public static final class Italic {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/oneday/text/tag/TagHandler$Monospace;", "", "()V", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
    public static final class Monospace {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/oneday/text/tag/TagHandler$Small;", "", "()V", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
    public static final class Small {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/oneday/text/tag/TagHandler$Sub;", "", "()V", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
    public static final class Sub {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/oneday/text/tag/TagHandler$Super;", "", "()V", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
    public static final class Super {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/oneday/text/tag/TagHandler$Underline;", "", "()V", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
    public static final class Underline {
    }

    public TagHandler(String str) {
        Intrinsics.checkParameterIsNotNull(str, "tagName");
        this.mTagName = str;
    }

    @Override
    public void addConfig(Config config) {
        Intrinsics.checkParameterIsNotNull(config, "config");
        this.mConfig = config;
    }

    protected final void appendSpan(SpannableStringBuilder text, Object span) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(span, "span");
        int length = text.length();
        text.append("￼");
        text.setSpan(span, length, text.length(), 33);
    }

    protected final void end(SpannableStringBuilder text, Class<?> kind, Object repl) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        Intrinsics.checkParameterIsNotNull(repl, "repl");
        int length = text.length();
        Object last = getLast(text, kind);
        int spanStart = text.getSpanStart(last);
        text.removeSpan(last);
        if (spanStart != length) {
            text.setSpan(repl, spanStart, length, 33);
        }
    }

    @Override
    public void end(SpannableStringBuilder text, Node node) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
    }

    protected final int getAtMostNum(String content, int start, int end, float maxWidth, float[] measuredWidth) {
        Intrinsics.checkParameterIsNotNull(content, "content");
        Intrinsics.checkParameterIsNotNull(measuredWidth, "measuredWidth");
        return TextPaintUtils.INSTANCE.getPaint(getTextSize(), getTypeFace()).breakText(content, start, end, true, maxWidth, measuredWidth);
    }

    protected float getDensity() {
        Config config = this.mConfig;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
        }
        return config.density();
    }

    @Override
    public NodeFilter.FilterResult getFilterResult() {
        return ITagHandler.DefaultImpls.getFilterResult(this);
    }

    public int getFormulaColor() {
        Config config = this.mConfig;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
        }
        return config.formulaColor();
    }

    protected final int getImgAlpha() {
        Config config = this.mConfig;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
        }
        return config.imgAlpha();
    }

    public float getImgScale() {
        Config config = this.mConfig;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
        }
        return config.imgScale();
    }

    protected final Object getLast(Spanned text, Class<?> kind) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        Object[] spans = text.getSpans(0, text.length(), kind);
        Intrinsics.checkExpressionValueIsNotNull(spans, "objs");
        if (spans.length == 0) {
            return null;
        }
        return spans[spans.length - 1];
    }

    protected final Config getMConfig() {
        Config config = this.mConfig;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
        }
        return config;
    }

    protected float getMaxShownHeight() {
        Config config = this.mConfig;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
        }
        return config.maxShownHeight();
    }

    protected float getMaxShownWidth() {
        Config config = this.mConfig;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
        }
        return config.maxShownWidth();
    }

    protected final SpannableStringBuilder getSpannableBuilder() {
        Config config = this.mConfig;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
        }
        return config.getMBuilder();
    }

    protected final TextView getTargetView() {
        Config config = this.mConfig;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
        }
        return config.targetView();
    }

    public int getTextColor() {
        Config config = this.mConfig;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
        }
        return config.textColor();
    }

    public float getTextSize() {
        Config config = this.mConfig;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
        }
        return config.textSize();
    }

    protected Typeface getTypeFace() {
        Config config = this.mConfig;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfig");
        }
        return config.typeFace();
    }

    protected final void handleAlignCenterImageSpan(SpannableStringBuilder text, AlignCenterImageSpan imageSpan) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(imageSpan, "imageSpan");
        appendSpan(text, imageSpan);
    }

    protected final void handleBr(SpannableStringBuilder text) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        text.append("\n");
    }

    protected final void handleP(SpannableStringBuilder text) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        int length = text.length();
        if ((length < 1 || text.charAt(length - 1) != '\n') && length != 0) {
            text.append("\n");
        }
    }

    protected final void setMConfig(Config config) {
        Intrinsics.checkParameterIsNotNull(config, "<set-?>");
        this.mConfig = config;
    }

    protected final void start(SpannableStringBuilder text, Object mark) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(mark, "mark");
        int length = text.length();
        text.setSpan(mark, length, length, 17);
    }

    @Override
    public void start(SpannableStringBuilder text, Node node) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
    }

    @Override
    public String getMTagName() {
        return this.mTagName;
    }
}
