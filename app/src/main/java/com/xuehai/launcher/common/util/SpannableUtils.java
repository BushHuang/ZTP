package com.xuehai.launcher.common.util;

import android.text.SpannableStringBuilder;
import com.xuehai.launcher.common.widget.TextSpan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/common/util/SpannableUtils;", "", "()V", "formatSpannable", "Landroid/text/SpannableStringBuilder;", "preText", "", "suffixText", "formatText", "formatTextSize", "", "formatTextColor", "", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SpannableUtils {
    public static final SpannableUtils INSTANCE = new SpannableUtils();

    private SpannableUtils() {
    }

    public final SpannableStringBuilder formatSpannable(String preText, String suffixText, String formatText, float formatTextSize, int formatTextColor) {
        Intrinsics.checkNotNullParameter(preText, "preText");
        Intrinsics.checkNotNullParameter(suffixText, "suffixText");
        Intrinsics.checkNotNullParameter(formatText, "formatText");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) preText);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) formatText);
        spannableStringBuilder.setSpan(new TextSpan(formatTextSize, formatTextColor), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) suffixText);
        return spannableStringBuilder;
    }
}
