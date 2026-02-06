package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.R;

public abstract class ActivityWechatLoginBindInfoBinding extends ViewDataBinding {
    public final EditText etAccount;
    public final EditText etMobile;
    public final EditText etMobileCode;
    public final EditText etPassword;
    public final ImageView iconTest;
    public final ImageView ivWechatHead;
    public final LinearLayout llAccountLogin;
    public final FrameLayout llContent;
    public final LinearLayout llPhoneLogin;
    public final NestedScrollView scrollView;
    public final TextView tvBindAccount;
    public final TextView tvBindPhone;
    public final TextView tvChangeAccount;
    public final TextView tvChangePhone;
    public final TextView tvLoginMobileCode;
    public final TextView tvWechatName;
    public final View viewPlace;
    public final Toolbar wechatBindToolbar;

    protected ActivityWechatLoginBindInfoBinding(Object obj, View view, int i, EditText editText, EditText editText2, EditText editText3, EditText editText4, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, FrameLayout frameLayout, LinearLayout linearLayout2, NestedScrollView nestedScrollView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, View view2, Toolbar toolbar) {
        super(obj, view, i);
        this.etAccount = editText;
        this.etMobile = editText2;
        this.etMobileCode = editText3;
        this.etPassword = editText4;
        this.iconTest = imageView;
        this.ivWechatHead = imageView2;
        this.llAccountLogin = linearLayout;
        this.llContent = frameLayout;
        this.llPhoneLogin = linearLayout2;
        this.scrollView = nestedScrollView;
        this.tvBindAccount = textView;
        this.tvBindPhone = textView2;
        this.tvChangeAccount = textView3;
        this.tvChangePhone = textView4;
        this.tvLoginMobileCode = textView5;
        this.tvWechatName = textView6;
        this.viewPlace = view2;
        this.wechatBindToolbar = toolbar;
    }

    public static ActivityWechatLoginBindInfoBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityWechatLoginBindInfoBinding bind(View view, Object obj) {
        return (ActivityWechatLoginBindInfoBinding) bind(obj, view, R.layout.activity_wechat_login_bind_info);
    }

    public static ActivityWechatLoginBindInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ActivityWechatLoginBindInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityWechatLoginBindInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityWechatLoginBindInfoBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_wechat_login_bind_info, viewGroup, z, obj);
    }

    @Deprecated
    public static ActivityWechatLoginBindInfoBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityWechatLoginBindInfoBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_wechat_login_bind_info, null, false, obj);
    }
}
