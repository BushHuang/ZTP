package com.xuehai.launcher.message.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/message/notification/AppNotificationReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppNotificationReceiver extends BroadcastReceiver {

    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/message/notification/AppNotificationReceiver$Companion;", "", "()V", "registerReceiver", "", "context", "Landroid/content/Context;", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void registerReceiver(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AppNotificationReceiver appNotificationReceiver = new AppNotificationReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.xuehai.launcher.app.notification.show");
            intentFilter.addAction("com.xuehai.launcher.app.notification.remove");
            Unit unit = Unit.INSTANCE;
            context.registerReceiver(appNotificationReceiver, intentFilter);
        }
    }

    private static final void m1095onReceive$lambda0(String str, long j, String str2, Context context) {
        AppNotification notification = ModelFactory.getNotificationModel().getNotification(str, j);
        if (notification == null) {
            MyLog.d("[Lc]::Debug", "AppNotificationReceiver： 未找到对应通知");
        } else if (Intrinsics.areEqual(str2, "com.xuehai.launcher.app.notification.show")) {
            NotificationUtil.showNotificationByRx(context, notification).subscribe(new MyObserver(null, 1, null));
        } else if (Intrinsics.areEqual(str2, "com.xuehai.launcher.app.notification.remove")) {
            NotificationUtil.cancel(context, (int) notification.getId().longValue());
        }
    }

    @Override
    public void onReceive(final Context context, Intent intent) {
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras == null) {
            return;
        }
        final long j = extras.getLong("notification_id");
        final String string = extras.getString("package_name");
        final String action = intent.getAction();
        MyLog.d("[Lc]::Debug", "AppNotificationReceiver >> " + action + ": " + string + ", " + j);
        ThreadPlugins.runInIoThread(new Runnable() {
            @Override
            public final void run() {
                AppNotificationReceiver.m1095onReceive$lambda0(string, j, action, context);
            }
        });
    }
}
