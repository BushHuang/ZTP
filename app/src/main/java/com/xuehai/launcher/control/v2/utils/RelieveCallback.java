package com.xuehai.launcher.control.v2.utils;

import com.xuehai.launcher.control.v2.data.ControlStatus;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J'\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/control/v2/utils/RelieveCallback;", "", "switchStateCallback", "", "packageName", "", "status", "Lcom/xuehai/launcher/control/v2/data/ControlStatus;", "disableUntil", "", "(Ljava/lang/String;Lcom/xuehai/launcher/control/v2/data/ControlStatus;Ljava/lang/Long;)V", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface RelieveCallback {
    void switchStateCallback(String packageName, ControlStatus status, Long disableUntil);
}
