package com.xh.module.taskrewardstu.manager;

import android.content.Context;
import android.content.pm.PackageManager;
import com.xh.module.taskrewardstu.OnTaskRewardPlatformListener;
import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskHelper;
import com.xh.module.taskrewardstu.modules.taskwards.Dialogs;
import com.xh.response.libcommon.extension.ToastExtendKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004J}\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00060\u000f2:\b\u0002\u0010\u0013\u001a4\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0014J\u007f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00060\u000f2:\b\u0002\u0010\u0013\u001a4\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0014H\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\fH\u0002J \u0010\u001a\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J3\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\f2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00060\u000fH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/xh/module/taskrewardstu/manager/TaskRewardAppJumpManager;", "", "()V", "platformListener", "Lcom/xh/module/taskrewardstu/OnTaskRewardPlatformListener;", "bindPlatformListener", "", "listener", "checkAndLaunchApp", "context", "Landroid/content/Context;", "packageName", "", "defAppName", "success", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "appName", "error", "Lkotlin/Function2;", "msg", "checkAndLaunchAppLocal", "checkInstalled", "", "pkgName", "getApplicationNameByPackageName", "safeLaunchApp", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskRewardAppJumpManager {

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<TaskRewardAppJumpManager> instance$delegate = LazyKt.lazy(new Function0<TaskRewardAppJumpManager>() {
        @Override
        public final TaskRewardAppJumpManager invoke() {
            return new TaskRewardAppJumpManager(null);
        }
    });
    private OnTaskRewardPlatformListener platformListener;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\u0004H\u0007R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/manager/TaskRewardAppJumpManager$Companion;", "", "()V", "instance", "Lcom/xh/module/taskrewardstu/manager/TaskRewardAppJumpManager;", "getInstance", "()Lcom/xh/module/taskrewardstu/manager/TaskRewardAppJumpManager;", "instance$delegate", "Lkotlin/Lazy;", "get", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final TaskRewardAppJumpManager getInstance() {
            return (TaskRewardAppJumpManager) TaskRewardAppJumpManager.instance$delegate.getValue();
        }

        @JvmStatic
        public final TaskRewardAppJumpManager get() {
            return getInstance();
        }
    }

    private TaskRewardAppJumpManager() {
    }

    public TaskRewardAppJumpManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static void checkAndLaunchApp$default(TaskRewardAppJumpManager taskRewardAppJumpManager, Context context, String str, String str2, Function1 function1, Function2 function2, int i, Object obj) {
        if ((i & 16) != 0) {
            function2 = null;
        }
        taskRewardAppJumpManager.checkAndLaunchApp(context, str, str2, function1, function2);
    }

    private final void checkAndLaunchAppLocal(Context context, String packageName, String defAppName, Function1<? super String, Unit> success, Function2<? super String, ? super String, Unit> error) {
        String applicationNameByPackageName = getApplicationNameByPackageName(context, packageName, defAppName);
        if (checkInstalled(context, packageName)) {
            success.invoke(applicationNameByPackageName);
            return;
        }
        String launchAppUninstalledTipsText = QualityTaskHelper.INSTANCE.getLaunchAppUninstalledTipsText(applicationNameByPackageName);
        if (error != null) {
            error.invoke(applicationNameByPackageName, launchAppUninstalledTipsText);
        } else {
            Dialogs.showLaunchAppErrorDialog(context, launchAppUninstalledTipsText);
        }
    }

    static void checkAndLaunchAppLocal$default(TaskRewardAppJumpManager taskRewardAppJumpManager, Context context, String str, String str2, Function1 function1, Function2 function2, int i, Object obj) {
        if ((i & 16) != 0) {
            function2 = null;
        }
        taskRewardAppJumpManager.checkAndLaunchAppLocal(context, str, str2, function1, function2);
    }

    private final boolean checkInstalled(Context context, String pkgName) {
        Object objM1512constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            context.getPackageManager().getPackageInfo(pkgName, 0);
            objM1512constructorimpl = Result.m1512constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = false;
        }
        return ((Boolean) objM1512constructorimpl).booleanValue();
    }

    @JvmStatic
    public static final TaskRewardAppJumpManager get() {
        return INSTANCE.get();
    }

    private final String getApplicationNameByPackageName(Context context, String packageName, String defAppName) {
        String strM1512constructorimpl;
        PackageManager packageManager = context.getPackageManager();
        try {
            Result.Companion companion = Result.INSTANCE;
            strM1512constructorimpl = Result.m1512constructorimpl(packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 128)).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            strM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m1518isFailureimpl(strM1512constructorimpl)) {
            defAppName = strM1512constructorimpl;
        }
        return defAppName;
    }

    private final void safeLaunchApp(String appName, Function1<? super String, Unit> success) {
        Object objM1512constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            success.invoke(appName);
            objM1512constructorimpl = Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl) == null) {
            return;
        }
        ToastExtendKt.toast$default(Intrinsics.stringPlus(appName, "暂不支持此功能，请升级到最新版本"), false, 1, (Object) null);
    }

    public final void bindPlatformListener(OnTaskRewardPlatformListener listener) {
        this.platformListener = listener;
    }

    public final void checkAndLaunchApp(Context context, String packageName, String defAppName, final Function1<? super String, Unit> success, Function2<? super String, ? super String, Unit> error) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(defAppName, "defAppName");
        Intrinsics.checkNotNullParameter(success, "success");
        OnTaskRewardPlatformListener onTaskRewardPlatformListener = this.platformListener;
        if (onTaskRewardPlatformListener != null) {
            onTaskRewardPlatformListener.checkLaunchApp(packageName, defAppName, new Function1<String, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                public final void invoke2(String str) {
                    Intrinsics.checkNotNullParameter(str, "appName");
                    TaskRewardAppJumpManager.this.safeLaunchApp(str, success);
                }
            }, error);
        } else {
            checkAndLaunchAppLocal(context, packageName, defAppName, new Function1<String, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                public final void invoke2(String str) {
                    Intrinsics.checkNotNullParameter(str, "appName");
                    TaskRewardAppJumpManager.this.safeLaunchApp(str, success);
                }
            }, error);
        }
    }
}
