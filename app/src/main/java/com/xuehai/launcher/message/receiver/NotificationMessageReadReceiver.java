package com.xuehai.launcher.message.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.message.notification.NotificationUtil;
import com.xuehai.launcher.message.util.MessageManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/message/receiver/NotificationMessageReadReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NotificationMessageReadReceiver extends BroadcastReceiver {

    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "NotificationMessageReadReceiver";

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/message/receiver/NotificationMessageReadReceiver$Companion;", "", "()V", "TAG", "", "createIntentFilter", "Landroid/content/IntentFilter;", "registerReceiver", "", "context", "Landroid/content/Context;", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final IntentFilter createIntentFilter() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.xuehai.cpvd.notification.message.read");
            return intentFilter;
        }

        public final void registerReceiver(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.registerReceiver(new NotificationMessageReadReceiver(), createIntentFilter());
        }
    }

    private static final void m1108onReceive$lambda0(long j, String str) {
        AppNotification notification = j > 0 ? ModelFactory.getNotificationModel().getNotification(str, j) : null;
        if (notification != null) {
            ModelFactory.getNotificationModel().read(notification);
            NotificationUtil.cancel(BaseApplication.INSTANCE.getInstance(), (int) notification.getId().longValue());
        } else {
            ModelFactory.getNotificationModel().readAll(str);
        }
        MessageManager.INSTANCE.refreshRedPoint();
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (context == null || intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        String action = intent.getAction();
        if (Intrinsics.areEqual(action, "com.xuehai.cpvd.notification.message.read")) {
            final String string = extras.getString("packageName");
            final long j = extras.getLong("notifyId");
            String str = string;
            if (str == null || str.length() == 0) {
                return;
            }
            MyLog.d("[Lc]::Debug", "NotificationMessageReadReceiver >> " + action + ": " + string + ", " + j);
            ThreadPlugins.runInIoThread(new Runnable() {
                @Override
                public final void run() {
                    NotificationMessageReadReceiver.m1108onReceive$lambda0(j, string);
                }
            });
        }
    }
}
