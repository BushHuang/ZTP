package com.xuehai.launcher.application.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.util.KeepRunningManager;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.ApplicationUtil;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/application/receiver/KeepRunningTimeReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class KeepRunningTimeReceiver extends BroadcastReceiver {
    private static final String ACTION_KEEP_RUNNING_TIME = "com.xuehai.launcher.action.KEEP_RUNNING_TIME";

    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "KeepRunningTimeReceiver";

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/application/receiver/KeepRunningTimeReceiver$Companion;", "", "()V", "ACTION_KEEP_RUNNING_TIME", "", "TAG", "createIntentFilter", "Landroid/content/IntentFilter;", "register", "", "context", "Landroid/content/Context;", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final IntentFilter createIntentFilter() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.xuehai.launcher.action.KEEP_RUNNING_TIME");
            return intentFilter;
        }

        @JvmStatic
        public final void register(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.registerReceiver(new KeepRunningTimeReceiver(), createIntentFilter());
        }
    }

    @JvmStatic
    public static final IntentFilter createIntentFilter() {
        return INSTANCE.createIntentFilter();
    }

    @JvmStatic
    public static final void register(Context context) {
        INSTANCE.register(context);
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        String action;
        if (intent == null || (action = intent.getAction()) == null || !Intrinsics.areEqual(action, "com.xuehai.launcher.action.KEEP_RUNNING_TIME")) {
            return;
        }
        MyLog.i("KeepRunningTimeReceiver", "接收到保持运行广播更新时间");
        if (!BaseApplication.INSTANCE.isCreated()) {
            MyLog.w("KeepRunningTimeReceiver", "application is not init");
            return;
        }
        String packageName = BaseApplication.INSTANCE.getInstance().getAppClientArgs().getPackageName();
        if (ApplicationUtil.isAppRunning(packageName) && BaseApplication.INSTANCE.getInstance().isMainProcess()) {
            KeepRunningManager.INSTANCE.setLauncherKeepRunningTime();
            return;
        }
        MyLog.w("KeepRunningTimeReceiver", packageName + " is not running！");
    }
}
