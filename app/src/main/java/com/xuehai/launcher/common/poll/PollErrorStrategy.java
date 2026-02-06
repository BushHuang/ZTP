package com.xuehai.launcher.common.poll;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/common/poll/PollErrorStrategy;", "", "getIntervalCoefficient", "", "getMaxInterval", "getTriggerCount", "", "onError", "", "errorInfo", "Lcom/xuehai/launcher/common/poll/PollInterfaceErrorInfo;", "onIntercept", "", "onSuccess", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface PollErrorStrategy {
    long getIntervalCoefficient();

    long getMaxInterval();

    int getTriggerCount();

    void onError(PollInterfaceErrorInfo errorInfo);

    boolean onIntercept(PollInterfaceErrorInfo errorInfo);

    void onSuccess(PollInterfaceErrorInfo errorInfo);
}
