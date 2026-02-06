package com.xuehai.launcher.banner;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.xuehai.launcher.common.data.entity.Banner;
import com.xuehai.launcher.common.data.entity.BannerDetail;
import com.xuehai.launcher.common.data.entity.BannerType;
import com.xuehai.launcher.platform.R;
import com.youth.banner.adapter.BannerAdapter;
import com.youth.banner.util.BannerUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B)\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J*\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bH\u0016R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/banner/HomeBannerAdapter;", "Lcom/youth/banner/adapter/BannerAdapter;", "Lcom/xuehai/launcher/common/data/entity/Banner;", "Lcom/xuehai/launcher/banner/BannerViewHolder;", "datas", "", "onItemClickListener", "Lkotlin/Function1;", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getItemViewType", "", "position", "onBindView", "holder", "banner", "size", "onCreateHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HomeBannerAdapter extends BannerAdapter<Banner, BannerViewHolder> {
    private final Function1<Banner, Unit> onItemClickListener;

    public HomeBannerAdapter(List<Banner> list, Function1<? super Banner, Unit> function1) {
        super(list);
        Intrinsics.checkNotNullParameter(function1, "onItemClickListener");
        this.onItemClickListener = function1;
    }

    private static final void m496onBindView$lambda5$lambda4(HomeBannerAdapter homeBannerAdapter, Banner banner, View view) {
        Intrinsics.checkNotNullParameter(homeBannerAdapter, "this$0");
        homeBannerAdapter.onItemClickListener.invoke(banner);
    }

    @Override
    public int getItemViewType(int position) {
        return getRealData(position).getType();
    }

    @Override
    public void onBindView(BannerViewHolder holder, final Banner banner, int position, int size) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() > -1) {
            TextView textView = (TextView) holder.itemView.findViewById(R.id.description);
            if (textView != null) {
                Intrinsics.checkNotNull(banner);
                textView.setText(banner.getDescription());
            }
            TextView textView2 = (TextView) holder.itemView.findViewById(R.id.title);
            Intrinsics.checkNotNull(banner);
            textView2.setText(banner.getTitle());
            ((Group) holder.itemView.findViewById(R.id.detail_group)).setVisibility(banner.getDetail() != null ? 0 : 8);
            BannerDetail detail = banner.getDetail();
            if (detail != null) {
                ((TextView) holder.itemView.findViewById(R.id.detail)).setText(detail.getLabel());
                holder.itemView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        HomeBannerAdapter.m496onBindView$lambda5$lambda4(this.f$0, banner, view);
                    }
                });
            }
        }
    }

    @Override
    public BannerViewHolder onCreateHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == -1) {
            View view = BannerUtils.getView(parent, R.layout.banner_default);
            Intrinsics.checkNotNullExpressionValue(view, "getView(parent, R.layout.banner_default)");
            return new BannerViewHolder(view);
        }
        if (viewType == BannerType.UNTR.ordinal()) {
            View view2 = BannerUtils.getView(parent, R.layout.banner_union_test_result);
            Intrinsics.checkNotNullExpressionValue(view2, "getView(parent, R.layout.banner_union_test_result)");
            return new BannerViewHolder(view2);
        }
        View view3 = BannerUtils.getView(parent, R.layout.banner_notice);
        Intrinsics.checkNotNullExpressionValue(view3, "getView(parent, R.layout.banner_notice)");
        return new BannerViewHolder(view3);
    }
}
