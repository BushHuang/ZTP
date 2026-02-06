package com.xh.response.libcommon.extension;

import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\r\n\u0002\b\u0006\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0003\u001a\u00020\u0004*\u0004\u0018\u00010\u0005\u001a\f\u0010\u0006\u001a\u00020\u0004*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0007\u001a\u00020\u0002*\u0004\u0018\u00010\u0002\u001a\f\u0010\b\u001a\u00020\u0002*\u0004\u0018\u00010\u0002\u001a\f\u0010\t\u001a\u00020\u0002*\u0004\u0018\u00010\u0002\u001a\f\u0010\n\u001a\u00020\u0002*\u0004\u0018\u00010\u0002¨\u0006\u000b"}, d2 = {"fromHtml", "Landroid/text/Spanned;", "", "isEmpty", "", "", "isUrl", "removeBlank", "removeWrap", "trimBlankLeaveOneBlank", "trimSpecial", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class StringExtendKt {
    public static final Spanned fromHtml(String str) {
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 24 ? Html.fromHtml(str, 0) : Html.fromHtml(str);
    }

    public static final boolean isEmpty(CharSequence charSequence) {
        return charSequence == null || StringsKt.isBlank(charSequence);
    }

    public static final boolean isUrl(String str) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            return false;
        }
        return Pattern.compile("^((https|http|ftp|rtsp|mms)?:\\/\\/)[^\\s]+").matcher(str2).matches();
    }

    public static final String removeBlank(String str) {
        Pattern patternCompile = Pattern.compile("\\s*|\t|\r|\n");
        if (str == null) {
            return "";
        }
        Matcher matcher = patternCompile.matcher(str);
        Intrinsics.checkNotNullExpressionValue(matcher, "pattern.matcher(this)");
        String strReplaceAll = matcher.replaceAll("");
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "m.replaceAll(\"\")");
        return strReplaceAll;
    }

    public static final String removeWrap(String str) {
        Pattern patternCompile = Pattern.compile("\t|\r|\n|\r\n");
        if (str == null) {
            return "";
        }
        Matcher matcher = patternCompile.matcher(str);
        Intrinsics.checkNotNullExpressionValue(matcher, "pattern.matcher(this)");
        String strReplaceAll = matcher.replaceAll("");
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "m.replaceAll(\"\")");
        return strReplaceAll;
    }

    public static final String trimBlankLeaveOneBlank(String str) {
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return "";
        }
        String string = StringsKt.trim((CharSequence) str2).toString();
        Pattern patternCompile = Pattern.compile("\\s+");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(\"\\\\s+\")");
        Matcher matcher = patternCompile.matcher(string);
        Intrinsics.checkNotNullExpressionValue(matcher, "pattern.matcher(text)");
        String strReplaceAll = matcher.replaceAll(" ");
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "matcher.replaceAll(\" \")");
        return strReplaceAll;
    }

    public static final String trimSpecial(String str) {
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return "";
        }
        String string = StringsKt.trim((CharSequence) str2).toString();
        Pattern patternCompile = Pattern.compile("￼");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(\"￼\")");
        Matcher matcher = patternCompile.matcher(string);
        Intrinsics.checkNotNullExpressionValue(matcher, "pattern.matcher(text)");
        String strReplaceAll = matcher.replaceAll(" ");
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "matcher.replaceAll(\" \")");
        return trimBlankLeaveOneBlank(strReplaceAll);
    }
}
