package com.xuehai.launcher.control.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.view.MotionEvent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.xh.view.util.DisplayUtil;
import com.xuehai.launcher.control.R;

public class FloatingView extends FrameLayout {
    private int lastX;
    private final WindowManager.LayoutParams mParams;
    private final Point mPoint;
    private int mTouchStartX;
    private int mTouchStartY;
    private final int num;

    public FloatingView(Context context) {
        super(context);
        this.num = getResources().getDimensionPixelSize(R.dimen.dp_100);
        inflate(context, R.layout.floating_view, this);
        this.mPoint = DisplayUtil.getScreenSize(context);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.mParams = layoutParams;
        layoutParams.gravity = 8388659;
        if (Build.VERSION.SDK_INT >= 26) {
            this.mParams.type = 2038;
        } else {
            this.mParams.type = 2003;
        }
        this.mParams.format = 1;
        this.mParams.flags = 327976;
        this.mParams.width = this.num;
        this.mParams.height = this.num;
    }

    public FloatingView(Context context, int i) {
        this(context);
        Glide.with(context).load(Integer.valueOf(i)).asGif().into((ImageView) findViewById(R.id.float_image));
    }

    private int getCurrentX() {
        return getResources().getConfiguration().orientation == 2 ? this.mPoint.y : this.mPoint.x;
    }

    private int getCurrentY() {
        return getResources().getConfiguration().orientation == 2 ? this.mPoint.x : this.mPoint.y;
    }

    private void sideStop(int i) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.lambda$sideStop$0$FloatingView(valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
    }

    private void updatePosition(int i, int i2) {
        this.lastX = getCurrentX();
        if (this.mParams.x + i < 0) {
            this.mParams.x = 0;
        } else if (this.mParams.x + i > getCurrentX() - this.num) {
            this.mParams.x = getCurrentX() - this.num;
        } else {
            this.mParams.x += i;
        }
        if (this.mParams.y + i2 < 0) {
            this.mParams.y = 0;
        } else if (this.mParams.y > getCurrentY() - this.num) {
            this.mParams.y = getCurrentY() - this.num;
        } else {
            this.mParams.y += i2;
        }
        FloatingManager.getInstance().updateView(this, this.mParams);
    }

    public void hide() {
        FloatingManager.getInstance().removeView(this);
    }

    public void lambda$sideStop$0$FloatingView(ValueAnimator valueAnimator) {
        this.mParams.x += ((Integer) valueAnimator.getAnimatedValue()).intValue();
        FloatingManager.getInstance().updateView(this, this.mParams);
    }

    @Override
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (getCurrentX() != this.lastX) {
            this.lastX = getCurrentX();
            this.mParams.x = getCurrentX() - this.num;
            this.mParams.y = (getCurrentY() / 2) - (this.num / 2);
            FloatingManager.getInstance().updateView(this, this.mParams);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    updatePosition(((int) motionEvent.getRawX()) - this.mTouchStartX, ((int) motionEvent.getRawY()) - this.mTouchStartY);
                    this.mTouchStartX = (int) motionEvent.getRawX();
                    this.mTouchStartY = (int) motionEvent.getRawY();
                }
            } else if (getResources().getConfiguration().orientation == 2) {
                if (this.mParams.x > (this.mPoint.y / 2) - (this.num / 2)) {
                    sideStop(this.mPoint.y - this.mParams.x);
                } else {
                    sideStop(-this.mParams.x);
                }
            } else if (this.mParams.x > (this.mPoint.x / 2) - (this.num / 2)) {
                sideStop(this.mPoint.x - this.mParams.x);
            } else {
                sideStop(-this.mParams.x);
            }
        } else {
            if (motionEvent.getPointerCount() != 1) {
                return false;
            }
            this.mTouchStartX = (int) motionEvent.getRawX();
            this.mTouchStartY = (int) motionEvent.getRawY();
        }
        return true;
    }

    public void show() {
        this.mParams.x = getCurrentX() - this.num;
        this.mParams.y = (getCurrentY() / 2) - (this.num / 2);
        FloatingManager.getInstance().addView(this, this.mParams);
        this.lastX = getCurrentX();
    }
}
