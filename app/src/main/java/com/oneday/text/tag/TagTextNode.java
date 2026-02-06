package com.oneday.text.tag;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.oneday.text.listener.ITagHandlerConfig;
import com.oneday.text.span.TextSpan;
import com.oneday.text.utils.ColorUtils;
import com.oneday.text.utils.SizeUtils;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0019\n\u0000\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0004J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001c\u0010\u0010\u001a\u00060\u0011j\u0002`\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\bH\u0004¨\u0006\u0015"}, d2 = {"Lcom/oneday/text/tag/TagTextNode;", "Config", "Lcom/oneday/text/listener/ITagHandlerConfig;", "Lcom/oneday/text/tag/TagHandler;", "()V", "analysisStyle", "", "text", "Landroid/text/SpannableStringBuilder;", "start", "", "style", "", "end", "node", "Lorg/jsoup/nodes/Node;", "textCharacters", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "ch", "", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public class TagTextNode<Config extends ITagHandlerConfig> extends TagHandler<Config> {
    public TagTextNode() {
        super("#text");
    }

    protected final void analysisStyle(SpannableStringBuilder text, int start, String style) {
        List listEmptyList;
        List list;
        int htmlColor;
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(style, "style");
        float textSize = getTextSize();
        int textColor = getTextColor();
        String str = style;
        if (!TextUtils.isEmpty(str)) {
            List<String> listSplit = new Regex(";").split(str, 0);
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
                list = listEmptyList;
                if (list != null) {
                }
            } else {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (!(listIterator.previous().length() == 0)) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = CollectionsKt.emptyList();
                list = listEmptyList;
                if (list != null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.util.Collection<T>");
                }
                Object[] array = list.toArray(new String[0]);
                if (array == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                for (String str2 : (String[]) array) {
                    int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, ":", 0, false, 6, (Object) null);
                    if (iIndexOf$default != -1) {
                        if (str2 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        String strSubstring = str2.substring(0, iIndexOf$default);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        if (strSubstring == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        String string = StringsKt.trim((CharSequence) strSubstring).toString();
                        int i = iIndexOf$default + 1;
                        if (str2 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        String strSubstring2 = str2.substring(i);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                        if (strSubstring2 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        String string2 = StringsKt.trim((CharSequence) strSubstring2).toString();
                        if (StringsKt.equals("font-size", string, true)) {
                            float fSizeToFloat = SizeUtils.INSTANCE.sizeToFloat(string2);
                            if (fSizeToFloat > 0) {
                                textSize = getDensity() * fSizeToFloat;
                            }
                        } else if (StringsKt.equals("color", string, true) && (htmlColor = ColorUtils.INSTANCE.getHtmlColor(string2)) != -1) {
                            textColor = htmlColor;
                        }
                    }
                }
            }
        }
        text.setSpan(new TextSpan(textSize, textColor), start, text.length(), 33);
    }

    @Override
    public void end(SpannableStringBuilder text, Node node) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
    }

    @Override
    public void start(SpannableStringBuilder text, Node node) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
        TextNode textNode = (TextNode) node;
        int length = text.length();
        String wholeText = textNode.getWholeText();
        Intrinsics.checkExpressionValueIsNotNull(wholeText, "textNode.wholeText");
        if (wholeText == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        char[] charArray = wholeText.toCharArray();
        Intrinsics.checkExpressionValueIsNotNull(charArray, "(this as java.lang.String).toCharArray()");
        textCharacters(charArray, text);
        String str = textNode.parent().attributes().get("style");
        Intrinsics.checkExpressionValueIsNotNull(str, "parent.attributes().get(STYLE)");
        analysisStyle(text, length, str);
    }

    protected final StringBuilder textCharacters(char[] ch, SpannableStringBuilder text) {
        char cCharAt;
        Intrinsics.checkParameterIsNotNull(ch, "ch");
        Intrinsics.checkParameterIsNotNull(text, "text");
        StringBuilder sb = new StringBuilder();
        for (char c : ch) {
            if (c == ' ' || c == '\n') {
                int length = sb.length();
                if (length == 0) {
                    int length2 = text.length();
                    cCharAt = length2 == 0 ? '\n' : text.charAt(length2 - 1);
                } else {
                    cCharAt = sb.charAt(length - 1);
                }
                if (cCharAt != ' ' && cCharAt != '\n') {
                    sb.append(' ');
                }
            } else {
                sb.append(c);
            }
        }
        text.append((CharSequence) sb);
        return sb;
    }
}
