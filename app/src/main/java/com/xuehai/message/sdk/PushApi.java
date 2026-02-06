package com.xuehai.message.sdk;

import com.xuehai.message.sdk.task.PushTaskExecutor;
import com.xuehai.message.utils.PnLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0004¨\u0006\u000b"}, d2 = {"Lcom/xuehai/message/sdk/PushApi;", "", "()V", "closeSocket", "", "initialize", "config", "Lcom/xuehai/message/sdk/PushConfig;", "isConnected", "", "pullOfflineMessage", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class PushApi {
    public static final PushApi INSTANCE = new PushApi();

    private PushApi() {
    }

    public final void closeSocket() {
        PushTaskExecutor.INSTANCE.clearAll();
        PushTaskExecutor.INSTANCE.execute(2, 0L);
    }

    public final synchronized void initialize(PushConfig config) {
        Intrinsics.checkParameterIsNotNull(config, "config");
        PnLog.i("PnMessage[]", "初始化推送");
        PushConstants.pushConfig = config;
        PushTaskExecutor.INSTANCE.clearAll();
        PushTaskExecutor.INSTANCE.execute(1, 0L);
    }

    public final boolean isConnected() {
        return PushCore.INSTANCE.isConnected();
    }

    public final void pullOfflineMessage() {
        PushTaskExecutor.INSTANCE.execute(5, 0L);
    }
}
