package com.xuehai.launcher.user.login;

import androidx.activity.result.ActivityResult;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.qr.LoginQr;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.SingleLiveEvent;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.user.data.AccountRepository;
import com.xuehai.launcher.user.data.UserRepository;
import com.xuehai.launcher.user.utils.QrUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0006\u0010\u001a\u001a\u00020\u0017J\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/user/login/LoginByAccountViewModel;", "Lcom/xuehai/launcher/common/base/AbsViewModel;", "()V", "accountNameData", "Landroidx/lifecycle/MutableLiveData;", "", "getAccountNameData", "()Landroidx/lifecycle/MutableLiveData;", "accountRepository", "Lcom/xuehai/launcher/user/data/AccountRepository;", "loginAction", "Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "", "getLoginAction", "()Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "passwordData", "getPasswordData", "rememberPasswordStatus", "", "getRememberPasswordStatus", "userRepository", "Lcom/xuehai/launcher/user/data/UserRepository;", "changeRememberPwdStatus", "", "deviceIdentify", "authCode", "loadLocalData", "qrScannerResult", "activityResult", "Landroidx/activity/result/ActivityResult;", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LoginByAccountViewModel extends AbsViewModel {
    private final AccountRepository accountRepository = new AccountRepository();
    private final UserRepository userRepository = new UserRepository();
    private final MutableLiveData<String> accountNameData = new MutableLiveData<>();
    private final MutableLiveData<String> passwordData = new MutableLiveData<>();
    private final SingleLiveEvent<Object> loginAction = new SingleLiveEvent<>();
    private final MutableLiveData<Boolean> rememberPasswordStatus = new MutableLiveData<>();

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.login.LoginByAccountViewModel$loadLocalData$1", f = "LoginByAccountViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoginByAccountViewModel.this.new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LoginByAccountViewModel.this.showProgress("");
            LiveDataExtKt.set(LoginByAccountViewModel.this.getAccountNameData(), LoginByAccountViewModel.this.accountRepository.getLatelyAccountName(1));
            boolean zIsRememberPassword = LoginByAccountViewModel.this.userRepository.isRememberPassword();
            LiveDataExtKt.set(LoginByAccountViewModel.this.getRememberPasswordStatus(), Boxing.boxBoolean(zIsRememberPassword));
            if (zIsRememberPassword) {
                LiveDataExtKt.set(LoginByAccountViewModel.this.getPasswordData(), LoginByAccountViewModel.this.accountRepository.getLatelyPassword(1));
            } else {
                LiveDataExtKt.set(LoginByAccountViewModel.this.getPasswordData(), "");
            }
            AbsViewModel.hideProgress$default(LoginByAccountViewModel.this, 0L, 1, null);
            return Unit.INSTANCE;
        }
    }

    private final void deviceIdentify(String authCode) {
        showProgress("正在认证设备...");
        ModelFactory.getSystemModel().deviceIdentify(authCode).subscribe(new MyObserver<LResponse>(getCompositeDisposable()) {
            @Override
            public void onComplete() {
                super.onComplete();
                AbsViewModel.hideProgress$default(LoginByAccountViewModel.this, 0L, 1, null);
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(LoginByAccountViewModel.this.getShowMessage(), "认证设备失败 : " + e.getMessage());
            }

            @Override
            public void onNext(LResponse result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                if (result.isSuccessful()) {
                    LiveDataExtKt.set(LoginByAccountViewModel.this.getShowMessage(), "认证设备成功");
                    return;
                }
                LiveDataExtKt.set(LoginByAccountViewModel.this.getShowMessage(), "认证设备失败 : " + result.getResponseBody() + '(' + result.getCode() + ')');
            }
        });
    }

    public final void changeRememberPwdStatus() {
        MutableLiveData<Boolean> mutableLiveData = this.rememberPasswordStatus;
        Boolean value = mutableLiveData.getValue();
        if (value == null) {
            value = false;
        }
        mutableLiveData.setValue(Boolean.valueOf(!value.booleanValue()));
        this.userRepository.updateRememberPasswordStatus(this.rememberPasswordStatus.getValue());
    }

    public final MutableLiveData<String> getAccountNameData() {
        return this.accountNameData;
    }

    public final SingleLiveEvent<Object> getLoginAction() {
        return this.loginAction;
    }

    public final MutableLiveData<String> getPasswordData() {
        return this.passwordData;
    }

    public final MutableLiveData<Boolean> getRememberPasswordStatus() {
        return this.rememberPasswordStatus;
    }

    public final void loadLocalData() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), ThreadPlugins.INSTANCE.getIoDispatcher(), null, new AnonymousClass1(null), 2, null);
    }

    public final void qrScannerResult(ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        boolean z = true;
        AbsViewModel.hideProgress$default(this, 0L, 1, null);
        LoginQr loginQrOnActivityResult = QrUtil.onActivityResult(activityResult);
        if (loginQrOnActivityResult != null) {
            if (loginQrOnActivityResult.isDemoMachine()) {
                String authCode = loginQrOnActivityResult.getAuthCode();
                Intrinsics.checkNotNullExpressionValue(authCode, "loginQr.authCode");
                deviceIdentify(authCode);
                return;
            }
            LiveDataExtKt.set(this.accountNameData, loginQrOnActivityResult.getAccount());
            String password = loginQrOnActivityResult.getPassword();
            if (password != null && password.length() != 0) {
                z = false;
            }
            if (!z) {
                LiveDataExtKt.set(this.passwordData, loginQrOnActivityResult.getPassword());
            }
            SessionData.INSTANCE.setLoginQr(loginQrOnActivityResult);
        }
    }
}
