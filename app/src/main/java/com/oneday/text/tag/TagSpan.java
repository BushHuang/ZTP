package com.oneday.text.tag;

import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.StrikethroughSpan;
import android.text.style.UnderlineSpan;
import com.oneday.text.drawable.AsyncBitmapDrawable;
import com.oneday.text.listener.ITagHandlerConfig;
import com.oneday.text.span.FormulaImageSpan;
import com.oneday.text.utils.ImgUtils;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.NodeFilter;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\u0018\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/oneday/text/tag/TagSpan;", "Config", "Lcom/oneday/text/listener/ITagHandlerConfig;", "Lcom/oneday/text/tag/TagHandler;", "()V", "mDecorationStart", "", "mFilterResult", "Lorg/jsoup/select/NodeFilter$FilterResult;", "mTextDecoration", "Landroid/text/style/CharacterStyle;", "mUnderlineSpan", "Landroid/text/style/UnderlineSpan;", "end", "", "text", "Landroid/text/SpannableStringBuilder;", "node", "Lorg/jsoup/nodes/Node;", "getFilterResult", "start", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public class TagSpan<Config extends ITagHandlerConfig> extends TagHandler<Config> {
    private int mDecorationStart;
    private NodeFilter.FilterResult mFilterResult;
    private CharacterStyle mTextDecoration;
    private UnderlineSpan mUnderlineSpan;

    public TagSpan() {
        super("span");
        this.mFilterResult = NodeFilter.FilterResult.CONTINUE;
    }

    @Override
    public void end(SpannableStringBuilder text, Node node) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
        CharacterStyle characterStyle = this.mTextDecoration;
        if (characterStyle != null) {
            text.setSpan(characterStyle, this.mDecorationStart, text.length(), 33);
        }
        UnderlineSpan underlineSpan = this.mUnderlineSpan;
        if (underlineSpan != null) {
            text.setSpan(underlineSpan, this.mDecorationStart, text.length(), 33);
        }
    }

    @Override
    public NodeFilter.FilterResult getMFilterResult() {
        return this.mFilterResult;
    }

    @Override
    public void start(SpannableStringBuilder text, Node node) {
        List listEmptyList;
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
        this.mTextDecoration = (CharacterStyle) null;
        this.mUnderlineSpan = (UnderlineSpan) null;
        if (StringsKt.equals("mathquill-embedded-latex", node.attr("class"), true)) {
            this.mFilterResult = NodeFilter.FilterResult.SKIP_CHILDREN;
            String string = Html.fromHtml(((Element) node).html()).toString();
            handleAlignCenterImageSpan(text, new FormulaImageSpan(new AsyncBitmapDrawable(string, ImgUtils.INSTANCE.latex2Bitmap(string, getFormulaColor(), 0, getTextSize(), getTypeFace(), getDensity())), string));
            return;
        }
        this.mFilterResult = NodeFilter.FilterResult.CONTINUE;
        String strAttr = node.attr("style");
        String str = strAttr;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intrinsics.checkExpressionValueIsNotNull(strAttr, "style");
        List<String> listSplit = new Regex(";").split(str, 0);
        if (listSplit.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (!(listIterator.previous().length() == 0)) {
                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = listEmptyList;
        if (list == null) {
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
                String str3 = strSubstring;
                int length = str3.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = str3.charAt(!z ? i : length) <= ' ';
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                String string2 = str3.subSequence(i, length + 1).toString();
                int i2 = iIndexOf$default + 1;
                if (str2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String strSubstring2 = str2.substring(i2);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                String str4 = strSubstring2;
                int length2 = str4.length() - 1;
                int i3 = 0;
                boolean z3 = false;
                while (i3 <= length2) {
                    boolean z4 = str4.charAt(!z3 ? i3 : length2) <= ' ';
                    if (z3) {
                        if (!z4) {
                            break;
                        } else {
                            length2--;
                        }
                    } else if (z4) {
                        i3++;
                    } else {
                        z3 = true;
                    }
                }
                String string3 = str4.subSequence(i3, length2 + 1).toString();
                if (StringsKt.equals("text-decoration", string2, true)) {
                    if (StringsKt.equals("underline", string3, true)) {
                        this.mTextDecoration = new UnderlineSpan();
                    } else if (StringsKt.equals("line-through", string3, true)) {
                        this.mTextDecoration = new StrikethroughSpan();
                    }
                } else if (StringsKt.equals("underline", string2, true) && !TextUtils.isEmpty(string3)) {
                    this.mUnderlineSpan = new UnderlineSpan();
                }
            }
        }
        this.mDecorationStart = text.length();
    }
}
