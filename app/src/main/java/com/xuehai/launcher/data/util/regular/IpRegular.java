package com.xuehai.launcher.data.util.regular;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/data/util/regular/IpRegular;", "", "ip", "", "(Ljava/lang/String;)V", "matcher", "Ljava/util/regex/Matcher;", "getIpWithoutPort", "getPort", "", "isMatched", "", "Companion", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class IpRegular {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final Pattern IP_PATTER = Pattern.compile("([a-zA-Z]+?://)?([\\d]{1,3}\\.[\\d]{1,3}\\.[\\d]{1,3}\\.[\\d]{1,3})(:\\d+)?((?=(/)).*)?");
    private final Matcher matcher;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/xuehai/launcher/data/util/regular/IpRegular$Companion;", "", "()V", "IP_PATTER", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public IpRegular(String str) {
        Intrinsics.checkNotNullParameter(str, "ip");
        Matcher matcher = IP_PATTER.matcher(str);
        Intrinsics.checkNotNullExpressionValue(matcher, "IP_PATTER.matcher(ip)");
        this.matcher = matcher;
    }

    public final String getIpWithoutPort() {
        String strGroup;
        return (!this.matcher.matches() || this.matcher.groupCount() <= 2 || (strGroup = this.matcher.group(2)) == null) ? "" : strGroup;
    }

    public final int getPort() {
        if (!this.matcher.matches() || this.matcher.groupCount() <= 3) {
            return 80;
        }
        try {
            String strGroup = this.matcher.group(3);
            Intrinsics.checkNotNullExpressionValue(strGroup, "matcher.group(3)");
            return Integer.parseInt(StringsKt.replace$default(strGroup, ":", "", false, 4, (Object) null));
        } catch (Exception unused) {
            return 80;
        }
    }

    public final boolean isMatched() {
        if (this.matcher.matches() && this.matcher.groupCount() > 2) {
            String strGroup = this.matcher.group(2);
            if (!(strGroup == null || strGroup.length() == 0)) {
                return true;
            }
        }
        return false;
    }
}
