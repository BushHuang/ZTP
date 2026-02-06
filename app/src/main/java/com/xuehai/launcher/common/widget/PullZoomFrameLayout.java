package com.xuehai.launcher.common.widget;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.core.view.ViewCompat;

public class PullZoomFrameLayout extends FrameLayout {
    private static final String TAG_CONTENT = "content";
    private static final String TAG_HEADER = "header";
    private static final String TAG_ZOOM = "zoom";
    private AnimatorSet animatorSet;
    private View contentView;
    private float downX;
    private float downY;
    private boolean enableZoom;
    private int headerHeight;
    private ViewGroup.MarginLayoutParams headerParams;
    private View headerView;
    private boolean isActionDown;
    private boolean isFooter;
    private final boolean isPostdeay;
    private boolean isStartScroll;
    private boolean isZooming;
    private float lastEventX;
    private float lastEventY;
    private int maxY;
    private int maxZoomHeight;
    private OnPullZoomListener pullZoomListener;
    private final Scroller scroller;
    private float sensitive;
    private int thresholdHeight;
    private final int touchSlop;
    private int zoomTime;
    private View zoomView;

    public static abstract class OnPullZoomListener {
        public void onPullZoom(int i, int i2) {
        }

        public void onZoomFinish() {
        }

        public void startScrollPage() {
        }
    }

    public PullZoomFrameLayout(Context context) {
        this(context, null);
    }

