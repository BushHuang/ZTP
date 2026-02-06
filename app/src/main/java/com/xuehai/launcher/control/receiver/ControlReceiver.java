package com.xuehai.launcher.control.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/control/receiver/ControlReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlReceiver extends BroadcastReceiver {
    private static final String ACTION_APP_PERMISSION = "com.xuehai.control.action.app_permission";
    private static final String ACTION_CONTROL = "com.xuehai.control.action.all_control";

    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/control/receiver/ControlReceiver$Companion;", "", "()V", "ACTION_APP_PERMISSION", "", "ACTION_CONTROL", "register", "", "context", "Landroid/content/Context;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void register(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            IntentFilter intentFilter = new IntentFilter("com.xuehai.control.action.app_permission");
            intentFilter.addAction("com.xuehai.control.action.all_control");
            context.registerReceiver(new ControlReceiver(), intentFilter);
        }
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        if (SessionData.isLogin()) {
            String action = intent != null ? intent.getAction() : null;
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode != -1825858255) {
                    if (iHashCode == -194691845 && action.equals("com.xuehai.control.action.app_permission")) {
                        ModelFactory.getAppModel().reqAppModulePermission().subscribe(new MyObserver(null, 1, null));
                        return;
                    }
                    return;
                }
                if (action.equals("com.xuehai.control.action.all_control")) {
                    MyLog.w("[Lc]::Control", "ControlReceiver==>ACTION_CONTROL");
                    new ControlRepository().startControlMode();
                }
            }
        }
    }
}
