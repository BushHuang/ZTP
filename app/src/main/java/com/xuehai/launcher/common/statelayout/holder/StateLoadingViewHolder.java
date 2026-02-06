package com.xuehai.launcher.common.statelayout.holder;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xuehai.launcher.common.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/common/statelayout/holder/StateLoadingViewHolder;", "", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "frameLayout", "Landroid/widget/FrameLayout;", "tvTip", "Landroid/widget/TextView;", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StateLoadingViewHolder {
    public FrameLayout frameLayout;
    public TextView tvTip;

    public StateLoadingViewHolder(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R.id.loading_layout);
        this.frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
        View viewFindViewById2 = view.findViewById(R.id.tv_message);
        this.tvTip = viewFindViewById2 instanceof TextView ? (TextView) viewFindViewById2 : null;
    }
}
