package com.xuehai.message.sdk;

import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0004J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/xuehai/message/sdk/PushActionHelper;", "", "()V", "ACTION_AUTH", "", "ACTION_MESSAGE", "KEY_CLIENT_ID", "KEY_CODE", "KEY_MESSAGE", "onReceiverAuth", "", "code", "", "clientId", "onReceiverMessage", "message", "receiverData", "intent", "Landroid/content/Intent;", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class PushActionHelper {
    public static final String ACTION_AUTH = "com.xuehai.message.sdk.ACTION_AUTH";
    public static final String ACTION_MESSAGE = "com.xuehai.message.sdk.ACTION_MESSAGE";
    public static final PushActionHelper INSTANCE = new PushActionHelper();
    public static final String KEY_CLIENT_ID = "com.xuehai.message.sdk.KEY_CLIENT_ID";
    public static final String KEY_CODE = "com.xuehai.message.sdk.KEY_CODE";
    public static final String KEY_MESSAGE = "com.xuehai.message.sdk.KEY_MESSAGE";

    private PushActionHelper() {
    }

    private final void receiverData(Intent intent) {
        LocalBroadcastManager.getInstance(PushConstants.pushConfig.getContext()).sendBroadcast(intent);
    }

    public final void onReceiverAuth(int code, String clientId) {
        Intrinsics.checkParameterIsNotNull(clientId, "clientId");
        Intent intent = new Intent("com.xuehai.message.sdk.ACTION_AUTH");
        intent.putExtra("com.xuehai.message.sdk.KEY_CODE", code);
        intent.putExtra("com.xuehai.message.sdk.KEY_CLIENT_ID", clientId);
        receiverData(intent);
    }

    public final void onReceiverMessage(String message) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intent intent = new Intent("com.xuehai.message.sdk.ACTION_MESSAGE");
        intent.putExtra("com.xuehai.message.sdk.KEY_MESSAGE", message);
        receiverData(intent);
    }
}
