package com.xuehai.launcher.library.network.traffic;

import android.content.Context;
import java.util.List;

class AnalyzeTrafficCompatVM extends AnalyzeTrafficCompat {
    public AnalyzeTrafficCompatVM(Context context) {
    }

    @Override
    protected List<NetTrafficStats> getNewestNetworkTraffic() {
        return null;
    }
}
