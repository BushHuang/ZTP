package com.xuehai.launcher.config;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u0017B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0014\u0010\r\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J$\u0010\u0012\u001a\u00020\u00132\n\u0010\u0014\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0011H\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/config/ConfigPropertyAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/config/ConfigProperty;", "Lcom/xuehai/launcher/config/ConfigPropertyAdapter$PropertyItemHolder;", "context", "Landroid/content/Context;", "list", "", "viewModel", "Lcom/xuehai/launcher/config/ConfigViewModel;", "(Landroid/content/Context;Ljava/util/Collection;Lcom/xuehai/launcher/config/ConfigViewModel;)V", "getViewModel", "()Lcom/xuehai/launcher/config/ConfigViewModel;", "createViewHolder", "p0", "Landroid/view/View;", "getViewLayoutId", "", "onBindView", "", "holder", "value", "position", "PropertyItemHolder", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ConfigPropertyAdapter extends BaseRecyclerAdapter<ConfigProperty, PropertyItemHolder> {
    private final ConfigViewModel viewModel;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/config/ConfigPropertyAdapter$PropertyItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/xuehai/launcher/config/ConfigPropertyAdapter;Landroid/view/View;)V", "itemConfigEnableCb", "Landroid/widget/CheckBox;", "getItemConfigEnableCb", "()Landroid/widget/CheckBox;", "itemConfigNameTv", "Landroid/widget/TextView;", "getItemConfigNameTv", "()Landroid/widget/TextView;", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public final class PropertyItemHolder extends RecyclerView.ViewHolder {
        private final CheckBox itemConfigEnableCb;
        private final TextView itemConfigNameTv;
        final ConfigPropertyAdapter this$0;

        public PropertyItemHolder(ConfigPropertyAdapter configPropertyAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = configPropertyAdapter;
            View viewFindViewById = view.findViewById(2131296877);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.item_config_enable_cb)");
            this.itemConfigEnableCb = (CheckBox) viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131296878);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.item_config_name_tv)");
            this.itemConfigNameTv = (TextView) viewFindViewById2;
        }

        public final CheckBox getItemConfigEnableCb() {
            return this.itemConfigEnableCb;
        }

        public final TextView getItemConfigNameTv() {
            return this.itemConfigNameTv;
        }
    }

    public ConfigPropertyAdapter(Context context, Collection<? extends ConfigProperty> collection, ConfigViewModel configViewModel) {
        super(context, collection);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configViewModel, "viewModel");
        this.viewModel = configViewModel;
    }

    private static final void m599onBindView$lambda0(ConfigProperty configProperty, ConfigPropertyAdapter configPropertyAdapter, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(configProperty, "$value");
        Intrinsics.checkNotNullParameter(configPropertyAdapter, "this$0");
        configProperty.setEnable(z);
        configPropertyAdapter.viewModel.saveProperty(configProperty);
    }

    @Override
    public PropertyItemHolder createViewHolder(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new PropertyItemHolder(this, p0);
    }

    @Override
    public int getViewLayoutId() {
        return 2131493093;
    }

    public final ConfigViewModel getViewModel() {
        return this.viewModel;
    }

    @Override
    public void onBindView(PropertyItemHolder holder, final ConfigProperty value, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getItemConfigEnableCb().setOnCheckedChangeListener(null);
        holder.getItemConfigEnableCb().setChecked(value.isEnable());
        holder.getItemConfigEnableCb().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ConfigPropertyAdapter.m599onBindView$lambda0(value, this, compoundButton, z);
            }
        });
        holder.getItemConfigNameTv().setText(value.getPropertyName());
    }
}
