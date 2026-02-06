package com.xh.basicliteracy.ptc.tag;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AlignmentSpan;
import android.util.Log;
import com.oneday.text.listener.ITagHandlerConfig;
import com.oneday.text.tag.TagHandler;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jsoup.nodes.Node;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0018\u0010 \u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u0006¨\u0006!"}, d2 = {"Lcom/xh/basicliteracy/ptc/tag/TagCustomP;", "Config", "Lcom/oneday/text/listener/ITagHandlerConfig;", "Lcom/oneday/text/tag/TagHandler;", "type", "", "(I)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "currentText", "Landroid/text/SpannableStringBuilder;", "getCurrentText", "()Landroid/text/SpannableStringBuilder;", "setCurrentText", "(Landroid/text/SpannableStringBuilder;)V", "mAlignment", "Landroid/text/Layout$Alignment;", "mAlignmentStart", "title", "getTitle", "setTitle", "(Ljava/lang/String;)V", "getType", "()I", "setType", "end", "", "text", "node", "Lorg/jsoup/nodes/Node;", "start", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TagCustomP<Config extends ITagHandlerConfig> extends TagHandler<Config> {
    private final String TAG;
    private SpannableStringBuilder currentText;
    private Layout.Alignment mAlignment;
    private int mAlignmentStart;
    private String title;
    private int type;

    public TagCustomP(int i) {
        super("p");
        this.type = i;
        this.TAG = "TagCustomP";
    }

    @Override
    public void end(SpannableStringBuilder text, Node node) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(node, "node");
        if (this.type != 6) {
            handleP(text);
        }
        if (TextUtils.isEmpty(this.title)) {
            try {
                SpannableStringBuilder spannableStringBuilder = this.currentText;
                Intrinsics.checkNotNull(spannableStringBuilder);
                String string = StringsKt.trim((CharSequence) text.subSequence(spannableStringBuilder.length(), text.length()).toString()).toString();
                this.title = string;
                Intrinsics.checkNotNull(string);
                if (string.length() > 30) {
                    String str = this.title;
                    Intrinsics.checkNotNull(str);
                    String strSubstring = str.substring(0, 19);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    this.title = strSubstring;
                }
                Log.d(this.TAG, Intrinsics.stringPlus("end: sub文本： ", this.title));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Layout.Alignment alignment = this.mAlignment;
        if (alignment == null) {
            return;
        }
        text.setSpan(new AlignmentSpan.Standard(alignment), this.mAlignmentStart, text.length(), 33);
    }

    public final SpannableStringBuilder getCurrentText() {
        return this.currentText;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public final void setCurrentText(SpannableStringBuilder spannableStringBuilder) {
        this.currentText = spannableStringBuilder;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    @Override
    public void start(SpannableStringBuilder text, Node node) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(node, "node");
        handleP(text);
        this.currentText = SpannableStringBuilder.valueOf(text.toString());
        this.mAlignment = null;
        String strAttr = node.attr("style");
        String str = strAttr;
        if (TextUtils.isEmpty(str) || this.type == 6) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(strAttr, "style");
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
        Object[] array = listEmptyList.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        String[] strArr = (String[]) array;
        int length = strArr.length;
        int i = 0;
        while (i < length) {
            String str2 = strArr[i];
            i++;
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, ":", 0, false, 6, (Object) null);
            if (iIndexOf$default != -1) {
                String strSubstring = str2.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                if (StringsKt.equals("text-align", StringsKt.trim((CharSequence) strSubstring).toString(), true)) {
                    String strSubstring2 = str2.substring(iIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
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
                }
            }
        }
    }
}
