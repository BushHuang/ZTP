package com.xuehai.launcher.user.vm;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.UserEntity;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.data.entity.MobileCodeRequest;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.data.AccountRepository;
import com.xuehai.launcher.user.data.UserRepository;
import com.xuehai.launcher.user.utils.PatternUtils;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZStringUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013J \u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002J\u0016\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013J\u0018\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0019\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0010\u0010\u001a\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/user/vm/ReplenishMessageViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "accountRepository", "Lcom/xuehai/launcher/user/data/AccountRepository;", "changePhoneFinish", "Landroidx/lifecycle/MutableLiveData;", "Ljava/lang/Void;", "getChangePhoneFinish", "()Landroidx/lifecycle/MutableLiveData;", "replenishFinish", "getReplenishFinish", "userRepository", "Lcom/xuehai/launcher/user/data/UserRepository;", "changeBindPhone", "", "phoneNumber", "", "captcha", "authCode", "changeBindWithTeacher", "commit", "dealWithTeacher", "getCaptcha", "getSmsCode", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ReplenishMessageViewModel extends AbsAndroidViewModel {
    private final AccountRepository accountRepository;
    private final MutableLiveData<Void> changePhoneFinish;
    private final MutableLiveData<Void> replenishFinish;
    private final UserRepository userRepository;

    public ReplenishMessageViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.userRepository = new UserRepository();
        this.accountRepository = new AccountRepository();
        this.replenishFinish = new MutableLiveData<>();
        this.changePhoneFinish = new MutableLiveData<>();
    }

    private final void changeBindWithTeacher(final String phoneNumber, String captcha, String authCode) {
        showProgress("正在提交");
        this.userRepository.changeBindPhoneInfo(phoneNumber, captcha, authCode, new ZCallback<String>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                LiveDataExtKt.set(ReplenishMessageViewModel.this.getShowMessage(), ZStringUtil.format("换绑用户信息失败:\n%s(%s)", errorMsg, Integer.valueOf(errorCode)));
                AbsViewModel.hideProgress$default(ReplenishMessageViewModel.this, 0L, 1, null);
                if (Intrinsics.areEqual("手机验证码不正确", errorMsg)) {
                    BuryDetail.complementedTeacherInfoError("2");
                } else {
                    BuryDetail.complementedTeacherInfoError("3");
                }
            }

            @Override
            public void onNext(String result) {
                BuryDetail.onClick("10191");
                LiveDataExtKt.set(ReplenishMessageViewModel.this.getShowMessage(), ReplenishMessageViewModel.this.getApplication().getResources().getString(R.string.tip_change_phone_msg_success));
                Account latelyAccount = ReplenishMessageViewModel.this.accountRepository.getLatelyAccount();
                if (latelyAccount != null) {
                    String str = phoneNumber;
                    ReplenishMessageViewModel replenishMessageViewModel = ReplenishMessageViewModel.this;
                    latelyAccount.setPhone(PatternUtils.convert(str));
                    replenishMessageViewModel.accountRepository.saveLatelyAccount(latelyAccount);
                }
                LiveDataExtKt.action(ReplenishMessageViewModel.this.getChangePhoneFinish());
            }
        });
    }

    private final void dealWithTeacher(String phoneNumber, String captcha) {
        showProgress("正在提交");
        UserEntity userEntity = new UserEntity();
        userEntity.setMobile(phoneNumber);
        this.userRepository.replenishMessage(userEntity, captcha, new ZCallback<String>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                LiveDataExtKt.set(ReplenishMessageViewModel.this.getShowMessage(), ZStringUtil.format("补全用户信息失败:\n%s(%s)", errorMsg, Integer.valueOf(errorCode)));
                AbsViewModel.hideProgress$default(ReplenishMessageViewModel.this, 0L, 1, null);
                if (Intrinsics.areEqual("手机验证码不正确", errorMsg)) {
                    BuryDetail.complementedTeacherInfoError("2");
                } else {
                    BuryDetail.complementedTeacherInfoError("3");
                }
            }

            @Override
            public void onNext(String result) {
                BuryDetail.onClick("10191");
                LiveDataExtKt.set(ReplenishMessageViewModel.this.getShowMessage(), ReplenishMessageViewModel.this.getApplication().getResources().getString(R.string.tip_replenish_msg_success));
                LiveDataExtKt.action(ReplenishMessageViewModel.this.getReplenishFinish());
            }
        });
    }

    public final void changeBindPhone(String phoneNumber, String captcha, String authCode) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(captcha, "captcha");
        Intrinsics.checkNotNullParameter(authCode, "authCode");
        BuryDetail.onClick("10190");
        if (!TextUtils.isEmpty(phoneNumber) && !TextUtils.isEmpty(captcha)) {
            changeBindWithTeacher(phoneNumber, captcha, authCode);
        } else {
            LiveDataExtKt.set(getShowMessage(), "请填写手机号和验证码！");
            BuryDetail.complementedTeacherInfoError("3");
        }
    }

    public final void commit(String phoneNumber, String captcha) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(captcha, "captcha");
        BuryDetail.onClick("10190");
        if (!TextUtils.isEmpty(phoneNumber) && !TextUtils.isEmpty(captcha)) {
            dealWithTeacher(phoneNumber, captcha);
        } else {
            LiveDataExtKt.set(getShowMessage(), "请填写手机号和验证码！");
            BuryDetail.complementedTeacherInfoError("3");
        }
    }

    public final void getCaptcha(String phoneNumber) {
        if (phoneNumber != null) {
            if (phoneNumber.length() == 0) {
                return;
            }
            BuryDetail.onClick("10193");
            this.userRepository.reqCompletedCode(phoneNumber, new ZCallback<String>() {
                @Override
                public void onCompleted() {
                }

                @Override
                public void onError(int errorCode, String errorMsg) {
                    super.onError(errorCode, errorMsg);
                    LiveDataExtKt.set(ReplenishMessageViewModel.this.getShowMessage(), LResponse.INSTANCE.buildErrorMessage("获取验证码失败", errorMsg, errorCode));
                    if (Intrinsics.areEqual("该手机号已被其它账号使用", errorMsg)) {
                        BuryDetail.complementedUserInfoGetCaptchaFail("0");
                    } else if (Intrinsics.areEqual("手机号码不正确", errorMsg)) {
                        BuryDetail.complementedUserInfoGetCaptchaFail("1");
                    }
                }

                @Override
                public void onNext(String s) {
                    BuryDetail.onClick("10194");
                }
            });
        }
    }

    public final MutableLiveData<Void> getChangePhoneFinish() {
        return this.changePhoneFinish;
    }

    public final MutableLiveData<Void> getReplenishFinish() {
        return this.replenishFinish;
    }

    public final void getSmsCode(String phoneNumber) {
        if (phoneNumber != null) {
            if (phoneNumber.length() == 0) {
                return;
            }
            BuryDetail.onClick("10193");
            this.userRepository.sendMobileCode(new MobileCodeRequest(phoneNumber, 3, false, 4, null)).subscribe(new MyObserver<LResponse>(getCompositeDisposable()) {
                @Override
                public void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onError(e);
                    LiveDataExtKt.set(ReplenishMessageViewModel.this.getShowMessage(), e.getMessage());
                }

                @Override
                public void onNext(LResponse result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    super.onNext((AnonymousClass1) result);
                    BuryDetail.onClick("10194");
                }
            });
        }
    }
}
