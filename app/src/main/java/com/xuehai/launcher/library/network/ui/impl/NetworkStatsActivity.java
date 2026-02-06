package com.xuehai.launcher.library.network.ui.impl;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.common.base.BaseActivity;
import com.xuehai.launcher.common.widget.refresh.PullToRefreshView;
import com.xuehai.launcher.library.network.adapter.NetworkStatsAdapter;
import com.xuehai.launcher.library.network.presenter.impl.NetworkStatsPresenter;
import com.xuehai.launcher.library.network.traffic.NetTrafficStats;
import com.xuehai.launcher.library.network.ui.INetworkStatsView;
import java.util.Collection;

public class NetworkStatsActivity extends BaseActivity<INetworkStatsView, NetworkStatsPresenter> implements INetworkStatsView {
    private NetworkStatsAdapter adapter;
    private RecyclerView networkStatsRecycler;
    private PullToRefreshView networkStatsRefreshLayout;

    @Override
    public int getLayoutResId() {
        return R.layout.activity_network_stats;
    }

    @Override
    public NetworkStatsPresenter initPresenter() {
        return new NetworkStatsPresenter();
    }

    @Override
    public void initView() {
        this.networkStatsRecycler = (RecyclerView) findViewById(R.id.network_stats_recycler);
        PullToRefreshView pullToRefreshView = (PullToRefreshView) findViewById(R.id.network_stats_refresh_layout);
        this.networkStatsRefreshLayout = pullToRefreshView;
        pullToRefreshView.setOnRefreshListener(new PullToRefreshView.OnRefreshListener() {
            @Override
            public void onRefresh() {
                ((NetworkStatsPresenter) NetworkStatsActivity.this.presenter).onRefresh();
            }
        });
        this.networkStatsRefreshLayout.post(new Runnable() {
            @Override
            public void run() {
                NetworkStatsActivity.this.networkStatsRefreshLayout.setRefreshing(true);
                ((NetworkStatsPresenter) NetworkStatsActivity.this.presenter).onRefresh();
            }
        });
        getMHeadWidget().setBackListener();
    }

    @Override
    public void onRefreshCompleted() {
        this.networkStatsRefreshLayout.setRefreshing(false);
    }

    @Override
    public void showNetworkStats(Collection<NetTrafficStats> collection) {
        NetworkStatsAdapter networkStatsAdapter = this.adapter;
        if (networkStatsAdapter != null) {
            networkStatsAdapter.setDataList(collection);
            return;
        }
        this.adapter = new NetworkStatsAdapter(this, collection);
        this.networkStatsRecycler.setLayoutManager(new LinearLayoutManager(this));
        this.networkStatsRecycler.setAdapter(this.adapter);
    }
}
