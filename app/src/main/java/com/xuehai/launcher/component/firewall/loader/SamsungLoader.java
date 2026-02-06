package com.xuehai.launcher.component.firewall.loader;

import android.os.Build;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/component/firewall/loader/SamsungLoader;", "Lcom/xuehai/launcher/component/firewall/loader/BaseLoader;", "()V", "loadCustomFirewall", "", "whiteSet", "Ljava/util/HashSet;", "", "blackSet", "loadDomainRules", "domainRules", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SamsungLoader implements BaseLoader {
    @Override
    public void loadCustomFirewall(HashSet<String> whiteSet, HashSet<String> blackSet) {
        Intrinsics.checkNotNullParameter(whiteSet, "whiteSet");
        Intrinsics.checkNotNullParameter(blackSet, "blackSet");
        blackSet.removeAll(whiteSet);
        Set<String> systemAppPackageNames = ApplicationManager.getSystemAppPackageNames();
        Intrinsics.checkNotNullExpressionValue(systemAppPackageNames, "getSystemAppPackageNames()");
        whiteSet.removeAll(systemAppPackageNames);
    }

    @Override
    public void loadDomainRules(HashSet<String> domainRules) {
        Intrinsics.checkNotNullParameter(domainRules, "domainRules");
        if (Build.VERSION.SDK_INT <= 21) {
            domainRules.clear();
        }
    }
}
