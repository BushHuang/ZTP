package com.xuehai.launcher.library.network.traffic;

import android.content.Context;
import com.zaze.utils.FileUtil;
import com.zaze.utils.ZStringUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Deprecated
class AnalyzeTrafficCompatVN extends AnalyzeTrafficCompat {
    public AnalyzeTrafficCompatVN(Context context) {
    }

    @Override
    protected List<NetTrafficStats> getNewestNetworkTraffic() {
        File file = new File("/proc/uid_stat");
        ArrayList arrayList = new ArrayList();
        if (file.exists()) {
            HashSet hashSet = new HashSet();
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles.length > 0) {
                for (File file2 : fileArrListFiles) {
                    int i = ZStringUtil.parseInt(file2.getName());
                    if (!hashSet.contains(Integer.valueOf(i))) {
                        hashSet.add(Integer.valueOf(i));
                        NetTrafficStats netTrafficStats = new NetTrafficStats();
                        netTrafficStats.setUid(i);
                        netTrafficStats.setRxBytes(Long.valueOf(FileUtil.readFromFile(file2.getAbsolutePath() + "/tcp_rcv").toString()).longValue());
                        netTrafficStats.setTxBytes(Long.valueOf(FileUtil.readFromFile(file2.getAbsolutePath() + "/tcp_snd").toString()).longValue());
                        arrayList.add(netTrafficStats);
                    }
                }
            }
        }
        return arrayList;
    }
}
