package com.xuehai.message.sdk;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

@Deprecated
public class PushService extends Service {
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
