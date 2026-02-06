package com.xh.response.libcommon.extension;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.xh.response.libcommon.helper.ViewHelper;
import com.xh.xhcore.common.base.XhBaseApplication;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u00020\u0001*\u0004\u0018\u00010\u0004\u001a(\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f\u001a(\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f\u001a \u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f\u001a\f\u0010\u000f\u001a\u00020\u0001*\u0004\u0018\u00010\u0004\u001a\f\u0010\u0010\u001a\u00020\f*\u0004\u0018\u00010\u0004\u001a \u0010\u0011\u001a\u00020\u0001*\u0004\u0018\u00010\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0013\u001a \u0010\u0014\u001a\u00020\u0001*\u0004\u0018\u00010\u00042\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0013\u001a \u0010\u0016\u001a\u00020\u0001*\u0004\u0018\u00010\u00042\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0013\u001a.\u0010\u0017\u001a\u00020\u0001*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00182\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0019\u001a.\u0010\u001a\u001a\u00020\u0001*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00182\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0019\u001a\u0014\u0010\u001b\u001a\u00020\u0001*\u0004\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\f\u001a\u0014\u0010\u001c\u001a\u00020\u0001*\u0004\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\f\u001a\f\u0010\u001d\u001a\u00020\u0001*\u0004\u0018\u00010\u0004¨\u0006\u001e"}, d2 = {"fixHorizontalScroll", "", "Landroidx/viewpager2/widget/ViewPager2;", "gone", "Landroid/view/View;", "inflate", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "resource", "", "attachToRoot", "", "inflater", "Landroid/view/LayoutInflater;", "invisible", "isNull", "setOnDoubleClickListener", "listener", "Lkotlin/Function1;", "shakeClick", "clicker", "shakeClickNoMsg", "shakeClicks", "", "Lkotlin/Function2;", "shakeClicksNoMsg", "show", "showOrInvisible", "visible", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ViewExtendKt {
    public static final void fixHorizontalScroll(ViewPager2 viewPager2) {
        final Field declaredField;
        Intrinsics.checkNotNullParameter(viewPager2, "<this>");
        View childAt = viewPager2.getChildAt(0);
        final RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView == null) {
            return;
        }
        Class<? super Object> superclass = recyclerView.getClass().getSuperclass();
        if (superclass == null || (declaredField = superclass.getDeclaredField("mTouchSlop")) == null) {
            declaredField = null;
        } else {
            declaredField.setAccessible(true);
        }
        Object obj = declaredField == null ? null : declaredField.get(recyclerView);
        final Integer num = obj instanceof Integer ? (Integer) obj : null;
        recyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() {
            private float initialX = -1.0f;

            @Override
            public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) throws IllegalAccessException, IllegalArgumentException {
                Field field;
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
                int action = e.getAction();
                if (action == 0) {
                    Field field2 = declaredField;
                    if (field2 != null) {
                        field2.set(recyclerView, num);
                    }
                    this.initialX = e.getX();
                    return false;
                }
                if (action != 2) {
                    return false;
                }
                float x = e.getX() - this.initialX;
                if (((x >= 0.0f || recyclerView.canScrollHorizontally(1)) && (x <= 0.0f || recyclerView.canScrollHorizontally(-1))) || (field = declaredField) == null) {
                    return false;
                }
                field.set(recyclerView, Integer.MAX_VALUE);
                return false;
            }

            @Override
            public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) throws IllegalAccessException, IllegalArgumentException {
                Field field = declaredField;
                if (field == null) {
                    return;
                }
                field.set(recyclerView, num);
            }

            @Override
            public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
            }
        });
    }

    public static final void gone(View view) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    public static final View inflate(ViewGroup viewGroup, int i, boolean z) {
        Context context = XhBaseApplication.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return inflate(viewGroup, context, i, z);
    }

    public static final View inflate(ViewGroup viewGroup, Context context, int i, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "factory");
        return inflate(viewGroup, layoutInflaterFrom, i, z);
    }

    public static final View inflate(ViewGroup viewGroup, LayoutInflater layoutInflater, int i, boolean z) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflater.inflate(resource, this, attachToRoot)");
        return viewInflate;
    }

    public static View inflate$default(ViewGroup viewGroup, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return inflate(viewGroup, i, z);
    }

    public static View inflate$default(ViewGroup viewGroup, Context context, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return inflate(viewGroup, context, i, z);
    }

    public static View inflate$default(ViewGroup viewGroup, LayoutInflater layoutInflater, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return inflate(viewGroup, layoutInflater, i, z);
    }

    public static final void invisible(View view) {
        if (view == null) {
            return;
        }
        view.setVisibility(4);
    }

    public static final boolean isNull(View view) {
        return view == null;
    }

    public static final void setOnDoubleClickListener(View view, Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "listener");
        if (view == null) {
            return;
        }
        ViewHelper.INSTANCE.onDoubleTap(view, function1);
    }

    public static final void shakeClick(View view, Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "clicker");
        ViewHelper.shakeClick(view, function1);
    }

    public static final void shakeClickNoMsg(View view, Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "clicker");
        ViewHelper.INSTANCE.shakeClickNoMsg(view, function1);
    }

    public static final void shakeClicks(List<? extends View> list, Function2<? super View, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "clicker");
        if (list == null) {
            return;
        }
        ViewHelper viewHelper = ViewHelper.INSTANCE;
        Object[] array = list.toArray(new View[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        View[] viewArr = (View[]) array;
        viewHelper.snakeClicks(function2, (View[]) Arrays.copyOf(viewArr, viewArr.length));
    }

    public static final void shakeClicksNoMsg(List<? extends View> list, Function2<? super View, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "clicker");
        if (list == null) {
            return;
        }
        ViewHelper viewHelper = ViewHelper.INSTANCE;
        Object[] array = list.toArray(new View[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        View[] viewArr = (View[]) array;
        viewHelper.snakeClicksNoMsg(function2, (View[]) Arrays.copyOf(viewArr, viewArr.length));
    }

    public static final void show(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.setVisibility(z ? 0 : 8);
    }

    public static final void showOrInvisible(View view, boolean z) {
        if (z) {
            if (view == null) {
                return;
            }
            visible(view);
        } else {
            if (view == null) {
                return;
            }
            invisible(view);
        }
    }

    public static final void visible(View view) {
        if (view == null) {
            return;
        }
        view.setVisibility(0);
    }
}
