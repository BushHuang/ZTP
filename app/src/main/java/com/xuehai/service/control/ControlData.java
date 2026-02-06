package com.xuehai.service.control;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H ¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/xuehai/service/control/ControlData;", "", "()V", "checkInControl", "", "timeMillis", "", "checkInControl$business_release", "business_release"}, k = 1, mv = {1, 1, 15})
public abstract class ControlData {
    public static boolean checkInControl$business_release$default(ControlData controlData, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkInControl");
        }
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return controlData.checkInControl$business_release(j);
    }

    public abstract boolean checkInControl$business_release(long timeMillis);
}
