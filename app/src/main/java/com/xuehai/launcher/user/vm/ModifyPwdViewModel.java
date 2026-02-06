package com.xuehai.launcher.user.vm;

import android.app.Application;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyLogoutObserver;
import com.xuehai.launcher.user.LoginUtil;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.data.AccountRepository;
import com.xuehai.launcher.user.data.UserRepository;
import com.xuehai.launcher.user.password.PasswordSetState;
import com.xuehai.launcher.user.vm.ModifyPwdViewModel;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import io.reactivex.functions.Action;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u001cJ*\u0010%\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u001c2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010'H\u0002J\u0016\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\u001cJ \u0010+\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u001cH\u0002R\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R.\u0010\u0019\u001a\"\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001aj\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c`\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/xuehai/launcher/user/vm/ModifyPwdViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_enableState", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "_newPasswordAgainSetState", "Lcom/xuehai/launcher/user/password/PasswordSetState;", "_newPasswordSetState", "_oldPasswordSetState", "accountRepository", "Lcom/xuehai/launcher/user/data/AccountRepository;", "enableState", "Landroidx/lifecycle/LiveData;", "getEnableState", "()Landroidx/lifecycle/LiveData;", "newPasswordAgainSetState", "getNewPasswordAgainSetState", "newPasswordSetState", "getNewPasswordSetState", "oldPasswordSetState", "getOldPasswordSetState", "passwordMap", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "userRepository", "Lcom/xuehai/launcher/user/data/UserRepository;", "commit", "", "oldPassword", "newPassword", "reviewPassword", "modify", "tenants", "", "passwordChange", "index", "str", "verifyPassword", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ModifyPwdViewModel extends AbsAndroidViewModel {
    private MutableLiveData<Boolean> _enableState;
    private MutableLiveData<PasswordSetState> _newPasswordAgainSetState;
    private MutableLiveData<PasswordSetState> _newPasswordSetState;
    private MutableLiveData<PasswordSetState> _oldPasswordSetState;
    private final AccountRepository accountRepository;
    private final LiveData<Boolean> enableState;
    private final LiveData<PasswordSetState> newPasswordAgainSetState;
    private final LiveData<PasswordSetState> newPasswordSetState;
    private final LiveData<PasswordSetState> oldPasswordSetState;
    private final HashMap<Integer, String> passwordMap;
    private final UserRepository userRepository;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/xuehai/launcher/user/vm/ModifyPwdViewModel$modify$1", "Lcom/zaze/utils/ZCallback;", "", "onCompleted", "", "onError", "errorCode", "", "errorMsg", "onNext", "result", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AnonymousClass1 extends ZCallback<String> {
        AnonymousClass1() {
        }

        private static final void m1462onNext$lambda0(ModifyPwdViewModel modifyPwdViewModel) {
            Intrinsics.checkNotNullParameter(modifyPwdViewModel, "this$0");
            AbsViewModel.hideProgress$default(modifyPwdViewModel, 0L, 1, null);
            LiveDataExtKt.action(modifyPwdViewModel.getFinish());
        }

        private static final void m1463onNext$lambda1(ModifyPwdViewModel modifyPwdViewModel) {
            Intrinsics.checkNotNullParameter(modifyPwdViewModel, "this$0");
            AbsViewModel.hideProgress$default(modifyPwdViewModel, 0L, 1, null);
        }

        @Override
        public void onCompleted() {
        }

        @Override
        public void onError(int errorCode, String errorMsg) {
            super.onError(errorCode, errorMsg);
            LiveDataExtKt.set(ModifyPwdViewModel.this.getShowMessage(), LResponse.INSTANCE.buildErrorMessage("修改密码失败", errorMsg, errorCode));
            AbsViewModel.hideProgress$default(ModifyPwdViewModel.this, 0L, 1, null);
            if (Intrinsics.areEqual("原密码不正确", errorMsg)) {
                BuryDetail.changePasswordError("0");
            } else {
                BuryDetail.changePasswordError("3");
            }
        }

        @Override
        public void onNext(String result) {
            LiveDataExtKt.set(ModifyPwdViewModel.this.getShowMessage(), ModifyPwdViewModel.this.getString(R.string.tip_reset_new_pwd_success));
            BuryDetail.onClick("10196");
            Observable observableUserLogout$default = AccountRepository.userLogout$default(ModifyPwdViewModel.this.accountRepository, false, false, false, 5, null);
            final ModifyPwdViewModel modifyPwdViewModel = ModifyPwdViewModel.this;
            Observable observableDoOnComplete = observableUserLogout$default.doOnComplete(new Action() {
                @Override
                public final void run() {
                    ModifyPwdViewModel.AnonymousClass1.m1462onNext$lambda0(modifyPwdViewModel);
                }
            });
            final ModifyPwdViewModel modifyPwdViewModel2 = ModifyPwdViewModel.this;
            observableDoOnComplete.doFinally(new Action() {
                @Override
                public final void run() {
                    ModifyPwdViewModel.AnonymousClass1.m1463onNext$lambda1(modifyPwdViewModel2);
                }
            }).subscribe(new MyLogoutObserver(ModifyPwdViewModel.this.getCompositeDisposable()));
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.vm.ModifyPwdViewModel$passwordChange$1", f = "ModifyPwdViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final int $index;
        int label;

        AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$index = i;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ModifyPwdViewModel.this.new AnonymousClass1(this.$index, continuation);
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
            String str = (String) ModifyPwdViewModel.this.passwordMap.get(Boxing.boxInt(0));
            String str2 = (String) ModifyPwdViewModel.this.passwordMap.get(Boxing.boxInt(1));
            String str3 = (String) ModifyPwdViewModel.this.passwordMap.get(Boxing.boxInt(2));
            String str4 = str;
            if (str4 == null || str4.length() == 0) {
                LiveDataExtKt.set(ModifyPwdViewModel.this._oldPasswordSetState, PasswordSetState.PasswordEmpty.INSTANCE);
            } else {
                String password = SessionData.getPassword();
                if (this.$index == 0 && str.length() < password.length()) {
                    ModifyPwdViewModel.this._oldPasswordSetState.setValue(PasswordSetState.PasswordShort.INSTANCE);
                } else if (Intrinsics.areEqual(str, password)) {
                    ModifyPwdViewModel.this._oldPasswordSetState.setValue(PasswordSetState.PasswordMatched.INSTANCE);
                } else {
                    ModifyPwdViewModel.this._oldPasswordSetState.setValue(PasswordSetState.PasswordOldError.INSTANCE);
                }
            }
            String str5 = str2;
            if (str5 == null || str5.length() == 0) {
                ModifyPwdViewModel.this._newPasswordSetState.setValue(PasswordSetState.PasswordEmpty.INSTANCE);
            } else if (!LoginUtil.checkPwdFormat(str2, false)) {
                ModifyPwdViewModel.this._newPasswordSetState.setValue(PasswordSetState.PasswordFormatError.INSTANCE);
            } else if (Intrinsics.areEqual(str2, str)) {
                ModifyPwdViewModel.this._newPasswordSetState.setValue(PasswordSetState.PasswordNewEqualsOldError.INSTANCE);
            } else {
                ModifyPwdViewModel.this._newPasswordSetState.setValue(PasswordSetState.PasswordMatched.INSTANCE);
            }
            String str6 = str3;
            if (str6 == null || str6.length() == 0) {
                ModifyPwdViewModel.this._newPasswordAgainSetState.setValue(PasswordSetState.PasswordEmpty.INSTANCE);
            } else if (this.$index == 2) {
                if (!(str5 == null || str5.length() == 0) && str3.length() < str2.length()) {
                    ModifyPwdViewModel.this._newPasswordAgainSetState.setValue(PasswordSetState.PasswordShort.INSTANCE);
                }
            } else if (Intrinsics.areEqual(str3, str2)) {
                ModifyPwdViewModel.this._newPasswordAgainSetState.setValue(PasswordSetState.PasswordMatched.INSTANCE);
            } else {
                ModifyPwdViewModel.this._newPasswordAgainSetState.setValue(PasswordSetState.PasswordDiffError.INSTANCE);
            }
            if (Intrinsics.areEqual(ModifyPwdViewModel.this.getOldPasswordSetState().getValue(), PasswordSetState.PasswordMatched.INSTANCE) && Intrinsics.areEqual(ModifyPwdViewModel.this.getNewPasswordSetState().getValue(), PasswordSetState.PasswordMatched.INSTANCE) && Intrinsics.areEqual(ModifyPwdViewModel.this.getNewPasswordAgainSetState().getValue(), PasswordSetState.PasswordMatched.INSTANCE)) {
                LiveDataExtKt.set(ModifyPwdViewModel.this._enableState, Boxing.boxBoolean(true));
            } else {
                LiveDataExtKt.set(ModifyPwdViewModel.this._enableState, Boxing.boxBoolean(false));
            }
            return Unit.INSTANCE;
        }
    }

    public ModifyPwdViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.userRepository = new UserRepository();
        this.accountRepository = new AccountRepository();
        this.passwordMap = new HashMap<>();
        MutableLiveData<PasswordSetState> mutableLiveData = new MutableLiveData<>(PasswordSetState.PasswordMatched.INSTANCE);
        this._oldPasswordSetState = mutableLiveData;
        this.oldPasswordSetState = mutableLiveData;
        MutableLiveData<PasswordSetState> mutableLiveData2 = new MutableLiveData<>(PasswordSetState.PasswordMatched.INSTANCE);
        this._newPasswordSetState = mutableLiveData2;
        this.newPasswordSetState = mutableLiveData2;
        MutableLiveData<PasswordSetState> mutableLiveData3 = new MutableLiveData<>(PasswordSetState.PasswordMatched.INSTANCE);
        this._newPasswordAgainSetState = mutableLiveData3;
        this.newPasswordAgainSetState = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>(false);
        this._enableState = mutableLiveData4;
        this.enableState = mutableLiveData4;
    }

    private final void modify(String oldPassword, String newPassword, List<String> tenants) {
        showProgress("");
        this.userRepository.modifyPassword(oldPassword, newPassword, tenants, new AnonymousClass1());
    }

    static void modify$default(ModifyPwdViewModel modifyPwdViewModel, String str, String str2, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            list = null;
        }
        modifyPwdViewModel.modify(str, str2, list);
    }

    private final boolean verifyPassword(String oldPassword, String newPassword, String reviewPassword) {
        if (TextUtils.isEmpty(oldPassword)) {
            LiveDataExtKt.set(getShowMessage(), "原密码不能为空!");
            BuryDetail.changePasswordError("0");
            return true;
        }
        if (!LoginUtil.checkPwdFormat$default(newPassword, false, 2, null)) {
            BuryDetail.changePasswordError("2");
            return true;
        }
        if (TextUtils.isEmpty(reviewPassword)) {
            LiveDataExtKt.set(getShowMessage(), "请再次输入密码!");
            BuryDetail.changePasswordError("2");
            return true;
        }
        if (Intrinsics.areEqual(newPassword, reviewPassword)) {
            return false;
        }
        LiveDataExtKt.set(getShowMessage(), "两次输入的密码不同, 请确认！");
        BuryDetail.changePasswordError("1");
        return true;
    }

    public final void commit(final String oldPassword, final String newPassword, String reviewPassword) {
        Intrinsics.checkNotNullParameter(oldPassword, "oldPassword");
        Intrinsics.checkNotNullParameter(newPassword, "newPassword");
        Intrinsics.checkNotNullParameter(reviewPassword, "reviewPassword");
        BuryDetail.onClick("10195");
        if (verifyPassword(oldPassword, newPassword, reviewPassword)) {
            return;
        }
        final HashSet hashSet = CollectionsKt.toHashSet(this.userRepository.getTenants());
        hashSet.remove(SessionData.getPlatformMode());
        if (hashSet.size() <= 0) {
            modify$default(this, oldPassword, newPassword, null, 4, null);
            return;
        }
        String launcherShowName = ClientConfig.INSTANCE.getLauncherShowName((String) CollectionsKt.toList(hashSet).get(0));
        LiveDataExtKt.set(getTipDialog(), DialogProvider.Builder.message$default(new DialogProvider.Builder(), "已绑定" + launcherShowName + "账号，是否同时修改" + launcherShowName + "账号密码", 0, 2, null).negative("同时修改密码", new Function1<View, Unit>() {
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
                ModifyPwdViewModel.this.modify(oldPassword, newPassword, CollectionsKt.toList(hashSet));
            }
        }).positive("仅修改当前密码", new Function1<View, Unit>() {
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
                ModifyPwdViewModel.modify$default(ModifyPwdViewModel.this, oldPassword, newPassword, null, 4, null);
            }
        }));
    }

    public final LiveData<Boolean> getEnableState() {
        return this.enableState;
    }

    public final LiveData<PasswordSetState> getNewPasswordAgainSetState() {
        return this.newPasswordAgainSetState;
    }

    public final LiveData<PasswordSetState> getNewPasswordSetState() {
        return this.newPasswordSetState;
    }

    public final LiveData<PasswordSetState> getOldPasswordSetState() {
        return this.oldPasswordSetState;
    }

    public final void passwordChange(int index, String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        this.passwordMap.put(Integer.valueOf(index), str);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(index, null), 3, null);
    }
}
