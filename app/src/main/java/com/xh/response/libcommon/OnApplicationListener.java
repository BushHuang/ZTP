package com.xh.response.libcommon;

import kotlin.Deprecated;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0005H'¨\u0006\u0007"}, d2 = {"Lcom/xh/response/libcommon/OnApplicationListener;", "", "exitApp", "", "getAppId", "", "getApplicationId", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface OnApplicationListener {
    void exitApp();

    @Deprecated(message = "不使用")
    String getAppId();

    @Deprecated(message = "不使用")
    String getApplicationId();
}
