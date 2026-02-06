package com.xuehai.launcher.mdm.status;

import android.content.Context;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.model.MdmModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.sdk.proxy.RestrictionPolicyProxy;
import com.xuehai.launcher.compat.crack.MultiUserChecker;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.utils.SafeCheckUtils;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.entity.DeviceStatus;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/mdm/status/DeviceControlManager;", "", "()V", "isReporting", "", "checkDeviceControlStatus", "", "context", "Landroid/content/Context;", "report", "deviceStatusList", "", "Lcom/xuehai/launcher/data/entity/DeviceStatus$Item;", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DeviceControlManager {
    public static final DeviceControlManager INSTANCE = new DeviceControlManager();
    private static boolean isReporting;

    private DeviceControlManager() {
    }

    private final void report(final List<DeviceStatus.Item> deviceStatusList) {
        if (isReporting) {
            MyLog.i("[Lc]::MDM", "设备管控状态正在上报中...");
            return;
        }
        if (!SessionData.isLogin()) {
            MyLog.i("[Lc]::MDM", "当前未登录暂不上报...");
            return;
        }
        MyLog.i("[Lc]::MDM", "设备管控状态正在上报中...");
        isReporting = true;
        final MdmModel mdmModel = ModelFactory.getMdmModel();
        mdmModel.uploadDeviceStatus(deviceStatusList).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return DeviceControlManager.m1049report$lambda5(mdmModel, deviceStatusList, (Boolean) obj);
            }
        }).doFinally(new Action() {
            @Override
            public final void run() {
                DeviceControlManager.isReporting = false;
            }
        }).subscribe(new MyObserver(null, 1, null));
    }

    private static final Unit m1049report$lambda5(MdmModel mdmModel, List list, Boolean bool) {
        Intrinsics.checkNotNullParameter(mdmModel, "$mdmModel");
        Intrinsics.checkNotNullParameter(list, "$deviceStatusList");
        Intrinsics.checkNotNullParameter(bool, "it");
        if (bool.booleanValue()) {
            mdmModel.saveDeviceStatus(list);
        }
        MyLog.i("[Lc]::MDM", "设备管控状态上报完成: " + bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void checkDeviceControlStatus(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ClientConfig.INSTANCE.isTeacherClient()) {
            MyLog.i("[Lc]::MDM", "当前为教师端，不必检测...");
            return;
        }
        AppShortcut appShortcut = ApplicationManager.getAppShortcut(ClientConfig.INSTANCE.getMdmPackageName());
        Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(ClientConfig.getMdmPackageName())");
        MyLog.i("[Lc]::MDM", "当前mdm版本: " + appShortcut.getVersionName() + '(' + appShortcut.getVersionCode() + ')');
        if (appShortcut.getVersionCode() < ClientConfig.INSTANCE.getMdmSupportCheckStatusVersion()) {
            return;
        }
        if (!PolicyManager.INSTANCE.isMdmServiceAlive() && !PolicyManager.INSTANCE.testBinderLink()) {
            MyLog.i("[Lc]::MDM", "当前mdm未连接，暂时跳过检测！");
            return;
        }
        if (!PolicyManager.getDeviceManagerPolicyProxy().isAdminActivated()) {
            MyLog.i("[Lc]::MDM", "当前mdm未激活");
            return;
        }
        ArrayList<DeviceStatus.Item> arrayList = new ArrayList();
        RestrictionPolicyProxy restrictionPolicyProxy = PolicyManager.getRestrictionPolicyProxy();
        arrayList.add(new DeviceStatus.Item("CONTROL_FIRMWARE_UPDATE", restrictionPolicyProxy.isFirmwareRecoveryAllowed()));
        arrayList.add(new DeviceStatus.Item("CONTROL_RESTORE_FACTORY", restrictionPolicyProxy.isFactoryResetAllowed()));
        arrayList.add(new DeviceStatus.Item("CONTROL_USB_DEBUG", restrictionPolicyProxy.isUsbDebuggingEnabled()));
        arrayList.add(new DeviceStatus.Item("CONTROL_USB_MTP", restrictionPolicyProxy.isMTPAvailable()));
        arrayList.add(new DeviceStatus.Item("CONTROL_EXTERNAL_SDCARD_ENABLED", restrictionPolicyProxy.isExternalStorageEnable()));
        arrayList.add(new DeviceStatus.Item("CONTROL_MULTI_USER_ALLOWED", restrictionPolicyProxy.multipleUsersAllowed()));
        MultiUserChecker multiUserChecker = new MultiUserChecker(context);
        multiUserChecker.detectMainUser();
        multiUserChecker.detectMultiUser();
        arrayList.add(new DeviceStatus.Item("CONTROL_MULTI_USER_EXIST", multiUserChecker.getResult().isError()));
        arrayList.add(new DeviceStatus.Item("CONTROL_KEYGUARD_SECURE", SafeCheckUtils.INSTANCE.isKeyguardSecure()));
        List<Pair<String, String>> safeDir = SafeCheckUtils.INSTANCE.getSafeDir();
        boolean z = false;
        arrayList.add(new DeviceStatus.Item("CONTROL_SAFE_DIR", !(safeDir == null || safeDir.isEmpty())));
        List<DeviceStatus.Item> listLoadHistoryDeviceStatus = ModelFactory.getMdmModel().loadHistoryDeviceStatus();
        if (listLoadHistoryDeviceStatus.isEmpty()) {
            report(arrayList);
            return;
        }
        HashMap map = new HashMap();
        for (DeviceStatus.Item item : listLoadHistoryDeviceStatus) {
            map.put(item.getKey(), Integer.valueOf(item.getStatus()));
        }
        for (DeviceStatus.Item item2 : arrayList) {
            int status = item2.getStatus();
            Integer num = (Integer) map.get(item2.getKey());
            if (num == null || status != num.intValue()) {
                z = true;
                break;
            }
        }
        if (z) {
            report(arrayList);
        } else {
            MyLog.i("[Lc]::MDM", "当前状态和之前上报成功的状态相同，不必重新上报");
        }
    }
}
