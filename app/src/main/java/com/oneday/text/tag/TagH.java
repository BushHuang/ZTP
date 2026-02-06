package com.oneday.text.tag;

import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import com.oneday.text.listener.ITagHandlerConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jsoup.nodes.Node;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u0015B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/oneday/text/tag/TagH;", "Config", "Lcom/oneday/text/listener/ITagHandlerConfig;", "Lcom/oneday/text/tag/TagHandler;", "level", "", "(I)V", "mHeaderSizes", "", "getMHeaderSizes", "()[F", "mLevelIndex", "getMLevelIndex", "()I", "end", "", "text", "Landroid/text/SpannableStringBuilder;", "node", "Lorg/jsoup/nodes/Node;", "start", "Header", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public class TagH<Config extends ITagHandlerConfig> extends TagHandler<Config> {
    private final float[] mHeaderSizes;
    private final int mLevelIndex;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/oneday/text/tag/TagH$Header;", "", "()V", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
    private static final class Header {
    }

    public TagH(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append('h');
        sb.append(i);
        super(sb.toString());
        float[] fArr = {1.5f, 1.4f, 1.3f, 1.2f, 1.1f, 1.0f};
        this.mHeaderSizes = fArr;
        if (i < 1 || i > fArr.length) {
            throw new IllegalArgumentException("错误的h标签!!!");
        }
        this.mLevelIndex = i - 1;
    }

    @Override
    public void end(SpannableStringBuilder text, Node node) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
        handleP(text);
        int length = text.length();
        Object last = getLast(text, Header.class);
        int spanStart = text.getSpanStart(last);
        text.removeSpan(last);
        while (length > spanStart && text.charAt(length - 1) == '\n') {
            length--;
        }
        if (spanStart != length) {
            text.setSpan(new RelativeSizeSpan(this.mHeaderSizes[this.mLevelIndex]), spanStart, length, 33);
            text.setSpan(new StyleSpan(1), spanStart, length, 33);
        }
    }

    protected final float[] getMHeaderSizes() {
        return this.mHeaderSizes;
    }

    protected final int getMLevelIndex() {
        return this.mLevelIndex;
    }

    @Override
    public void start(SpannableStringBuilder text, Node node) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
        handleP(text);
        start(text, new Header());
    }
}
