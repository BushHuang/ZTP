package com.xuehai.launcher.user.login.presenter.impl;

import android.os.SystemClock;
import com.xuehai.launcher.common.base.BasePresenter;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.data.entity.LoginRequest;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.user.LoginUtil;
import com.xuehai.launcher.user.data.AccountRepository;
import com.xuehai.launcher.user.login.presenter.IReLoginPresenter;
import com.xuehai.launcher.user.login.ui.IReLoginView;

public class ReLoginPresenter extends BasePresenter<IReLoginView> implements IReLoginPresenter {
    private final AccountRepository accountRepository = new AccountRepository();

    @Override
    public void getAppInfo() {
        String requestPackageName = ((IReLoginView) this.mView).getRequestPackageName();
        ((IReLoginView) this.mView).showAppIcon(ApplicationManager.getAppIconHasDefault(requestPackageName));
        ((IReLoginView) this.mView).showAppName(ApplicationManager.getAppNameHasDefault(requestPackageName, "未知应用"));
    }

    @Override
    public void toLogin() {
        LoginRequest loginRequestPasswordLogin = LoginRequest.INSTANCE.passwordLogin(((IReLoginView) this.mView).getAccountName(), ((IReLoginView) this.mView).getPassword(), XhApplication.getInstance().getDeviceId());
        if (LoginUtil.checkLoginFormat(loginRequestPasswordLogin)) {
            this.accountRepository.userLogin(loginRequestPasswordLogin).subscribe(new MyObserver<Account>(getCompositeDisposable()) {
                @Override
                public void onComplete() {
                    super.onComplete();
                    ((IReLoginView) ReLoginPresenter.this.mView).finish();
                }

                @Override
                public void onError(Throwable th) {
                    super.onError(th);
                    ((IReLoginView) ReLoginPresenter.this.mView).showToast("登录失败!");
                }

                @Override
                public void onNext(Account account) {
                    super.onNext((AnonymousClass1) account);
                    SystemClock.sleep(1000L);
                    ((IReLoginView) ReLoginPresenter.this.mView).showToast("登录成功!");
                }
            });
        }
    }
}
