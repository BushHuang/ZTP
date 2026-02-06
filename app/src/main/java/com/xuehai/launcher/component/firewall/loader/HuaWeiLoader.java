package com.xuehai.launcher.component.firewall.loader;

import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\u00020\u00042\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bH\u0016J \u0010\n\u001a\u00020\u00042\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bH\u0016¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/component/firewall/loader/HuaWeiLoader;", "Lcom/xuehai/launcher/component/firewall/loader/BaseLoader;", "()V", "loadCustomFirewall", "", "whiteSet", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "blackSet", "loadDomainRules", "domainRules", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class HuaWeiLoader implements BaseLoader {
    @Override
    public void loadCustomFirewall(HashSet<String> whiteSet, HashSet<String> blackSet) {
        Intrinsics.checkNotNullParameter(whiteSet, "whiteSet");
        Intrinsics.checkNotNullParameter(blackSet, "blackSet");
        blackSet.add("com.baidu.input_huawei");
    }

    @Override
    public void loadDomainRules(HashSet<String> domainRules) {
        Intrinsics.checkNotNullParameter(domainRules, "domainRules");
        domainRules.clear();
    }
}
