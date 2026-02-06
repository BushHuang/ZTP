package com.xuehai.launcher.common.poll;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/common/poll/DefaultPollErrorStrategy;", "Lcom/xuehai/launcher/common/poll/PollErrorStrategy;", "()V", "getIntervalCoefficient", "", "getMaxInterval", "getTriggerCount", "", "onError", "", "errorInfo", "Lcom/xuehai/launcher/common/poll/PollInterfaceErrorInfo;", "onIntercept", "", "onSuccess", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class DefaultPollErrorStrategy implements PollErrorStrategy {
    @Override
    public long getIntervalCoefficient() {
        return 600000L;
    }

    @Override
    public long getMaxInterval() {
        return 3600000L;
    }

    @Override
    public int getTriggerCount() {
        return 3;
    }

    @Override
    public void onError(PollInterfaceErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        errorInfo.setErrorCount(errorInfo.getErrorCount() + 1);
        errorInfo.setLastErrorTime(System.currentTimeMillis());
    }

    @Override
    public boolean onIntercept(PollInterfaceErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        return System.currentTimeMillis() - errorInfo.getLastErrorTime() < Math.min(((long) (errorInfo.getErrorCount() - getTriggerCount())) * getIntervalCoefficient(), getMaxInterval());
    }

    @Override
    public void onSuccess(PollInterfaceErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        errorInfo.reset();
    }
}
