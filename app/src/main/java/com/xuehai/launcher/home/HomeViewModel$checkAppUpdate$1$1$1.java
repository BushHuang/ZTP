package com.xuehai.launcher.home;

import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.common.model.AppUpdateModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.util.TraceHelper;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.service.ServiceStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$checkAppUpdate$1$1$1", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class HomeViewModel$checkAppUpdate$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final ServiceStatus $it;
    int label;
    final HomeViewModel this$0;

    HomeViewModel$checkAppUpdate$1$1$1(HomeViewModel homeViewModel, ServiceStatus serviceStatus, Continuation<? super HomeViewModel$checkAppUpdate$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = homeViewModel;
        this.$it = serviceStatus;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeViewModel$checkAppUpdate$1$1$1(this.this$0, this.$it, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeViewModel$checkAppUpdate$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MyLog.i("[Lc]::", "正在检查应用更新状态...");
        TraceHelper.beginSection("检查应用更新状态");
        AppUpdateModel appUpdateModel = ModelFactory.getAppUpdateModel();
        final HomeViewModel homeViewModel = this.this$0;
        Function2<Float, String, Unit> function2 = new Function2<Float, String, Unit>() {
            {
                super(2);
            }

            @Override
            public Unit invoke(Float f, String str) {
                invoke(f.floatValue(), str);
                return Unit.INSTANCE;
            }

            public final void invoke(float f, String str) {
                LiveDataExtKt.set(homeViewModel.getProgress(), str);
            }
        };
        final HomeViewModel homeViewModel2 = this.this$0;
        Function0<Unit> function0 = new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                homeViewModel2.stopRestoreUpdateSelfMonitor();
                homeViewModel2.checkUpdateRequestDone = true;
                if (homeViewModel2.forbiddenRequestDone) {
                    AbsViewModel.hideProgress$default(homeViewModel2, 0L, 1, null);
                }
                TraceHelper.endSection("检查应用更新状态");
            }
        };
        final HomeViewModel homeViewModel3 = this.this$0;
        final ServiceStatus serviceStatus = this.$it;
        appUpdateModel.updateAllApps(function2, function0, new Function3<AppUpdateTask, String, String, Unit>() {
            {
                super(3);
            }

            @Override
            public Unit invoke(AppUpdateTask appUpdateTask, String str, String str2) {
                invoke2(appUpdateTask, str, str2);
                return Unit.INSTANCE;
            }

            public final void invoke2(AppUpdateTask appUpdateTask, String str, String str2) {
                Intrinsics.checkNotNullParameter(str, "errorMsg");
                Intrinsics.checkNotNullParameter(str2, "packageName");
                TraceHelper.endSection("检查应用更新状态");
                homeViewModel3.onZTYOrMDMUpdateError(appUpdateTask, str, str2);
                homeViewModel3.checkUpdateRequestDone = true;
                if (homeViewModel3.forbiddenRequestDone) {
                    AbsViewModel.hideProgress$default(homeViewModel3, 0L, 1, null);
                }
                if (Intrinsics.areEqual(ClientConfig.INSTANCE.getPackageName(), str2) || Intrinsics.areEqual(ClientConfig.INSTANCE.getMdmPackageName(), str2)) {
                    MyLog.i("[Lc]::App", "平台更新失败: " + str2 + " -> " + serviceStatus);
                    homeViewModel3.startRestoreUpdateSelfMonitor();
                }
            }
        });
        return Unit.INSTANCE;
    }
}
