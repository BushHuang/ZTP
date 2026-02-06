package com.xuehai.launcher.platform.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.platform.R;

public abstract class ZhiziPersonalBackgroundFragBinding extends ViewDataBinding {
    public final ImageView emptyIv;
    public final TextView emptyTv;

    protected ZhiziPersonalBackgroundFragBinding(Object obj, View view, int i, ImageView imageView, TextView textView) {
        super(obj, view, i);
        this.emptyIv = imageView;
        this.emptyTv = textView;
    }

    public static ZhiziPersonalBackgroundFragBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ZhiziPersonalBackgroundFragBinding bind(View view, Object obj) {
        return (ZhiziPersonalBackgroundFragBinding) bind(obj, view, R.layout.zhizi_personal_background_frag);
    }

    public static ZhiziPersonalBackgroundFragBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ZhiziPersonalBackgroundFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ZhiziPersonalBackgroundFragBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ZhiziPersonalBackgroundFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.zhizi_personal_background_frag, viewGroup, z, obj);
    }

    @Deprecated
    public static ZhiziPersonalBackgroundFragBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ZhiziPersonalBackgroundFragBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.zhizi_personal_background_frag, null, false, obj);
    }
}
