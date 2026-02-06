package com.xuehai.launcher.user.login.presenter.impl;

import android.os.SystemClock;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xuehai.launcher.common.base.BasePresenter;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.LoginRequest;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.user.data.AccountRepository;
import com.xuehai.launcher.user.login.presenter.IFastLoginPresenter;
import com.xuehai.launcher.user.login.ui.IFastLoginView;

public class FastLoginPresenter extends BasePresenter<IFastLoginView> implements IFastLoginPresenter {
    private final AccountRepository accountRepository = new AccountRepository();

    @Override
    public void getAccountInfo() {
        ((IFastLoginView) this.mView).showSchoolName(SessionData.getSchoolName());
        ((IFastLoginView) this.mView).showUsername(SessionData.getUsername());
    }

    @Override
    public void getAppInfo() {
        String requestPackageName = ((IFastLoginView) this.mView).getRequestPackageName();
        ((IFastLoginView) this.mView).showAppIcon(ApplicationManager.getAppIconHasDefault(requestPackageName));
        ((IFastLoginView) this.mView).showAppName(ApplicationManager.getAppNameHasDefault(requestPackageName, "未知应用"));
    }

    @Override
    public void toLogin() {
        String accountName = SessionData.getAccountName();
        String password = SessionData.getPassword();
        if (XHStringUtil.isEmpty(accountName) || XHStringUtil.isEmpty(password)) {
            ((IFastLoginView) this.mView).showToast("登录失败!");
        } else {
            this.accountRepository.userLogin(LoginRequest.INSTANCE.passwordLogin(accountName, password, XhApplication.getInstance().getDeviceId())).subscribe(new MyObserver<Account>(getCompositeDisposable()) {
                @Override
                public void onComplete() {
                    super.onComplete();
                    ((IFastLoginView) FastLoginPresenter.this.mView).finish();
                }

                @Override
                public void onError(Throwable th) {
                    super.onError(th);
                    ((IFastLoginView) FastLoginPresenter.this.mView).showToast("登录失败!");
                }

                @Override
                public void onNext(Account account) {
                    super.onNext((AnonymousClass1) account);
                    SystemClock.sleep(1000L);
                    ((IFastLoginView) FastLoginPresenter.this.mView).showToast("登录成功!");
                }
            });
        }
    }
}
