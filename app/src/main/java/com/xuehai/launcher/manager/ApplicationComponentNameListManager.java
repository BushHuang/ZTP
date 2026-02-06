package com.xuehai.launcher.manager;

import android.content.ComponentName;
import android.os.Build;
import android.text.TextUtils;
import com.xh.xhcore.common.http.archi.MD5Util;
import com.xuehai.launcher.common.constants.anno.FirewallType;
import com.xuehai.launcher.common.data.entity.FirewallRoster;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.ApplicationPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.KeepConfigComponentNameList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH\u0002J4\u0010\u0017\u001a\u00020\u00182\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH\u0002J2\u0010\u001a\u001a\u00020\u00182\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH\u0002J\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fJ\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001dJ\u0016\u0010\u001e\u001a\u00020\u00182\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001dJ\u001e\u0010 \u001a\u00020\u00182\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fJ\u001e\u0010\"\u001a\u00020\u00182\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fJ\u000e\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000RH\u0010\r\u001a4\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\u000ej\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000f0\nj\b\u0012\u0004\u0012\u00020\u000f`\f`\u00108BX\u0082\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/xuehai/launcher/manager/ApplicationComponentNameListManager;", "", "()V", "applicationPolicy", "Lcom/xuehai/launcher/common/sdk/proxy/ApplicationPolicyProxy;", "getApplicationPolicy", "()Lcom/xuehai/launcher/common/sdk/proxy/ApplicationPolicyProxy;", "applicationPolicy$delegate", "Lkotlin/Lazy;", "blackComponentNameList", "Ljava/util/HashSet;", "Landroid/content/ComponentName;", "Lkotlin/collections/HashSet;", "huaWeiHemAppCompMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getHuaWeiHemAppCompMap", "()Ljava/util/HashMap;", "whiteComponentNameList", "addComponentName", "pkgName", "classUrl", "addComponentNameToList", "", "list", "deleteComponentNameByList", "getAllConfigComponentNameList", "getMdmForbiddenComponentNames", "", "saveComponentNameToKeepData", "Lcom/xuehai/launcher/common/data/entity/FirewallRoster;", "setCustomConfigBlackComponentNameList", "blackList", "setCustomConfigWhiteComponentNameList", "whiteList", "setHuaweiHemSystemComponentState", "enable", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ApplicationComponentNameListManager {
    public static final ApplicationComponentNameListManager INSTANCE = new ApplicationComponentNameListManager();
    private static final HashMap<String, HashSet<String>> huaWeiHemAppCompMap = new HashMap<>();

    private static final Lazy applicationPolicy = LazyKt.lazy(new Function0<ApplicationPolicyProxy>() {
        @Override
        public final ApplicationPolicyProxy invoke() {
            return PolicyManager.getApplicationPolicyProxy();
        }
    });
    private static final HashSet<ComponentName> blackComponentNameList = new HashSet<>();
    private static final HashSet<ComponentName> whiteComponentNameList = new HashSet<>();

    private ApplicationComponentNameListManager() {
    }

    private final ComponentName addComponentName(String pkgName, String classUrl) {
        String str = pkgName;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        String str2 = classUrl;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return null;
        }
        return new ComponentName(pkgName, classUrl);
    }

    private final void addComponentNameToList(HashSet<ComponentName> list, String pkgName, String classUrl) {
        ComponentName componentNameAddComponentName = addComponentName(pkgName, classUrl);
        if (componentNameAddComponentName != null) {
            list.add(componentNameAddComponentName);
        }
    }

    private final void deleteComponentNameByList(HashSet<ComponentName> list, final String pkgName, final String classUrl) {
        if (Build.VERSION.SDK_INT >= 24) {
            list.removeIf(new Predicate() {
                @Override
                public final boolean test(Object obj) {
                    return ApplicationComponentNameListManager.m1040deleteComponentNameByList$lambda11(pkgName, classUrl, (ComponentName) obj);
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

    private static final boolean m1040deleteComponentNameByList$lambda11(String str, String str2, ComponentName componentName) {
        Intrinsics.checkNotNullParameter(str, "$pkgName");
        Intrinsics.checkNotNullParameter(componentName, "it");
        return TextUtils.equals(componentName.getPackageName(), str) && TextUtils.equals(componentName.getClassName(), str2);
    }

    private final ApplicationPolicyProxy getApplicationPolicy() {
        return (ApplicationPolicyProxy) applicationPolicy.getValue();
    }

    private final HashMap<String, HashSet<String>> getHuaWeiHemAppCompMap() {
        if (huaWeiHemAppCompMap.isEmpty()) {
            HashMap<String, HashSet<String>> map = huaWeiHemAppCompMap;
            HashSet<String> hashSet = new HashSet<>();
            hashSet.add("com.huawei.hms.fwksdk.stub.HmsSettingActivity.Alias");
            hashSet.add("com.huawei.hms.runtimekit.stub.HMSKitStandardC3NEStubActivity1");
            hashSet.add("com.huawei.hms.runtimekit.stub.HMSKitStandardC1NENRStubActivity1");
            hashSet.add("com.huawei.hms.core.oobe.UpdateSettingActivity");
            hashSet.add("com.huawei.hms.runtimekit.stub.HMSKitStandardC1NEStubActivity1");
            map.put("com.huawei.hwid", hashSet);
            HashSet<String> hashSet2 = new HashSet<>();
            hashSet2.add("com.android.settings.HWSettings");
            hashSet2.add("com.android.settings.deviceinfo.UsbConnModeChooserActivity");
            hashSet2.add("com.android.settings.Settings$SoundSettingsActivity");
            hashSet2.add("com.android.settings.Settings$DevelopmentSettingsActivity");
            hashSet2.add("com.android.settings.applications.InstalledAppDetails");
            hashSet2.add("com.android.settings.Settings$ManageApplicationsActivity");
            hashSet2.add("com.android.settings.ManageApplications");
            hashSet2.add("com.android.settings.bluetooth.DevicePickerActivity");
            map.put("com.android.settings", hashSet2);
            HashSet<String> hashSet3 = new HashSet<>();
            hashSet3.add("com.huawei.android.hwouc.ui.activities.HwSettingsActivity");
            hashSet3.add("com.huawei.hwouc.mvp.activity.UpdateHelperActivity");
            map.put("com.huawei.android.hwouc", hashSet3);
            HashSet<String> hashSet4 = new HashSet<>();
            hashSet4.add("com.huawei.keyguard.magazine.settings.MagazineUnlockPicMgrActivity");
            hashSet4.add("com.huawei.keyguard.magazine.settings.MagazineExtraServiceActivity");
            hashSet4.add("com.huawei.keyguard.magazine.settings.AboutMagazineActivity");
            hashSet4.add("com.huawei.phoneservice.feedback.ui.ProblemSuggestActivity");
            map.put("com.huawei.magazine", hashSet4);
        }
        return huaWeiHemAppCompMap;
    }

    public final HashSet<ComponentName> getAllConfigComponentNameList() {
        HashSet<ComponentName> hashSet = new HashSet<>();
        hashSet.addAll(getMdmForbiddenComponentNames());
        for (FirewallRoster firewallRoster : ModelFactory.getFirewallModel().getAppInterfaceLevelFirewallRoster()) {
            if (firewallRoster.getFirewallType() == FirewallType.AppInterfaceLevel.INSTANCE.getType()) {
                INSTANCE.addComponentNameToList(hashSet, firewallRoster.getPackageName(), firewallRoster.getClassUrl());
            }
        }
        HashSet<ComponentName> componentNameList = KeepConfigComponentNameList.INSTANCE.getComponentNameList();
        if (componentNameList != null) {
            hashSet.addAll(componentNameList);
        }
        return hashSet;
    }

    public final List<ComponentName> getMdmForbiddenComponentNames() {
        return DeviceSupportCompat.INSTANCE.getDeviceConfiguration().getForbiddenComponentNames();
    }

    public final void saveComponentNameToKeepData(List<? extends FirewallRoster> list) {
        ArrayList<FirewallRoster> arrayList;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (((FirewallRoster) obj).getFirewallType() == FirewallType.AppInterfaceLevel.INSTANCE.getType()) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        long userId = SessionData.getUserId();
        long currentUserId = KeepConfigComponentNameList.INSTANCE.getCurrentUserId();
        HashSet<ComponentName> componentNameList = KeepConfigComponentNameList.INSTANCE.getComponentNameList();
        if (currentUserId != 0 && currentUserId != userId) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (arrayList != null) {
                for (FirewallRoster firewallRoster : arrayList) {
                    ComponentName componentNameAddComponentName = INSTANCE.addComponentName(firewallRoster.getPackageName(), firewallRoster.getClassUrl());
                    if (componentNameAddComponentName != null) {
                        String strEncode = MD5Util.encode(componentNameAddComponentName.flattenToString());
                        Intrinsics.checkNotNullExpressionValue(strEncode, "key");
                        linkedHashMap.put(strEncode, componentNameAddComponentName);
                    }
                }
            }
            HashSet<ComponentName> hashSet = componentNameList;
            if (!(hashSet == null || hashSet.isEmpty())) {
                HashSet hashSet2 = new HashSet();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ApplicationComponentNameListManager applicationComponentNameListManager = this;
                    Iterator<ComponentName> it = componentNameList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "localComponentNames.iterator()");
                    while (it.hasNext()) {
                        ComponentName next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
                        ComponentName componentName = next;
                        if (!linkedHashMap.containsKey(MD5Util.encode(componentName.flattenToString()))) {
                            hashSet2.add(componentName);
                            it.remove();
                        }
                    }
                    Result.m1512constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m1512constructorimpl(ResultKt.createFailure(th));
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    PolicyManager.getApplicationPolicyProxy().setApplicationComponentState((ComponentName) it2.next(), true);
                }
            }
        }
        HashSet<ComponentName> hashSet3 = new HashSet<>();
        if (componentNameList != null) {
            hashSet3.addAll(componentNameList);
        }
        if (arrayList != null) {
            for (FirewallRoster firewallRoster2 : arrayList) {
                INSTANCE.addComponentNameToList(hashSet3, firewallRoster2.getPackageName(), firewallRoster2.getClassUrl());
            }
        }
        KeepConfigComponentNameList.INSTANCE.saveCurrentUserId(userId);
        KeepConfigComponentNameList.INSTANCE.saveComponentNameList(hashSet3);
    }

    public final void setCustomConfigBlackComponentNameList(HashSet<ComponentName> blackList) {
        Intrinsics.checkNotNullParameter(blackList, "blackList");
        MyLog.printList("[Lc]::Firewall", "禁用应用界面级系统界面规则：(" + blackList.size() + ')', blackList);
        blackComponentNameList.clear();
        for (ComponentName componentName : blackList) {
            blackComponentNameList.add(componentName);
            INSTANCE.getApplicationPolicy().setApplicationComponentState(componentName, false);
        }
    }

    public final void setCustomConfigWhiteComponentNameList(HashSet<ComponentName> whiteList) {
        Intrinsics.checkNotNullParameter(whiteList, "whiteList");
        MyLog.printList("[Lc]::Firewall", "启用，不禁用应用界面级系统界面规则：(" + whiteList.size() + ')', whiteList);
        whiteComponentNameList.clear();
        for (ComponentName componentName : whiteList) {
            whiteComponentNameList.add(componentName);
            INSTANCE.getApplicationPolicy().setApplicationComponentState(componentName, true);
        }
    }

    public final void setHuaweiHemSystemComponentState(boolean enable) {
        if (DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
            for (Map.Entry<String, HashSet<String>> entry : getHuaWeiHemAppCompMap().entrySet()) {
                String key = entry.getKey();
                Iterator<T> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    INSTANCE.getApplicationPolicy().setApplicationComponentState(new ComponentName(key, (String) it.next()), enable);
                }
            }
        }
    }
}
