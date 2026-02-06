package com.xh.response.libcommon.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u0010\u001a\u00020\u000fH\u0014J \u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0002J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J \u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/xh/response/libcommon/widget/ViewPager2Container;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "disallowParentInterceptDownEvent", "", "mViewPager2", "Landroidx/viewpager2/widget/ViewPager2;", "startX", "startY", "", "onFinishInflate", "onHorizontalActionMove", "endX", "disX", "disY", "onInterceptTouchEvent", "ev", "Landroid/view/MotionEvent;", "onVerticalActionMove", "endY", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ViewPager2Container extends RelativeLayout {
    public Map<Integer, View> _$_findViewCache;
    private boolean disallowParentInterceptDownEvent;
    private ViewPager2 mViewPager2;
    private int startX;
    private int startY;

    public ViewPager2Container(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public ViewPager2Container(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public ViewPager2Container(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.disallowParentInterceptDownEvent = true;
    }

    public ViewPager2Container(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void onHorizontalActionMove(int endX, int disX, int disY) {
        ViewPager2 viewPager2 = this.mViewPager2;
        if ((viewPager2 == null ? null : viewPager2.getAdapter()) == null) {
            return;
        }
        if (disX <= disY) {
            if (disY > disX) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return;
            }
            return;
        }
        ViewPager2 viewPager22 = this.mViewPager2;
        Integer numValueOf = viewPager22 == null ? null : Integer.valueOf(viewPager22.getCurrentItem());
        ViewPager2 viewPager23 = this.mViewPager2;
        RecyclerView.Adapter adapter = viewPager23 != null ? viewPager23.getAdapter() : null;
        Intrinsics.checkNotNull(adapter);
        int length = adapter.getLength();
        if (numValueOf != null && numValueOf.intValue() == 0 && endX - this.startX > 0) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else {
            getParent().requestDisallowInterceptTouchEvent(numValueOf == null || numValueOf.intValue() != length - 1 || endX - this.startX >= 0);
        }
    }

    private final void onVerticalActionMove(int endY, int disX, int disY) {
        ViewPager2 viewPager2 = this.mViewPager2;
        if ((viewPager2 == null ? null : viewPager2.getAdapter()) == null) {
            return;
        }
        ViewPager2 viewPager22 = this.mViewPager2;
        Integer numValueOf = viewPager22 == null ? null : Integer.valueOf(viewPager22.getCurrentItem());
        ViewPager2 viewPager23 = this.mViewPager2;
        RecyclerView.Adapter adapter = viewPager23 != null ? viewPager23.getAdapter() : null;
        Intrinsics.checkNotNull(adapter);
        int length = adapter.getLength();
        if (disY <= disX) {
            if (disX > disY) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else if (numValueOf != null && numValueOf.intValue() == 0 && endY - this.startY > 0) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else {
            getParent().requestDisallowInterceptTouchEvent(numValueOf == null || numValueOf.intValue() != length - 1 || endY - this.startY >= 0);
        }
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

    public final void disallowParentInterceptDownEvent(boolean disallowParentInterceptDownEvent) {
        this.disallowParentInterceptDownEvent = disallowParentInterceptDownEvent;
    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            int i2 = i + 1;
            View childAt = getChildAt(i);
            if (childAt instanceof ViewPager2) {
                this.mViewPager2 = (ViewPager2) childAt;
                break;
            }
            i = i2;
        }
        if (this.mViewPager2 == null) {
            throw new IllegalStateException("The root child of ViewPager2Container must contains a ViewPager2");
        }
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean z;
        Intrinsics.checkNotNullParameter(ev, "ev");
        ViewPager2 viewPager2 = this.mViewPager2;
        Intrinsics.checkNotNull(viewPager2);
        if (viewPager2.isUserInputEnabled()) {
            ViewPager2 viewPager22 = this.mViewPager2;
            if ((viewPager22 == null ? null : viewPager22.getAdapter()) != null) {
                ViewPager2 viewPager23 = this.mViewPager2;
                RecyclerView.Adapter adapter = viewPager23 != null ? viewPager23.getAdapter() : null;
                Intrinsics.checkNotNull(adapter);
                z = adapter.getLength() <= 1;
            }
        }
        if (z) {
            return super.onInterceptTouchEvent(ev);
        }
        int action = ev.getAction();
        if (action == 0) {
            this.startX = (int) ev.getX();
            this.startY = (int) ev.getY();
            getParent().requestDisallowInterceptTouchEvent(!this.disallowParentInterceptDownEvent);
        } else if (action == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (action == 2) {
            int x = (int) ev.getX();
            int y = (int) ev.getY();
            int iAbs = Math.abs(x - this.startX);
            int iAbs2 = Math.abs(y - this.startY);
            ViewPager2 viewPager24 = this.mViewPager2;
            Intrinsics.checkNotNull(viewPager24);
            if (viewPager24.getOrientation() == 1) {
                onVerticalActionMove(y, iAbs, iAbs2);
            } else {
                ViewPager2 viewPager25 = this.mViewPager2;
                Intrinsics.checkNotNull(viewPager25);
                if (viewPager25.getOrientation() == 0) {
                    onHorizontalActionMove(x, iAbs, iAbs2);
                }
            }
        } else if (action == 3) {
        }
        return super.onInterceptTouchEvent(ev);
    }
}
