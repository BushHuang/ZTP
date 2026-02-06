package com.xuehai.launcher.library.network.traffic;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.BuryUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.zaze.utils.AnalyzeUtil;
import com.zaze.utils.ZStringUtil;
import com.zaze.utils.config.ConfigHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;

public class AnalyzeTrafficCompat extends AnalyzeUtil {
    private static final Object LOCK_OBJ = new Object();
    private static final long bootTime = System.currentTimeMillis() - SystemClock.elapsedRealtime();
    private static AnalyzeTrafficCompat compat;
    private boolean isRunning = false;

    protected AnalyzeTrafficCompat() {
    }

    private boolean analyzeNetworkTraffic() {
        boolean z;
        synchronized (LOCK_OBJ) {
            MyLog.i("[Lc]::Debug", "------ >>> 开始分析并记录流量使用情况");
            z = false;
            if (!isBootTimeFormat(TrafficConfig.getLatelyBootTime())) {
                MyLog.i("[Lc]::Debug", "------ >>> 开机时间发生变更, 进行归档");
                z = true;
                archiveNetworkTraffic();
            }
            List<NetTrafficStats> latelyTrafficList = TrafficConfig.getLatelyTrafficList();
            HashMap map = new HashMap();
            if (latelyTrafficList != null && !latelyTrafficList.isEmpty()) {
                for (NetTrafficStats netTrafficStats : latelyTrafficList) {
                    map.put(Integer.valueOf(netTrafficStats.getUid()), netTrafficStats);
                }
            }
            List<NetTrafficStats> newestNetworkTraffic = getNewestNetworkTraffic();
            if (newestNetworkTraffic != null) {
                ArrayList arrayList = new ArrayList();
                for (NetTrafficStats netTrafficStats2 : newestNetworkTraffic) {
                    netTrafficStats2.setBootTime(bootTime);
                    NetTrafficStats netTrafficStatsMerge = NetTrafficStats.merge(netTrafficStats2, (NetTrafficStats) map.get(Integer.valueOf(netTrafficStats2.getUid())));
                    if (netTrafficStatsMerge != null) {
                        arrayList.add(netTrafficStatsMerge);
                    }
                }
                TrafficConfig.saveLatelyTrafficList(arrayList);
                TrafficConfig.saveLatelyBootTime(bootTime);
            }
        }
        return z;
    }

    private Collection<NetTrafficStats> archiveNetworkTraffic() {
        Collection<NetTrafficStats> collectionValues;
        synchronized (LOCK_OBJ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            List<NetTrafficStats> dayTrafficList = TrafficConfig.getDayTrafficList(jCurrentTimeMillis);
            HashMap map = new HashMap();
            if (dayTrafficList != null) {
                for (NetTrafficStats netTrafficStats : dayTrafficList) {
                    if (!TextUtils.isEmpty(netTrafficStats.getPackageName())) {
                        map.put(netTrafficStats.getPackageName(), netTrafficStats);
                    }
                }
            }
            List<NetTrafficStats> latelyTrafficList = TrafficConfig.getLatelyTrafficList();
            ArrayList arrayList = new ArrayList();
            if (latelyTrafficList != null) {
                for (NetTrafficStats netTrafficStats2 : latelyTrafficList) {
                    String packageName = netTrafficStats2.getPackageName();
                    AppShortcut appShortcut = ApplicationManager.getAppShortcut(packageName);
                    if (!TextUtils.isEmpty(packageName) && appShortcut.isInstalled()) {
                        NetTrafficStats netTrafficStats3 = map.containsKey(packageName) ? (NetTrafficStats) map.get(packageName) : null;
                        if (netTrafficStats3 == null) {
                            netTrafficStats3 = new NetTrafficStats();
                            netTrafficStats3.setPackageName(packageName);
                            netTrafficStats3.setUid(appShortcut.getUid());
                        }
                        netTrafficStats3.setRxBytes(netTrafficStats3.getRxBytes() + netTrafficStats2.getDiffRxBytes());
                        netTrafficStats3.setTxBytes(netTrafficStats3.getTxBytes() + netTrafficStats2.getDiffTxBytes());
                        map.put(packageName, netTrafficStats3);
                        if (isBootTimeFormat(netTrafficStats2.getBootTime())) {
                            arrayList.add(netTrafficStats2);
                        }
                    }
                }
            }
            TrafficConfig.saveLatelyTrafficList(arrayList);
            TrafficConfig.saveDayTrafficList(jCurrentTimeMillis, map.values());
            dumpToBury();
            collectionValues = map.values();
        }
        return collectionValues;
    }

    private void dumpToBury() throws JSONException {
        long j;
        long j2;
        long jLongValue;
        File[] dayConfigs = TrafficConfig.getDayConfigs();
        if (dayConfigs == null || dayConfigs.length <= 0) {
            return;
        }
        for (File file : dayConfigs) {
            if (TrafficConfig.isNeedSaveBury(file)) {
                List<NetTrafficStats> trafficList = TrafficConfig.getTrafficList(file);
                if (trafficList != null) {
                    long rxBytes = 0;
                    long txBytes = 0;
                    for (NetTrafficStats netTrafficStats : trafficList) {
                        rxBytes += netTrafficStats.getRxBytes();
                        txBytes += netTrafficStats.getTxBytes();
                    }
                    j = rxBytes;
                    j2 = txBytes;
                } else {
                    j = 0;
                    j2 = 0;
                }
                MyLog.i("[Lc]::Debug", ZStringUtil.format("------ >>> 保存平板日流量统计数据（%s/%s)", Long.valueOf(j), Long.valueOf(j2)));
                try {
                    jLongValue = Long.valueOf(ConfigHelper.newInstance(file.getAbsoluteFile()).getProperty("create_time")).longValue();
                } catch (Exception unused) {
                    jLongValue = 0;
                }
                if (jLongValue > 0) {
                    BuryUtil.saveTrafficBury(jLongValue, j, j2);
                }
                file.delete();
            }
        }
    }

    public static AnalyzeTrafficCompat getInstance() {
        if (compat == null) {
            compat = new AnalyzeTrafficCompatSdk();
        }
        return compat;
    }

    private boolean isBootTimeFormat(long j) {
        return Math.abs(bootTime - j) < 100;
    }

    public Collection<NetTrafficStats> getDayNetworkTraffic() {
        if (this.isRunning) {
            MyLog.i("[Lc]::Debug", "------ >>> 正在合并归档流量统计数据, 直接返回当前已统计数据");
            return TrafficConfig.getDayTrafficList(System.currentTimeMillis());
        }
        this.isRunning = true;
        analyzeNetworkTraffic();
        Collection<NetTrafficStats> collectionArchiveNetworkTraffic = archiveNetworkTraffic();
        this.isRunning = false;
        return collectionArchiveNetworkTraffic;
    }

    protected List<NetTrafficStats> getNewestNetworkTraffic() {
        return null;
    }
}
