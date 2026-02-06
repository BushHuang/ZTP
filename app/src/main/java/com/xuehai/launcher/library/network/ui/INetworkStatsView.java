package com.xuehai.launcher.library.network.ui;

import com.xuehai.launcher.common.base.BaseView;
import com.xuehai.launcher.library.network.traffic.NetTrafficStats;
import java.util.Collection;

public interface INetworkStatsView extends BaseView {
    void onRefreshCompleted();

    void showNetworkStats(Collection<NetTrafficStats> collection);
}
