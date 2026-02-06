package com.oneday.text.tag;

import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.text.style.TypefaceSpan;
import com.oneday.text.listener.ITagHandlerConfig;
import com.oneday.text.utils.ColorUtils;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Node;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\fB\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"Lcom/oneday/text/tag/TagFont;", "Config", "Lcom/oneday/text/listener/ITagHandlerConfig;", "Lcom/oneday/text/tag/TagHandler;", "()V", "end", "", "text", "Landroid/text/SpannableStringBuilder;", "node", "Lorg/jsoup/nodes/Node;", "start", "Font", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public class TagFont<Config extends ITagHandlerConfig> extends TagHandler<Config> {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/oneday/text/tag/TagFont$Font;", "", "mColor", "", "mFace", "(Ljava/lang/String;Ljava/lang/String;)V", "getMColor$power_text_core_release", "()Ljava/lang/String;", "setMColor$power_text_core_release", "(Ljava/lang/String;)V", "getMFace$power_text_core_release", "setMFace$power_text_core_release", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
    private static final class Font {
        private String mColor;
        private String mFace;

        public Font(String str, String str2) {
            Intrinsics.checkParameterIsNotNull(str, "mColor");
            this.mColor = str;
            this.mFace = str2;
        }

        public final String getMColor() {
            return this.mColor;
        }

        public final String getMFace() {
            return this.mFace;
        }

        public final void setMColor$power_text_core_release(String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.mColor = str;
        }

        public final void setMFace$power_text_core_release(String str) {
            this.mFace = str;
        }
    }

    public TagFont() {
        super("font");
    }

    @Override
    public void end(SpannableStringBuilder text, Node node) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
        int length = text.length();
        Object last = getLast(text, Font.class);
        if (last != null) {
            int spanStart = text.getSpanStart(last);
            text.removeSpan(last);
            if (spanStart != length) {
                if (last == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.oneday.text.tag.TagFont.Font");
                }
                Font font = (Font) last;
                if (!TextUtils.isEmpty(font.getMColor())) {
                    if (StringsKt.startsWith$default(font.getMColor(), "@", false, 2, (Object) null)) {
                        Resources system = Resources.getSystem();
                        String mColor = font.getMColor();
                        if (mColor == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        String strSubstring = mColor.substring(1);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                        int identifier = system.getIdentifier(strSubstring, "color", "android");
                        if (identifier != 0) {
                            text.setSpan(new TextAppearanceSpan(null, 0, 0, system.getColorStateList(identifier), null), spanStart, length, 33);
                        }
                    } else {
                        int htmlColor = ColorUtils.INSTANCE.getHtmlColor(font.getMColor());
                        if (htmlColor != -1) {
                            text.setSpan(new ForegroundColorSpan(htmlColor | (-16777216)), spanStart, length, 33);
                        }
                    }
                }
                if (font.getMFace() != null) {
                    text.setSpan(new TypefaceSpan(font.getMFace()), spanStart, length, 33);
                }
            }
        }
    }

    @Override
    public void start(SpannableStringBuilder text, Node node) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
        Attributes attributes = node.attributes();
        String str = attributes.get("color");
        String str2 = attributes.get("face");
        int length = text.length();
        Intrinsics.checkExpressionValueIsNotNull(str, "color");
        text.setSpan(new Font(str, str2), length, length, 17);
    }
}
