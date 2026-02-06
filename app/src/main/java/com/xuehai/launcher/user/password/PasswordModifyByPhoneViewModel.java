package com.xuehai.launcher.user.password;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.data.util.SecretUtil;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.data.UserRepository;
import com.zaze.utils.ZCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006J\u0006\u0010\u0014\u001a\u00020\u0010J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006J\u0010\u0010\u0017\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/user/password/PasswordModifyByPhoneViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "account", "", "imageCodeData", "Landroidx/lifecycle/MutableLiveData;", "getImageCodeData", "()Landroidx/lifecycle/MutableLiveData;", "userRepository", "Lcom/xuehai/launcher/user/data/UserRepository;", "verifyCodeData", "getVerifyCodeData", "finishVerifyPhone", "", "phoneNumber", "picVerifyCode", "verifyCode", "refreshPicCaptcha", "reqCaptcha", "", "setup", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PasswordModifyByPhoneViewModel extends AbsAndroidViewModel {
    private String account;
    private final MutableLiveData<String> imageCodeData;
    private final UserRepository userRepository;
    private final MutableLiveData<String> verifyCodeData;

    public PasswordModifyByPhoneViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.userRepository = new UserRepository();
        this.imageCodeData = new MutableLiveData<>();
        this.verifyCodeData = new MutableLiveData<>();
    }

    public final void finishVerifyPhone(String phoneNumber, String picVerifyCode, final String verifyCode) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(picVerifyCode, "picVerifyCode");
        Intrinsics.checkNotNullParameter(verifyCode, "verifyCode");
        BuryDetail.onClick("10179");
        if (TextUtils.isEmpty(phoneNumber)) {
            LiveDataExtKt.set(getShowMessage(), getString(R.string.tip_input_phone_number));
            BuryDetail.forgetPasswordPutVerifyInfoResult("1");
        } else if (!StringsKt.equals(picVerifyCode, (String) LiveDataExtKt.get(this.imageCodeData), true)) {
            LiveDataExtKt.set(getShowMessage(), getString(R.string.tip_img_security_code_error));
            BuryDetail.forgetPasswordPutVerifyInfoResult("2");
        } else if (TextUtils.isEmpty(verifyCode)) {
            LiveDataExtKt.set(getShowMessage(), getString(R.string.tip_security_code_empty));
            BuryDetail.forgetPasswordPutVerifyInfoResult("0");
        } else {
            showProgress("验证信息中");
            this.userRepository.checkPhone(this.account, phoneNumber, new ZCallback<String>() {
                @Override
                public void onCompleted() {
                    AbsViewModel.hideProgress$default(PasswordModifyByPhoneViewModel.this, 0L, 1, null);
                }

                @Override
                public void onError(int errorCode, String errorMsg) {
                    super.onError(errorCode, errorMsg);
                    LiveDataExtKt.set(PasswordModifyByPhoneViewModel.this.getShowMessage(), "验证绑定关系发生错误:\n" + errorMsg + '(' + errorCode + ')');
                }

                @Override
                public void onNext(String result) {
                    LiveDataExtKt.set(PasswordModifyByPhoneViewModel.this.getVerifyCodeData(), verifyCode);
                }
            });
        }
    }

    public final MutableLiveData<String> getImageCodeData() {
        return this.imageCodeData;
    }

    public final MutableLiveData<String> getVerifyCodeData() {
        return this.verifyCodeData;
    }

    public final void refreshPicCaptcha() {
        LiveDataExtKt.set(this.imageCodeData, SecretUtil.createRandomText(4));
    }

    public final boolean reqCaptcha(String phoneNumber, String picVerifyCode) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(picVerifyCode, "picVerifyCode");
        BuryDetail.onClick("10177");
        if (TextUtils.isEmpty(picVerifyCode)) {
            LiveDataExtKt.set(getShowMessage(), getString(R.string.tip_input_phone_number));
            BuryDetail.forgetPasswordGetCaptchaResultFail("0");
            return false;
        }
        if (StringsKt.equals(picVerifyCode, (String) LiveDataExtKt.get(this.imageCodeData), true)) {
            this.userRepository.reqVerifyCode(this.account, phoneNumber, new ZCallback<String>() {
                @Override
                public void onCompleted() {
                }

                @Override
                public void onError(int errorCode, String errorMsg) {
                    super.onError(errorCode, errorMsg);
                    LiveDataExtKt.set(PasswordModifyByPhoneViewModel.this.getShowMessage(), LResponse.INSTANCE.buildErrorMessage("手机验证码获取失败", errorMsg, errorCode));
                    BuryDetail.forgetPasswordGetCaptchaResultFail(Intrinsics.areEqual("未使用该手机号", errorMsg) ? "2" : "3");
                }

                @Override
                public void onNext(String result) {
                    BuryDetail.onClick("10178");
                }
            });
            return true;
        }
        LiveDataExtKt.set(getShowMessage(), getString(R.string.tip_img_security_code_error));
        BuryDetail.forgetPasswordGetCaptchaResultFail("1");
        return false;
    }

    public final void setup(String account) {
        this.account = account;
    }
}
