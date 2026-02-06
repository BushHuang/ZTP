package com.xuehai.launcher.component.firewall;

import android.content.ComponentName;
import com.xuehai.launcher.common.data.entity.FirewallConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0003j\b\u0012\u0004\u0012\u00020\f`\u0005\u0012\u0018\b\u0002\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0003j\b\u0012\u0004\u0012\u00020\f`\u0005¢\u0006\u0002\u0010\u000eJ\u0019\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\u0019\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u0019\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\u0019\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0003j\b\u0012\u0004\u0012\u00020\f`\u0005HÆ\u0003J\u0019\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0003j\b\u0012\u0004\u0012\u00020\f`\u0005HÆ\u0003J\u009b\u0001\u0010\u001d\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0003j\b\u0012\u0004\u0012\u00020\f`\u00052\u0018\b\u0002\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0003j\b\u0012\u0004\u0012\u00020\f`\u0005HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0004HÖ\u0001R!\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0003j\b\u0012\u0004\u0012\u00020\f`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R!\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R!\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0003j\b\u0012\u0004\u0012\u00020\f`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006$"}, d2 = {"Lcom/xuehai/launcher/component/firewall/FirewallData;", "", "whiteSet", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "blackSet", "firewallConfigList", "", "Lcom/xuehai/launcher/common/data/entity/FirewallConfig;", "domainRules", "blackComponentNameList", "Landroid/content/ComponentName;", "whiteComponentNameList", "(Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/List;Ljava/util/HashSet;Ljava/util/HashSet;Ljava/util/HashSet;)V", "getBlackComponentNameList", "()Ljava/util/HashSet;", "getBlackSet", "getDomainRules", "getFirewallConfigList", "()Ljava/util/List;", "getWhiteComponentNameList", "getWhiteSet", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FirewallData {
    private final HashSet<ComponentName> blackComponentNameList;
    private final HashSet<String> blackSet;
    private final HashSet<String> domainRules;
    private final List<FirewallConfig> firewallConfigList;
    private final HashSet<ComponentName> whiteComponentNameList;
    private final HashSet<String> whiteSet;

    public FirewallData() {
        this(null, null, null, null, null, null, 63, null);
    }

    public FirewallData(HashSet<String> hashSet, HashSet<String> hashSet2, List<FirewallConfig> list, HashSet<String> hashSet3, HashSet<ComponentName> hashSet4, HashSet<ComponentName> hashSet5) {
        Intrinsics.checkNotNullParameter(hashSet, "whiteSet");
        Intrinsics.checkNotNullParameter(hashSet2, "blackSet");
        Intrinsics.checkNotNullParameter(list, "firewallConfigList");
        Intrinsics.checkNotNullParameter(hashSet3, "domainRules");
        Intrinsics.checkNotNullParameter(hashSet4, "blackComponentNameList");
        Intrinsics.checkNotNullParameter(hashSet5, "whiteComponentNameList");
        this.whiteSet = hashSet;
        this.blackSet = hashSet2;
        this.firewallConfigList = list;
        this.domainRules = hashSet3;
        this.blackComponentNameList = hashSet4;
        this.whiteComponentNameList = hashSet5;
    }

    public FirewallData(HashSet hashSet, HashSet hashSet2, ArrayList arrayList, HashSet hashSet3, HashSet hashSet4, HashSet hashSet5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new HashSet() : hashSet, (i & 2) != 0 ? new HashSet() : hashSet2, (i & 4) != 0 ? new ArrayList() : arrayList, (i & 8) != 0 ? new HashSet() : hashSet3, (i & 16) != 0 ? new HashSet() : hashSet4, (i & 32) != 0 ? new HashSet() : hashSet5);
    }

    public static FirewallData copy$default(FirewallData firewallData, HashSet hashSet, HashSet hashSet2, List list, HashSet hashSet3, HashSet hashSet4, HashSet hashSet5, int i, Object obj) {
        if ((i & 1) != 0) {
            hashSet = firewallData.whiteSet;
        }
        if ((i & 2) != 0) {
            hashSet2 = firewallData.blackSet;
        }
        HashSet hashSet6 = hashSet2;
        if ((i & 4) != 0) {
            list = firewallData.firewallConfigList;
        }
        List list2 = list;
        if ((i & 8) != 0) {
            hashSet3 = firewallData.domainRules;
        }
        HashSet hashSet7 = hashSet3;
        if ((i & 16) != 0) {
            hashSet4 = firewallData.blackComponentNameList;
        }
        HashSet hashSet8 = hashSet4;
        if ((i & 32) != 0) {
            hashSet5 = firewallData.whiteComponentNameList;
        }
        return firewallData.copy(hashSet, hashSet6, list2, hashSet7, hashSet8, hashSet5);
    }

    public final HashSet<String> component1() {
        return this.whiteSet;
    }

    public final HashSet<String> component2() {
        return this.blackSet;
    }

    public final List<FirewallConfig> component3() {
        return this.firewallConfigList;
    }

    public final HashSet<String> component4() {
        return this.domainRules;
    }

    public final HashSet<ComponentName> component5() {
        return this.blackComponentNameList;
    }

    public final HashSet<ComponentName> component6() {
        return this.whiteComponentNameList;
    }

    public final FirewallData copy(HashSet<String> whiteSet, HashSet<String> blackSet, List<FirewallConfig> firewallConfigList, HashSet<String> domainRules, HashSet<ComponentName> blackComponentNameList, HashSet<ComponentName> whiteComponentNameList) {
        Intrinsics.checkNotNullParameter(whiteSet, "whiteSet");
        Intrinsics.checkNotNullParameter(blackSet, "blackSet");
        Intrinsics.checkNotNullParameter(firewallConfigList, "firewallConfigList");
        Intrinsics.checkNotNullParameter(domainRules, "domainRules");
        Intrinsics.checkNotNullParameter(blackComponentNameList, "blackComponentNameList");
        Intrinsics.checkNotNullParameter(whiteComponentNameList, "whiteComponentNameList");
        return new FirewallData(whiteSet, blackSet, firewallConfigList, domainRules, blackComponentNameList, whiteComponentNameList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirewallData)) {
            return false;
        }
        FirewallData firewallData = (FirewallData) other;
        return Intrinsics.areEqual(this.whiteSet, firewallData.whiteSet) && Intrinsics.areEqual(this.blackSet, firewallData.blackSet) && Intrinsics.areEqual(this.firewallConfigList, firewallData.firewallConfigList) && Intrinsics.areEqual(this.domainRules, firewallData.domainRules) && Intrinsics.areEqual(this.blackComponentNameList, firewallData.blackComponentNameList) && Intrinsics.areEqual(this.whiteComponentNameList, firewallData.whiteComponentNameList);
    }

    public final HashSet<ComponentName> getBlackComponentNameList() {
        return this.blackComponentNameList;
    }

    public final HashSet<String> getBlackSet() {
        return this.blackSet;
    }

    public final HashSet<String> getDomainRules() {
        return this.domainRules;
    }

    public final List<FirewallConfig> getFirewallConfigList() {
        return this.firewallConfigList;
    }

    public final HashSet<ComponentName> getWhiteComponentNameList() {
        return this.whiteComponentNameList;
    }

    public final HashSet<String> getWhiteSet() {
        return this.whiteSet;
    }

    public int hashCode() {
        return (((((((((this.whiteSet.hashCode() * 31) + this.blackSet.hashCode()) * 31) + this.firewallConfigList.hashCode()) * 31) + this.domainRules.hashCode()) * 31) + this.blackComponentNameList.hashCode()) * 31) + this.whiteComponentNameList.hashCode();
    }

    public String toString() {
        return "FirewallData(whiteSet=" + this.whiteSet + ", blackSet=" + this.blackSet + ", firewallConfigList=" + this.firewallConfigList + ", domainRules=" + this.domainRules + ", blackComponentNameList=" + this.blackComponentNameList + ", whiteComponentNameList=" + this.whiteComponentNameList + ')';
    }
}
