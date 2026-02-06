package com.xuehai.launcher.library.network.presenter.impl;

import com.xuehai.launcher.common.base.BasePresenter;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.library.network.presenter.INetworkStatsPresenter;
import com.xuehai.launcher.library.network.traffic.AnalyzeTrafficCompat;
import com.xuehai.launcher.library.network.traffic.NetTrafficStats;
import com.xuehai.launcher.library.network.ui.INetworkStatsView;
import com.zaze.utils.SortUtil;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;

public class NetworkStatsPresenter extends BasePresenter<INetworkStatsView> implements INetworkStatsPresenter {
    @Override
    public void onRefresh() {
        Observable.fromCallable(new Callable<Collection<NetTrafficStats>>() {
            @Override
            public Collection<NetTrafficStats> call() throws Exception {
                return NetworkStatsPresenter.this.mView != 0 ? AnalyzeTrafficCompat.getInstance().getDayNetworkTraffic() : new ArrayList();
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).map(new Function<Collection<NetTrafficStats>, Collection<NetTrafficStats>>() {
            @Override
            public Collection<NetTrafficStats> apply(Collection<NetTrafficStats> collection) throws Exception {
                ArrayList arrayList = new ArrayList(collection);
                SortUtil.sortList(arrayList, "getRxBytes", "desc");
                return arrayList;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new MyObserver<Collection<NetTrafficStats>>(getCompositeDisposable()) {
            @Override
            public void onNext(Collection<NetTrafficStats> collection) {
                super.onNext((AnonymousClass1) collection);
                if (NetworkStatsPresenter.this.mView != 0) {
                    ((INetworkStatsView) NetworkStatsPresenter.this.mView).showNetworkStats(collection);
                    ((INetworkStatsView) NetworkStatsPresenter.this.mView).onRefreshCompleted();
                }
            }
        });
    }
}
