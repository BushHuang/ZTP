package com.xuehai.launcher.assist;

import android.animation.ValueAnimator;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.widget.TextView;
import com.xuehai.launcher.assist.antlr.AssistFunc;
import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.service.LauncherService;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.CacheManager;
import com.xuehai.launcher.data.cache.UrlCache;
import com.xuehai.launcher.data.util.LauncherUtil;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ThreadManager;
import com.zaze.utils.ZCallback;
import com.zaze.utils.task.Task;

public class AssistService extends Service implements ValueAnimator.AnimatorUpdateListener {
    public static final String BROADCAST_ASSIST = "com.xh.common.service.assist";
    private static final int HEART_TIME = 8000;
    private static final int HEART_TIMEOUT = 60000;
    private static final int MSG_DO = 100;
    private static final int MSG_HERT = 101;
    private static final int MSG_HIDEFLOATWINDOW = 201;
    private static final int MSG_SHOWFLOATWINDOW = 200;
    private static final int MSG_UPDATEICON = 202;
    public static final int STATUS_CONNECT = 1;
    public static final int STATUS_DISCONNECT = 2;
    public static final int STATUS_FAIL = 5;
    public static final int STATUS_FINISH = 4;
    public static final int STATUS_READY = 0;
    public static final int STATUS_REQUEST = 3;
    private static final HandlerThread handlerThread;
    private WindowManager.LayoutParams mLayoutParams;
    private float mPointDownX;
    private float mPointDownY;
    private int mScreenHeight;
    private int mScreenWidth;
    private int mTouchSlop;
    private WindowManager mWindowManager;
    private View mWindowView;
    private float mDownX = 0.0f;
    private float mDownY = 0.0f;
    private long mLastResponseTime = 0;
    private String assistId = null;
    private boolean assistPopHidden = false;
    private int mAssistStatus = 0;
    private final String[] mAssistStatuses = {"协助断开", "协助中", "协助断开", "协助中", "协助完成", "协助断开"};
    private final Handler mHandler = new Handler(handlerThread.getLooper()) {
        @Override
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 2) {
                new AssistFunc(null).exit();
            } else {
                if (i != 101) {
                    return;
                }
                AssistService.this.doAssist();
            }
        }
    };
    private final Handler mUIHandler = new Handler(Looper.getMainLooper()) {
        @Override
        public void handleMessage(Message message) {
            super.handleMessage(message);
            switch (message.what) {
                case 200:
                    AssistService.this.showFloatWindow();
                    break;
                case 201:
                    AssistService.this.hideFloatWindow();
                    break;
                case 202:
                    AssistService.this.updateFloatIcon();
                    break;
            }
        }
    };
    private final Messenger messenger = new Messenger(new Handler(handlerThread.getLooper()) {
        @Override
        public void handleMessage(Message message) {
            super.handleMessage(message);
            switch (message.what) {
                case 2000001:
                    Bundle data = message.getData();
                    if (data != null) {
                        AssistService.this.assistNotify(data.getString("message_key"));
                        break;
                    }
                    break;
                case 2000002:
                    AssistService.this.sendBroadcast();
                    break;
            }
        }
    });
    private final ServiceConnection serviceConnection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        }

        @Override
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };

    static {
        HandlerThread handlerThread2 = new HandlerThread("assist_thread");
        handlerThread = handlerThread2;
        handlerThread2.start();
    }

    private void animationStop(int i, int i2, int i3) {
        int[] iArr = {i2, 0};
        if (i == 0) {
            iArr[1] = 0;
        } else {
            iArr[1] = this.mScreenWidth - i3;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        valueAnimatorOfInt.setDuration(500L);
        valueAnimatorOfInt.addUpdateListener(this);
        valueAnimatorOfInt.start();
    }

    private void assistNotify(String str) {
        AssistNotify assistNotify = (AssistNotify) JsonUtil.parseJson(str, AssistNotify.class);
        if (assistNotify == null) {
            MyLog.w("[Lc]::Assist", "协助通知为null");
            return;
        }
        if (!"ENTRY".equals(assistNotify.getOperate())) {
            stopAssist();
            return;
        }
        this.assistId = assistNotify.getAssistId();
        this.assistPopHidden = assistNotify.isHidden();
        if (TextUtils.isEmpty(this.assistId)) {
            MyLog.w("[Lc]::Assist", "协助id为空");
        } else {
            startAssist();
        }
    }

    private void assistTimeout() {
        setStatus(2);
        stopAssist();
    }

    private synchronized void doAssist() {
        ModelFactory.getAssistModel().requestAssistTask(this.assistId, new ZCallback<String>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(int i, String str) {
                super.onError(i, str);
                if (i == 107000400) {
                    AssistService.this.stopAssist();
                }
                UrlCache.nextHttpUrl(i);
            }

            @Override
            public void onNext(String str) {
                AssistService.this.mLastResponseTime = SystemClock.elapsedRealtime();
            }
        });
        sendHeartMsg(false);
    }

    private int getImageWidth() {
        View view = this.mWindowView;
        if (view == null) {
            return -1;
        }
        return view.getWidth();
    }

    private WindowManager getWindowManager() {
        if (this.mWindowManager == null) {
            this.mWindowManager = (WindowManager) getSystemService("window");
        }
        return this.mWindowManager;
    }

    private void hideFloatWindow() {
        if (this.mWindowView == null) {
            return;
        }
        try {
            getWindowManager().removeView(this.mWindowView);
        } catch (Throwable th) {
            MyLog.e("[Lc]::Assist", "协助隐藏悬浮窗异常！ ", th);
        }
        this.mWindowView = null;
        setStatus(0);
    }

    private boolean isConnect() {
        return this.mAssistStatus == 1;
    }

    private void sendBroadcast() {
        Intent intent = new Intent("com.xh.common.service.assist");
        intent.putExtra("status", this.mAssistStatus);
        sendBroadcast(intent);
    }

    private void sendHeartMsg(boolean z) {
        if (isConnect()) {
            if (SystemClock.elapsedRealtime() - this.mLastResponseTime > 60000) {
                assistTimeout();
                return;
            }
            Message messageObtainMessage = this.mHandler.obtainMessage(101);
            if (z) {
                messageObtainMessage.sendToTarget();
            } else {
                messageObtainMessage.setTarget(this.mHandler);
                this.mHandler.sendMessageDelayed(messageObtainMessage, 8000L);
            }
        }
    }

    private void setStatus(int i) {
        this.mAssistStatus = i;
        sendBroadcast();
        if (this.assistPopHidden) {
            return;
        }
        if (i == 0) {
            this.mUIHandler.sendEmptyMessage(201);
        } else if (i == 1) {
            if (this.mUIHandler.hasMessages(201)) {
                this.mUIHandler.removeMessages(201);
            }
            this.mUIHandler.sendEmptyMessage(200);
        } else if (i == 2 || i == 4) {
            this.mUIHandler.sendEmptyMessageDelayed(201, 120000L);
        } else if (i == 5) {
        }
        this.mUIHandler.sendEmptyMessage(202);
    }

    private void showFloatWindow() {
        if (this.mWindowView != null) {
            return;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.mScreenHeight = displayMetrics.heightPixels;
        this.mScreenWidth = displayMetrics.widthPixels;
        View viewCreateContentView = createContentView(this);
        this.mWindowView = viewCreateContentView;
        viewCreateContentView.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    AssistService.this.mPointDownX = motionEvent.getRawX();
                    AssistService.this.mPointDownY = motionEvent.getRawY();
                    AssistService.this.mDownX = motionEvent.getRawX();
                    AssistService.this.mDownY = motionEvent.getRawY();
                } else if (action == 1) {
                    AssistService.this.mPointDownX = -1.0f;
                    AssistService.this.mPointDownY = -1.0f;
                    int imageWidth = AssistService.this.getImageWidth();
                    if (imageWidth != -1) {
                        if (AssistService.this.mLayoutParams.x + (imageWidth / 2) > AssistService.this.mScreenWidth / 2) {
                            AssistService assistService = AssistService.this;
                            assistService.animationStop(1, assistService.mLayoutParams.x, imageWidth);
                        } else {
                            AssistService assistService2 = AssistService.this;
                            assistService2.animationStop(0, assistService2.mLayoutParams.x, imageWidth);
                        }
                        if (Math.abs(motionEvent.getRawX() - AssistService.this.mDownX) > AssistService.this.mTouchSlop || Math.abs(motionEvent.getRawY() - AssistService.this.mDownY) > AssistService.this.mTouchSlop) {
                            return true;
                        }
                    }
                } else if (action == 2) {
                    AssistService.this.updatePosition(motionEvent.getRawX() - AssistService.this.mPointDownX, motionEvent.getRawY() - AssistService.this.mPointDownY);
                    AssistService.this.mPointDownX = motionEvent.getRawX();
                    AssistService.this.mPointDownY = motionEvent.getRawY();
                    return false;
                }
                return false;
            }
        });
        this.mTouchSlop = ViewConfiguration.get(this).getScaledTouchSlop();
        this.mWindowView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AssistService.this, (Class<?>) RemoteAssistActivity.class);
                intent.addFlags(268435456);
                AssistService.this.startActivity(intent);
            }
        });
        updateFloatIcon();
        this.mLayoutParams = new WindowManager.LayoutParams();
        if (Build.VERSION.SDK_INT >= 26) {
            this.mLayoutParams.type = 2038;
        } else {
            this.mLayoutParams.type = 2003;
        }
        this.mLayoutParams.format = 1;
        this.mLayoutParams.gravity = 51;
        this.mLayoutParams.flags = 8;
        this.mLayoutParams.x = this.mScreenWidth - getImageWidth();
        this.mLayoutParams.y = this.mScreenHeight / 2;
        this.mLayoutParams.width = -2;
        this.mLayoutParams.height = -2;
        try {
            getWindowManager().addView(this.mWindowView, this.mLayoutParams);
        } catch (Throwable th) {
            MyLog.e("[Lc]::Assist", "协助显示悬浮窗异常！ ", th);
        }
    }

    private void stopAssist() {
        if (isConnect()) {
            MyLog.i("[Lc]::Assist", "准备退出协助..");
            LauncherUtil.setScreenCloseTime(300000);
            setStatus(4);
            this.assistId = null;
            MyLog.i("[Lc]::Assist", "协助退出成功");
        }
        ThreadManager.getInstance().shutdownAll();
        Task.clear();
    }

    private void updateFloatIcon() {
        View view = this.mWindowView;
        if (view == null) {
            return;
        }
        ((TextView) view.findViewById(R.id.tvAssistStatus)).setText(this.mAssistStatuses[this.mAssistStatus]);
    }

    private void updatePosition(float f, float f2) {
        updatePositionTo((int) (this.mLayoutParams.x + f), (int) (this.mLayoutParams.y + f2));
    }

    private void updatePositionTo(int i, int i2) {
        if (this.mWindowView == null) {
            return;
        }
        this.mLayoutParams.x = i;
        this.mLayoutParams.y = i2;
        if (this.mLayoutParams.x < 0) {
            this.mLayoutParams.x = 0;
        }
        if (this.mLayoutParams.y < 0) {
            this.mLayoutParams.y = 0;
        }
        int width = this.mLayoutParams.x + this.mWindowView.getWidth();
        int i3 = this.mScreenWidth;
        if (width > i3) {
            this.mLayoutParams.x = i3 - this.mWindowView.getWidth();
        }
        int height = this.mLayoutParams.y + this.mWindowView.getHeight();
        int i4 = this.mScreenHeight;
        if (height > i4) {
            this.mLayoutParams.y = i4 - this.mWindowView.getHeight();
        }
        try {
            getWindowManager().updateViewLayout(this.mWindowView, this.mLayoutParams);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public View createContentView(Context context) {
        return View.inflate(context, R.layout.window_assist, null);
    }

    @Override
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.mLayoutParams.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        updatePositionTo(this.mLayoutParams.x, this.mLayoutParams.y);
    }

    @Override
    public IBinder onBind(Intent intent) {
        Configuration.loadEnvironment();
        CacheManager.clearCache();
        bindService(new Intent(this, (Class<?>) LauncherService.class), this.serviceConnection, 1);
        return this.messenger.getBinder();
    }

    @Override
    public void onCreate() {
        super.onCreate();
    }

    @Override
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent.getAction().equals("QUIT")) {
            if (intent.getBooleanExtra("immediate", false)) {
                setStatus(0);
                stopSelf();
            }
            stopAssist();
        }
        return super.onStartCommand(intent, i, i2);
    }

    @Override
    public boolean onUnbind(Intent intent) {
        unbindService(this.serviceConnection);
        stopAssist();
        return super.onUnbind(intent);
    }

    public synchronized void startAssist() {
        LauncherUtil.setScreenCloseTime(Integer.MAX_VALUE);
        if (isConnect()) {
            MyLog.i("[Lc]::Assist", "正在协助中...");
        } else {
            MyLog.i("[Lc]::Assist", "正在获取任务");
            setStatus(1);
            this.mLastResponseTime = SystemClock.elapsedRealtime();
            sendHeartMsg(true);
        }
    }
}
