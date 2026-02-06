package com.xuehai.launcher.data.util.regular;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0006\u0010\f\u001a\u00020\tR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/data/util/regular/UrlRegular;", "", "url", "", "(Ljava/lang/String;)V", "matcher", "Ljava/util/regex/Matcher;", "getDomain", "isEmpty", "", "str", "", "isMatched", "Companion", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UrlRegular {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final Pattern URL_PATTER = Pattern.compile("(http[s]?://)?([a-z0-9A-Z\\-.*]+)(:\\d+)?((?=(/)).*)?");
    private final Matcher matcher;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/xuehai/launcher/data/util/regular/UrlRegular$Companion;", "", "()V", "URL_PATTER", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public UrlRegular(String str) {
        Intrinsics.checkNotNullParameter(str, "url");
        Matcher matcher = URL_PATTER.matcher(str);
        Intrinsics.checkNotNullExpressionValue(matcher, "URL_PATTER.matcher(url)");
        this.matcher = matcher;
    }

    private final boolean isEmpty(CharSequence str) {
        if (str != null) {
            if (!(str.length() == 0)) {
                return false;
            }
        }
        return true;
    }

    public final String getDomain() {
        String strGroup;
        return (!this.matcher.matches() || this.matcher.groupCount() <= 2 || (strGroup = this.matcher.group(2)) == null) ? "" : strGroup;
    }

    public final boolean isMatched() {
        return this.matcher.matches() && this.matcher.groupCount() > 2 && !isEmpty(this.matcher.group(2));
    }
}
