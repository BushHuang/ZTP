package com.daimajia.swipe.adapters;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.daimajia.swipe.SwipeLayout;
import com.daimajia.swipe.implments.SwipeItemRecyclerMangerImpl;
import com.daimajia.swipe.interfaces.SwipeAdapterInterface;
import com.daimajia.swipe.interfaces.SwipeItemMangerInterface;
import com.daimajia.swipe.util.Attributes;
import java.util.List;

public abstract class RecyclerSwipeAdapter<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> implements SwipeItemMangerInterface, SwipeAdapterInterface {
    public SwipeItemRecyclerMangerImpl mItemManger = new SwipeItemRecyclerMangerImpl(this);

    @Override
    public void closeAllExcept(SwipeLayout swipeLayout) {
        this.mItemManger.closeAllExcept(swipeLayout);
    }

    @Override
    public void closeAllItems() {
        this.mItemManger.closeAllItems();
    }

    @Override
    public void closeItem(int i) {
        this.mItemManger.closeItem(i);
    }

    @Override
    public Attributes.Mode getMode() {
        return this.mItemManger.getMode();
    }

    @Override
    public List<Integer> getOpenItems() {
        return this.mItemManger.getOpenItems();
    }

    @Override
    public List<SwipeLayout> getOpenLayouts() {
        return this.mItemManger.getOpenLayouts();
    }

    @Override
    public boolean isOpen(int i) {
        return this.mItemManger.isOpen(i);
    }

    @Override
    public abstract void onBindViewHolder(VH vh, int i);

    @Override
    public abstract VH onCreateViewHolder(ViewGroup viewGroup, int i);

    @Override
    public void openItem(int i) {
        this.mItemManger.openItem(i);
    }

    @Override
    public void removeShownLayouts(SwipeLayout swipeLayout) {
        this.mItemManger.removeShownLayouts(swipeLayout);
    }

    @Override
    public void setMode(Attributes.Mode mode) {
        this.mItemManger.setMode(mode);
    }
}
