package com.xuehai.launcher.application;

import android.view.View;
import com.xuehai.launcher.application.data.AppRepository;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.sdk.proxy.ApplicationPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MySingleObserver;
import com.zaze.utils.FileUtil;
import io.reactivex.Single;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class ApplicationLikeApp$getDebug$1$10 extends Lambda implements Function1<View, Unit> {
    public static final ApplicationLikeApp$getDebug$1$10 INSTANCE = new ApplicationLikeApp$getDebug$1$10();

    ApplicationLikeApp$getDebug$1$10() {
        super(1);
    }

    private static final List m322invoke$lambda0() {
        return new AppRepository().getUserNeedInstallAppList();
    }

    private static final Unit m323invoke$lambda1(List list) {
        Intrinsics.checkNotNullParameter(list, "appList");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AppInfo appInfo = (AppInfo) it.next();
            if (!Intrinsics.areEqual(appInfo.getPackageName(), "com.xuehai.settings")) {
                ApplicationPolicyProxy applicationPolicyProxy = PolicyManager.getApplicationPolicyProxy();
                String packageName = appInfo.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "app.packageName");
                applicationPolicyProxy.uninstallApplication(packageName);
            }
        }
        String str = FilePath.DOWNLOAD_DIR;
        Intrinsics.checkNotNullExpressionValue(str, "DOWNLOAD_DIR");
        FileUtil.deleteFile(str);
        return Unit.INSTANCE;
    }

    @Override
    public Unit invoke(View view) {
        invoke2(view);
        return Unit.INSTANCE;
    }

    public final void invoke2(View view) {
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
        MyLog.i("[Lc]::Debug", "正在卸载....");
        Single.fromCallable(new Callable() {
            @Override
            public final Object call() {
                return ApplicationLikeApp$getDebug$1$10.m322invoke$lambda0();
            }
        }).subscribeOn(ThreadPlugins.ioScheduler()).observeOn(ThreadPlugins.installScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return ApplicationLikeApp$getDebug$1$10.m323invoke$lambda1((List) obj);
            }
        }).doFinally(new Action() {
            @Override
            public final void run() {
                MyLog.i("[Lc]::Debug", "卸载结束");
            }
        }).subscribe(new MySingleObserver<Unit>() {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                MyLog.e("[Lc]::Debug", "卸载失败!");
            }

            @Override
            public void onSuccess(Unit result) {
                Intrinsics.checkNotNullParameter(result, "result");
                MyLog.i("[Lc]::Debug", "卸载成功!");
            }
        });
    }
}
