package com.xuehai.message.sdk.receiver;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.xuehai.message.utils.PnLog;
import java.util.Date;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xuehai/message/sdk/receiver/AlarmWalkman;", "", "()V", "pendingIntent", "Landroid/app/PendingIntent;", "wakeup", "", "context", "Landroid/content/Context;", "nextWakeupTime", "", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class AlarmWalkman {
    private PendingIntent pendingIntent;

    public final void wakeup(Context context, long nextWakeupTime) {
        PnLog.INSTANCE.v("PnMessage[]", "AlarmWakeup wakeup set Next " + new Date(nextWakeupTime) + '}');
        AlarmManager alarmManager = (AlarmManager) (context != null ? context.getSystemService("alarm") : null);
        if (alarmManager == null) {
            PnLog.INSTANCE.v("PnMessage[]", "AlarmWakeup ALARM_SERVICE is null");
            return;
        }
        if (this.pendingIntent == null) {
            this.pendingIntent = PendingIntent.getBroadcast(context, 11, new Intent("com.xueha.message.sdk.PushAlarmReceiver"), 0);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            alarmManager.setExactAndAllowWhileIdle(0, nextWakeupTime, this.pendingIntent);
        } else if (Build.VERSION.SDK_INT >= 19) {
            alarmManager.setExact(0, nextWakeupTime, this.pendingIntent);
        } else {
            alarmManager.set(0, nextWakeupTime, this.pendingIntent);
        }
    }
}
