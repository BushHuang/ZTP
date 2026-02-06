package com.xh.module.taskrewardstu;

import android.app.Application;
import android.content.Context;
import com.alibaba.android.arouter.launcher.ARouter;
import com.hjq.permissions.XXPermissions;
import com.xh.module.taskrewardstu.camera.util.VirtualKeyUtil;
import com.xh.module.taskrewardstu.flutter.TaskRewardFlutterManager;
import com.xh.module.taskrewardstu.manager.TaskRewardWXShareManager;
import com.xh.module.taskrewardstu.mmkv.MMKVHelper;
import com.xh.module.taskrewardstu.modules.reciver.PlatformPushReceiverEventImpl;
import com.xh.module.taskrewardstu.utils.ProgressUtilsKt;
import com.xh.xhcore.common.http.XHMicroServer;
import com.yzy.http.HttpRequestHelper;
import com.yzy.push.receive.PlatformPushBroadcastReceiver;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\f\u001a\u0004\u0018\u00010\rJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\rR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0006¨\u0006\u0019"}, d2 = {"Lcom/xh/module/taskrewardstu/TaskRewardStuManager;", "", "()V", "errorToast", "", "getErrorToast", "()Z", "setErrorToast", "(Z)V", "<set-?>", "platform", "getPlatform", "getBaseUrl", "", "init", "", "application", "Landroid/app/Application;", "debug", "initPush", "initWXShare", "context", "Landroid/content/Context;", "appId", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskRewardStuManager {

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<TaskRewardStuManager> instance$delegate = LazyKt.lazy(new Function0<TaskRewardStuManager>() {
        @Override
        public final TaskRewardStuManager invoke() {
            return new TaskRewardStuManager(null);
        }
    });
    private boolean errorToast;
    private boolean platform;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\u0004H\u0007R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/TaskRewardStuManager$Companion;", "", "()V", "instance", "Lcom/xh/module/taskrewardstu/TaskRewardStuManager;", "getInstance", "()Lcom/xh/module/taskrewardstu/TaskRewardStuManager;", "instance$delegate", "Lkotlin/Lazy;", "get", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final TaskRewardStuManager getInstance() {
            return (TaskRewardStuManager) TaskRewardStuManager.instance$delegate.getValue();
        }

        @JvmStatic
        public final TaskRewardStuManager get() {
            return getInstance();
        }
    }

    private TaskRewardStuManager() {
        XXPermissions.setCheckMode(false);
    }

    public TaskRewardStuManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmStatic
    public static final TaskRewardStuManager get() {
        return INSTANCE.get();
    }

    public static void init$default(TaskRewardStuManager taskRewardStuManager, Application application, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = true;
        }
        taskRewardStuManager.init(application, z, z2);
    }

    private final void initPush(Application application) {
        PlatformPushBroadcastReceiver.INSTANCE.registerPushReceiver(application, "com.xh.push.message.trans.com.xh.taskrewardstu", new PlatformPushReceiverEventImpl());
    }

    public static void initWXShare$default(TaskRewardStuManager taskRewardStuManager, Context context, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "wx6c685295cb1e1527";
        }
        taskRewardStuManager.initWXShare(context, str);
    }

    public final String getBaseUrl() {
        return XHMicroServer.getInstance().getActualIp("SA101021", 0);
    }

    public final boolean getErrorToast() {
        return this.errorToast;
    }

    public final boolean getPlatform() {
        return this.platform;
    }

    public final void init(Application application, boolean debug, boolean platform) {
        Intrinsics.checkNotNullParameter(application, "application");
        Application application2 = application;
        if (ProgressUtilsKt.isMainProcess(application2)) {
            VirtualKeyUtil.getNavigationBarHeight(application2);
            this.platform = platform;
            ARouter.init(application);
            MMKVHelper.init();
            if (debug) {
                HttpRequestHelper.INSTANCE.setPrintLog(true);
                ARouter.openDebug();
                ARouter.openLog();
                ARouter.printStackTrace();
            }
            initPush(application);
            TaskRewardFlutterManager.INSTANCE.get().init(application);
        }
    }

    public final void initWXShare(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        TaskRewardWXShareManager.INSTANCE.get().init(context, appId);
    }

    public final void setErrorToast(boolean z) {
        this.errorToast = z;
    }
}