    public PullZoomFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public PullZoomFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.sensitive = 1.5f;
        this.zoomTime = 500;
        this.isActionDown = false;
        this.isZooming = false;
        this.isPostdeay = false;
        this.isStartScroll = false;
        this.scroller = new Scroller(getContext());
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                if (PullZoomFrameLayout.this.contentView != null) {
                    PullZoomFrameLayout.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    PullZoomFrameLayout pullZoomFrameLayout = PullZoomFrameLayout.this;
                    pullZoomFrameLayout.maxY = pullZoomFrameLayout.contentView.getTop();
                }
            }
        });
    }

    private void findTagViews(View view) {
        String str;
        if (!(view instanceof ViewGroup)) {
            if (!(view.getTag() instanceof String) || (str = (String) view.getTag()) == null) {
                return;
            }
            if ("content".equals(str) && this.contentView == null) {
                this.contentView = view;
            }
            if ("header".equals(str) && this.headerView == null) {
                this.headerView = view;
            }
            if ("zoom".equals(str) && this.zoomView == null) {
                this.zoomView = view;
                return;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getTag() instanceof String) {
                String str2 = (String) childAt.getTag();
                if (str2 != null) {
                    if ("content".equals(str2) && this.contentView == null) {
                        this.contentView = childAt;
                    }
                    if ("header".equals(str2) && this.headerView == null) {
                        this.headerView = childAt;
                    }
                    if ("zoom".equals(str2) && this.zoomView == null) {
                        this.zoomView = childAt;
                    }
                }
                if (childAt instanceof ViewGroup) {
                    findTagViews(childAt);
                }
            }
        }
    }

    private boolean isBottom() {
        return getScrollY() >= this.maxY;
    }

    private boolean isTop() {
        return getScrollY() <= 0;
    }

    @Override
    public void computeScroll() {
        super.computeScroll();
        if (!this.scroller.computeScrollOffset()) {
            OnPullZoomListener onPullZoomListener = this.pullZoomListener;
            if (onPullZoomListener == null || !this.isStartScroll) {
                return;
            }
            this.isStartScroll = false;
            onPullZoomListener.onZoomFinish();
            return;
        }
        this.isStartScroll = true;
        this.headerParams.height = this.scroller.getCurrY();
        this.headerView.setLayoutParams(this.headerParams);
        OnPullZoomListener onPullZoomListener2 = this.pullZoomListener;
        if (onPullZoomListener2 != null) {
            onPullZoomListener2.onPullZoom(this.headerHeight, this.headerParams.height);
        }
        ViewCompat.postInvalidateOnAnimation(this);
    }

    public AnimatorSet getAnimatorSet() {
        return this.animatorSet;
    }

    public boolean isEnableZoom() {
        return this.enableZoom;
    }

    public boolean isFooter() {
        return this.isFooter;
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.enableZoom) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.downX = motionEvent.getX();
            this.downY = motionEvent.getY();
        } else if (action == 2) {
            float fAbs = Math.abs(motionEvent.getX() - this.downX);
            float fAbs2 = Math.abs(motionEvent.getY() - this.downY);
            if (fAbs2 > this.touchSlop && fAbs2 > fAbs) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        findTagViews(this);
        View view = this.headerView;
        if (view == null || this.zoomView == null || this.contentView == null) {
            throw new IllegalStateException("header , content, zoom 都不允许为空,请在Xml布局中设置Tag，或者使用属性设置");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.headerParams = marginLayoutParams;
        this.headerHeight = marginLayoutParams.height;
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        OnPullZoomListener onPullZoomListener;
        OnPullZoomListener onPullZoomListener2;
        OnPullZoomListener onPullZoomListener3;
        if (!this.enableZoom) {
            return super.onTouchEvent(motionEvent);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.lastEventX = x;
            this.downX = x;
            this.lastEventY = y;
            this.downY = y;
            this.scroller.abortAnimation();
            this.isActionDown = true;
        } else if (actionMasked == 1) {
            this.isActionDown = false;
            if (this.headerParams.height >= this.thresholdHeight && (onPullZoomListener = this.pullZoomListener) != null) {
                onPullZoomListener.startScrollPage();
            }
            if (this.isZooming) {
                this.scroller.startScroll(0, this.headerParams.height, 0, -(this.headerParams.height - this.headerHeight), this.zoomTime);
                this.isZooming = false;
                ViewCompat.postInvalidateOnAnimation(this);
            }
        } else if (actionMasked == 2) {
            if (!this.isActionDown) {
                this.lastEventX = x;
                this.downX = x;
                this.lastEventY = y;
                this.downY = y;
                this.scroller.abortAnimation();
                this.isActionDown = true;
            }
            AnimatorSet animatorSet = this.animatorSet;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            float fAbs = Math.abs(x - this.downX);
            float fAbs2 = Math.abs(y - this.downY);
            float f = y - this.lastEventY;
            this.lastEventY = y;
            if (this.isFooter) {
                if (fAbs2 > fAbs && fAbs2 > this.touchSlop) {
                    int i = (int) (this.headerParams.height + ((-f) / this.sensitive) + 0.5d);
                    int i2 = this.headerHeight;
                    if (i <= i2) {
                        this.isZooming = false;
                    } else {
                        i2 = this.maxZoomHeight;
                        if (i >= i2) {
                            this.isZooming = true;
                        } else {
                            this.isZooming = true;
                            this.headerParams.height = i;
                            this.headerView.setLayoutParams(this.headerParams);
                            onPullZoomListener2 = this.pullZoomListener;
                            if (onPullZoomListener2 != null) {
                                onPullZoomListener2.onPullZoom(this.headerHeight, this.headerParams.height);
                            }
                        }
                    }
                    i = i2;
                    this.headerParams.height = i;
                    this.headerView.setLayoutParams(this.headerParams);
                    onPullZoomListener2 = this.pullZoomListener;
                    if (onPullZoomListener2 != null) {
                    }
                }
            } else if (fAbs2 > fAbs && fAbs2 > this.touchSlop) {
                int i3 = (int) (this.headerParams.height + (f / this.sensitive) + 0.5d);
                int i4 = this.headerHeight;
                if (i3 <= i4) {
                    this.isZooming = false;
                } else {
                    i4 = this.maxZoomHeight;
                    if (i3 >= i4) {
                        this.isZooming = true;
                    } else {
                        this.isZooming = true;
                        this.headerParams.height = i3;
                        this.headerView.setLayoutParams(this.headerParams);
                        onPullZoomListener3 = this.pullZoomListener;
                        if (onPullZoomListener3 != null) {
                            onPullZoomListener3.onPullZoom(this.headerHeight, this.headerParams.height);
                        }
                    }
                }
                i3 = i4;
                this.headerParams.height = i3;
                this.headerView.setLayoutParams(this.headerParams);
                onPullZoomListener3 = this.pullZoomListener;
                if (onPullZoomListener3 != null) {
                }
            }
        } else if (actionMasked == 3) {
        }
        return this.isZooming || super.onTouchEvent(motionEvent);
    }

    public void setAnimatorSet(AnimatorSet animatorSet) {
        this.animatorSet = animatorSet;
    }

    public void setEnableZoom(boolean z) {
        this.enableZoom = z;
    }

    public void setFooter(boolean z) {
        this.isFooter = z;
    }

    public void setMaxZoomHeight(int i) {
        this.maxZoomHeight = i;
    }

    public void setOnPullZoomListener(OnPullZoomListener onPullZoomListener) {
        this.pullZoomListener = onPullZoomListener;
    }

    public void setSensitive(float f) {
        this.sensitive = f;
    }

    public void setThresholdHeight(int i) {
        this.thresholdHeight = i;
    }

    public void setZoomTime(int i) {
        this.zoomTime = i;
    }
}
