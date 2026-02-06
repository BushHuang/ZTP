package com.xuehai.launcher.common.config;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.text.Regex;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/common/config/LaunchActivityPolicy;", "", "()V", "Patterns", "", "Lkotlin/text/Regex;", "isCalleeSecure", "", "packageName", "", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LaunchActivityPolicy {
    public static final LaunchActivityPolicy INSTANCE = new LaunchActivityPolicy();
    private static final Set<Regex> Patterns = SetsKt.setOf((Object[]) new Regex[]{new Regex("com\\.xh\\..+"), new Regex("com\\.xuehai\\..+"), new Regex("com\\.fen\\..+")});

    private LaunchActivityPolicy() {
    }

    public final boolean isCalleeSecure(String packageName) {
        if (packageName == null) {
            return false;
        }
        Set<Regex> set = Patterns;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            if (((Regex) it.next()).matches(packageName)) {
                return true;
            }
        }
        return false;
    }
}
