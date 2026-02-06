package com.xuehai.launcher.component.firewall.loader.client;

import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.firewall.loader.BaseLoader;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/component/firewall/loader/client/StudentLoader;", "Lcom/xuehai/launcher/component/firewall/loader/BaseLoader;", "()V", "loadCustomFirewall", "", "whiteSet", "Ljava/util/HashSet;", "", "blackSet", "loadDomainRules", "domainRules", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentLoader implements BaseLoader {
    @Override
    public void loadCustomFirewall(HashSet<String> whiteSet, HashSet<String> blackSet) {
        Intrinsics.checkNotNullParameter(whiteSet, "whiteSet");
        Intrinsics.checkNotNullParameter(blackSet, "blackSet");
        MyLog.i("[Lc]::Firewall", "添加学生端防火墙特殊规则。");
        MyLog.i("[Lc]::Firewall", "添加防火墙黑名单: 系统应用之外的所有应用都加入黑名单");
        Collection<AppShortcut> collectionValues = ApplicationManager.getInstalledApps().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((AppShortcut) obj).isSystemApp()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Boolean.valueOf(blackSet.add(((AppShortcut) it.next()).getPackageName())));
        }
    }

    @Override
    public void loadDomainRules(HashSet<String> domainRules) {
        Intrinsics.checkNotNullParameter(domainRules, "domainRules");
    }
}
