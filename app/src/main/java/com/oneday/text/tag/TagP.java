package com.oneday.text.tag;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AlignmentSpan;
import com.oneday.text.listener.ITagHandlerConfig;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jsoup.nodes.Node;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/oneday/text/tag/TagP;", "Config", "Lcom/oneday/text/listener/ITagHandlerConfig;", "Lcom/oneday/text/tag/TagHandler;", "()V", "mAlignment", "Landroid/text/Layout$Alignment;", "mAlignmentStart", "", "end", "", "text", "Landroid/text/SpannableStringBuilder;", "node", "Lorg/jsoup/nodes/Node;", "start", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public class TagP<Config extends ITagHandlerConfig> extends TagHandler<Config> {
    private Layout.Alignment mAlignment;
    private int mAlignmentStart;

    public TagP() {
        super("p");
    }

    @Override
    public void end(SpannableStringBuilder text, Node node) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
        handleP(text);
        Layout.Alignment alignment = this.mAlignment;
        if (alignment != null) {
            text.setSpan(new AlignmentSpan.Standard(alignment), this.mAlignmentStart, text.length(), 33);
        }
    }

    @Override
    public void start(SpannableStringBuilder text, Node node) {
        List listEmptyList;
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(node, "node");
        handleP(text);
        this.mAlignment = (Layout.Alignment) null;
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
                if (strSubstring == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                if (StringsKt.equals("text-align", StringsKt.trim((CharSequence) strSubstring).toString(), true)) {
                    int i = iIndexOf$default + 1;
                    if (str2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String strSubstring2 = str2.substring(i);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                    if (strSubstring2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                    String string = StringsKt.trim((CharSequence) strSubstring2).toString();
                    if (StringsKt.equals("center", string, true)) {
                        this.mAlignment = Layout.Alignment.ALIGN_CENTER;
                    } else if (StringsKt.equals("right", string, true)) {
                        this.mAlignment = Layout.Alignment.ALIGN_OPPOSITE;
                    } else if (StringsKt.equals("left", string, true)) {
                        this.mAlignment = Layout.Alignment.ALIGN_NORMAL;
                    }
                    if ((text.length() == 0) && this.mAlignment != null) {
                        handleBr(text);
                    }
                    this.mAlignmentStart = text.length();
                } else {
                    continue;
                }
            }
        }
    }
}
