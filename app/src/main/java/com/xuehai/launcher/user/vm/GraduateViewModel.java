package com.xuehai.launcher.user.vm;

import android.app.Application;
import android.os.Bundle;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.StudentGraduatedToken;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.SingleLiveEvent;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.user.data.UserRepository;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0014\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\u0006\u0010\r\u001a\u00020\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/user/vm/GraduateViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "userRepository", "Lcom/xuehai/launcher/user/data/UserRepository;", "executeResetFactory", "", "token", "", "toDeveloper", "", "verifyStudentGraduated", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class GraduateViewModel extends AbsAndroidViewModel {
    private final UserRepository userRepository;

    public GraduateViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.userRepository = new UserRepository();
    }

    private final boolean executeResetFactory(String token) {
        boolean zResetFactory = PolicyManager.getDevicePolicyProxy().resetFactory(token);
        if (zResetFactory) {
            showProgress("正在恢复出厂设置");
        } else {
            toDeveloper$default(this, null, 1, null);
        }
        return zResetFactory;
    }

    private final void toDeveloper(String token) {
        SingleLiveEvent<Postcard> postcard = getPostcard();
        Postcard postcard2 = new Postcard("/app/developer");
        Bundle bundle = new Bundle();
        if (token != null) {
            bundle.putString("token", token);
        }
        postcard2.setExtras(bundle);
        LiveDataExtKt.set(postcard, postcard2);
        LiveDataExtKt.action(getFinish());
    }

    static void toDeveloper$default(GraduateViewModel graduateViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        graduateViewModel.toDeveloper(str);
    }

    private static final Object m1459verifyStudentGraduated$lambda0(GraduateViewModel graduateViewModel, StudentGraduatedToken studentGraduatedToken) {
        Intrinsics.checkNotNullParameter(graduateViewModel, "this$0");
        Intrinsics.checkNotNullParameter(studentGraduatedToken, "result");
        if (!studentGraduatedToken.isStudentGraduated()) {
            LiveDataExtKt.set(graduateViewModel.getShowMessage(), "毕业状态发生变化，请重新登录。");
            return Unit.INSTANCE;
        }
        String devToken = studentGraduatedToken.getDevToken();
        if (devToken == null) {
            devToken = "";
        }
        return Boolean.valueOf(graduateViewModel.executeResetFactory(devToken));
    }

    private static final void m1460verifyStudentGraduated$lambda1(GraduateViewModel graduateViewModel) {
        Intrinsics.checkNotNullParameter(graduateViewModel, "this$0");
        AbsViewModel.hideProgress$default(graduateViewModel, 0L, 1, null);
        LiveDataExtKt.action(graduateViewModel.getFinish());
    }

    public final void verifyStudentGraduated() {
        showProgress("正在验证设备");
        this.userRepository.reqStudentGraduatedInfo().observeOn(ThreadPlugins.multiScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return GraduateViewModel.m1459verifyStudentGraduated$lambda0(this.f$0, (StudentGraduatedToken) obj);
            }
        }).observeOn(AndroidSchedulers.mainThread()).doFinally(new Action() {
            @Override
            public final void run() {
                GraduateViewModel.m1460verifyStudentGraduated$lambda1(this.f$0);
            }
        }).subscribe(new MyObserver<Object>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(GraduateViewModel.this.getShowMessage(), "毕业状态验证错误：" + e.getMessage());
            }
        });
    }
}
