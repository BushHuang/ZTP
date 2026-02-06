package com.xh.response.libcommon.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;

public class DragFloatActionButton extends AppCompatImageView {
    private boolean isDrag;
    private int lastX;
    private int lastY;
    private int parentHeight;
    private int parentWidth;

    public DragFloatActionButton(Context context) {
        this(context, null);
    }

    public DragFloatActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DragFloatActionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        bindDrag();
    }

    private boolean isNotDrag() {
        return !this.isDrag && (getX() == 0.0f || getX() == ((float) (this.parentWidth - getWidth())));
    }

    private void moveHide(int i) {
        animate().setInterpolator(new DecelerateInterpolator()).setDuration(500L).xBy((this.parentWidth - getWidth()) - getX()).start();
    }

    private void onDrag(float f, float f2) {
        setX(f);
        setY(f2);
    }

    private void onStartDrag() {
    }

    private void onStop(int i, int i2) {
        animate().setInterpolator(new DecelerateInterpolator()).setDuration(500L).xBy((i2 - getWidth()) - getX()).start();
    }

    private void startDrag() {
        this.isDrag = true;
        getParent().requestDisallowInterceptTouchEvent(true);
        onStartDrag();
    }

    public void bindDrag() {
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.lambda$bindDrag$0$DragFloatActionButton(view, motionEvent);
            }
        });
        setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                return this.f$0.lambda$bindDrag$1$DragFloatActionButton(view);
            }
        });
    }

    public boolean lambda$bindDrag$0$DragFloatActionButton(View view, MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.lastX = rawX;
            this.lastY = rawY;
            if (getParent() != null) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                this.parentHeight = viewGroup.getHeight();
                this.parentWidth = viewGroup.getWidth();
            }
        } else if (action != 1) {
            if (action == 2 && this.isDrag) {
                int i = rawX - this.lastX;
                int i2 = rawY - this.lastY;
                float x = getX() + i;
                float y = getY() + i2;
                if (x < 0.0f) {
                    x = 0.0f;
                } else if (x > this.parentWidth - getWidth()) {
                    x = this.parentWidth - getWidth();
                }
                if (y < 0.0f) {
                    y = 0.0f;
                } else {
                    float height = getHeight() + y;
                    int i3 = this.parentHeight;
                    if (height > i3) {
                        y = i3 - getHeight();
                    }
                }
                onDrag(x, y);
                this.lastX = rawX;
                this.lastY = rawY;
            }
        } else if (this.isDrag) {
            getParent().requestDisallowInterceptTouchEvent(false);
            this.isDrag = false;
            onStop(rawX, this.parentWidth);
        }
        return this.isDrag;
    }

    public boolean lambda$bindDrag$1$DragFloatActionButton(View view) {
        startDrag();
        return true;
    }
}
