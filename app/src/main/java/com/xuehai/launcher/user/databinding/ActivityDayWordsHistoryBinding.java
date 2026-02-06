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
import com.xuehai.launcher.user.vm.DayWordsHistoryViewModel;

public abstract class ActivityDayWordsHistoryBinding extends ViewDataBinding {
    public final RecyclerView historyRv;

    @Bindable
    protected DayWordsHistoryViewModel mViewModel;
    public final SmartRefreshLayout smartRefreshLayout;
    public final StateLayout stateLayout;
    public final Toolbar toolbar;
    public final TextView tvFavorites;
    public final TextView tvTitle;
    public final TextView tvYear;

    protected ActivityDayWordsHistoryBinding(Object obj, View view, int i, RecyclerView recyclerView, SmartRefreshLayout smartRefreshLayout, StateLayout stateLayout, Toolbar toolbar, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.historyRv = recyclerView;
        this.smartRefreshLayout = smartRefreshLayout;
        this.stateLayout = stateLayout;
        this.toolbar = toolbar;
        this.tvFavorites = textView;
        this.tvTitle = textView2;
        this.tvYear = textView3;
    }

    public static ActivityDayWordsHistoryBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityDayWordsHistoryBinding bind(View view, Object obj) {
        return (ActivityDayWordsHistoryBinding) bind(obj, view, R.layout.activity_day_words_history);
    }

    public static ActivityDayWordsHistoryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ActivityDayWordsHistoryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityDayWordsHistoryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityDayWordsHistoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_day_words_history, viewGroup, z, obj);
    }

    @Deprecated
    public static ActivityDayWordsHistoryBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityDayWordsHistoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_day_words_history, null, false, obj);
    }

    public DayWordsHistoryViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(DayWordsHistoryViewModel dayWordsHistoryViewModel);
}
