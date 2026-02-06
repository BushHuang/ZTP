package com.xh.module.taskrewardstu.ext;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a.\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"colorText", "", "Landroid/widget/TextView;", "", "color", "click", "Lkotlin/Function0;", "module_task_reward_stu_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class TextViewExtKt {
    public static final void colorText(TextView textView, String str, String str2, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(str, "colorText");
        Intrinsics.checkNotNullParameter(str2, "color");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "text");
        int iLastIndexOf$default = StringsKt.lastIndexOf$default(text, str, 0, false, 6, (Object) null);
        if (iLastIndexOf$default == -1) {
            return;
        }
        spannableStringBuilder.append(textView.getText());
        spannableStringBuilder.setSpan(new ClickableSpan() {
            @Override
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Function0<Unit> function02 = function0;
                if (function02 == null) {
                    return;
                }
                function02.invoke();
            }
        }, iLastIndexOf$default, str.length() + iLastIndexOf$default, 33);
        spannableStringBuilder.setSpan(new UnderlineSpan() {
            @Override
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(ds.linkColor);
                ds.setUnderlineText(false);
            }
        }, iLastIndexOf$default, str.length() + iLastIndexOf$default, 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor(str2)), iLastIndexOf$default, str.length() + iLastIndexOf$default, 33);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableStringBuilder);
    }

    public static void colorText$default(TextView textView, String str, String str2, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        colorText(textView, str, str2, function0);
    }
}
