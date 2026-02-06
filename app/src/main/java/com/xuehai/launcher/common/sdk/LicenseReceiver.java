package com.xuehai.launcher.common.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.xuehai.launcher.common.event.LicenseEvent;
import org.greenrobot.eventbus.EventBus;

public class LicenseReceiver extends BroadcastReceiver {
    public static String KNOX_LICENSE_ACTION = "com.xuehai.mdm.Knox";
    public static String KNOX_LICENSE_STATE = "license_state";

    @Override
    public void onReceive(Context context, Intent intent) {
        EventBus.getDefault().post(new LicenseEvent(intent.getBooleanExtra(KNOX_LICENSE_STATE, false)));
    }
}
