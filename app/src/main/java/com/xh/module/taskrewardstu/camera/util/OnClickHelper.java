package com.xh.module.taskrewardstu.camera.util;

import android.view.View;
import com.xh.view.ToastUtil;
import com.xh.xhcore.common.base.XhBaseApplication;

public class OnClickHelper {
    private static final long LIMIT_TIME = 800;
    private static long clickTime;
    private static long lastClickTime;

    public interface SingleDoListener {
        void doIt(Object... objArr);
    }

    private static boolean isCanClick() {
        return System.currentTimeMillis() - clickTime > 400;
    }

    public static boolean isFastDoubleClick() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - lastClickTime) < 800) {
            return true;
        }
        lastClickTime = jCurrentTimeMillis;
        return false;
    }

    public static boolean isFastDoubleClick(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - lastClickTime) < j) {
            return true;
        }
        lastClickTime = jCurrentTimeMillis;
        return false;
    }

    public static boolean isFastDoubleClickShowTips() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - lastClickTime) < 800) {
            ToastUtil.showToast(XhBaseApplication.mContext, "点击过快", 0);
            return true;
        }
        lastClickTime = jCurrentTimeMillis;
        return false;
    }

    public static boolean isFastDoubleClickShowTips(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - lastClickTime) < j) {
            ToastUtil.showToast(XhBaseApplication.mContext, "点击过快", 0);
            return true;
        }
        lastClickTime = jCurrentTimeMillis;
        return false;
    }

    public static void setOnClickListener(View view, final View.OnClickListener onClickListener) {
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view2) {
                if (!OnClickHelper.isCanClick()) {
                    ToastUtil.showToast(XhBaseApplication.mContext, "点击过快", 0);
                    return;
                }
                view2.setEnabled(false);
                View.OnClickListener onClickListener2 = onClickListener;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view2);
                }
                OnClickHelper.updateClickTime();
                view2.setEnabled(true);
            }
        });
    }

    public static void setSingleDoListener(SingleDoListener singleDoListener, Object... objArr) {
        if (isCanClick()) {
            singleDoListener.doIt(objArr);
            updateClickTime();
        }
    }

    private static void updateClickTime() {
        clickTime = System.currentTimeMillis();
    }
}
