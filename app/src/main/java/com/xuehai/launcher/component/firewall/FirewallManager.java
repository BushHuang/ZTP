package com.xuehai.launcher.component.firewall;

import android.content.ComponentName;
import android.content.res.Resources;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.data.entity.FirewallConfig;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.ApplicationPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.FirewallPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.firewall.loader.FirewallLoader;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.DayUtils;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.regular.RegularProcessor;
import com.xuehai.launcher.data.util.regular.UrlRegular;
import com.xuehai.launcher.manager.ApplicationComponentNameListManager;
import com.xuehai.launcher.mdm.R;
import com.zaze.utils.ZStringUtil;
import com.zaze.utils.date.DateUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\u000e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eJh\u0010\u001f\u001a\u00020\u001a2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\f0\bj\b\u0012\u0004\u0012\u00020\f`\n2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\f0\bj\b\u0012\u0004\u0012\u00020\f`\n2\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002J\u0006\u0010$\u001a\u00020\u001aJ\b\u0010%\u001a\u00020\u001aH\u0002J\u0006\u0010&\u001a\u00020\u001aJ\b\u0010'\u001a\u00020(H\u0002J\u0006\u0010)\u001a\u00020\u001eJ\b\u0010*\u001a\u00020\u001aH\u0002J\u000e\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\f0\bj\b\u0012\u0004\u0012\u00020\f`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\f0\bj\b\u0012\u0004\u0012\u00020\f`\nX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u000fj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0010`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\f0\bj\b\u0012\u0004\u0012\u00020\f`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/xuehai/launcher/component/firewall/FirewallManager;", "", "()V", "LOCK", "Ljava/lang/Object;", "applicationPolicy", "Lcom/xuehai/launcher/common/sdk/proxy/ApplicationPolicyProxy;", "blackComponentNameList", "Ljava/util/HashSet;", "Landroid/content/ComponentName;", "Lkotlin/collections/HashSet;", "blackFirewallRoster", "", "domainRules", "dynamicFirewallMap", "Ljava/util/HashMap;", "Lcom/xuehai/launcher/common/data/entity/FirewallConfig;", "Lkotlin/collections/HashMap;", "firewallPolicy", "Lcom/xuehai/launcher/common/sdk/proxy/FirewallPolicyProxy;", "reExecuteRunnable", "Ljava/lang/Runnable;", "refreshDataRunnable", "whiteComponentNameList", "whiteFirewallRoster", "cleanAppRules", "", "cleanDomainRules", "dealFirewallData", "firewallData", "Lcom/xuehai/launcher/component/firewall/FirewallData;", "execute", "whiteSet", "blackSet", "blackComponentList", "whiteComponentList", "executeDomainFirewall", "executeDynamicAppFirewall", "executeFirewall", "hasPermission", "", "loadFirewallData", "openFirewall", "refreshDynamicAppFirewall", "delayTime", "", "whenAppChanged", "packageName", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FirewallManager {
    public static final FirewallManager INSTANCE = new FirewallManager();
    private static final Object LOCK = new Object();
    private static final FirewallPolicyProxy firewallPolicy = PolicyManager.getFirewallPolicyProxy();
    private static final ApplicationPolicyProxy applicationPolicy = PolicyManager.getApplicationPolicyProxy();
    private static final HashSet<String> whiteFirewallRoster = new HashSet<>();
    private static final HashSet<String> blackFirewallRoster = new HashSet<>();
    private static final HashMap<String, FirewallConfig> dynamicFirewallMap = new HashMap<>();
    private static final HashSet<String> domainRules = new HashSet<>();
    private static final HashSet<ComponentName> blackComponentNameList = new HashSet<>();
    private static final HashSet<ComponentName> whiteComponentNameList = new HashSet<>();
    private static final Runnable refreshDataRunnable = new Runnable() {
        @Override
        public final void run() {
            FirewallManager.m575refreshDataRunnable$lambda1();
        }
    };
    private static final Runnable reExecuteRunnable = new Runnable() {
        @Override
        public final void run() {
            FirewallManager.m573reExecuteRunnable$lambda3();
        }
    };

    private FirewallManager() {
    }

    private final void cleanAppRules() {
        firewallPolicy.cleanAppRules();
    }

    private final void cleanDomainRules() {
        firewallPolicy.cleanDomainRules();
    }

    private final void execute(HashSet<String> whiteSet, HashSet<String> blackSet, HashSet<ComponentName> blackComponentList, HashSet<ComponentName> whiteComponentList) {
        synchronized (LOCK) {
            if (INSTANCE.hasPermission()) {
                MyLog.i("[Lc]::Firewall", "执行应用防火墙之前进行最后的，风险控制处理");
                MyLog.i("[Lc]::Firewall", "无论外部规则如何, 最终都需要将 本地固定白名单 放入到 白名单列表中");
                blackSet.removeAll(FirewallLoader.INSTANCE.getFixFirewallWhiteRosterPkg());
                whiteSet.addAll(FirewallLoader.INSTANCE.getFixFirewallWhiteRosterPkg());
                MyLog.i("[Lc]::Firewall", "防火墙仅保留已安装的应用名单");
                Set<String> setKeySet = ApplicationManager.getInstalledApps().keySet();
                whiteSet.retainAll(setKeySet);
                blackSet.retainAll(setKeySet);
                if (!blackSet.contains("com.osp.app.signin")) {
                    blackSet.add("com.osp.app.signin");
                }
                MyLog.printList("[Lc]::Firewall", "防火墙白名单(" + whiteSet.size() + ')', whiteSet);
                MyLog.printList("[Lc]::Firewall", "防火墙黑名单(" + blackSet.size() + ')', blackSet);
                FirewallPolicyProxy firewallPolicyProxy = firewallPolicy;
                if (!blackSet.isEmpty()) {
                    firewallPolicyProxy.addDenyApps(CollectionsKt.toList(blackSet));
                }
                if (!whiteSet.isEmpty()) {
                    firewallPolicyProxy.addAllowApps(CollectionsKt.toList(whiteSet));
                }
                ApplicationComponentNameListManager.INSTANCE.setCustomConfigBlackComponentNameList(blackComponentList);
                ApplicationComponentNameListManager.INSTANCE.setCustomConfigWhiteComponentNameList(whiteComponentList);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final void executeDynamicAppFirewall() {
        Iterator it;
        int i;
        synchronized (LOCK) {
            if (INSTANCE.hasPermission()) {
                HashSet<String> hashSet = new HashSet<>(whiteFirewallRoster);
                HashSet<String> hashSet2 = new HashSet<>(blackFirewallRoster);
                HashMap map = new HashMap(dynamicFirewallMap);
                long jFloorToDayStart = -1;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!map.isEmpty()) {
                    MyLog.i("[Lc]::Firewall", "添加动态规则的应用防火墙数据 : " + map.size());
                    jFloorToDayStart = DayUtils.floorToDayStart(86400000 + jCurrentTimeMillis) - jCurrentTimeMillis;
                    int i2 = ZStringUtil.parseInt(DateUtil.timeMillisToString$default(jCurrentTimeMillis, "yyyyMMdd", null, 4, null));
                    int number = DateUtil.getWeek(jCurrentTimeMillis).getNumber();
                    long jFloorToDayStart2 = jCurrentTimeMillis - DayUtils.floorToDayStart(jCurrentTimeMillis);
                    Collection collectionValues = map.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "firewallMap.values");
                    Iterator it2 = collectionValues.iterator();
                    while (it2.hasNext()) {
                        FirewallConfig firewallConfig = (FirewallConfig) it2.next();
                        String packageName = firewallConfig.getPackageName();
                        List<Integer> chooseDays = firewallConfig.getChooseDays();
                        boolean z = false;
                        if (!(chooseDays != null && chooseDays.contains(Integer.valueOf(i2)))) {
                            List<Integer> daysOfWeek = firewallConfig.getDaysOfWeek();
                            if (daysOfWeek != null && daysOfWeek.contains(Integer.valueOf(number))) {
                                z = true;
                            }
                            if (!z && (firewallConfig.getRangeStart() > i2 || i2 > firewallConfig.getRangeEnd())) {
                                MyLog.i("[Lc]::Firewall", "管控的日期不在当天, 加入白名单 " + packageName);
                                hashSet2.remove(packageName);
                                hashSet.add(packageName);
                            }
                        } else if (firewallConfig.getPeriods() == null) {
                            MyLog.i("[Lc]::Firewall", "没有时段信息, 加入黑名单 " + packageName);
                            hashSet.remove(packageName);
                            hashSet2.add(packageName);
                        } else {
                            List<FirewallConfig.TimePeriod> periods = firewallConfig.getPeriods();
                            Intrinsics.checkNotNullExpressionValue(periods, "config.periods");
                            for (FirewallConfig.TimePeriod timePeriod : periods) {
                                if (timePeriod.getStart() >= jFloorToDayStart2 || timePeriod.getEnd() <= jFloorToDayStart2) {
                                    it = it2;
                                    i = i2;
                                    if (timePeriod.getStart() > jFloorToDayStart2) {
                                        jFloorToDayStart = Math.min(jFloorToDayStart, timePeriod.getStart() - jFloorToDayStart2);
                                    }
                                } else {
                                    it = it2;
                                    StringBuilder sb = new StringBuilder();
                                    i = i2;
                                    sb.append("当前时段需要管控,从白名单中移除,加入黑名单 ");
                                    sb.append(packageName);
                                    MyLog.i("[Lc]::Firewall", sb.toString());
                                    hashSet.remove(packageName);
                                    hashSet2.add(packageName);
                                    jFloorToDayStart = Math.min(jFloorToDayStart, timePeriod.getEnd() - jFloorToDayStart2);
                                }
                                it2 = it;
                                i2 = i;
                            }
                            MyLog.d("[Lc]::Firewall", "min delay " + packageName + " : " + jFloorToDayStart);
                            it2 = it2;
                            i2 = i2;
                        }
                    }
                } else {
                    MyLog.i("[Lc]::Firewall", "不存在动态规则的应用防火墙数据!!");
                }
                INSTANCE.execute(hashSet, hashSet2, new HashSet<>(blackComponentNameList), new HashSet<>(whiteComponentNameList));
                INSTANCE.openFirewall();
                if (jFloorToDayStart >= 0) {
                    INSTANCE.refreshDynamicAppFirewall(Math.max(jFloorToDayStart - (System.currentTimeMillis() - jCurrentTimeMillis), 30000L));
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final boolean hasPermission() {
        if (ClientConfig.INSTANCE.isTeacherClient() && DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
            MyLog.w("[Lc]::Firewall", "华为设备并且为教师端，关闭防火墙！");
            return false;
        }
        boolean zCheckPermission = Permission.checkPermission(8L);
        if (!zCheckPermission) {
            MyLog.w("[Lc]::Firewall", "没有防火墙权限时，关闭防火墙！");
            firewallPolicy.setIptablesOption(false);
        }
        return zCheckPermission;
    }

    private final void openFirewall() {
        if (hasPermission()) {
            firewallPolicy.setIptablesOption(true);
        }
    }

    private static final void m573reExecuteRunnable$lambda3() {
        ThreadPlugins.runInFirewallThread(new Runnable() {
            @Override
            public final void run() {
                FirewallManager.m574reExecuteRunnable$lambda3$lambda2();
            }
        });
    }

    private static final void m574reExecuteRunnable$lambda3$lambda2() {
        INSTANCE.cleanDomainRules();
        INSTANCE.cleanAppRules();
        INSTANCE.executeDynamicAppFirewall();
        INSTANCE.executeDomainFirewall();
    }

    private static final void m575refreshDataRunnable$lambda1() {
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                FirewallManager.m576refreshDataRunnable$lambda1$lambda0();
            }
        });
    }

    private static final void m576refreshDataRunnable$lambda1$lambda0() {
        FirewallManager firewallManager = INSTANCE;
        firewallManager.dealFirewallData(firewallManager.loadFirewallData());
    }

    public final void dealFirewallData(FirewallData firewallData) {
        Unit unit;
        Intrinsics.checkNotNullParameter(firewallData, "firewallData");
        synchronized (LOCK) {
            if (INSTANCE.hasPermission()) {
                MyLog.i("[Lc]::Firewall", "开始处理当天防火墙数据(时段随机细分和数据合并)。");
                HashMap map = new HashMap();
                List<FirewallConfig> firewallConfigList = firewallData.getFirewallConfigList();
                ArrayList<FirewallConfig> arrayList = new ArrayList();
                for (Object obj : firewallConfigList) {
                    FirewallConfig firewallConfig = (FirewallConfig) obj;
                    if (firewallConfig.isEnable() && firewallConfig.isToday()) {
                        arrayList.add(obj);
                    }
                }
                for (FirewallConfig firewallConfig2 : arrayList) {
                    firewallConfig2.setPeriods(FirewallConfig.TimePeriod.split(SessionData.getUserId(), firewallConfig2.getPeriods()));
                    FirewallConfig firewallConfig3 = (FirewallConfig) map.get(firewallConfig2.getPackageName());
                    if (firewallConfig3 != null) {
                        firewallConfig3.merge(firewallConfig2);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        String packageName = firewallConfig2.getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName, "config.packageName");
                        map.put(packageName, firewallConfig2);
                    }
                }
                whiteFirewallRoster.clear();
                blackFirewallRoster.clear();
                domainRules.clear();
                dynamicFirewallMap.clear();
                blackComponentNameList.clear();
                whiteComponentNameList.clear();
                MyLog.i("[Lc]::Firewall", "处理防火墙黑名单数据(旧)。");
                HashSet<String> whiteSet = firewallData.getWhiteSet();
                HashSet<String> blackSet = firewallData.getBlackSet();
                blackSet.removeAll(whiteSet);
                for (String str : blackSet) {
                    FirewallConfig firewallConfigObtain = FirewallConfig.obtain(str);
                    Intrinsics.checkNotNullExpressionValue(firewallConfigObtain, "obtain(it)");
                    map.put(str, firewallConfigObtain);
                }
                MyLog.i("[Lc]::Firewall", "刷新缓存中的应用防火墙白名单");
                whiteFirewallRoster.addAll(whiteSet);
                MyLog.i("[Lc]::Firewall", "刷新缓存中的域名防火墙");
                Iterator<T> it = firewallData.getDomainRules().iterator();
                while (it.hasNext()) {
                    UrlRegular urlRegularMatchUrl = RegularProcessor.matchUrl((String) it.next());
                    if (urlRegularMatchUrl.isMatched()) {
                        domainRules.add(urlRegularMatchUrl.getDomain());
                    }
                }
                MyLog.i("[Lc]::Firewall", "对防火墙规则进行分类并刷新缓存中的静态、动态防火墙规则。");
                Collection<FirewallConfig> collectionValues = map.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "usefulFirewallConfigMap.values");
                for (FirewallConfig firewallConfig4 : collectionValues) {
                    if (firewallConfig4.isWholeWeek() && firewallConfig4.getPeriods() == null) {
                        blackFirewallRoster.add(firewallConfig4.getPackageName());
                    } else {
                        HashMap<String, FirewallConfig> map2 = dynamicFirewallMap;
                        String packageName2 = firewallConfig4.getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName2, "config.packageName");
                        Intrinsics.checkNotNullExpressionValue(firewallConfig4, "config");
                        map2.put(packageName2, firewallConfig4);
                    }
                }
                long jFloorToDayStart = DayUtils.floorToDayStart(System.currentTimeMillis() + 86400000) - System.currentTimeMillis();
                MyLog.i("[Lc]::Firewall", "处理第二天数据 : 延迟" + jFloorToDayStart + "ms");
                TaskPlugins.postTask(refreshDataRunnable, jFloorToDayStart);
                MyLog.i("[Lc]::Firewall", "刷新缓存中的 应用界面级系统界面规则");
                blackComponentNameList.addAll(firewallData.getBlackComponentNameList());
                whiteComponentNameList.addAll(firewallData.getWhiteComponentNameList());
            }
        }
    }

    public final void executeDomainFirewall() {
        if (hasPermission()) {
            if (!SessionData.isStudentLauncher()) {
                MyLog.i("[Lc]::Firewall", "非学生端，不开启域名防火墙。");
                return;
            }
            if (ClientConfig.is2C()) {
                MyLog.i("[Lc]::Firewall", "toc客户端，不开启域名防火墙。");
                return;
            }
            synchronized (LOCK) {
                MyLog.i("[Lc]::Firewall", "添加域名防火墙。");
                if (!domainRules.isEmpty()) {
                    MyLog.printList("[Lc]::Firewall", "allowDomains", domainRules);
                    firewallPolicy.addDomainsRules(CollectionsKt.toList(domainRules));
                }
                HashSet hashSet = new HashSet();
                String[] stringArray = BaseApplication.INSTANCE.getInstance().getResources().getStringArray(R.array.app_firewall_domains_app);
                Intrinsics.checkNotNullExpressionValue(stringArray, "BaseApplication.getInsta…app_firewall_domains_app)");
                CollectionsKt.addAll(hashSet, stringArray);
                hashSet.addAll(ClientConfig.INSTANCE.getPlatformLevelApps());
                if (DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
                    firewallPolicy.addAllowApps(CollectionsKt.toList(hashSet));
                } else {
                    firewallPolicy.addAppDomainsRules(CollectionsKt.toList(hashSet), CollectionsKt.listOf("*"), CollectionsKt.listOf("www.google.com"));
                }
            }
        }
    }

    public final void executeFirewall() {
        cleanDomainRules();
        cleanAppRules();
        executeDomainFirewall();
        synchronized (LOCK) {
            INSTANCE.executeDynamicAppFirewall();
            Unit unit = Unit.INSTANCE;
        }
        openFirewall();
    }

    public final FirewallData loadFirewallData() throws Resources.NotFoundException {
        FirewallData firewallData = new FirewallData(null, null, null, null, null, null, 63, null);
        FirewallLoader.INSTANCE.loadFirewallRoster(firewallData.getWhiteSet(), firewallData.getBlackSet(), firewallData.getBlackComponentNameList(), firewallData.getWhiteComponentNameList());
        FirewallLoader.INSTANCE.loadDomainRules(firewallData.getDomainRules());
        firewallData.getFirewallConfigList().addAll(ModelFactory.getFirewallModel().getFirewallConfigs());
        return firewallData;
    }

    public final void refreshDynamicAppFirewall(long delayTime) {
        MyLog.i("[Lc]::Firewall", "刷新动态防火墙 : 延迟" + delayTime + "ms");
        TaskPlugins.postTask(reExecuteRunnable, delayTime);
    }

    public final void whenAppChanged(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        synchronized (LOCK) {
            if (!blackFirewallRoster.contains(packageName) && !whiteFirewallRoster.contains(packageName) && !dynamicFirewallMap.containsKey(packageName)) {
                MyLog.i("[Lc]::Firewall", "新增应用不在当前防火墙列表中 !!");
                if (SessionData.isStudentLauncher()) {
                    MyLog.i("[Lc]::Firewall", "学生端加入到黑名单中!!");
                    blackFirewallRoster.add(packageName);
                } else {
                    MyLog.i("[Lc]::Firewall", "教师端加入到白名单中!!");
                    whiteFirewallRoster.add(packageName);
                }
            }
            MyLog.i("[Lc]::Firewall", "有应用安装: 刷新防火墙!!");
            INSTANCE.refreshDynamicAppFirewall(0L);
            Unit unit = Unit.INSTANCE;
        }
    }
}
