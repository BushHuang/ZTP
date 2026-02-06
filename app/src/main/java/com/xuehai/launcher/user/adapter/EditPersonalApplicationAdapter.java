package com.xuehai.launcher.user.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.user.R;
import com.zaze.utils.ZStringUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/user/adapter/EditPersonalApplicationAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/xuehai/launcher/data/entity/AppShortcut;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class EditPersonalApplicationAdapter extends BaseQuickAdapter<AppShortcut, BaseViewHolder> {
    public EditPersonalApplicationAdapter() {
        super(R.layout.layout_edit_personal_app, null, 2, 0 == true ? 1 : 0);
    }

    @Override
    protected void convert(BaseViewHolder holder, AppShortcut item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ImageView imageView = (ImageView) holder.getView(R.id.ivApplicationIcon);
        TextView textView = (TextView) holder.getView(R.id.tvApplicationName);
        TextView textView2 = (TextView) holder.getView(R.id.tvApplicationVersionName);
        TextView textView3 = (TextView) holder.getView(R.id.tvApplicationStatus);
        ImageView imageView2 = (ImageView) holder.getView(R.id.ivSwitchAppStatus);
        imageView.setImageBitmap(ApplicationManager.getAppIconHasDefault(item.getPackageName()));
        textView.setText(ZStringUtil.parseString(item.getAppName(), "未知"));
        textView2.setText(ZStringUtil.format("版本号:%s(%s)", item.getVersionName(), Long.valueOf(item.getVersionCode())));
        if (item.getIsAddToPersonalAppList()) {
            imageView2.setSelected(true);
            textView3.setText("添加");
        } else {
            imageView2.setSelected(false);
            textView3.setText("取消");
        }
    }
}
