package com.xh.response.libcommon.filter;

import android.text.InputFilter;
import android.text.Spanned;
import com.xh.response.libcommon.extension.ToastExtendKt;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J>\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\u0016R(\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/xh/response/libcommon/filter/EmojiFilter;", "Landroid/text/InputFilter;", "()V", "mCallBack", "Lkotlin/Function1;", "", "", "getMCallBack", "()Lkotlin/jvm/functions/Function1;", "setMCallBack", "(Lkotlin/jvm/functions/Function1;)V", "mEmojiPattern", "Ljava/util/regex/Pattern;", "filter", "source", "start", "", "end", "dest", "Landroid/text/Spanned;", "dstart", "dend", "Companion", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class EmojiFilter implements InputFilter {

    public static final Companion INSTANCE = new Companion(null);
    private Function1<? super CharSequence, Unit> mCallBack;
    private final Pattern mEmojiPattern;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¨\u0006\t"}, d2 = {"Lcom/xh/response/libcommon/filter/EmojiFilter$Companion;", "", "()V", "create", "Landroid/text/InputFilter;", "callBack", "Lkotlin/Function1;", "", "", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static InputFilter create$default(Companion companion, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                function1 = new Function1<CharSequence, Unit>() {
                    @Override
                    public Unit invoke(CharSequence charSequence) {
                        invoke2(charSequence);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(CharSequence charSequence) {
                        Intrinsics.checkNotNullParameter(charSequence, "it");
                        ToastExtendKt.toast$default("不能包含表情或者特殊字符", false, 1, (Object) null);
                    }
                };
            }
            return companion.create(function1);
        }

        public final InputFilter create(Function1<? super CharSequence, Unit> callBack) {
            Intrinsics.checkNotNullParameter(callBack, "callBack");
            EmojiFilter emojiFilter = new EmojiFilter();
            emojiFilter.setMCallBack(callBack);
            return emojiFilter;
        }
    }

    public EmojiFilter() {
        Pattern patternCompile = Pattern.compile("[🀀-🏿]|[🐀-\u1f7ff]|[☀-⟿]", 66);
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(\"[\\ud83c\\udc00-\\…Pattern.CASE_INSENSITIVE)");
        this.mEmojiPattern = patternCompile;
    }

    @Override
    public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
        if ((source == null || source.length() == 0) || !this.mEmojiPattern.matcher(source).find()) {
            return (CharSequence) null;
        }
        Function1<? super CharSequence, Unit> function1 = this.mCallBack;
        if (function1 != null) {
            function1.invoke(source);
        }
        return "";
    }

    public final Function1<CharSequence, Unit> getMCallBack() {
        return this.mCallBack;
    }

    public final void setMCallBack(Function1<? super CharSequence, Unit> function1) {
        this.mCallBack = function1;
    }
}
