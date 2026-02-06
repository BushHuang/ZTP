package com.xuehai.launcher.control.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.data.util.ScreenUtils;
import com.zaze.utils.ZStringUtil;

public class ScreenLockView extends Dialog {
    private final Handler handler;
    private long keepTime;
    private final Callback mCallback;
    private Runnable runnable;

    interface Callback {
        void onFinish();
    }

    public ScreenLockView(Context context, long j, Callback callback) {
        super(context, R.style.MyDialog);
        this.handler = new Handler(Looper.getMainLooper());
        this.mCallback = callback;
        this.keepTime = j;
        setCancelable(false);
    }

    private void setTime() {
        long j = this.keepTime;
        ((TextView) findViewById(R.id.screenLockClockTv)).setText(ZStringUtil.format("%02d:%02d", Integer.valueOf((int) (j / 60000)), Integer.valueOf((int) ((j / 1000) % 60))));
        this.keepTime -= 1000;
    }

    @Override
    public void hide() {
        super.hide();
        Runnable runnable = this.runnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
    }

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                window.setType(2038);
            } else {
                window.setType(2003);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenOrientation = 1;
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
        setContentView(R.layout.screen_lock_view);
    }

    @Override
    public void show() {
        super.show();
        Window window = getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                window.setType(2038);
            } else {
                window.setType(2003);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            if (Build.VERSION.SDK_INT >= 19) {
                ScreenUtils.INSTANCE.addLayoutFullScreen(window, false);
            }
        }
        setTime();
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                if (ScreenLockView.this.keepTime > 0) {
                    ScreenLockView.this.setTime();
                    ScreenLockView.this.handler.postDelayed(this, 1000L);
                } else {
                    ScreenLockView.this.handler.removeCallbacks(ScreenLockView.this.runnable);
                    ScreenLockView.this.runnable = null;
                    ScreenLockView.this.dismiss();
                    ScreenLockView.this.mCallback.onFinish();
                }
            }
        };
        this.runnable = runnable;
        this.handler.postDelayed(runnable, 1000L);
    }
}
