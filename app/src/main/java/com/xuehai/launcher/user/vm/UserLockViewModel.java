package com.xuehai.launcher.user.vm;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.user.data.AccountRepository;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/user/vm/UserLockViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "accountRepository", "Lcom/xuehai/launcher/user/data/AccountRepository;", "userLockedDeviceId", "", "getUserLockedDeviceId", "()Ljava/lang/String;", "setUserLockedDeviceId", "(Ljava/lang/String;)V", "userLockedStatusData", "Landroidx/lifecycle/MutableLiveData;", "", "getUserLockedStatusData", "()Landroidx/lifecycle/MutableLiveData;", "changeLockStatus", "", "loadData", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserLockViewModel extends AbsAndroidViewModel {
    private final AccountRepository accountRepository;
    private String userLockedDeviceId;
    private final MutableLiveData<Boolean> userLockedStatusData;

    public UserLockViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.accountRepository = new AccountRepository();
        this.userLockedStatusData = new MutableLiveData<>();
    }

    private static final Unit m1472loadData$lambda0(UserLockViewModel userLockViewModel, String str) {
        Intrinsics.checkNotNullParameter(userLockViewModel, "this$0");
        Intrinsics.checkNotNullParameter(str, "it");
        userLockViewModel.userLockedDeviceId = str;
        return Unit.INSTANCE;
    }

    private static final void m1473loadData$lambda1(UserLockViewModel userLockViewModel) {
        Intrinsics.checkNotNullParameter(userLockViewModel, "this$0");
        MutableLiveData<Boolean> mutableLiveData = userLockViewModel.userLockedStatusData;
        String str = userLockViewModel.userLockedDeviceId;
        LiveDataExtKt.set(mutableLiveData, Boolean.valueOf(!(str == null || str.length() == 0)));
        AbsViewModel.hideProgress$default(userLockViewModel, 0L, 1, null);
    }

    public final void changeLockStatus() {
        Boolean bool = (Boolean) LiveDataExtKt.get(this.userLockedStatusData);
        final boolean z = !(bool != null ? bool.booleanValue() : false);
        this.accountRepository.changeAccountLockStatus(z).subscribe(new MyObserver<Boolean>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(UserLockViewModel.this.getShowMessage(), e.getMessage());
                UserLockViewModel.this.loadData();
            }

            @Override
            public void onNext(Object obj) {
                onNext(((Boolean) obj).booleanValue());
            }

            public void onNext(boolean result) {
                super.onNext((AnonymousClass1) Boolean.valueOf(result));
                LiveDataExtKt.set(UserLockViewModel.this.getUserLockedStatusData(), Boolean.valueOf(z));
            }
        });
    }

    public final String getUserLockedDeviceId() {
        return this.userLockedDeviceId;
    }

    public final MutableLiveData<Boolean> getUserLockedStatusData() {
        return this.userLockedStatusData;
    }

    public final void loadData() {
        showProgress("");
        this.accountRepository.getAccountLockedDevice().map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserLockViewModel.m1472loadData$lambda0(this.f$0, (String) obj);
            }
        }).doFinally(new Action() {
            @Override
            public final void run() {
                UserLockViewModel.m1473loadData$lambda1(this.f$0);
            }
        }).subscribe(new MyObserver(getCompositeDisposable()));
    }

    public final void setUserLockedDeviceId(String str) {
        this.userLockedDeviceId = str;
    }
}
