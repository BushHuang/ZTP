package com.xuehai.launcher.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.platform.databinding.HomeAppCardItem1x1Binding;
import com.xuehai.launcher.platform.databinding.HomeAppCardItem1x2Binding;
import com.xuehai.launcher.theme.widgets.Tintable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b&\u0018\u0000 \r2\u00020\u00012\u00020\u0002:\u0001\rB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/home/HomeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xuehai/launcher/theme/widgets/Tintable;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "setup", "", "homeItem", "Lcom/xuehai/launcher/home/HomeItem;", "tint", "themeResId", "", "Companion", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class HomeViewHolder extends RecyclerView.ViewHolder implements Tintable {

    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/home/HomeViewHolder$Companion;", "", "()V", "create", "Lcom/xuehai/launcher/home/HomeViewHolder;", "viewGroup", "Landroid/view/ViewGroup;", "itemType", "", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HomeViewHolder create(ViewGroup viewGroup, int itemType) {
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            if (itemType == 1) {
                HomeAppCardItem1x1Binding homeAppCardItem1x1BindingInflate = HomeAppCardItem1x1Binding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(homeAppCardItem1x1BindingInflate, "inflate(\n               …                        )");
                return new AppCardX11Holder(homeAppCardItem1x1BindingInflate);
            }
            if (itemType == 2) {
                HomeAppCardItem1x2Binding homeAppCardItem1x2BindingInflate = HomeAppCardItem1x2Binding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(homeAppCardItem1x2BindingInflate, "inflate(\n               …                        )");
                return new AppCardX12Holder(homeAppCardItem1x2BindingInflate);
            }
            if (itemType == 3) {
                return HomeDayWordHolder.INSTANCE.create(viewGroup);
            }
            if (itemType == 4) {
                return EmptyHolder.INSTANCE.create(viewGroup);
            }
            HomeAppCardItem1x1Binding homeAppCardItem1x1BindingInflate2 = HomeAppCardItem1x1Binding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(homeAppCardItem1x1BindingInflate2, "inflate(\n               …                        )");
            return new AppCardX11Holder(homeAppCardItem1x1BindingInflate2);
        }
    }

    public HomeViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
    }

    public abstract void setup(HomeItem homeItem);

    public void tint(int themeResId) {
    }
}
