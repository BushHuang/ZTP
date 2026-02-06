package com.xuehai.launcher.control.widget;

import android.view.View;
import android.view.WindowManager;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xuehai.launcher.component.MyLog;

public class FloatingManager {
    private final WindowManager mWindowManager;

    private static final class InstanceHolder {
        static final FloatingManager mInstance = new FloatingManager();

        private InstanceHolder() {
        }
    }

    private FloatingManager() {
        this.mWindowManager = (WindowManager) XhBaseApplication.mContext.getApplicationContext().getSystemService("window");
    }

    public static FloatingManager getInstance() {
        return InstanceHolder.mInstance;
    }

    protected void addView(View view, WindowManager.LayoutParams layoutParams) {
        try {
            MyLog.i("[Lc]::float_view", "显示悬浮弹窗 ");
            this.mWindowManager.addView(view, layoutParams);
        } catch (Exception e) {
            MyLog.e("[Lc]::float_view", "显示悬浮弹窗失败 ", e);
            e.printStackTrace();
        }
    }

    protected void removeView(View view) {
        try {
            MyLog.i("[Lc]::float_view", "移除悬浮弹窗 ");
            this.mWindowManager.removeView(view);
        } catch (Exception e) {
            MyLog.e("[Lc]::float_view", "移除悬浮弹窗失败 ", e);
            e.printStackTrace();
        }
    }

    protected void updateView(View view, WindowManager.LayoutParams layoutParams) {
        try {
            MyLog.i("[Lc]::float_view", "更新悬浮弹窗 ");
            this.mWindowManager.updateViewLayout(view, layoutParams);
        } catch (Exception e) {
            MyLog.e("[Lc]::float_view", "更新悬浮弹窗失败 ", e);
            e.printStackTrace();
        }
    }
}
