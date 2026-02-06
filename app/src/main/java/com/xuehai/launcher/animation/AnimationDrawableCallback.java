package com.xuehai.launcher.animation;

import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import com.xuehai.launcher.component.MyLog;
import java.lang.reflect.Field;

public abstract class AnimationDrawableCallback implements Drawable.Callback {
    private final AnimationDrawable animationDrawable;
    private boolean mIsCallbackTriggered = false;
    private Drawable mLastFrame;
    private Drawable.Callback mWrappedCallback;

    public AnimationDrawableCallback(AnimationDrawable animationDrawable, Drawable.Callback callback) {
        this.animationDrawable = animationDrawable;
        this.mLastFrame = animationDrawable.getFrame(animationDrawable.getNumberOfFrames() - 1);
        this.mWrappedCallback = callback;
    }

    private int getCurFrameIndex() throws NoSuchFieldException {
        try {
            Field declaredField = this.animationDrawable.getClass().getDeclaredField("mCurFrame");
            declaredField.setAccessible(true);
            return ((Integer) declaredField.get(this.animationDrawable)).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2;
        Drawable.Callback callback = this.mWrappedCallback;
        if (callback != null) {
            callback.invalidateDrawable(drawable);
        }
        MyLog.i("[Lc]::spring_label", "invalidateDrawable() [" + getCurFrameIndex() + "] >>> " + drawable);
        if (this.mIsCallbackTriggered || (drawable2 = this.mLastFrame) == null || !drawable2.equals(drawable.getCurrent())) {
            return;
        }
        this.mIsCallbackTriggered = true;
        onAnimationComplete();
    }

    public abstract void onAnimationComplete();

    @Override
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        MyLog.i("[Lc]::spring_label", "scheduleDrawable() >>> [" + getCurFrameIndex() + "] who = " + drawable + ", what = " + runnable + ", when = " + j);
        Drawable.Callback callback = this.mWrappedCallback;
        if (callback != null) {
            callback.scheduleDrawable(drawable, runnable, j);
        }
    }

    @Override
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        MyLog.i("[Lc]::spring_label", "unscheduleDrawable() >>> [" + getCurFrameIndex() + "] who = " + drawable + ", what = " + runnable);
        Drawable.Callback callback = this.mWrappedCallback;
        if (callback != null) {
            callback.unscheduleDrawable(drawable, runnable);
        }
    }
}
