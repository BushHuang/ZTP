package com.xuehai.launcher.data.util;

import com.xh.xhcore.common.base.XhBaseApplication;
import com.zaze.utils.SharedPrefUtil;

public class SharePreferencesUtil {
    private static SharedPrefUtil sharedPrefUtil;

    private static String buildFileName() {
        return "share_data";
    }

    public static void commit(String str, Object obj) {
        if (obj != null) {
            getSharedPrefUtil().commit(str, obj);
        }
    }

    public static <T> T get(String str, T t) {
        return (T) getSharedPrefUtil().get(str, t);
    }

    public static SharedPrefUtil getSharedPrefUtil() {
        if (sharedPrefUtil == null) {
            sharedPrefUtil = SharedPrefUtil.INSTANCE.newInstance(XhBaseApplication.getXhBaseApplication(), buildFileName());
        }
        return sharedPrefUtil;
    }

    public static void put(String str, Object obj) {
        if (obj != null) {
            getSharedPrefUtil().apply(str, obj);
        }
    }
}
