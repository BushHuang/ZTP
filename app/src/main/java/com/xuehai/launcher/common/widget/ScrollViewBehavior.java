package com.xuehai.launcher.common.widget;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;

public class ScrollViewBehavior extends CoordinatorLayout.Behavior<NestedScrollView> {
    @Override
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, NestedScrollView nestedScrollView, View view) {
        return view instanceof NestedScrollView;
    }

    @Override
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, NestedScrollView nestedScrollView, View view) {
        nestedScrollView.scrollTo(view.getScrollX(), view.getScrollY());
        return true;
    }
}
