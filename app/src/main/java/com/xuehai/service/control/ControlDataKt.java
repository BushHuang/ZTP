package com.xuehai.service.control;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"isEnable", "", "Lcom/xuehai/service/control/ControlData;", "timeMillis", "", "business_release"}, k = 2, mv = {1, 1, 15})
public final class ControlDataKt {
    public static final boolean isEnable(ControlData controlData, long j) {
        return controlData != null && controlData.checkInControl$business_release(j);
    }

    public static boolean isEnable$default(ControlData controlData, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return isEnable(controlData, j);
    }
}
