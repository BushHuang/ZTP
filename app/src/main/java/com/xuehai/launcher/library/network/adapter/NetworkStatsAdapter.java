package com.xuehai.launcher.library.network.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.FormatUtil;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.library.network.traffic.NetTrafficStats;
import com.zaze.utils.ZStringUtil;
import java.util.Collection;

public class NetworkStatsAdapter extends BaseRecyclerAdapter<NetTrafficStats, NetworkStatsHolder> {

    class NetworkStatsHolder extends RecyclerView.ViewHolder {
        ImageView itemNetworkStatsAppIv;
        TextView itemNetworkStatsAppNameTv;
        TextView itemNetworkStatsAppPackageTv;
        TextView itemNetworkStatsReceiverTv;
        TextView itemNetworkStatsSendTv;

        public NetworkStatsHolder(View view) {
            super(view);
            this.itemNetworkStatsAppIv = (ImageView) NetworkStatsAdapter.this.findView(view, R.id.item_network_stats_app_iv);
            this.itemNetworkStatsAppNameTv = (TextView) NetworkStatsAdapter.this.findView(view, R.id.item_network_stats_app_name_tv);
            this.itemNetworkStatsAppPackageTv = (TextView) NetworkStatsAdapter.this.findView(view, R.id.item_network_stats_app_package_tv);
            this.itemNetworkStatsSendTv = (TextView) NetworkStatsAdapter.this.findView(view, R.id.item_network_stats_send_tv);
            this.itemNetworkStatsReceiverTv = (TextView) NetworkStatsAdapter.this.findView(view, R.id.item_network_stats_receiver_tv);
        }
    }

    public NetworkStatsAdapter(Context context, Collection<NetTrafficStats> collection) {
        super(context, collection);
    }

    @Override
    public NetworkStatsHolder createViewHolder(View view) {
        return new NetworkStatsHolder(view);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.item_network_stats;
    }

    @Override
    public void onBindView(NetworkStatsHolder networkStatsHolder, NetTrafficStats netTrafficStats, int i) {
        String packageName = netTrafficStats.getPackageName();
        AppShortcut appShortcut = ApplicationManager.getAppShortcut(packageName);
        String appName = appShortcut.getAppName();
        if (TextUtils.isEmpty(appName)) {
            appName = packageName;
        }
        Bitmap appIcon = appShortcut.getAppIcon();
        if (appIcon != null) {
            networkStatsHolder.itemNetworkStatsAppIv.setImageBitmap(appIcon);
        }
        networkStatsHolder.itemNetworkStatsAppPackageTv.setText(packageName);
        networkStatsHolder.itemNetworkStatsAppNameTv.setText(ZStringUtil.parseString(appName));
        networkStatsHolder.itemNetworkStatsReceiverTv.setText(ZStringUtil.format("接收: %.2f", FormatUtil.toByteUnit(netTrafficStats.getRxBytes(), 2)));
        networkStatsHolder.itemNetworkStatsSendTv.setText(ZStringUtil.format("发送: %.2f", FormatUtil.toByteUnit(netTrafficStats.getTxBytes(), 2)));
    }
}
