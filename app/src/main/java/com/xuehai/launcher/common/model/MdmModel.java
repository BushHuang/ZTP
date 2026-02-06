package com.xuehai.launcher.common.model;

import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.data.entity.DeviceStatus;
import com.xuehai.system.mdm.TrafficInfo;
import io.reactivex.Observable;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&J\u001e\u0010\u000e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0010j\b\u0012\u0004\u0012\u00020\u0005`\u00110\u000fH&J\u0018\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0010j\b\u0012\u0004\u0012\u00020\u0005`\u0011H&J\b\u0010\u0013\u001a\u00020\u0005H&J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0015\u001a\u00020\u0005H&J\b\u0010\u0016\u001a\u00020\tH&J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\fH&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0005H&J,\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fH&J4\u0010%\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010&\u001a\u00020!H&J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u000fH&J\b\u0010)\u001a\u00020\tH&J\b\u0010*\u001a\u00020\tH&J\u0016\u0010+\u001a\u00020\t2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H&J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0003H&J\u0010\u0010/\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0003H&J\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H&J\b\u00102\u001a\u00020\u0003H&¨\u00063"}, d2 = {"Lcom/xuehai/launcher/common/model/MdmModel;", "", "checkBrushCode", "", "key", "", "code", "expectLocal", "disableRecentSettingApps", "", "dumpAppUsageEventsSnapshot", "startTimeMills", "", "endTimeMillis", "getAppBlackList", "Lio/reactivex/Observable;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "getFixAppWhiteList", "getImei", "getSecretKeyLocalSpecial", "getSimSerialNumber", "initMdmRules", "loadHistoryDeviceStatus", "", "Lcom/xuehai/launcher/data/entity/DeviceStatus$Item;", "matchVersionCode", "versionCode", "matchVersionName", "versionName", "queryTrafficDetailBySummary", "Lcom/xuehai/system/mdm/TrafficInfo;", "networkType", "", "subscriberId", "beginTime", "endTime", "queryTrafficDetailByUid", "uid", "reqSecretKeyLocalSpecial", "Lcom/xuehai/launcher/common/http/LResponse;", "runConfigurableMdmRules", "runUserMdmRules", "saveDeviceStatus", "list", "setMobileDataState", "enable", "setWifiState", "uploadDeviceStatus", "deviceStatusList", "wipeRecentTasks", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface MdmModel {
    boolean checkBrushCode(String key, String code, boolean expectLocal);

    void disableRecentSettingApps();

    void dumpAppUsageEventsSnapshot(long startTimeMills, long endTimeMillis);

    Observable<HashSet<String>> getAppBlackList();

    HashSet<String> getFixAppWhiteList();

    String getImei();

    String getSecretKeyLocalSpecial();

    String getSimSerialNumber();

    void initMdmRules();

    List<DeviceStatus.Item> loadHistoryDeviceStatus();

    boolean matchVersionCode(long versionCode);

    boolean matchVersionName(String versionName);

    TrafficInfo queryTrafficDetailBySummary(int networkType, String subscriberId, long beginTime, long endTime);

    TrafficInfo queryTrafficDetailByUid(int networkType, String subscriberId, long beginTime, long endTime, int uid);

    Observable<LResponse> reqSecretKeyLocalSpecial();

    void runConfigurableMdmRules();

    void runUserMdmRules();

    void saveDeviceStatus(List<DeviceStatus.Item> list);

    boolean setMobileDataState(boolean enable);

    boolean setWifiState(boolean enable);

    Observable<Boolean> uploadDeviceStatus(List<DeviceStatus.Item> deviceStatusList);

    boolean wipeRecentTasks();
}
