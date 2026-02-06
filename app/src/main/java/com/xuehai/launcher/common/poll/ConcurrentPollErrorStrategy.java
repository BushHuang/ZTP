package com.xuehai.launcher.common.poll;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/common/poll/ConcurrentPollErrorStrategy;", "Lcom/xuehai/launcher/common/poll/DefaultPollErrorStrategy;", "()V", "onError", "", "errorInfo", "Lcom/xuehai/launcher/common/poll/PollInterfaceErrorInfo;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ConcurrentPollErrorStrategy extends DefaultPollErrorStrategy {
    @Override
    public void onError(PollInterfaceErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        if (System.currentTimeMillis() - errorInfo.getLastErrorTime() < 5000) {
            return;
        }
        super.onError(errorInfo);
    }
}
