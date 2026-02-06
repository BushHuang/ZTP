package com.xh.response.libcommon.manager;

import com.xh.xhcore.common.util.XHAppUtil;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/xh/response/libcommon/manager/AppManager;", "", "()V", "exitApp", "", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppManager {
    public static final AppManager INSTANCE = new AppManager();

    private AppManager() {
    }

    @JvmStatic
    public static final void exitApp() {
        try {
            XHAppUtil.killAllProcess();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
