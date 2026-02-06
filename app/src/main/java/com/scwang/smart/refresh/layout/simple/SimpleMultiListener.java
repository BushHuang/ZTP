package com.scwang.smart.refresh.layout.simple;

import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.listener.OnMultiListener;

public class SimpleMultiListener implements OnMultiListener {
    @Override
    public void onFooterFinish(RefreshFooter refreshFooter, boolean z) {
    }

    @Override
    public void onFooterMoving(RefreshFooter refreshFooter, boolean z, float f, int i, int i2, int i3) {
    }

    @Override
    public void onFooterReleased(RefreshFooter refreshFooter, int i, int i2) {
    }

    @Override
    public void onFooterStartAnimator(RefreshFooter refreshFooter, int i, int i2) {
    }

    @Override
    public void onHeaderFinish(RefreshHeader refreshHeader, boolean z) {
    }

    @Override
    public void onHeaderMoving(RefreshHeader refreshHeader, boolean z, float f, int i, int i2, int i3) {
    }

    @Override
    public void onHeaderReleased(RefreshHeader refreshHeader, int i, int i2) {
    }

    @Override
    public void onHeaderStartAnimator(RefreshHeader refreshHeader, int i, int i2) {
    }

    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
    }

    @Override
    public void onStateChanged(RefreshLayout refreshLayout, RefreshState refreshState, RefreshState refreshState2) {
    }
}
