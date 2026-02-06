package com.xh.module.taskrewardstu.utils;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import androidx.core.content.ContextCompat;

public class TextViewSpanUtil {
    public static void toggleEllipsize(Context context, TextView textView, int i, String str, String str2, int i2) {
        if (TextUtils.isEmpty(str)) {
            textView.setText(str);
            return;
        }
        int paddingLeft = textView.getPaddingLeft();
        int paddingRight = textView.getPaddingRight();
        CharSequence charSequenceEllipsize = TextUtils.ellipsize(str, textView.getPaint(), (((textView.getMeasuredWidth() - paddingLeft) - paddingRight) * i) - (textView.getTextSize() * str2.length()), TextUtils.TruncateAt.END);
        int length = charSequenceEllipsize.length();
        if (length <= 0 || length >= str.length()) {
            textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            textView.setText(str + str2);
            return;
        }
        textView.setEllipsize(TextUtils.TruncateAt.END);
        String str3 = ((Object) charSequenceEllipsize) + str2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, i2)), str3.length() - str2.length(), str3.length(), 17);
        textView.setText(spannableStringBuilder);
    }
}
