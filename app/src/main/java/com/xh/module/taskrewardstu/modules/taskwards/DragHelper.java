package com.xh.module.taskrewardstu.modules.taskwards;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.xh.module.taskrewardstu.http.response.DailyTaskDto;
import com.xh.module.taskrewardstu.modules.IAdapterClick;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\r"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/DragHelper;", "", "()V", "bindDragClick", "", "view", "Landroid/view/View;", "item", "Lcom/xh/module/taskrewardstu/http/response/DailyTaskDto;", "click", "Lcom/xh/module/taskrewardstu/modules/IAdapterClick;", "disEnableDrag", "AdjustDragShadowBuilder", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DragHelper {
    public static final DragHelper INSTANCE = new DragHelper();

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/DragHelper$AdjustDragShadowBuilder;", "Landroid/view/View$DragShadowBuilder;", "view", "Landroid/view/View;", "touchX", "", "touchY", "(Landroid/view/View;II)V", "onDrawShadow", "", "canvas", "Landroid/graphics/Canvas;", "onProvideShadowMetrics", "outShadowSize", "Landroid/graphics/Point;", "outShadowTouchPoint", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AdjustDragShadowBuilder extends View.DragShadowBuilder {
        private final int touchX;
        private final int touchY;

        public AdjustDragShadowBuilder(View view, int i, int i2) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.touchX = i;
            this.touchY = i2;
        }

        @Override
        public void onDrawShadow(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
        }

        @Override
        public void onProvideShadowMetrics(Point outShadowSize, Point outShadowTouchPoint) {
            Intrinsics.checkNotNullParameter(outShadowSize, "outShadowSize");
            Intrinsics.checkNotNullParameter(outShadowTouchPoint, "outShadowTouchPoint");
            outShadowSize.set(1, 1);
            outShadowTouchPoint.set(this.touchX, this.touchY);
        }
    }

    private DragHelper() {
    }

    private static final boolean m152bindDragClick$lambda0(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(floatRef, "$touchX");
        Intrinsics.checkNotNullParameter(floatRef2, "$touchY");
        if (motionEvent.getAction() != 0) {
            return false;
        }
        floatRef.element = motionEvent.getX();
        floatRef2.element = motionEvent.getY();
        return false;
    }

    private static final boolean m153bindDragClick$lambda1(Ref.FloatRef floatRef, View view, Ref.FloatRef floatRef2, IAdapterClick iAdapterClick, DailyTaskDto dailyTaskDto, View view2) {
        Intrinsics.checkNotNullParameter(floatRef, "$touchX");
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(floatRef2, "$touchY");
        Intrinsics.checkNotNullParameter(dailyTaskDto, "$item");
        float f = floatRef.element;
        float bottom = view.getBottom() - floatRef2.element;
        if (iAdapterClick != null) {
            iAdapterClick.locationDetail(f, bottom, view, dailyTaskDto);
        }
        ViewCompat.startDragAndDrop(view, null, new AdjustDragShadowBuilder(view, (int) floatRef.element, (int) floatRef2.element), null, 512);
        return false;
    }

    public final void bindDragClick(final View view, final DailyTaskDto item, final IAdapterClick<DailyTaskDto> click) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        view.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return DragHelper.m152bindDragClick$lambda0(floatRef, floatRef2, view2, motionEvent);
            }
        });
        view.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view2) {
                return DragHelper.m153bindDragClick$lambda1(floatRef, view, floatRef2, click, item, view2);
            }
        });
    }

    public final void disEnableDrag(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOnLongClickListener(null);
    }
}
