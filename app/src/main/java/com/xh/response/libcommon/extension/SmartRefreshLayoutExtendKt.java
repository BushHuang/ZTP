package com.xh.response.libcommon.extension;

import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\"\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0004*\u0004\u0018\u00010\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"finish", "", "Lcom/scwang/smart/refresh/layout/api/RefreshLayout;", "setEnableLoadMore", "E", "list", "", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class SmartRefreshLayoutExtendKt {
    public static final void finish(RefreshLayout refreshLayout) {
        if (refreshLayout == null) {
            return;
        }
        RefreshState state = refreshLayout.getState();
        Intrinsics.checkNotNullExpressionValue(state, "this.state");
        if ((state.isDragging || state.isOpening || state.isReleaseToOpening) && !state.isFinishing) {
            if (state.isHeader) {
                refreshLayout.finishRefresh();
            } else if (state.isFooter) {
                refreshLayout.finishLoadMore();
            }
        }
    }

    public static final <E> void setEnableLoadMore(RefreshLayout refreshLayout, Collection<? extends E> collection) {
        if (refreshLayout == null) {
            return;
        }
        refreshLayout.setEnableLoadMore(!(collection == null || collection.isEmpty()));
    }
}
