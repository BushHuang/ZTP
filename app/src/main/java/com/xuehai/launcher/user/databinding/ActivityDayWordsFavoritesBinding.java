package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.xuehai.launcher.common.statelayout.StateLayout;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.vm.DayWordsFavoritesViewModel;

public abstract class ActivityDayWordsFavoritesBinding extends ViewDataBinding {
    public final RecyclerView favoritesRv;

    @Bindable
    protected DayWordsFavoritesViewModel mViewModel;
    public final SmartRefreshLayout smartRefreshLayout;
    public final StateLayout stateLayout;
    public final Toolbar toolbar;
    public final TextView tvTitle;

    protected ActivityDayWordsFavoritesBinding(Object obj, View view, int i, RecyclerView recyclerView, SmartRefreshLayout smartRefreshLayout, StateLayout stateLayout, Toolbar toolbar, TextView textView) {
        super(obj, view, i);
        this.favoritesRv = recyclerView;
        this.smartRefreshLayout = smartRefreshLayout;
        this.stateLayout = stateLayout;
        this.toolbar = toolbar;
        this.tvTitle = textView;
    }

    public static ActivityDayWordsFavoritesBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityDayWordsFavoritesBinding bind(View view, Object obj) {
        return (ActivityDayWordsFavoritesBinding) bind(obj, view, R.layout.activity_day_words_favorites);
    }

    public static ActivityDayWordsFavoritesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ActivityDayWordsFavoritesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityDayWordsFavoritesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityDayWordsFavoritesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_day_words_favorites, viewGroup, z, obj);
    }

    @Deprecated
    public static ActivityDayWordsFavoritesBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityDayWordsFavoritesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_day_words_favorites, null, false, obj);
    }

    public DayWordsFavoritesViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(DayWordsFavoritesViewModel dayWordsFavoritesViewModel);
}
