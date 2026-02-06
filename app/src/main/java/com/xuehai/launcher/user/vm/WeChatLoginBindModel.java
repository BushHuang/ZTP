package com.xuehai.launcher.user.vm;

import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.download.DownloadManager;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.ResponseException;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.utils.PasswordCheckUtil;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.MobileCodeRequest;
import com.xuehai.launcher.data.entity.SignatureInfo;
import com.xuehai.launcher.data.entity.WeChatBindRequest;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.SingleLiveEvent;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.manager.CheckSpecialPermissionViewModel;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.data.AccountRepository;
import com.xuehai.launcher.user.data.SignatureRepository;
import com.xuehai.launcher.user.data.UserRepository;
import io.reactivex.functions.Action;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u00020\u00122\f\u00101\u001a\b\u0012\u0004\u0012\u00020\"02H\u0002J\u001c\u00103\u001a\u00020\"2\b\u00100\u001a\u0004\u0018\u00010\u00122\b\u00104\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u00105\u001a\u0002062\u0006\u00100\u001a\u00020\u0012H\u0002J(\u00107\u001a\u00020\"2\u0006\u00100\u001a\u00020\u00122\b\u00104\u001a\u0004\u0018\u00010\b2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\"02H\u0002J\b\u00108\u001a\u00020\"H\u0002J\u0010\u00109\u001a\u00020\"2\b\u0010:\u001a\u0004\u0018\u00010;J\u000e\u0010<\u001a\u00020\"2\u0006\u0010=\u001a\u00020>J\u0010\u0010?\u001a\u00020\"2\u0006\u0010@\u001a\u00020AH\u0002J\u000e\u0010B\u001a\u00020\"2\u0006\u00100\u001a\u00020\u0012J \u0010C\u001a\u00020\"2\u0006\u0010D\u001a\u00020\u00182\u0006\u0010E\u001a\u00020\u00182\b\u0010F\u001a\u0004\u0018\u00010;J\u0010\u0010G\u001a\u00020\"2\u0006\u00100\u001a\u00020\u0012H\u0002J\u000e\u0010H\u001a\u00020\"2\u0006\u0010I\u001a\u00020\bJ\u0010\u0010J\u001a\u00020\"2\u0006\u0010K\u001a\u00020\bH\u0002J\u0006\u0010L\u001a\u00020\"J\u000e\u0010M\u001a\u00020\"2\u0006\u0010N\u001a\u00020\u0018J\b\u0010O\u001a\u00020\"H\u0002J\u0006\u0010P\u001a\u00020\"J\u0010\u0010Q\u001a\u00020\"2\u0006\u00100\u001a\u00020\u0012H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/xuehai/launcher/user/vm/WeChatLoginBindModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "accountRepository", "Lcom/xuehai/launcher/user/data/AccountRepository;", "authCode", "", "getAuthCode", "()Ljava/lang/String;", "setAuthCode", "(Ljava/lang/String;)V", "headImgUrl", "Landroidx/lifecycle/MutableLiveData;", "getHeadImgUrl", "()Landroidx/lifecycle/MutableLiveData;", "latelyAccount", "Lcom/xuehai/launcher/common/data/entity/Account;", "getLatelyAccount", "()Lcom/xuehai/launcher/common/data/entity/Account;", "setLatelyAccount", "(Lcom/xuehai/launcher/common/data/entity/Account;)V", "loginType", "", "getLoginType", "()Ljava/lang/Integer;", "setLoginType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "nickName", "getNickName", "showSpecialPermission", "Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "", "getShowSpecialPermission", "()Lcom/xuehai/launcher/data/util/ext/SingleLiveEvent;", "showVerifyDeviceDialog", "getShowVerifyDeviceDialog", "signatureInfo", "Lcom/xuehai/launcher/data/entity/SignatureInfo;", "signatureRepository", "Lcom/xuehai/launcher/user/data/SignatureRepository;", "startReqMobileCode", "getStartReqMobileCode", "userRepository", "Lcom/xuehai/launcher/user/data/UserRepository;", "checkAccountTransition", "account", "doNext", "Lkotlin/Function0;", "checkLoginAccount", "password", "checkLoginReturn", "", "checkPasswordSecurity", "doOnlineConfig", "initExtras", "intent", "Landroid/content/Intent;", "login", "weChatBindRequest", "Lcom/xuehai/launcher/data/entity/WeChatBindRequest;", "loginError", "e", "", "loginSuccess", "onActivityResult", "requestCode", "resultCode", "data", "reqSignatureStatus", "sendMobileCode", "phone", "showReminder", "content", "showUserAgreement", "skipToSignature", "partsStatus", "studentGraduated", "toHome", "verifyLoginSuccess", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WeChatLoginBindModel extends AbsAndroidViewModel {
    private final AccountRepository accountRepository;
    private String authCode;
    private final MutableLiveData<String> headImgUrl;
    private Account latelyAccount;
    private Integer loginType;
    private final MutableLiveData<String> nickName;
    private final SingleLiveEvent<Unit> showSpecialPermission;
    private final SingleLiveEvent<Unit> showVerifyDeviceDialog;
    private SignatureInfo signatureInfo;
    private final SignatureRepository signatureRepository;
    private final SingleLiveEvent<Unit> startReqMobileCode;
    private final UserRepository userRepository;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.vm.WeChatLoginBindModel$loginSuccess$1", f = "WeChatLoginBindModel.kt", i = {}, l = {171}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Account $account;
        int label;

        AnonymousClass1(Account account, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$account = account;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WeChatLoginBindModel.this.new AnonymousClass1(this.$account, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DownloadManager.start();
                SessionData.INSTANCE.setLoginQr(null);
                this.label = 1;
                obj = BuildersKt.withContext(ThreadPlugins.INSTANCE.getIoDispatcher(), new WeChatLoginBindModel$loginSuccess$1$needToSign$1(WeChatLoginBindModel.this, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                WeChatLoginBindModel.this.reqSignatureStatus(this.$account);
            } else {
                WeChatLoginBindModel.this.verifyLoginSuccess(this.$account);
            }
            return Unit.INSTANCE;
        }
    }

    public WeChatLoginBindModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.userRepository = new UserRepository();
        this.accountRepository = new AccountRepository();
        this.nickName = new MutableLiveData<>();
        this.headImgUrl = new MutableLiveData<>();
        this.startReqMobileCode = new SingleLiveEvent<>();
        this.showVerifyDeviceDialog = new SingleLiveEvent<>();
        this.showSpecialPermission = new SingleLiveEvent<>();
        this.signatureRepository = new SignatureRepository();
    }

    private final void checkAccountTransition(Account account, final Function0<Unit> doNext) {
        if (account.isAccountTransition()) {
            String upgradeUsernameMessage = account.getUpgradeUsernameMessage();
            if (!(upgradeUsernameMessage == null || upgradeUsernameMessage.length() == 0)) {
                LiveDataExtKt.set(getTipDialog(), DialogProvider.Builder.message$default(new DialogProvider.Builder(), account.getUpgradeUsernameMessage(), 0, 2, null).cancelable(false).positive(getString(R.string.sure), new Function1<View, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(View view) {
                        invoke2(view);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(View view) {
                        Intrinsics.checkNotNullParameter(view, "it");
                        doNext.invoke();
                    }
                }));
                return;
            }
        }
        doNext.invoke();
    }

    private final void checkLoginAccount(final Account account, String password) {
        if (account == null) {
            loginError(new NullPointerException("未获取到账号信息"));
            return;
        }
        Integer num = this.loginType;
        if (num != null && num.intValue() == 5) {
            checkPasswordSecurity(account, password, new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    final WeChatLoginBindModel weChatLoginBindModel = WeChatLoginBindModel.this;
                    final Account account2 = account;
                    weChatLoginBindModel.checkAccountTransition(account2, new Function0<Unit>() {
                        {
                            super(0);
                        }

                        @Override
                        public Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        public final void invoke2() {
                            weChatLoginBindModel.loginSuccess(account2);
                        }
                    });
                }
            });
        } else {
            loginSuccess(account);
        }
    }

    private final boolean checkLoginReturn(Account account) {
        if (account.isStudentGraduated()) {
            studentGraduated();
            return false;
        }
        this.latelyAccount = account;
        String accountExpireRemindContent = account.getAccountExpireRemindContent();
        if (!(accountExpireRemindContent == null || accountExpireRemindContent.length() == 0)) {
            String accountExpireRemindContent2 = account.getAccountExpireRemindContent();
            Intrinsics.checkNotNullExpressionValue(accountExpireRemindContent2, "account.accountExpireRemindContent");
            showReminder(accountExpireRemindContent2);
            return false;
        }
        if (ClientConfig.INSTANCE.isStudentClient() && !account.isActivated()) {
            SessionData.INSTANCE.markAutoLogin(false);
            LiveDataExtKt.action(this.showVerifyDeviceDialog);
            return false;
        }
        if (CheckSpecialPermissionViewModel.INSTANCE.checkFloatWindowPermission(getApplication())) {
            return true;
        }
        LiveDataExtKt.action(this.showSpecialPermission);
        return false;
    }

    private final void checkPasswordSecurity(Account account, String password, final Function0<Unit> doNext) {
        String str = password;
        if (!(str == null || str.length() == 0) && !PasswordCheckUtil.validateSimple(password)) {
            DialogProvider.Builder builderCancelable = DialogProvider.Builder.message$default(new DialogProvider.Builder().title("账号安全提示"), "你的密码安全强度较弱，为保障账号安全，请修改密码。", 0, 2, null).cancelable(false);
            if (account.needForceModifyPassword()) {
                builderCancelable.positive("立即修改", new Function1<View, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(View view) {
                        invoke2(view);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(View view) {
                        Intrinsics.checkNotNullParameter(view, "it");
                        AbsViewModel.hideProgress$default(WeChatLoginBindModel.this, 0L, 1, null);
                        LiveDataExtKt.set(WeChatLoginBindModel.this.getPostcard(), ZRouter.build("/user/password/modify"));
                    }
                });
                LiveDataExtKt.set(getTipDialog(), builderCancelable);
                return;
            } else if (account.needHintModifyPassword()) {
                builderCancelable.positive("我知道了", new Function1<View, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(View view) {
                        invoke2(view);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(View view) {
                        Intrinsics.checkNotNullParameter(view, "it");
                        doNext.invoke();
                    }
                });
                LiveDataExtKt.set(getTipDialog(), builderCancelable);
                return;
            }
        }
        doNext.invoke();
    }

    private final void doOnlineConfig() {
        if (ClientConfig.INSTANCE.isStudentClient() && DeviceSupportCompat.INSTANCE.isSDKSupport()) {
            PolicyManager.getRestrictionPolicyProxy().allowOTAUpgrade(SessionData.isConfigEnabled("IS_OTA_ENABLED"));
        }
    }

    private static final void m1474login$lambda0(WeChatLoginBindModel weChatLoginBindModel) {
        Intrinsics.checkNotNullParameter(weChatLoginBindModel, "this$0");
        AbsViewModel.hideProgress$default(weChatLoginBindModel, 0L, 1, null);
    }

    private final void loginError(Throwable e) {
        if (!(e instanceof ResponseException)) {
            if (e instanceof DeadObjectException) {
                LiveDataExtKt.set(getShowMessage(), "登录失败:\n请结束平台进程后重试");
                return;
            }
            LiveDataExtKt.set(getShowMessage(), "登录失败:" + e.getMessage());
            return;
        }
        SingleLiveEvent<DialogProvider.Builder> tipDialog = getTipDialog();
        DialogProvider.Builder builder = new DialogProvider.Builder();
        StringBuilder sb = new StringBuilder();
        ResponseException responseException = (ResponseException) e;
        sb.append(responseException.getResponse().getResponseBody());
        sb.append("\n(");
        sb.append(responseException.getResponse().getCode());
        sb.append(')');
        LiveDataExtKt.set(tipDialog, DialogProvider.Builder.positive$default(DialogProvider.Builder.message$default(builder, sb.toString(), 0, 2, null), null, null, 3, null));
    }

    private final void reqSignatureStatus(final Account account) {
        this.signatureInfo = null;
        this.signatureRepository.reqSignatureInfo().subscribe(new MyObserver<SignatureInfo>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                AbsViewModel.hideProgress$default(WeChatLoginBindModel.this, 0L, 1, null);
                LiveDataExtKt.set(WeChatLoginBindModel.this.getTipDialog(), DialogProvider.Builder.positive$default(DialogProvider.Builder.message$default(new DialogProvider.Builder(), "签收信息获取失败" + e.getMessage(), 0, 2, null), null, null, 3, null));
            }

            @Override
            public void onNext(SignatureInfo result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                if (result.isDeviceReceipt() || result.allowLoginUnReceipt()) {
                    WeChatLoginBindModel.this.verifyLoginSuccess(account);
                } else if (!result.needDealProtocol()) {
                    WeChatLoginBindModel.this.skipToSignature(result.getPartsStatus());
                } else {
                    WeChatLoginBindModel.this.signatureInfo = result;
                    WeChatLoginBindModel.this.showUserAgreement();
                }
            }
        });
    }

    private final void showReminder(String content) {
        AbsViewModel.hideProgress$default(this, 0L, 1, null);
        SingleLiveEvent<Postcard> postcard = getPostcard();
        Postcard postcardBuild = ZRouter.build("/user/reminder");
        Bundle bundle = new Bundle();
        bundle.putString("message", content);
        bundle.putString("imageUrl", "https://xuehaifile.oss-cn-hangzhou.aliyuncs.com/HTML/CODE/cli_500px.png");
        postcardBuild.setExtras(bundle);
        postcardBuild.setRequestCode(10012);
        LiveDataExtKt.set(postcard, postcardBuild);
    }

    private final void studentGraduated() {
        MyLog.i("[Lc]::Http", "学生已毕业");
        SingleLiveEvent<Postcard> postcard = getPostcard();
        Postcard postcardBuild = ZRouter.build("/user/graduate");
        postcardBuild.setRequestCode(10014);
        LiveDataExtKt.set(postcard, postcardBuild);
    }

    private final void verifyLoginSuccess(Account account) {
        showProgress("登录成功");
        doOnlineConfig();
        toHome();
    }

    public final String getAuthCode() {
        return this.authCode;
    }

    public final MutableLiveData<String> getHeadImgUrl() {
        return this.headImgUrl;
    }

    public final Account getLatelyAccount() {
        return this.latelyAccount;
    }

    public final Integer getLoginType() {
        return this.loginType;
    }

    public final MutableLiveData<String> getNickName() {
        return this.nickName;
    }

    public final SingleLiveEvent<Unit> getShowSpecialPermission() {
        return this.showSpecialPermission;
    }

    public final SingleLiveEvent<Unit> getShowVerifyDeviceDialog() {
        return this.showVerifyDeviceDialog;
    }

    public final SingleLiveEvent<Unit> getStartReqMobileCode() {
        return this.startReqMobileCode;
    }

    public final void initExtras(Intent intent) {
        this.authCode = intent != null ? intent.getStringExtra("authCode") : null;
        LiveDataExtKt.set(this.nickName, intent != null ? intent.getStringExtra("nickName") : null);
        LiveDataExtKt.set(this.headImgUrl, intent != null ? intent.getStringExtra("headImgUrl") : null);
    }

    public final void login(final WeChatBindRequest weChatBindRequest) {
        Intrinsics.checkNotNullParameter(weChatBindRequest, "weChatBindRequest");
        showProgress("");
        this.loginType = Integer.valueOf(weChatBindRequest.getLoginType());
        this.accountRepository.reqWeChatAppBindLogin(weChatBindRequest).doFinally(new Action() {
            @Override
            public final void run() {
                WeChatLoginBindModel.m1474login$lambda0(this.f$0);
            }
        }).subscribe(new MyObserver<Account>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(WeChatLoginBindModel.this.getShowMessage(), "登录失败: " + e.getMessage());
            }

            @Override
            public void onNext(Account result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                if (WeChatLoginBindModel.this.checkLoginReturn(result)) {
                    WeChatLoginBindModel.this.checkLoginAccount(result, weChatBindRequest.getPassword());
                } else {
                    AbsViewModel.hideProgress$default(WeChatLoginBindModel.this, 0L, 1, null);
                }
            }
        });
    }

    public final void loginSuccess(Account account) {
        Intrinsics.checkNotNullParameter(account, "account");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(account, null), 3, null);
    }

    public final void onActivityResult(int requestCode, int resultCode, Intent data) {
        SignatureInfo signatureInfo;
        AbsViewModel.hideProgress$default(this, 0L, 1, null);
        Account account = this.latelyAccount;
        if (requestCode == 10010) {
            if (!this.signatureRepository.getSignatureStatus().isSignatureFinished() || account == null) {
                return;
            }
            verifyLoginSuccess(account);
            return;
        }
        if (requestCode != 10012) {
            if (requestCode == 10013 && (signatureInfo = this.signatureInfo) != null) {
                skipToSignature(signatureInfo.getPartsStatus());
                return;
            }
            return;
        }
        if (resultCode == -1) {
            if (account != null ? Intrinsics.areEqual((Object) account.getAccountLogin(), (Object) false) : false) {
                return;
            }
            checkLoginAccount(account, this.accountRepository.getLatelyPassword(1));
        }
    }

    public final void sendMobileCode(String phone) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        if (phone.length() == 0) {
            LiveDataExtKt.set(getShowMessage(), getString(R.string.tip_input_phone_number));
        } else {
            LiveDataExtKt.action(this.startReqMobileCode);
            this.userRepository.sendMobileCode(new MobileCodeRequest(phone, 4, false, 4, null)).subscribe(new MyObserver<LResponse>(getCompositeDisposable()) {
                @Override
                public void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onError(e);
                    LiveDataExtKt.set(WeChatLoginBindModel.this.getShowMessage(), "获取验证码失败: " + e.getMessage());
                }
            });
        }
    }

    public final void setAuthCode(String str) {
        this.authCode = str;
    }

    public final void setLatelyAccount(Account account) {
        this.latelyAccount = account;
    }

    public final void setLoginType(Integer num) {
        this.loginType = num;
    }

    public final void showUserAgreement() {
        SingleLiveEvent<Postcard> postcard = getPostcard();
        Postcard postcardBuild = ZRouter.build("/user/agreement");
        Bundle bundle = new Bundle();
        bundle.putString("title", "用户服务协议");
        bundle.putString("url", this.userRepository.getUserAgreementUrls().getUserAgreementUrl());
        postcardBuild.setExtras(bundle);
        postcardBuild.setRequestCode(10013);
        LiveDataExtKt.set(postcard, postcardBuild);
    }

    public final void skipToSignature(int partsStatus) {
        this.signatureInfo = null;
        showProgress("跳转签收");
        SingleLiveEvent<Postcard> postcard = getPostcard();
        Postcard postcard2 = new Postcard("/user/signature");
        postcard2.setRequestCode(10010);
        Bundle bundle = new Bundle();
        bundle.putInt("partsStatus", partsStatus);
        postcard2.setExtras(bundle);
        LiveDataExtKt.set(postcard, postcard2);
    }

    public final void toHome() {
        SessionData.INSTANCE.markAutoLogin(true);
        SingleLiveEvent<Postcard> postcard = getPostcard();
        Postcard postcard2 = new Postcard("/app/home");
        postcard2.setFlags(32768);
        postcard2.setFinish(true);
        LiveDataExtKt.set(postcard, postcard2);
    }
}
