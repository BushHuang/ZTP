package com.xh.response.libcommon.utils;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.xh.xhcore.common.util.XHScreenUtil;

public class PopupWindowUtil {
    public static void autoAdjustArrowPos(View view, View view2, View view3, View view4, boolean z) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        view2.getLocationOnScreen(iArr);
        int width = ((iArr[0] - i) + (view2.getWidth() / 2)) - (view3.getWidth() / 2);
        view3.setVisibility(z ? 4 : 0);
        view4.setVisibility(z ? 0 : 4);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view3.getLayoutParams();
        layoutParams.leftMargin = width;
        view3.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view4.getLayoutParams();
        layoutParams2.leftMargin = width;
        view4.setLayoutParams(layoutParams2);
    }

    public static int[] calculatePopWindowPos(View view, View view2) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int height = view.getHeight();
        int screenHeight = XHScreenUtil.getScreenHeight();
        int screenWidth = XHScreenUtil.getScreenWidth();
        view2.measure(0, 0);
        int measuredHeight = view2.getMeasuredHeight();
        int measuredWidth = view2.getMeasuredWidth();
        if ((screenHeight - iArr2[1]) - height < measuredHeight) {
            iArr[0] = screenWidth - measuredWidth;
            iArr[1] = iArr2[1] - measuredHeight;
        } else {
            iArr[0] = screenWidth - measuredWidth;
            iArr[1] = iArr2[1] + height;
        }
        return iArr;
    }

    public static boolean isShowUp(View view, View view2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int height = view.getHeight();
        int screenHeight = XHScreenUtil.getScreenHeight();
        view2.measure(0, 0);
        return (screenHeight - iArr[1]) - height < view2.getMeasuredHeight();
    }

    public static void setUpAdjustArrowPos(final View view, View view2, final View view3) {
        final int width = view2.getWidth();
        final int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        view3.post(new Runnable() {
            @Override
            public void run() {
                int[] iArr2 = new int[2];
                view3.getLocationOnScreen(iArr2);
                ((FrameLayout.LayoutParams) view.getLayoutParams()).leftMargin = ((iArr[0] - iArr2[0]) + (width / 3)) - (view.getWidth() / 2);
            }
        });
    }
}
