package com.xuehai.launcher.message.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.provider.utils.notification.XhNotification;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/message/notification/BannerNotificationReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BannerNotificationReceiver extends BroadcastReceiver {

    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/message/notification/BannerNotificationReceiver$Companion;", "", "()V", "registerReceiver", "", "context", "Landroid/content/Context;", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void registerReceiver(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            BannerNotificationReceiver bannerNotificationReceiver = new BannerNotificationReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.xuehai.launcher.send_banner_notification");
            Unit unit = Unit.INSTANCE;
            context.registerReceiver(bannerNotificationReceiver, intentFilter);
        }
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        XhNotification xhNotification;
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras == null) {
            return;
        }
        if (!extras.containsKey("remove_notification")) {
            if (!extras.containsKey("show_notification") || (xhNotification = (XhNotification) extras.getParcelable("show_notification")) == null) {
                return;
            }
            NotificationUtil.showNotification(context, xhNotification).subscribe(new MyObserver(null, 1, null));
            return;
        }
        int i = extras.getInt("remove_notification", -1);
        MyLog.d("[Lc]::Debug", "收到移除通知广播 : " + i);
        NotificationUtil.cancel(context, i);
    }
}
