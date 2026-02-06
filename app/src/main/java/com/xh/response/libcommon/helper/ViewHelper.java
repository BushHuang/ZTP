package com.xh.response.libcommon.helper;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\bJ&\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\bH\u0007J$\u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\bJ=\u0010\u000b\u001a\u00020\u00042\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\f2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u000f\"\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0010J=\u0010\u0011\u001a\u00020\u00042\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\f2\u0016\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u000f\"\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/xh/response/libcommon/helper/ViewHelper;", "", "()V", "onDoubleTap", "", "view", "Landroid/view/View;", "clicker", "Lkotlin/Function1;", "shakeClick", "shakeClickNoMsg", "snakeClicks", "Lkotlin/Function2;", "", "viewList", "", "(Lkotlin/jvm/functions/Function2;[Landroid/view/View;)V", "snakeClicksNoMsg", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ViewHelper {
    public static final ViewHelper INSTANCE = new ViewHelper();

    private ViewHelper() {
    }

    private static final boolean m283onDoubleTap$lambda2(GestureDetector gestureDetector, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(gestureDetector, "$gestureDetector");
        return gestureDetector.onTouchEvent(motionEvent);
    }

    @JvmStatic
    public static final void shakeClick(View view, final Function1<? super View, Unit> clicker) {
        Intrinsics.checkNotNullParameter(clicker, "clicker");
        if (view == null) {
            return;
        }
        view.setOnClickListener(new ViewShakeOnClickListener() {
            {
                super(0L, null, false, 7, null);
            }

            @Override
            public void onViewClick(View view2, int viewId) {
                Intrinsics.checkNotNullParameter(view2, "view");
                clicker.invoke(view2);
            }
        });
    }

    public final void onDoubleTap(final View view, final Function1<? super View, Unit> clicker) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(clicker, "clicker");
        final GestureDetector gestureDetector = new GestureDetector(view.getContext(), new GestureDetector.SimpleOnGestureListener() {
            @Override
            public boolean onDoubleTap(MotionEvent e) {
                clicker.invoke(view);
                return true;
            }
        });
        gestureDetector.setIsLongpressEnabled(false);
        view.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return ViewHelper.m283onDoubleTap$lambda2(gestureDetector, view2, motionEvent);
            }
        });
    }

    public final void shakeClickNoMsg(View view, final Function1<? super View, Unit> clicker) {
        Intrinsics.checkNotNullParameter(clicker, "clicker");
        if (view == null) {
            return;
        }
        view.setOnClickListener(new ViewShakeOnClickListener() {
            {
                super(0L, null, false, 3, null);
            }

            @Override
            public void onViewClick(View view2, int viewId) {
                Intrinsics.checkNotNullParameter(view2, "view");
                clicker.invoke(view2);
            }
        });
    }

    public final void snakeClicks(final Function2<? super View, ? super Integer, Unit> clicker, View... viewList) {
        Intrinsics.checkNotNullParameter(clicker, "clicker");
        Intrinsics.checkNotNullParameter(viewList, "viewList");
        ViewShakeOnClickListener viewShakeOnClickListener = new ViewShakeOnClickListener() {
            {
                super(0L, null, false, 7, null);
            }

            @Override
            public void onViewClick(View view, int viewId) {
                Intrinsics.checkNotNullParameter(view, "view");
                clicker.invoke(view, Integer.valueOf(viewId));
            }
        };
        int length = viewList.length;
        int i = 0;
        while (i < length) {
            View view = viewList[i];
            i++;
            if (view != null) {
                view.setOnClickListener(viewShakeOnClickListener);
            }
        }
    }

    public final void snakeClicksNoMsg(final Function2<? super View, ? super Integer, Unit> clicker, View... viewList) {
        Intrinsics.checkNotNullParameter(clicker, "clicker");
        Intrinsics.checkNotNullParameter(viewList, "viewList");
        ViewShakeOnClickListener viewShakeOnClickListener = new ViewShakeOnClickListener() {
            {
                super(0L, null, false, 3, null);
            }

            @Override
            public void onViewClick(View view, int viewId) {
                Intrinsics.checkNotNullParameter(view, "view");
                clicker.invoke(view, Integer.valueOf(viewId));
            }
        };
        int length = viewList.length;
        int i = 0;
        while (i < length) {
            View view = viewList[i];
            i++;
            if (view != null) {
                view.setOnClickListener(viewShakeOnClickListener);
            }
        }
    }
}
