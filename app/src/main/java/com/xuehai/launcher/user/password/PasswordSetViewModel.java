package com.xuehai.launcher.user.password;

import android.app.Application;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyLogoutObserver;
import com.xuehai.launcher.user.LoginUtil;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.data.AccountRepository;
import com.xuehai.launcher.user.data.UserRepository;
import com.xuehai.launcher.user.password.PasswordSetViewModel;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import io.reactivex.functions.Action;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006J$\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/user/password/PasswordSetViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "account", "", "accountRepository", "Lcom/xuehai/launcher/user/data/AccountRepository;", "phoneNumber", "userRepository", "Lcom/xuehai/launcher/user/data/UserRepository;", "verifyCode", "commit", "", "newPassword", "checkPassword", "setup", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PasswordSetViewModel extends AbsAndroidViewModel {
    private String account;
    private final AccountRepository accountRepository;
    private String phoneNumber;
    private final UserRepository userRepository;
    private String verifyCode;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/xuehai/launcher/user/password/PasswordSetViewModel$commit$1", "Lcom/zaze/utils/ZCallback;", "", "onCompleted", "", "onError", "errorCode", "", "errorMsg", "onNext", "result", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AnonymousClass1 extends ZCallback<String> {
        AnonymousClass1() {
        }

        private static final void m1401onNext$lambda0(PasswordSetViewModel passwordSetViewModel) {
            Intrinsics.checkNotNullParameter(passwordSetViewModel, "this$0");
            LiveDataExtKt.action(passwordSetViewModel.getFinish());
        }

        @Override
        public void onCompleted() {
        }

        @Override
        public void onError(int errorCode, String errorMsg) {
            super.onError(errorCode, errorMsg);
            LiveDataExtKt.set(PasswordSetViewModel.this.getShowMessage(), LResponse.INSTANCE.buildErrorMessage("设置密码失败", errorMsg, errorCode));
            AbsViewModel.hideProgress$default(PasswordSetViewModel.this, 0L, 1, null);
        }

        @Override
        public void onNext(String result) {
            LiveDataExtKt.set(PasswordSetViewModel.this.getShowMessage(), PasswordSetViewModel.this.getString(R.string.tip_reset_new_pwd_success));
            BuryDetail.onClick("10184");
            Observable observableUserLogout$default = AccountRepository.userLogout$default(PasswordSetViewModel.this.accountRepository, false, false, false, 5, null);
            final PasswordSetViewModel passwordSetViewModel = PasswordSetViewModel.this;
            observableUserLogout$default.doOnComplete(new Action() {
                @Override
                public final void run() {
                    PasswordSetViewModel.AnonymousClass1.m1401onNext$lambda0(passwordSetViewModel);
                }
            }).subscribe(new MyLogoutObserver(PasswordSetViewModel.this.getCompositeDisposable()));
        }
    }

    public PasswordSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.userRepository = new UserRepository();
        this.accountRepository = new AccountRepository();
    }

    public final void commit(String newPassword, String checkPassword) {
        Intrinsics.checkNotNullParameter(newPassword, "newPassword");
        Intrinsics.checkNotNullParameter(checkPassword, "checkPassword");
        BuryDetail.onClick("10183");
        if (!LoginUtil.checkPwdFormat$default(newPassword, false, 2, null)) {
            BuryDetail.forgetPasswordResetPasswordResult("2");
        } else if (!LoginUtil.checkPassword(newPassword, checkPassword)) {
            BuryDetail.forgetPasswordResetPasswordResult("0");
        } else {
            showProgress("");
            this.userRepository.setNewPassword(this.account, newPassword, this.phoneNumber, this.verifyCode, new AnonymousClass1());
        }
    }

    public final void setup(String account, String phoneNumber, String verifyCode) {
        this.account = account;
        this.phoneNumber = phoneNumber;
        this.verifyCode = verifyCode;
    }
}
