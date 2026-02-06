package com.xuehai.launcher.application;

import android.content.Intent;
import android.view.View;
import com.xuehai.launcher.application.receiver.KeepRunningTimeReceiver;
import com.xuehai.launcher.application.receiver.PackageReceiver;
import com.xuehai.launcher.application.storage.AppStorageService;
import com.xuehai.launcher.application.util.AppTaskPlugins;
import com.xuehai.launcher.application.util.AppUpdateManager;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.common.download.DownloadManager;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.ApplicationPolicyProxy;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.receiver.ScreenReceiver;
import com.xuehai.launcher.component.receiver.ScreenState;
import com.xuehai.launcher.data.util.ActivityUtil;
import com.xuehai.launcher.data.util.plugins.LooperTask;
import com.xuehai.launcher.data.util.plugins.TaskPlugins;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.library.network.traffic.AnalyzeTrafficCompat;
import com.xuehai.launcher.library.network.ui.impl.NetworkStatsActivity;
import com.xuehai.launcher.router.ApplicationLike;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.zaze.utils.FileUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000/\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0006\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\b0\u0007H\u0016J\b\u0010\r\u001a\u00020\fH\u0016R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/application/ApplicationLikeApp;", "Lcom/xuehai/launcher/router/ApplicationLike;", "()V", "analyzeTrafficTask", "com/xuehai/launcher/application/ApplicationLikeApp$analyzeTrafficTask$1", "Lcom/xuehai/launcher/application/ApplicationLikeApp$analyzeTrafficTask$1;", "getDebug", "", "Lkotlin/Pair;", "", "Lkotlin/Function1;", "Landroid/view/View;", "", "onCreateOnMainProcess", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ApplicationLikeApp extends ApplicationLike {
    private final ApplicationLikeApp$analyzeTrafficTask$1 analyzeTrafficTask = new LooperTask() {
        @Override
        public void run() {
            AnalyzeTrafficCompat.getInstance().getDayNetworkTraffic();
        }
    };

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.application.ApplicationLikeApp$onCreateOnMainProcess$1", f = "ApplicationLikeApp.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (ScreenReceiver.INSTANCE.getScreenState().collect(new FlowCollector() {
                    public final Object emit(ScreenState screenState, Continuation<? super Unit> continuation) {
                        if (!Intrinsics.areEqual(screenState, ScreenState.ScreenOn.INSTANCE)) {
                            if (Intrinsics.areEqual(screenState, ScreenState.ScreenOff.INSTANCE)) {
                                MyLog.i("[Lc]::Debug", "屏幕解锁, 检测应用锁");
                                if (ModelFactory.getAppLockModel().isHadAppLock()) {
                                    ModelFactory.getAppLockModel().refreshGlobalAppLockStatus(true);
                                    ModelFactory.getAppLockModel().refreshAppsLockAlwaysStatus(true);
                                }
                            } else {
                                Intrinsics.areEqual(screenState, ScreenState.UserPresent.INSTANCE);
                            }
                        }
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((ScreenState) obj2, (Continuation<? super Unit>) continuation);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override
    public List<Pair<String, Function1<View, Unit>>> getDebug() {
        final AppUpdateTask appUpdateTask = new AppUpdateTask();
        appUpdateTask.setPackageName("com.xh.acldtch");
        appUpdateTask.setVersionCode(238);
        appUpdateTask.setAppName("云作业教师端3.0");
        appUpdateTask.setDownloadUrl("http://xuehaifile.oss-cn-hangzhou.aliyuncs.com/XHSVADAPBUABML/6C130BC3396180BB8F794A49A1665E61.apk");
        appUpdateTask.setMd5("6C130BC3396180BB8F794A49A1665E61");
        final AppUpdateTask appUpdateTask2 = new AppUpdateTask();
        appUpdateTask2.setPackageName("com.xh.wordstackstu");
        appUpdateTask2.setVersionCode(17);
        appUpdateTask2.setAppName("我爱拼单词");
        appUpdateTask2.setDownloadUrl("http://xuehaifile.oss-cn-hangzhou.aliyuncs.com/XHSVADAPBUABML/6A10D789D630C823DF6F36ACD5FE27CA.apk");
        appUpdateTask2.setMd5("6A10D789D630C823DF6F36ACD5FE27CA");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("获取短信验证码", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
            }
        }));
        arrayList.add(new Pair("扫描文件", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                this.this$0.getContext().startService(new Intent(this.this$0.getContext(), (Class<?>) AppStorageService.class));
            }
        }));
        arrayList.add(new Pair("文件管理", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                Postcard.navigate$default(ZRouter.build("/application/storage"), null, 0, null, 7, null);
            }
        }));
        arrayList.add(new Pair("流量统计", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                ActivityUtil.startActivity(this.this$0.getContext(), (Class<?>) NetworkStatsActivity.class);
            }
        }));
        arrayList.add(new Pair("下载测试应用", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                DownloadManager.start();
                AppUpdateManager.INSTANCE.realDownloadApp(appUpdateTask, null);
                AppUpdateManager.INSTANCE.realDownloadApp(appUpdateTask2, null);
            }
        }));
        arrayList.add(new Pair("关闭下载", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                DownloadManager.stopAllAndClose();
            }
        }));
        arrayList.add(new Pair("安装测试应用", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                appUpdateTask.setType(0);
                ApplicationPolicyProxy applicationPolicyProxy = PolicyManager.getApplicationPolicyProxy();
                String savePath = appUpdateTask.getSavePath();
                Intrinsics.checkNotNullExpressionValue(savePath, "appUpdateTask.savePath");
                applicationPolicyProxy.installApplication(savePath);
            }
        }));
        arrayList.add(new Pair("卸载测试应用", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                ApplicationPolicyProxy applicationPolicyProxy = PolicyManager.getApplicationPolicyProxy();
                String packageName = appUpdateTask.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "appUpdateTask.packageName");
                applicationPolicyProxy.uninstallApplication(packageName);
            }
        }));
        arrayList.add(new Pair("删除下载的app", new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                String str = FilePath.DOWNLOAD_APP_DIR;
                Intrinsics.checkNotNullExpressionValue(str, "DOWNLOAD_APP_DIR");
                FileUtil.deleteFile(str);
            }
        }));
        arrayList.add(new Pair("卸载所有平台应用", ApplicationLikeApp$getDebug$1$10.INSTANCE));
        return arrayList;
    }

    @Override
    public void onCreateOnMainProcess() {
        MyLog.i("[Lc]::Debug", "初始化 App 模块");
        getContext().registerReceiver(new PackageReceiver(), PackageReceiver.createIntentFilter());
        KeepRunningTimeReceiver.INSTANCE.register(getContext());
        TaskPlugins.addLooperTask(this.analyzeTrafficTask);
        AppTaskPlugins.INSTANCE.runLooperTask();
        ThreadPlugins.INSTANCE.getMyScope().launchInIO(new AnonymousClass1(null));
    }
}
