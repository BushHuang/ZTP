package com.xuehai.launcher.user.login.ui.impl;

import androidx.fragment.app.FragmentTransaction;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xuehai.launcher.common.base.BaseActivity;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.login.presenter.impl.OutLoginPresenter;
import com.xuehai.launcher.user.login.ui.IOutLoginView;

public class OutLoginActivity extends BaseActivity<IOutLoginView, OutLoginPresenter> implements IOutLoginView {
    @Override
    public int getLayoutResId() {
        return R.layout.activity_out_login;
    }

    @Override
    public OutLoginPresenter initPresenter() {
        return new OutLoginPresenter();
    }

    @Override
    public void initView() {
        getMHeadWidget().setBackListener().setLeftText(R.string.cancel).setTitleText(R.string.title_re_login);
    }

    @Override
    protected void onResumeFragments() {
        super.onResumeFragments();
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        String stringExtra = getIntent().getStringExtra("key_PACKAGE_NAME");
        if (XHStringUtil.isEmpty(SessionData.getAccountName()) || XHStringUtil.isEmpty(SessionData.getPassword())) {
            fragmentTransactionBeginTransaction.replace(R.id.out_login_frame, ReLoginFragment.newInstance(stringExtra));
        } else {
            fragmentTransactionBeginTransaction.replace(R.id.out_login_frame, FastLoginFragment.newInstance(stringExtra));
        }
        fragmentTransactionBeginTransaction.commit();
    }
}
