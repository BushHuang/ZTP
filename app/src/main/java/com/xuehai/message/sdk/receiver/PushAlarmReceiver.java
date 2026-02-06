package com.xuehai.message.sdk.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import com.xuehai.message.sdk.PushConfig;
import com.xuehai.message.sdk.PushConstants;
import com.xuehai.message.sdk.PushCore;
import com.xuehai.message.utils.PnLog;
import com.xuehai.message.utils.WakeLockUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/xuehai/message/sdk/receiver/PushAlarmReceiver;", "Landroid/content/BroadcastReceiver;", "walkman", "Lcom/xuehai/message/sdk/receiver/AlarmWalkman;", "(Lcom/xuehai/message/sdk/receiver/AlarmWalkman;)V", "getWalkman", "()Lcom/xuehai/message/sdk/receiver/AlarmWalkman;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class PushAlarmReceiver extends BroadcastReceiver {
    public static final String ACTION = "com.xueha.message.sdk.PushAlarmReceiver";

    public static final Companion INSTANCE = new Companion(null);
    private static long nextWakeupTime;
    private final AlarmWalkman walkman;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/xuehai/message/sdk/receiver/PushAlarmReceiver$Companion;", "", "()V", "ACTION", "", "nextWakeupTime", "", "getIntentFilter", "Landroid/content/IntentFilter;", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IntentFilter getIntentFilter() {
            return new IntentFilter("com.xueha.message.sdk.PushAlarmReceiver");
        }
    }

    public PushAlarmReceiver(AlarmWalkman alarmWalkman) {
        Intrinsics.checkParameterIsNotNull(alarmWalkman, "walkman");
        this.walkman = alarmWalkman;
    }

    public final AlarmWalkman getWalkman() {
        return this.walkman;
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        long jCurrentTimeMillis = System.currentTimeMillis();
        PushConfig pushConfig = PushConstants.pushConfig;
        long heartbeatPeriod = jCurrentTimeMillis + ((pushConfig != null ? pushConfig.getHeartbeatPeriod() : 60000L) * 2);
        nextWakeupTime = heartbeatPeriod;
        this.walkman.wakeup(context, heartbeatPeriod);
        final PowerManager.WakeLock wakeLockNewPartialWakeLock = WakeLockUtil.INSTANCE.newPartialWakeLock(context);
        WakeLockUtil.INSTANCE.acquire(wakeLockNewPartialWakeLock, 10000L);
        new Thread(new Runnable() {
            @Override
            public final void run() {
                if (PushCore.INSTANCE.isConnected()) {
                    PnLog.INSTANCE.v("PnMessage[]", "PushAlarmReceiver 检测连接状态");
                    PushCore.INSTANCE.checkConnectStatus();
                } else {
                    PnLog.INSTANCE.v("PnMessage[]", "PushAlarmReceiver 当前断开，立马重连");
                    PushCore.reconnect$default(PushCore.INSTANCE, 0L, false, 2, null);
                }
                WakeLockUtil.INSTANCE.release(wakeLockNewPartialWakeLock);
            }
        }).start();
    }
}
