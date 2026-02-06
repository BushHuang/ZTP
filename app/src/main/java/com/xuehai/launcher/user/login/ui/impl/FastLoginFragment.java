package com.xuehai.launcher.user.login.ui.impl;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xuehai.launcher.common.base.BaseFragment;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.login.presenter.impl.FastLoginPresenter;
import com.xuehai.launcher.user.login.ui.IFastLoginView;
import com.zaze.utils.ZOnClickHelper;

public class FastLoginFragment extends BaseFragment<IFastLoginView, FastLoginPresenter> implements IFastLoginView {
    ImageView fastLoginAppIconIv;
    TextView fastLoginAppNameTv;
    Button fastLoginBtn;
    TextView fastLoginSchoolTv;
    TextView fastLoginUsernameTv;

    public static FastLoginFragment newInstance(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("packageName", str);
        FastLoginFragment fastLoginFragment = new FastLoginFragment();
        fastLoginFragment.setArguments(bundle);
        return fastLoginFragment;
    }

    @Override
    public String getRequestPackageName() {
        return getArguments().getString("packageName");
    }

    @Override
    public FastLoginPresenter initPresenter() {
        return new FastLoginPresenter();
    }

    @Override
    public void initView() {
        this.fastLoginAppIconIv = (ImageView) this.mRootView.findViewById(R.id.fast_login_app_icon_iv);
        this.fastLoginAppNameTv = (TextView) this.mRootView.findViewById(R.id.fast_login_app_name_tv);
        this.fastLoginSchoolTv = (TextView) this.mRootView.findViewById(R.id.fast_login_school_tv);
        this.fastLoginUsernameTv = (TextView) this.mRootView.findViewById(R.id.fast_login_username_tv);
        Button button = (Button) this.mRootView.findViewById(R.id.fast_login_btn);
        this.fastLoginBtn = button;
        ZOnClickHelper.setOnClickListener(button, new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((FastLoginPresenter) FastLoginFragment.this.presenter).toLogin();
            }
        });
        ((FastLoginPresenter) this.presenter).getAppInfo();
        ((FastLoginPresenter) this.presenter).getAccountInfo();
    }

    @Override
    protected boolean isNeedHeadView() {
        return false;
    }

    @Override
    public int layoutId() {
        return R.layout.fragment_fast_login;
    }

    @Override
    public void showAppIcon(Bitmap bitmap) {
        this.fastLoginAppIconIv.setImageBitmap(bitmap);
    }

    @Override
    public void showAppName(String str) {
        this.fastLoginAppNameTv.setText(XHStringUtil.null2Length0(str));
    }

    @Override
    public void showSchoolName(String str) {
        this.fastLoginSchoolTv.setText(XHStringUtil.null2Length0(str));
    }

    @Override
    public void showUsername(String str) {
        this.fastLoginUsernameTv.setText(XHStringUtil.null2Length0(str));
    }
}
