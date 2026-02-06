package com.xuehai.launcher.platform.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.platform.R;
import com.xuehai.launcher.theme.widgets.TintTextView;

public abstract class HomeDayWordItemBinding extends ViewDataBinding {
    public final TintTextView homeDayWordContentTv;
    public final TintTextView homeDayWordFromTv;

    protected HomeDayWordItemBinding(Object obj, View view, int i, TintTextView tintTextView, TintTextView tintTextView2) {
        super(obj, view, i);
        this.homeDayWordContentTv = tintTextView;
        this.homeDayWordFromTv = tintTextView2;
    }

    public static HomeDayWordItemBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static HomeDayWordItemBinding bind(View view, Object obj) {
        return (HomeDayWordItemBinding) bind(obj, view, R.layout.home_day_word_item);
    }

    public static HomeDayWordItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static HomeDayWordItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static HomeDayWordItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (HomeDayWordItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.home_day_word_item, viewGroup, z, obj);
    }

    @Deprecated
    public static HomeDayWordItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (HomeDayWordItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.home_day_word_item, null, false, obj);
    }
}
