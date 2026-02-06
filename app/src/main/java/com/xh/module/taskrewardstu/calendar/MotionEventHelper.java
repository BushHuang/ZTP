package com.xh.module.taskrewardstu.calendar;

import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewParent;
import kotlin.Metadata;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ(\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J(\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J(\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J(\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/xh/module/taskrewardstu/calendar/MotionEventHelper;", "", "()V", "TAG", "", "lastX", "", "lastY", "dispatchTouchLeftEvent", "", "ev", "Landroid/view/MotionEvent;", "parent", "Landroid/view/ViewParent;", "isBottom", "", "x1", "y1", "x2", "y2", "isLeft", "isRight", "isTop", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MotionEventHelper {
    private final String TAG = "MotionEventHelper";
    private float lastX;
    private float lastY;

    private final boolean isBottom(float x1, float y1, float x2, float y2) {
        return y2 - y1 > Math.abs(x1 - x2);
    }

    private final boolean isLeft(float x1, float y1, float x2, float y2) {
        return x1 - x2 > Math.abs(y2 - y1);
    }

    private final boolean isRight(float x1, float y1, float x2, float y2) {
        return x2 - x1 > Math.abs(y2 - y1);
    }

    private final boolean isTop(float x1, float y1, float x2, float y2) {
        return y1 - y2 > Math.abs(x1 - x2);
    }

    public final void dispatchTouchLeftEvent(MotionEvent ev, ViewParent parent) {
        if (ev != null && ev.getAction() == 0) {
            this.lastX = ev.getX();
            this.lastY = ev.getY();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            Log.i(this.TAG, "requestDisallowInterceptTouchEvent()  ACTION_DOWN true");
        }
        if (ev != null && ev.getAction() == 2) {
            float x = ev.getX();
            float y = ev.getY();
            if (isLeft(this.lastX, this.lastY, x, y) || isRight(this.lastX, this.lastY, x, y)) {
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                Log.i(this.TAG, "requestDisallowInterceptTouchEvent() ACTION_MOVE true");
            } else {
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
                Log.i(this.TAG, "requestDisallowInterceptTouchEvent() ACTION_MOVE false");
            }
            this.lastX = x;
            this.lastY = y;
        }
    }
}
