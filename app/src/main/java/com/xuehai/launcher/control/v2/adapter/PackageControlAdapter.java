package com.xuehai.launcher.control.v2.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.PackageListInfoEntity;
import com.xuehai.launcher.common.ext.DateExtKt;
import com.xuehai.launcher.component.glide.GlideUtils;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.data.ControlStatus;
import com.zaze.utils.ZOnClickHelper;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u001b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001b\u001cB\u001f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J \u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0015H\u0016R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/PackageControlAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/common/data/entity/PackageListInfoEntity$AppsBean;", "Lcom/xuehai/launcher/control/v2/adapter/PackageControlAdapter$PackageControlHolder;", "context", "Landroid/content/Context;", "data", "", "(Landroid/content/Context;Ljava/util/Collection;)V", "loadMore", "", "getLoadMore", "()Z", "setLoadMore", "(Z)V", "changeLoadMore", "", "createViewHolder", "convertView", "Landroid/view/View;", "getItemCount", "", "getViewLayoutId", "onBindView", "holder", "value", "position", "Companion", "PackageControlHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PackageControlAdapter extends BaseRecyclerAdapter<PackageListInfoEntity.AppsBean, PackageControlHolder> {

    public static final Companion INSTANCE = new Companion(null);
    private static final int limit = 5;
    private boolean loadMore;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/PackageControlAdapter$Companion;", "", "()V", "limit", "", "getLimit", "()I", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getLimit() {
            return PackageControlAdapter.limit;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/PackageControlAdapter$PackageControlHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "ivPackageIcon", "Landroid/widget/ImageView;", "getIvPackageIcon", "()Landroid/widget/ImageView;", "ivSwitch", "getIvSwitch", "tvPackageName", "Landroid/widget/TextView;", "getTvPackageName", "()Landroid/widget/TextView;", "tvSwitchState", "getTvSwitchState", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class PackageControlHolder extends RecyclerView.ViewHolder {
        private final ImageView ivPackageIcon;
        private final ImageView ivSwitch;
        private final TextView tvPackageName;
        private final TextView tvSwitchState;

        public PackageControlHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.ivPackageIcon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.ivPackageIcon)");
            this.ivPackageIcon = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tvPackageName);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.tvPackageName)");
            this.tvPackageName = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.tvSwitchState);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.tvSwitchState)");
            this.tvSwitchState = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.ivSwitch);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "itemView.findViewById(R.id.ivSwitch)");
            this.ivSwitch = (ImageView) viewFindViewById4;
        }

        public final ImageView getIvPackageIcon() {
            return this.ivPackageIcon;
        }

        public final ImageView getIvSwitch() {
            return this.ivSwitch;
        }

        public final TextView getTvPackageName() {
            return this.tvPackageName;
        }

        public final TextView getTvSwitchState() {
            return this.tvSwitchState;
        }
    }

    public PackageControlAdapter(Context context, Collection<PackageListInfoEntity.AppsBean> collection) {
        super(context, collection);
    }

    private static final void m751onBindView$lambda1(PackageControlAdapter packageControlAdapter, PackageListInfoEntity.AppsBean appsBean, int i, View view) {
        Intrinsics.checkNotNullParameter(packageControlAdapter, "this$0");
        Intrinsics.checkNotNullParameter(appsBean, "$value");
        packageControlAdapter.onItemClickListener(view, appsBean, i);
    }

    public final void changeLoadMore() {
        this.loadMore = !this.loadMore;
        notifyDataSetChanged();
    }

    @Override
    public PackageControlHolder createViewHolder(View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        return new PackageControlHolder(convertView);
    }

    @Override
    public int getLength() {
        int itemCount = super.getLength();
        int i = limit;
        return (itemCount <= i || this.loadMore) ? itemCount : i;
    }

    public final boolean getLoadMore() {
        return this.loadMore;
    }

    @Override
    public int getViewLayoutId() {
        return R.layout.item_package_control;
    }

    @Override
    public void onBindView(PackageControlHolder holder, final PackageListInfoEntity.AppsBean value, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        PackageListInfoEntity.AppsBean.AppDetailDTOBean appDetailDTO = value.getAppDetailDTO();
        if (appDetailDTO != null) {
            holder.getTvPackageName().setText(appDetailDTO.getAppName());
            String beautifyIcon = appDetailDTO.getBeautifyIcon();
            if (beautifyIcon == null) {
                beautifyIcon = appDetailDTO.getIcon();
            }
            GlideUtils.INSTANCE.loadImage(holder.getIvPackageIcon(), beautifyIcon);
        }
        Integer status = value.getStatus();
        int value2 = ControlStatus.OPEN_CONTROL.getValue();
        if (status != null && status.intValue() == value2) {
            holder.getIvSwitch().setSelected(true);
            holder.getTvSwitchState().setText(ControlStatus.OPEN_CONTROL.getDes());
        } else {
            int value3 = ControlStatus.CLOSE_CONTROL.getValue();
            if (status != null && status.intValue() == value3) {
                holder.getIvSwitch().setSelected(false);
                Long disableUntil = value.getDisableUntil();
                if (disableUntil != null) {
                    holder.getTvSwitchState().setText(ControlStatus.PAUSE_CONTROL.getDes() + (char) 33267 + DateExtKt.toCloseTemporaryText(disableUntil.longValue()));
                } else {
                    holder.getTvSwitchState().setText(ControlStatus.CLOSE_CONTROL.getDes());
                }
            }
        }
        ZOnClickHelper.setOnClickListener(holder.getIvSwitch(), new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                PackageControlAdapter.m751onBindView$lambda1(this.f$0, value, position, view);
            }
        });
    }

    public final void setLoadMore(boolean z) {
        this.loadMore = z;
    }
}
