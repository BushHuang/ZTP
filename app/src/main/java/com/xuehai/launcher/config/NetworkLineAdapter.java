package com.xuehai.launcher.config;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.BaseRecyclerAdapter;
import com.xuehai.launcher.component.ext.ViewExtKt;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u0017B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0014\u0010\r\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J$\u0010\u0012\u001a\u00020\u00132\n\u0010\u0014\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0011H\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/config/NetworkLineAdapter;", "Lcom/xuehai/launcher/common/adapter/BaseRecyclerAdapter;", "Lcom/xuehai/launcher/config/NetworkLineScheme;", "Lcom/xuehai/launcher/config/NetworkLineAdapter$NetworkLineItemHolder;", "context", "Landroid/content/Context;", "list", "", "viewModel", "Lcom/xuehai/launcher/config/NetworkLineViewModel;", "(Landroid/content/Context;Ljava/util/Collection;Lcom/xuehai/launcher/config/NetworkLineViewModel;)V", "getViewModel", "()Lcom/xuehai/launcher/config/NetworkLineViewModel;", "createViewHolder", "p0", "Landroid/view/View;", "getViewLayoutId", "", "onBindView", "", "holder", "value", "position", "NetworkLineItemHolder", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NetworkLineAdapter extends BaseRecyclerAdapter<NetworkLineScheme, NetworkLineItemHolder> {
    private final NetworkLineViewModel viewModel;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/config/NetworkLineAdapter$NetworkLineItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/xuehai/launcher/config/NetworkLineAdapter;Landroid/view/View;)V", "networkLineSchemeDetailLayout", "Landroid/widget/LinearLayout;", "getNetworkLineSchemeDetailLayout", "()Landroid/widget/LinearLayout;", "networkLineSchemeName", "Landroid/widget/Button;", "getNetworkLineSchemeName", "()Landroid/widget/Button;", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public final class NetworkLineItemHolder extends RecyclerView.ViewHolder {
        private final LinearLayout networkLineSchemeDetailLayout;
        private final Button networkLineSchemeName;
        final NetworkLineAdapter this$0;

        public NetworkLineItemHolder(NetworkLineAdapter networkLineAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = networkLineAdapter;
            View viewFindViewById = view.findViewById(2131297290);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.networkLineSchemeName)");
            this.networkLineSchemeName = (Button) viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131297289);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.…rkLineSchemeDetailLayout)");
            this.networkLineSchemeDetailLayout = (LinearLayout) viewFindViewById2;
        }

        public final LinearLayout getNetworkLineSchemeDetailLayout() {
            return this.networkLineSchemeDetailLayout;
        }

        public final Button getNetworkLineSchemeName() {
            return this.networkLineSchemeName;
        }
    }

    public NetworkLineAdapter(Context context, Collection<NetworkLineScheme> collection, NetworkLineViewModel networkLineViewModel) {
        super(context, collection);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(networkLineViewModel, "viewModel");
        this.viewModel = networkLineViewModel;
    }

    @Override
    public NetworkLineItemHolder createViewHolder(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new NetworkLineItemHolder(this, p0);
    }

    @Override
    public int getViewLayoutId() {
        return 2131493159;
    }

    public final NetworkLineViewModel getViewModel() {
        return this.viewModel;
    }

    @Override
    public void onBindView(NetworkLineItemHolder holder, final NetworkLineScheme value, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(value, "value");
        holder.getNetworkLineSchemeName().setText("方案 " + (position + 1) + " : " + value.getName());
        ViewExtKt.onClick(holder.getNetworkLineSchemeName(), new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                NetworkLineAdapter.this.getViewModel().selectScheme(value);
            }
        });
        holder.getNetworkLineSchemeDetailLayout().removeAllViews();
        NetworkLineScheme.addView$default(value, holder.getNetworkLineSchemeDetailLayout(), false, 2, null);
    }
}
