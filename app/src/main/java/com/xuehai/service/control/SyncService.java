package com.xuehai.service.control;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;

public class SyncService extends Service {
    private static final int LOAD = 0;
    private static final String SCHOOL_ID = "school_id";
    private static final String TAG = "SyncService";
    private static final String USER_ID = "user_id";
    private static HandlerThread handlerThread;
    private static long schoolId;
    private static Handler syncDataHandler;
    private static long userId;

    static {
        HandlerThread handlerThread2 = new HandlerThread("SyncServiceThread");
        handlerThread = handlerThread2;
        handlerThread2.start();
        syncDataHandler = new Handler(handlerThread.getLooper()) {
            @Override
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what != 0) {
                    return;
                }
                SyncService.syncDataHandler.sendEmptyMessageDelayed(0, 120000L);
                ControlService.syncControlData(SyncService.schoolId, SyncService.userId);
            }
        };
    }

    protected static void start(Context context, long j, long j2) {
        Log.i("SyncService", "启动数据定时同步服务");
        Intent intent = new Intent(context, (Class<?>) SyncService.class);
        intent.putExtra("school_id", j);
        intent.putExtra("user_id", j2);
        context.startService(intent);
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            schoolId = intent.getLongExtra("school_id", 0L);
            userId = intent.getLongExtra("user_id", 0L);
        }
        syncDataHandler.removeMessages(0);
        syncDataHandler.sendEmptyMessage(0);
        return super.onStartCommand(intent, i, i2);
    }
}
