package com.xuehai.launcher.user.login.ui.impl;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xuehai.launcher.common.base.BaseFragment;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.login.presenter.impl.ReLoginPresenter;
import com.xuehai.launcher.user.login.ui.IReLoginView;
import com.zaze.utils.ZOnClickHelper;

public class ReLoginFragment extends BaseFragment<IReLoginView, ReLoginPresenter> implements IReLoginView {
    ImageView reLoginAppIconIv;
    TextView reLoginAppNameTv;
    Button reLoginBtn;
    EditText reLoginPasswordEt;
    ImageView reLoginPasswordShowIv;
    ImageView reLoginUsernameClearIv;
    EditText reLoginUsernameEt;

    public static ReLoginFragment newInstance(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("packageName", str);
        ReLoginFragment reLoginFragment = new ReLoginFragment();
        reLoginFragment.setArguments(bundle);
        return reLoginFragment;
    }

    @Override
    public String getAccountName() {
        return this.reLoginUsernameEt.getText().toString().trim().toLowerCase();
    }

    @Override
    public String getPassword() {
        return this.reLoginPasswordEt.getText().toString().trim().toLowerCase();
    }

    @Override
    public String getRequestPackageName() {
        return getArguments().getString("packageName");
    }

    @Override
    public ReLoginPresenter initPresenter() {
        return new ReLoginPresenter();
    }

    @Override
    public void initView() {
        this.reLoginAppIconIv = (ImageView) this.mRootView.findViewById(R.id.re_login_app_icon_iv);
        this.reLoginAppNameTv = (TextView) this.mRootView.findViewById(R.id.re_login_app_name_tv);
        this.reLoginUsernameClearIv = (ImageView) this.mRootView.findViewById(R.id.re_login_username_clear_iv);
        this.reLoginUsernameEt = (EditText) this.mRootView.findViewById(R.id.re_login_username_et);
        this.reLoginPasswordShowIv = (ImageView) this.mRootView.findViewById(R.id.re_login_password_show_iv);
        this.reLoginPasswordEt = (EditText) this.mRootView.findViewById(R.id.re_login_password_et);
        Button button = (Button) this.mRootView.findViewById(R.id.re_login_btn);
        this.reLoginBtn = button;
        ZOnClickHelper.setOnClickListener(button, new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((ReLoginPresenter) ReLoginFragment.this.presenter).toLogin();
            }
        });
        ((ReLoginPresenter) this.presenter).getAppInfo();
    }

    @Override
    protected boolean isNeedHeadView() {
        return false;
    }

    @Override
    public int layoutId() {
        return R.layout.fragment_re_login;
    }

    @Override
    public void showAppIcon(Bitmap bitmap) {
        if (bitmap != null) {
            this.reLoginAppIconIv.setImageBitmap(bitmap);
        }
    }

    @Override
    public void showAppName(String str) {
        this.reLoginAppNameTv.setText(XHStringUtil.null2Length0(str));
    }
}
