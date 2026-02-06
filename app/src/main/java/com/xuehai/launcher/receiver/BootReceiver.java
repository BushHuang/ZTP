package com.xuehai.launcher.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.xuehai.launcher.data.util.BuryUtil;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!"android.intent.action.BOOT_COMPLETED".equals(action) && "android.intent.action.ACTION_SHUTDOWN".equals(action)) {
                BuryUtil.saveEyeShieldBury("关机结束护眼模式");
            }
        }
    }
}
