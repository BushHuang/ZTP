package com.xuehai.message.sdk.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.xuehai.message.sdk.PushCore;
import com.xuehai.message.sdk.task.PushTaskExecutor;
import com.xuehai.message.utils.PnLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\n"}, d2 = {"Lcom/xuehai/message/sdk/receiver/PushScreenReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "register", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class PushScreenReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String action;
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        PushCore.INSTANCE.setScreenOn(Intrinsics.areEqual("android.intent.action.SCREEN_ON", action));
        StringBuilder sb = new StringBuilder();
        sb.append("检测到屏幕: ");
        sb.append(PushCore.INSTANCE.isScreenOn() ? "亮屏" : "熄灭屏");
        PnLog.d("PnMessage[]", sb.toString());
        if (PushCore.INSTANCE.isConnected()) {
            PushCore.INSTANCE.heartbeat();
        }
        if (Intrinsics.areEqual("android.intent.action.SCREEN_OFF", action)) {
            return;
        }
        if (PushCore.INSTANCE.isConnected()) {
            PushTaskExecutor.INSTANCE.execute(5, 10000L);
        } else {
            PushTaskExecutor.INSTANCE.execute(3, 0L);
        }
    }

    public final void register(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        context.registerReceiver(this, intentFilter);
    }
}
