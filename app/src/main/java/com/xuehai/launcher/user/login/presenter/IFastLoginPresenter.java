package com.xuehai.launcher.user.login.presenter;

import com.xh.xhcore.common.base.IBasePresenter;

public interface IFastLoginPresenter extends IBasePresenter {
    void getAccountInfo();

    void getAppInfo();

    void toLogin();
}
