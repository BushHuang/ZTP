package com.xuehai.message.sdk;

import android.app.Application;
import android.content.Intent;
import com.xuehai.message.sdk.client.IClient;
import com.xuehai.message.sdk.client.PushClient;
import com.xuehai.message.sdk.proto.Proto;
import com.xuehai.message.sdk.receiver.AlarmWalkman;
import com.xuehai.message.sdk.receiver.PushAlarmReceiver;
import com.xuehai.message.sdk.receiver.PushScreenReceiver;
import com.xuehai.message.utils.PnLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0014\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0004J\u0006\u0010\u0017\u001a\u00020\u0004J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0004J\u0018\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u0004J\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/xuehai/message/sdk/PushCore;", "", "()V", "isInit", "", "isScreenOn", "()Z", "setScreenOn", "(Z)V", "pushAlarmReceiver", "Lcom/xuehai/message/sdk/receiver/PushAlarmReceiver;", "pushClient", "Lcom/xuehai/message/sdk/client/IClient;", "pushScreenReceiver", "Lcom/xuehai/message/sdk/receiver/PushScreenReceiver;", "walkman", "Lcom/xuehai/message/sdk/receiver/AlarmWalkman;", "checkConnectStatus", "", "closeSocket", "connect", "heartbeat", "initialize", "isConnected", "onNetworkChange", "reconnect", "delayTimeMillis", "", "forceClose", "send", "proto", "Lcom/xuehai/message/sdk/proto/Proto;", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class PushCore {
    private static boolean isInit;
    private static IClient pushClient;
    public static final PushCore INSTANCE = new PushCore();
    private static volatile boolean isScreenOn = true;
    private static final AlarmWalkman walkman = new AlarmWalkman();
    private static final PushAlarmReceiver pushAlarmReceiver = new PushAlarmReceiver(walkman);
    private static final PushScreenReceiver pushScreenReceiver = new PushScreenReceiver();

    private PushCore() {
    }

    public static void reconnect$default(PushCore pushCore, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        pushCore.reconnect(j, z);
    }

    public final void checkConnectStatus() {
        IClient iClient;
        if (!isInit || (iClient = pushClient) == null) {
            return;
        }
        iClient.checkConnect();
    }

    public final void closeSocket() {
        isInit = false;
        IClient iClient = pushClient;
        if (iClient != null) {
            iClient.close();
        }
    }

    public final void connect() {
        IClient iClient;
        if (!isInit || (iClient = pushClient) == null) {
            return;
        }
        iClient.connect();
    }

    public final void heartbeat() {
        IClient iClient;
        if (!isInit || (iClient = pushClient) == null) {
            return;
        }
        iClient.heartbeat();
    }

    public final boolean initialize() {
        PushConfig pushConfig = PushConstants.pushConfig;
        PnLog.i("PnMessage[]", "检测推送配置～～");
        if (pushConfig == null) {
            PnLog.e("PnMessage[]", "推送配置不可为null!!");
            return false;
        }
        if (!pushConfig.checkArgs()) {
            return false;
        }
        isInit = true;
        Application context = PushConstants.pushConfig.getContext();
        try {
            context.unregisterReceiver(pushAlarmReceiver);
        } catch (Exception unused) {
        }
        context.registerReceiver(pushAlarmReceiver, PushAlarmReceiver.Companion.getIntentFilter());
        try {
            context.unregisterReceiver(pushScreenReceiver);
        } catch (Exception unused2) {
        }
        Application application = context;
        pushScreenReceiver.register(application);
        NetworkObserver.INSTANCE.observe(application);
        IClient iClient = pushClient;
        if (iClient != null) {
            iClient.close();
        }
        PushClient pushClient2 = new PushClient(pushConfig, walkman);
        pushClient2.connect();
        pushClient = pushClient2;
        pushConfig.getContext().sendBroadcast(new Intent("com.xueha.message.sdk.PushAlarmReceiver"));
        return true;
    }

    public final boolean isConnected() {
        IClient iClient;
        if (!isInit || (iClient = pushClient) == null) {
            return false;
        }
        return iClient.isConnected();
    }

    public final boolean isScreenOn() {
        return isScreenOn;
    }

    public final void onNetworkChange(boolean isConnected) {
        IClient iClient;
        if (!isInit || (iClient = pushClient) == null) {
            return;
        }
        iClient.onNetworkChange(isConnected);
    }

    public final void reconnect(long delayTimeMillis, boolean forceClose) {
        IClient iClient;
        if (!isInit || (iClient = pushClient) == null) {
            return;
        }
        iClient.reconnect(delayTimeMillis, forceClose);
    }

    public final boolean send(Proto proto) {
        IClient iClient;
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        if (!isInit || (iClient = pushClient) == null) {
            return false;
        }
        return iClient.send(proto);
    }

    public final void setScreenOn(boolean z) {
        isScreenOn = z;
    }
}
