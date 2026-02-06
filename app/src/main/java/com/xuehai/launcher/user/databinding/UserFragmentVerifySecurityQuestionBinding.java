package com.xuehai.launcher.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.R;

public abstract class UserFragmentVerifySecurityQuestionBinding extends ViewDataBinding {
    public final View line1;
    public final View line2;
    public final View line3;
    public final TextView tvHint1;
    public final RelativeLayout userRlQuestion1;
    public final RelativeLayout userRlQuestion2;
    public final RelativeLayout userRlQuestion3;
    public final ScrollView userSvVerifyQuestions;
    public final EditText userTvAnswer1;
    public final EditText userTvAnswer2;
    public final EditText userTvAnswer3;
    public final TextView userTvQuestion1;
    public final TextView userTvQuestion2;
    public final TextView userTvQuestion3;
    public final TextView userTvVerifyQuestionNext;
    public final View viewParent;

    protected UserFragmentVerifySecurityQuestionBinding(Object obj, View view, int i, View view2, View view3, View view4, TextView textView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, ScrollView scrollView, EditText editText, EditText editText2, EditText editText3, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view5) {
        super(obj, view, i);
        this.line1 = view2;
        this.line2 = view3;
        this.line3 = view4;
        this.tvHint1 = textView;
        this.userRlQuestion1 = relativeLayout;
        this.userRlQuestion2 = relativeLayout2;
        this.userRlQuestion3 = relativeLayout3;
        this.userSvVerifyQuestions = scrollView;
        this.userTvAnswer1 = editText;
        this.userTvAnswer2 = editText2;
        this.userTvAnswer3 = editText3;
        this.userTvQuestion1 = textView2;
        this.userTvQuestion2 = textView3;
        this.userTvQuestion3 = textView4;
        this.userTvVerifyQuestionNext = textView5;
        this.viewParent = view5;
    }

    public static UserFragmentVerifySecurityQuestionBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserFragmentVerifySecurityQuestionBinding bind(View view, Object obj) {
        return (UserFragmentVerifySecurityQuestionBinding) bind(obj, view, R.layout.user_fragment_verify_security_question);
    }

    public static UserFragmentVerifySecurityQuestionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static UserFragmentVerifySecurityQuestionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static UserFragmentVerifySecurityQuestionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (UserFragmentVerifySecurityQuestionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_fragment_verify_security_question, viewGroup, z, obj);
    }

    @Deprecated
    public static UserFragmentVerifySecurityQuestionBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (UserFragmentVerifySecurityQuestionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.user_fragment_verify_security_question, null, false, obj);
    }
}
