package com.xuehai.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;

public class PackageReceiver extends BroadcastReceiver {
    public static IntentFilter createIntentFilter() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        return intentFilter;
    }

    @Override
    public void onReceive(Context context, Intent intent) throws PackageManager.NameNotFoundException {
        String action = intent.getAction();
        if (intent.getData() != null) {
            String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
            if ("android.intent.action.PACKAGE_REMOVED".equals(action)) {
                return;
            }
            if ("com.xh.zhitongyunstu".equals(schemeSpecificPart) || "com.xh.zhitongyuntch".equals(schemeSpecificPart)) {
                Utilities.INSTANCE.initPlatformVersion(context);
            }
        }
    }
}
