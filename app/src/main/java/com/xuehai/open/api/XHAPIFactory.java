package com.xuehai.open.api;

import android.app.Activity;
import android.app.Service;

public class XHAPIFactory {
    public static IXHAPI createXHAPI(Activity activity) {
        return new XHApi(activity);
    }

    public static IXHAPI createXHAPI(Service service) {
        return new XHApi(service);
    }
}
