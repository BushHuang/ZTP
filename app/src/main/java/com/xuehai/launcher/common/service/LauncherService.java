package com.xuehai.launcher.common.service;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.xuehai.launcher.component.MyLog;

public class LauncherService extends Service {
    private static final HandlerThread handlerThread;
    private final Messenger messenger = new Messenger(new Handler(handlerThread.getLooper()) {
        @Override
        public void handleMessage(Message message) {
            super.handleMessage(message);
            MyLog.v("[Lc]::Debug", Thread.currentThread().getName() + "收到IPC消息");
            int i = message.what;
        }
    });

    static {
        HandlerThread handlerThread2 = new HandlerThread("launcher_ipc_thread");
        handlerThread = handlerThread2;
        handlerThread2.start();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return this.messenger.getBinder();
    }

    @Override
    public boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }
}
