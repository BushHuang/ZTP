package com.xuehai.launcher.library.network.traffic;

import android.content.pm.ApplicationInfo;
import android.net.TrafficStats;
import com.xuehai.launcher.common.base.XhApplication;
import com.zaze.utils.AppUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

class AnalyzeTrafficCompatVL extends AnalyzeTrafficCompat {
    AnalyzeTrafficCompatVL() {
    }

    @Override
    protected List<NetTrafficStats> getNewestNetworkTraffic() {
        ArrayList arrayList = new ArrayList();
        List<ApplicationInfo> installedApplications = AppUtil.getInstalledApplications(XhApplication.getInstance(), 0);
        HashSet hashSet = new HashSet();
        Iterator<ApplicationInfo> it = installedApplications.iterator();
        while (it.hasNext()) {
            int i = it.next().uid;
            if (!hashSet.contains(Integer.valueOf(i))) {
                hashSet.add(Integer.valueOf(i));
                long uidRxBytes = TrafficStats.getUidRxBytes(i);
                long uidTxBytes = TrafficStats.getUidTxBytes(i);
                if (uidRxBytes > 0 || uidTxBytes > 0) {
                    NetTrafficStats netTrafficStats = new NetTrafficStats();
                    netTrafficStats.setUid(i);
                    netTrafficStats.setRxBytes(uidRxBytes);
                    netTrafficStats.setTxBytes(uidTxBytes);
                    arrayList.add(netTrafficStats);
                }
            }
        }
        return arrayList;
    }
}
