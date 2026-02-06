package com.xuehai.message;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\"\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH&J\u001a\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\rH&J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\u0012"}, d2 = {"Lcom/xuehai/message/PushMessageReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "onReceiveAuth", "code", "", "clientId", "", "onReceiveMessageData", "messageList", "processIntent", "Companion", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public abstract class PushMessageReceiver extends BroadcastReceiver {

    public static final Companion INSTANCE = new Companion(null);

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/xuehai/message/PushMessageReceiver$Companion;", "", "()V", "createIntentFilter", "Landroid/content/IntentFilter;", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IntentFilter createIntentFilter() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.xuehai.message.sdk.ACTION_MESSAGE");
            intentFilter.addAction("com.xuehai.message.sdk.ACTION_AUTH");
            return intentFilter;
        }
    }

    private final void processIntent(Context context, Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras != null) {
            Intrinsics.checkExpressionValueIsNotNull(extras, "intent.extras ?: return");
            String action = intent.getAction();
            if (action == null) {
                return;
            }
            int iHashCode = action.hashCode();
            if (iHashCode == -1686543278) {
                if (action.equals("com.xuehai.message.sdk.ACTION_MESSAGE")) {
                    onReceiveMessageData(context, extras.getString("com.xuehai.message.sdk.KEY_MESSAGE"));
                }
            } else if (iHashCode == -291910371 && action.equals("com.xuehai.message.sdk.ACTION_AUTH")) {
                onReceiveAuth(context, extras.getInt("com.xuehai.message.sdk.KEY_CODE"), extras.getString("com.xuehai.message.sdk.KEY_CLIENT_ID"));
            }
        }
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        processIntent(context, intent);
    }

    public abstract void onReceiveAuth(Context context, int code, String clientId);

    public abstract void onReceiveMessageData(Context context, String messageList);
}
