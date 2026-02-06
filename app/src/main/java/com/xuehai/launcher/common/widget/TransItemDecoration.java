package com.xuehai.launcher.common.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class TransItemDecoration extends RecyclerView.ItemDecoration {
    private int dividerHeight;

    public TransItemDecoration() {
        this(1);
    }

    public TransItemDecoration(int i) {
        this.dividerHeight = i;
    }

    @Override
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            int itemCount = layoutManager.getItemCount();
            int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
            if (((LinearLayoutManager) layoutManager).getOrientation() != 1 || childLayoutPosition == itemCount - 1) {
                return;
            }
            rect.set(0, 0, 0, this.dividerHeight);
        }
    }

    @Override
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDrawOver(canvas, recyclerView, state);
    }

    public TransItemDecoration setDivider(int i) {
        this.dividerHeight = i;
        return this;
    }
}
