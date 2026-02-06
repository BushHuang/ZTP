package com.xuehai.service.log;

import com.xh.xhcore.common.http.strategy.LogUtils;

public class ServiceLogClient {
    public void d(String str, String str2) {
        LogUtils.d(str, str2);
    }

    public void e(String str, String str2) {
        LogUtils.e(str, str2);
    }

    public void e(String str, String str2, Throwable th) {
        LogUtils.e(str, str2, th);
    }

    public void i(String str, String str2) {
        LogUtils.i(str, str2);
    }

    public void v(String str, String str2) {
        LogUtils.v(str, str2);
    }

    public void w(String str, String str2) {
        LogUtils.w(str, str2);
    }

    public void w(String str, String str2, Throwable th) {
        LogUtils.w(str, str2, th);
    }
}
