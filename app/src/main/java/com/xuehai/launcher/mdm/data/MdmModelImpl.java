package com.xuehai.launcher.mdm.data;

import android.content.res.Resources;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.model.MdmModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.SystemSDK;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.entity.DeviceStatus;
import com.xuehai.launcher.data.util.PasswordEncryptor;
import com.xuehai.launcher.data.util.StringEncryptUtils;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.mdm.R;
import com.xuehai.system.mdm.TrafficInfo;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u001e\u0010\u0015\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0\u0017j\b\u0012\u0004\u0012\u00020\f`\u00180\u0016H\u0016J\u0018\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0017j\b\u0012\u0004\u0012\u00020\f`\u0018H\u0016J\b\u0010\u001a\u001a\u00020\fH\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u001c\u001a\u00020\fH\u0016J\b\u0010\u001d\u001a\u00020\u0010H\u0016J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016J\u0010\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u0013H\u0016J\u0010\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\fH\u0016J,\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\f2\u0006\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u0013H\u0016J4\u0010,\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\f2\u0006\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u00132\u0006\u0010-\u001a\u00020(H\u0016J\u000e\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u0016H\u0016J\b\u00100\u001a\u00020\u0010H\u0016J\b\u00101\u001a\u00020\u0010H\u0016J\u0016\u00102\u001a\u00020\u00102\f\u00103\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016J\u0010\u00104\u001a\u00020\n2\u0006\u00105\u001a\u00020\nH\u0016J\u0010\u00106\u001a\u00020\n2\u0006\u00105\u001a\u00020\nH\u0016J\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020\n0\u00162\f\u00108\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016J\b\u00109\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/xuehai/launcher/mdm/data/MdmModelImpl;", "Lcom/xuehai/launcher/common/model/MdmModel;", "()V", "appListLoader", "Lcom/xuehai/launcher/mdm/data/DeviceAppListLoader;", "mdmLocalDataSource", "Lcom/xuehai/launcher/mdm/data/MdmLocalDataSource;", "mdmRemoteDataSource", "Lcom/xuehai/launcher/mdm/data/MdmRemoteDataSource;", "checkBrushCode", "", "key", "", "code", "expectLocal", "disableRecentSettingApps", "", "dumpAppUsageEventsSnapshot", "startTimeMills", "", "endTimeMillis", "getAppBlackList", "Lio/reactivex/Observable;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "getFixAppWhiteList", "getImei", "getSecretKeyLocalSpecial", "getSimSerialNumber", "initMdmRules", "loadHistoryDeviceStatus", "", "Lcom/xuehai/launcher/data/entity/DeviceStatus$Item;", "matchVersionCode", "versionCode", "matchVersionName", "versionName", "queryTrafficDetailBySummary", "Lcom/xuehai/system/mdm/TrafficInfo;", "networkType", "", "subscriberId", "beginTime", "endTime", "queryTrafficDetailByUid", "uid", "reqSecretKeyLocalSpecial", "Lcom/xuehai/launcher/common/http/LResponse;", "runConfigurableMdmRules", "runUserMdmRules", "saveDeviceStatus", "list", "setMobileDataState", "enable", "setWifiState", "uploadDeviceStatus", "deviceStatusList", "wipeRecentTasks", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MdmModelImpl implements MdmModel {
    private final MdmRemoteDataSource mdmRemoteDataSource = new MdmRemoteDataSource();
    private final MdmLocalDataSource mdmLocalDataSource = new MdmLocalDataSource();
    private final DeviceAppListLoader appListLoader = new DeviceAppListLoader();

    private static final LResponse m1046reqSecretKeyLocalSpecial$lambda4(MdmModelImpl mdmModelImpl, LResponse lResponse) {
        Intrinsics.checkNotNullParameter(mdmModelImpl, "this$0");
        Intrinsics.checkNotNullParameter(lResponse, "it");
        if (lResponse.isSuccessful()) {
            String strOptString = new JSONObject(lResponse.getResponseBody()).optString("key");
            String str = strOptString;
            if (!(str == null || str.length() == 0)) {
                mdmModelImpl.mdmLocalDataSource.updateSecretKeyLocalSpecial(PasswordEncryptor.decrypt(strOptString));
            }
        }
        return lResponse;
    }

    private static final Boolean m1047uploadDeviceStatus$lambda3(LResponse lResponse) {
        Intrinsics.checkNotNullParameter(lResponse, "it");
        return Boolean.valueOf(lResponse.isSuccessful());
    }

    @Override
    public boolean checkBrushCode(String key, String code, boolean expectLocal) throws JSONException {
        Intrinsics.checkNotNullParameter(code, "code");
        if (code.length() == 0) {
            return false;
        }
        if (expectLocal && !SessionData.INSTANCE.getNetworkType().getIsAvailable()) {
            return PolicyManager.getDeviceManagerPolicyProxy().verifyDynamicCode(key, code, 0);
        }
        if ((StringsKt.startsWith$default(code, "*", false, 2, (Object) null) && StringsKt.endsWith$default(code, "*", false, 2, (Object) null)) || (StringsKt.startsWith$default(code, "#", false, 2, (Object) null) && StringsKt.endsWith$default(code, "#", false, 2, (Object) null)) || (StringsKt.startsWith$default(code, "@", false, 2, (Object) null) && StringsKt.endsWith$default(code, "@", false, 2, (Object) null))) {
            LResponse lResponseCheckBrushCode = this.mdmRemoteDataSource.checkBrushCode(code);
            if (lResponseCheckBrushCode.isSuccessful()) {
                try {
                    String strDecrypt = StringEncryptUtils.decrypt(new JSONObject(lResponseCheckBrushCode.getResponseBody()).optString("status"));
                    MyLog.i("[Lc]::", "checkBrushCode status: " + strDecrypt);
                    Intrinsics.checkNotNullExpressionValue(strDecrypt, "status");
                    return Integer.parseInt(strDecrypt) == 1;
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override
    public void disableRecentSettingApps() throws Resources.NotFoundException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashSet<String> fixAppWhiteList = ModelFactory.getMdmModel().getFixAppWhiteList();
        String[] stringArray = BaseApplication.INSTANCE.getInstance().getResources().getStringArray(R.array.app_white_list);
        Intrinsics.checkNotNullExpressionValue(stringArray, "BaseApplication.getInsta…y(R.array.app_white_list)");
        fixAppWhiteList.addAll(ArraysKt.toSet(stringArray));
        Iterator<T> it = ApplicationManager.getInstalledApps().values().iterator();
        while (it.hasNext()) {
            String packageName = ((AppShortcut) it.next()).getPackageName();
            if (fixAppWhiteList.contains(packageName)) {
                PolicyManager.getApplicationPolicyProxy().setEnableApplication(packageName);
            } else {
                PolicyManager.getApplicationPolicyProxy().setDisableApplication(packageName);
            }
        }
        MyLog.d("禁用应用消耗的时间", "时间=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "/1000");
    }

    @Override
    public void dumpAppUsageEventsSnapshot(long startTimeMills, long endTimeMillis) {
        PolicyManager.getApplicationPolicyProxy().dumpAppUsageEventsSnapshot(startTimeMills, endTimeMillis);
    }

    @Override
    public Observable<HashSet<String>> getAppBlackList() {
        Observable<HashSet<String>> appBlackListByRx = this.appListLoader.getAppBlackListByRx();
        Intrinsics.checkNotNullExpressionValue(appBlackListByRx, "appListLoader.appBlackListByRx");
        return appBlackListByRx;
    }

    @Override
    public HashSet<String> getFixAppWhiteList() {
        HashSet<String> fixAppWhiteList = this.appListLoader.getFixAppWhiteList();
        Intrinsics.checkNotNullExpressionValue(fixAppWhiteList, "appListLoader.fixAppWhiteList");
        return fixAppWhiteList;
    }

    @Override
    public String getImei() {
        return PolicyManager.getDevicePolicyProxy().getImei();
    }

    @Override
    public String getSecretKeyLocalSpecial() {
        return this.mdmLocalDataSource.getSecretKeyLocalSpecial();
    }

    @Override
    public String getSimSerialNumber() {
        return PolicyManager.getDevicePolicyProxy().getSimSerialNumber();
    }

    @Override
    public void initMdmRules() {
        SystemSDK.getInstance().initPermission();
    }

    @Override
    public List<DeviceStatus.Item> loadHistoryDeviceStatus() {
        HashSet hashSet = new HashSet();
        hashSet.add("CONTROL_FIRMWARE_UPDATE");
        hashSet.add("CONTROL_RESTORE_FACTORY");
        hashSet.add("CONTROL_USB_DEBUG");
        hashSet.add("CONTROL_USB_MTP");
        hashSet.add("CONTROL_EXTERNAL_SDCARD_ENABLED");
        hashSet.add("CONTROL_MULTI_USER_EXIST");
        hashSet.add("CONTROL_MULTI_USER_ALLOWED");
        hashSet.add("CONTROL_KEYGUARD_SECURE");
        hashSet.add("CONTROL_SAFE_DIR");
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            DeviceStatus.Item deviceStatus = this.mdmLocalDataSource.getDeviceStatus((String) it.next());
            if (deviceStatus != null) {
                arrayList.add(deviceStatus);
            }
        }
        return arrayList;
    }

    @Override
    public boolean matchVersionCode(long versionCode) {
        return versionCode > ((long) ClientConfig.INSTANCE.getAppVersionCode());
    }

    @Override
    public boolean matchVersionName(String versionName) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        return DeviceSupportCompat.INSTANCE.getDeviceConfiguration().isVersionNameValid(versionName);
    }

    @Override
    public TrafficInfo queryTrafficDetailBySummary(int networkType, String subscriberId, long beginTime, long endTime) {
        return PolicyManager.getApplicationPolicyProxy().queryTrafficDetailBySummary(networkType, subscriberId, beginTime, endTime);
    }

    @Override
    public TrafficInfo queryTrafficDetailByUid(int networkType, String subscriberId, long beginTime, long endTime, int uid) {
        return PolicyManager.getApplicationPolicyProxy().queryTrafficDetailByUid(networkType, subscriberId, beginTime, endTime, uid);
    }

    @Override
    public Observable<LResponse> reqSecretKeyLocalSpecial() {
        String secretKeyLocalSpecial = getSecretKeyLocalSpecial();
        if (secretKeyLocalSpecial == null) {
            secretKeyLocalSpecial = "GYZWCYTCMMZGELJUMVRWGLJUMJRGILLBGJRTQLJVMVQTQNJXMRSTENJRHFRXITDY";
        }
        MdmRemoteDataSource mdmRemoteDataSource = this.mdmRemoteDataSource;
        String strEncrypt = PasswordEncryptor.encrypt(secretKeyLocalSpecial);
        Intrinsics.checkNotNullExpressionValue(strEncrypt, "encrypt(encrypt)");
        Observable map = mdmRemoteDataSource.getSecretKeyLocalSpecial(strEncrypt).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return MdmModelImpl.m1046reqSecretKeyLocalSpecial$lambda4(this.f$0, (LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "mdmRemoteDataSource.getS…         it\n            }");
        return map;
    }

    @Override
    public void runConfigurableMdmRules() {
        if (PolicyManager.INSTANCE.isMdmServiceAlive()) {
            SystemSDK.getInstance().updateConfigurablePermission();
        } else {
            MyLog.e("[Lc]::MDM", "runConfigurableMdmRules aborted, mdm service not in service");
        }
    }

    @Override
    public void runUserMdmRules() {
        if (PolicyManager.INSTANCE.isMdmServiceAlive()) {
            SystemSDK.getInstance().updateUserPermission();
        } else {
            MyLog.e("[Lc]::MDM", "runUserMdmRules aborted, mdm service not in service");
        }
    }

    @Override
    public void saveDeviceStatus(List<DeviceStatus.Item> list) throws Throwable {
        Intrinsics.checkNotNullParameter(list, "list");
        this.mdmLocalDataSource.saveDeviceStatus(list);
    }

    @Override
    public boolean setMobileDataState(boolean enable) {
        return PolicyManager.getApplicationPolicyProxy().setMobileDataState(enable);
    }

    @Override
    public boolean setWifiState(boolean enable) {
        return PolicyManager.getWifiPolicyProxy().setWiFiState(enable);
    }

    @Override
    public Observable<Boolean> uploadDeviceStatus(List<DeviceStatus.Item> deviceStatusList) {
        Intrinsics.checkNotNullParameter(deviceStatusList, "deviceStatusList");
        DeviceStatus.Report report = new DeviceStatus.Report();
        AppShortcut appShortcut = ApplicationManager.getAppShortcut(ClientConfig.INSTANCE.getMdmPackageName());
        Intrinsics.checkNotNullExpressionValue(appShortcut, "getAppShortcut(ClientConfig.getMdmPackageName())");
        report.setMdmVersion(appShortcut.getVersionName());
        report.setPlatformVersion(ClientConfig.INSTANCE.getAppVersion());
        report.setDeviceId(XhApplication.getInstance().getDeviceId());
        report.setUserId(SessionData.getUserId());
        report.getMonitorItems().addAll(deviceStatusList);
        Observable map = this.mdmRemoteDataSource.reportDeviceStatus(report).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return MdmModelImpl.m1047uploadDeviceStatus$lambda3((LResponse) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "mdmRemoteDataSource.repo….isSuccessful()\n        }");
        return map;
    }

    @Override
    public boolean wipeRecentTasks() {
        return PolicyManager.getRestrictionPolicyProxy().wipeRecentTasks();
    }
}
