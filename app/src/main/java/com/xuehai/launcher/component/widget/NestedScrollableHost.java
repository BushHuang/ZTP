package com.xuehai.launcher.component.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.component.MyLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0013\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\rH\u0002J\"\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\rH\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020#H\u0002J\u0010\u0010&\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020#H\u0016J\u0010\u0010'\u001a\u00020!2\b\u0010(\u001a\u0004\u0018\u00010\u0016J\u0010\u0010)\u001a\u00020!2\b\u0010(\u001a\u0004\u0018\u00010\u0016R\u0016\u0010\b\u001a\u0004\u0018\u00010\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/xuehai/launcher/component/widget/NestedScrollableHost;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "child", "Landroid/view/View;", "getChild", "()Landroid/view/View;", "initialX", "", "initialY", "mDownX", "mViewPagerCurPosition", "", "onPageChangeCallback", "com/xuehai/launcher/component/widget/NestedScrollableHost$onPageChangeCallback$1", "Lcom/xuehai/launcher/component/widget/NestedScrollableHost$onPageChangeCallback$1;", "parentViewPager", "Landroidx/viewpager2/widget/ViewPager2;", "getParentViewPager", "()Landroidx/viewpager2/widget/ViewPager2;", "touchSlop", "canChildScroll", "", "orientation", "delta", "canScroll", "view", "handleInterceptTouchEvent", "", "e", "Landroid/view/MotionEvent;", "isChildCanNotConsumeTouchEvent", "event", "onInterceptTouchEvent", "registerChildViewPagerOnPageChangeCallback", "homeAppPager", "unregisterChildViewPagerOnPageChangeCallback", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NestedScrollableHost extends FrameLayout {
    public Map<Integer, View> _$_findViewCache;
    private float initialX;
    private float initialY;
    private float mDownX;
    private int mViewPagerCurPosition;
    private final NestedScrollableHost$onPageChangeCallback$1 onPageChangeCallback;
    private int touchSlop;

    public NestedScrollableHost(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.mDownX = -1.0f;
        this.mViewPagerCurPosition = -1;
        this.onPageChangeCallback = new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                this.this$0.mViewPagerCurPosition = position;
            }
        };
    }

    public NestedScrollableHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.mDownX = -1.0f;
        this.mViewPagerCurPosition = -1;
        this.onPageChangeCallback = new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                this.this$0.mViewPagerCurPosition = position;
            }
        };
    }

    private final boolean canChildScroll(int orientation, float delta) {
        return canScroll(getChild(), orientation, delta);
    }

    private final boolean canScroll(View view, int orientation, float delta) {
        int i = -((int) Math.signum(delta));
        if (orientation == 0) {
            if (view != null) {
                return view.canScrollHorizontally(i);
            }
            return false;
        }
        if (orientation != 1) {
            throw new IllegalArgumentException();
        }
        if (view != null) {
            return view.canScrollVertically(i);
        }
        return false;
    }

    private final View getChild() {
        if (getChildCount() > 0) {
            return getChildAt(0);
        }
        return null;
    }

    private final ViewPager2 getParentViewPager() {
        View view;
        Object parent = getParent();
        if (parent instanceof View) {
            view = (View) parent;
            while (view != null && !(view instanceof ViewPager2)) {
                Object parent2 = view.getParent();
                if (parent2 instanceof View) {
                    view = (View) parent2;
                }
            }
            if (view instanceof ViewPager2) {
                return (ViewPager2) view;
            }
            return null;
        }
        view = null;
    }

    private final void handleInterceptTouchEvent(MotionEvent e) {
        ViewPager2 parentViewPager = getParentViewPager();
        if (parentViewPager != null) {
            int orientation = parentViewPager.getOrientation();
            if (canChildScroll(orientation, -1.0f) || canChildScroll(orientation, 1.0f)) {
                if (e.getAction() == 0) {
                    this.initialX = e.getX();
                    this.initialY = e.getY();
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return;
                }
                if (e.getAction() == 2) {
                    float x = e.getX() - this.initialX;
                    float y = e.getY() - this.initialY;
                    boolean z = orientation == 0;
                    float fAbs = Math.abs(x);
                    float fAbs2 = Math.abs(y);
                    int i = this.touchSlop;
                    if (fAbs > i || fAbs2 > i) {
                        if (!z) {
                            x = y;
                        }
                        if (z == (fAbs2 > fAbs)) {
                            if (canChildScroll(orientation, x) && canScroll(getParentViewPager(), orientation, x)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                return;
                            } else {
                                getParent().requestDisallowInterceptTouchEvent(false);
                                return;
                            }
                        }
                        if (canChildScroll(orientation, x)) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        } else if (canScroll(getParentViewPager(), orientation, x)) {
                            getParent().requestDisallowInterceptTouchEvent(false);
                        } else {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        }
    }

    private final boolean isChildCanNotConsumeTouchEvent(MotionEvent event) {
        if (this.mViewPagerCurPosition == 0) {
            int actionMasked = event.getActionMasked();
            if (actionMasked == 0) {
                this.mDownX = event.getX();
            } else if (actionMasked == 2) {
                if (!(this.mDownX == -1.0f) && event.getX() - this.mDownX > 0.0f && !DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
                    MyLog.i("NestedScrollableHost", "中断事件...");
                    ViewParent parent = getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        handleInterceptTouchEvent(e);
        if (isChildCanNotConsumeTouchEvent(e)) {
            return true;
        }
        return super.onInterceptTouchEvent(e);
    }

    public final void registerChildViewPagerOnPageChangeCallback(ViewPager2 homeAppPager) {
        if (homeAppPager == null) {
            return;
        }
        homeAppPager.registerOnPageChangeCallback(this.onPageChangeCallback);
    }

    public final void unregisterChildViewPagerOnPageChangeCallback(ViewPager2 homeAppPager) {
        if (homeAppPager == null) {
            return;
        }
        homeAppPager.unregisterOnPageChangeCallback(this.onPageChangeCallback);
        this.mDownX = -1.0f;
        this.mViewPagerCurPosition = -1;
    }
}
