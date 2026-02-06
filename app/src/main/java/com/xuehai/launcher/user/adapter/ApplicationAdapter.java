package com.xuehai.launcher.user.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.util.DeviceModelUtil;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.user.R;
import com.zaze.utils.ZStringUtil;
import java.util.Collection;

public class ApplicationAdapter extends BaseRecyclerAdapter<AppShortcut, ApplicationHolder> {

    public static class ApplicationHolder extends RecyclerView.ViewHolder {
        ImageView itemApplicationIconIv;
        TextView itemApplicationNameTv;
        TextView itemApplicationStatusTv;
        TextView itemApplicationVersionNameTv;

        public ApplicationHolder(View view) {
            super(view);
            this.itemApplicationIconIv = (ImageView) view.findViewById(R.id.item_application_icon_iv);
            this.itemApplicationStatusTv = (TextView) view.findViewById(R.id.item_application_status_tv);
            this.itemApplicationNameTv = (TextView) view.findViewById(R.id.item_application_name_tv);
            this.itemApplicationVersionNameTv = (TextView) view.findViewById(R.id.item_application_version_name_tv);
        }
    }

    public ApplicationAdapter(Context context, Collection<AppShortcut> collection) {
        super(context, collection);
    }

    @Override
    public ApplicationHolder createViewHolder(View view) {
        return new ApplicationHolder(view);
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.list_item_application;
    }

    @Override
    public void onBindView(ApplicationHolder applicationHolder, AppShortcut appShortcut, int i) {
        String packageName = appShortcut.getPackageName();
        String appName = appShortcut.getAppName();
        long versionCode = appShortcut.getVersionCode();
        String versionName = appShortcut.getVersionName();
        String str = "可用";
        if (DeviceSupportCompat.INSTANCE.isDeviceSupport() && DeviceModelUtil.isSMP620() && TextUtils.equals(packageName, "com.xh.arespunc")) {
            MyLog.d("[Lc]::App", "卸载响应APP，设置为禁用响应APP后，设置为启用响应APP的状态");
            if (!appShortcut.isInstalled() || !appShortcut.isAppEnabled()) {
            }
        } else if (!appShortcut.isInstalled()) {
            str = "不可用";
        }
        applicationHolder.itemApplicationStatusTv.setText(str);
        applicationHolder.itemApplicationNameTv.setText(ZStringUtil.parseString(appName, "未知"));
        applicationHolder.itemApplicationIconIv.setImageBitmap(ApplicationManager.getAppIconHasDefault(packageName));
        applicationHolder.itemApplicationVersionNameTv.setText(ZStringUtil.format("版本号:%s(%s)", versionName, Long.valueOf(versionCode)));
    }
}
