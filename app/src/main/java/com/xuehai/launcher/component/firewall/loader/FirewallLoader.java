package com.xuehai.launcher.component.firewall.loader;

import android.content.ComponentName;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.constants.Network;
import com.xuehai.launcher.common.constants.anno.FirewallType;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.FirewallRoster;
import com.xuehai.launcher.common.data.entity.FirewallRule;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.firewall.loader.client.StudentLoader;
import com.xuehai.launcher.component.firewall.loader.client.TeacherLoader;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.regular.RegularProcessor;
import com.xuehai.launcher.data.util.regular.UrlRegular;
import com.xuehai.launcher.mdm.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\u0006\u001a\u00020\u00072\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J2\u0010\u000f\u001a\u00020\u00072\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011J\u001e\u0010\u0012\u001a\u00020\u00072\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\r0\tj\b\u0012\u0004\u0012\u00020\r`\u000bJf\u0010\u0014\u001a\u00020\u00072\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\r0\tj\b\u0012\u0004\u0012\u00020\r`\u000b2\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\r0\tj\b\u0012\u0004\u0012\u00020\r`\u000b2\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/component/firewall/loader/FirewallLoader;", "", "()V", "clientTypeLoader", "Lcom/xuehai/launcher/component/firewall/loader/BaseLoader;", "deviceLoader", "addComponentNameToList", "", "list", "Ljava/util/HashSet;", "Landroid/content/ComponentName;", "Lkotlin/collections/HashSet;", "pkgName", "", "classUrl", "deleteComponentNameByList", "getFixFirewallWhiteRosterPkg", "", "loadDomainRules", "domainRules", "loadFirewallRoster", "whiteSet", "blackSet", "blackComponentNameList", "whiteComponentNameList", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FirewallLoader {
    public static final FirewallLoader INSTANCE = new FirewallLoader();
    private static final BaseLoader clientTypeLoader;
    private static final BaseLoader deviceLoader;

    static {
        clientTypeLoader = SessionData.isStudentLauncher() ? new StudentLoader() : new TeacherLoader();
        deviceLoader = DeviceSupportCompat.INSTANCE.isSDKSupport() ? DeviceSupportCompat.INSTANCE.isSamSungSupportDevice() ? new SamsungLoader() : DeviceSupportCompat.INSTANCE.isSamSungV3SupportDevice() ? new SamsungV3Loader() : DeviceSupportCompat.INSTANCE.isLenovoSupportDevice() ? new LenovoLoader() : DeviceSupportCompat.INSTANCE.isHuaWeiSupportDevice() ? new HuaWeiLoader() : DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice() ? new HuaWeiHemLoader() : new DefaultLoader() : new DefaultLoader();
    }

    private FirewallLoader() {
    }

    private final void addComponentNameToList(HashSet<ComponentName> list, String pkgName, String classUrl) {
        String str = pkgName;
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        String str2 = classUrl;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        list.add(new ComponentName(pkgName, classUrl));
    }

    private final void deleteComponentNameByList(HashSet<ComponentName> list, final String pkgName, final String classUrl) {
        if (Build.VERSION.SDK_INT >= 24) {
            list.removeIf(new Predicate() {
                @Override
                public final boolean test(Object obj) {
                    return FirewallLoader.m577deleteComponentNameByList$lambda0(pkgName, classUrl, (ComponentName) obj);
                }
            });
            return;
        }
        Iterator<ComponentName> it = list.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "list.iterator()");
        while (it.hasNext()) {
            ComponentName next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
            ComponentName componentName = next;
            if (TextUtils.equals(componentName.getPackageName(), pkgName) && TextUtils.equals(componentName.getClassName(), classUrl)) {
                it.remove();
            }
        }
    }

    private static final boolean m577deleteComponentNameByList$lambda0(String str, String str2, ComponentName componentName) {
        Intrinsics.checkNotNullParameter(str, "$pkgName");
        Intrinsics.checkNotNullParameter(componentName, "it");
        return TextUtils.equals(componentName.getPackageName(), str) && TextUtils.equals(componentName.getClassName(), str2);
    }

    public final Set<String> getFixFirewallWhiteRosterPkg() throws Resources.NotFoundException {
        HashSet hashSet = new HashSet();
        hashSet.add(BaseApplication.INSTANCE.getInstance().getPackageName());
        String[] stringArray = BaseApplication.INSTANCE.getInstance().getResources().getStringArray(R.array.xuehai_keep_app);
        Intrinsics.checkNotNullExpressionValue(stringArray, "BaseApplication.getInsta…(R.array.xuehai_keep_app)");
        CollectionsKt.addAll(hashSet, stringArray);
        hashSet.add("com.samsung.klmsagent");
        hashSet.add("com.sec.esdk.elm");
        hashSet.add("com.android.settings");
        hashSet.add("com.adups.fota");
        hashSet.add("com.huawei.android.hwouc");
        hashSet.add("com.huawei.behaviorauth");
        return hashSet;
    }

    public final void loadDomainRules(HashSet<String> domainRules) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(domainRules, "domainRules");
        String[] stringArray = BaseApplication.INSTANCE.getInstance().getResources().getStringArray(R.array.app_firewall_domains);
        Intrinsics.checkNotNullExpressionValue(stringArray, "BaseApplication.getInsta…ray.app_firewall_domains)");
        CollectionsKt.addAll(domainRules, stringArray);
        for (FirewallRule firewallRule : ModelFactory.getFirewallModel().getFirewallRules()) {
            if (!firewallRule.isDelete()) {
                String url = firewallRule.getUrl();
                Intrinsics.checkNotNullExpressionValue(url, "firewallRule.url");
                String string = StringsKt.trim((CharSequence) url).toString();
                if (firewallRule.isEnable() && !RegularProcessor.matchIp(string).isMatched()) {
                    UrlRegular urlRegularMatchUrl = RegularProcessor.matchUrl(string);
                    if (urlRegularMatchUrl.isMatched()) {
                        domainRules.add(urlRegularMatchUrl.getDomain());
                    }
                }
            }
        }
        clientTypeLoader.loadDomainRules(domainRules);
        deviceLoader.loadDomainRules(domainRules);
    }

    public final void loadFirewallRoster(HashSet<String> whiteSet, HashSet<String> blackSet, HashSet<ComponentName> blackComponentNameList, HashSet<ComponentName> whiteComponentNameList) {
        Intrinsics.checkNotNullParameter(whiteSet, "whiteSet");
        Intrinsics.checkNotNullParameter(blackSet, "blackSet");
        Intrinsics.checkNotNullParameter(blackComponentNameList, "blackComponentNameList");
        Intrinsics.checkNotNullParameter(whiteComponentNameList, "whiteComponentNameList");
        MyLog.i("[Lc]::Firewall", "添加防火墙白名单 - 应用列表中需要安装的应用");
        Iterator<AppInfo> it = ModelFactory.getAppModel().getUserNeedInstallAppList().iterator();
        while (it.hasNext()) {
            whiteSet.add(it.next().getPackageName());
        }
        MyLog.i("[Lc]::Firewall", "针对不同客户端类型对防火墙黑白名单进行特殊处理");
        clientTypeLoader.loadCustomFirewall(whiteSet, blackSet);
        MyLog.i("[Lc]::Firewall", "针对不同设备类型对防火墙黑白名单进行特殊处理");
        deviceLoader.loadCustomFirewall(whiteSet, blackSet);
        MyLog.i("[Lc]::Firewall", "添加防火墙白名单 >> 固定防火墙白名单-优先级最高");
        whiteSet.addAll(getFixFirewallWhiteRosterPkg());
        MyLog.i("[Lc]::Firewall", "去除应用防火墙黑名单中的白名单列表");
        blackSet.removeAll(whiteSet);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(ModelFactory.getFirewallModel().getAllFirewallRoster());
        MyLog.i("[Lc]::Firewall", "加载配置的应用防火墙名单");
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            FirewallRoster firewallRoster = (FirewallRoster) it2.next();
            String packageName = firewallRoster.getPackageName();
            int firewallType = firewallRoster.getFirewallType();
            if (firewallType == FirewallType.AppLevel.INSTANCE.getType()) {
                if (firewallRoster.getStatus() == 0) {
                    blackSet.remove(packageName);
                    whiteSet.add(packageName);
                } else if (firewallRoster.getNetwork() == Network.FORBIDDEN.ordinal()) {
                    whiteSet.remove(packageName);
                    blackSet.add(packageName);
                } else {
                    blackSet.remove(packageName);
                    whiteSet.add(packageName);
                }
            } else if (firewallType == FirewallType.AppInterfaceLevel.INSTANCE.getType()) {
                String classUrl = firewallRoster.getClassUrl();
                if (firewallRoster.getStatus() == 0) {
                    Intrinsics.checkNotNullExpressionValue(packageName, "pkgName");
                    deleteComponentNameByList(blackComponentNameList, packageName, classUrl);
                    addComponentNameToList(whiteComponentNameList, packageName, classUrl);
                } else if (firewallRoster.getNetwork() == Network.FORBIDDEN.ordinal()) {
                    Intrinsics.checkNotNullExpressionValue(packageName, "pkgName");
                    deleteComponentNameByList(whiteComponentNameList, packageName, classUrl);
                    addComponentNameToList(blackComponentNameList, packageName, classUrl);
                } else {
                    Intrinsics.checkNotNullExpressionValue(packageName, "pkgName");
                    deleteComponentNameByList(blackComponentNameList, packageName, classUrl);
                    addComponentNameToList(whiteComponentNameList, packageName, classUrl);
                }
            } else if (firewallRoster.getStatus() == 0) {
                blackSet.remove(packageName);
                whiteSet.add(packageName);
            } else if (firewallRoster.getNetwork() == Network.FORBIDDEN.ordinal()) {
                whiteSet.remove(packageName);
                blackSet.add(packageName);
            } else {
                blackSet.remove(packageName);
                whiteSet.add(packageName);
            }
        }
    }
}
