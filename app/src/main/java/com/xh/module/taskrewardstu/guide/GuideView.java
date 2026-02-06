package com.xh.module.taskrewardstu.guide;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.event.TaskRewardHomeGuideEvent;
import com.xh.response.libcommon.extension.CommonExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.utils.EventBusUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u000eJ\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/xh/module/taskrewardstu/guide/GuideView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "cur", "", "getCur", "()I", "setCur", "(I)V", "canBack", "", "dismiss", "", "next", "remove", "showView", "position", "showWith", "activity", "Landroid/app/Activity;", "isFromPlatform", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class GuideView extends FrameLayout {
    public Map<Integer, View> _$_findViewCache;
    private int cur;

    public GuideView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        setBackgroundResource(R.color.taskrewardstu_BF000000);
        setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return GuideView.m78_init_$lambda0(view, motionEvent);
            }
        });
        this.cur = 1;
    }

    private static final boolean m78_init_$lambda0(View view, MotionEvent motionEvent) {
        return true;
    }

    private final void showView(int position) {
        GuideView guideView = this;
        int childCount = guideView.getChildCount();
        int i = 0;
        while (i < childCount) {
            View childAt = guideView.getChildAt(i);
            Intrinsics.checkExpressionValueIsNotNull(childAt, "getChildAt(index)");
            i++;
            ViewExtendKt.show(childAt, position == i);
        }
    }

    public static void showWith$default(GuideView guideView, Activity activity, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showWith");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        guideView.showWith(activity, z);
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

    public final boolean canBack() {
        return getParent() != null;
    }

    public final void dismiss() {
        remove();
        EventBusUtil.send(new TaskRewardHomeGuideEvent(false));
    }

    public final int getCur() {
        return this.cur;
    }

    public final void next() {
        int i = this.cur + 1;
        this.cur = i;
        if (i <= getChildCount()) {
            showView(i);
        } else {
            dismiss();
        }
    }

    public final void remove() {
        try {
            Result.Companion companion = Result.INSTANCE;
            ViewParent parent = getParent();
            Unit unit = null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this);
                unit = Unit.INSTANCE;
            }
            Result.m1512constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void setCur(int i) {
        this.cur = i;
    }

    public final void showWith(Activity activity, boolean isFromPlatform) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View decorView = activity.getWindow().getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup == null) {
            return;
        }
        int[] iArr = new int[2];
        int measuredHeight = viewGroup.getMeasuredHeight();
        View viewFindViewById = viewGroup.findViewById(16908290);
        if (viewFindViewById != null) {
            viewFindViewById.getLocationInWindow(iArr);
        }
        int iDp2px = iArr[1];
        int measuredHeight2 = (measuredHeight - iDp2px) - viewFindViewById.getMeasuredHeight();
        if (isFromPlatform) {
            iDp2px = CommonExtendKt.dp2px(Float.valueOf(32.0f));
        }
        setPadding(0, iDp2px, 0, measuredHeight2);
        viewGroup.addView(this);
        EventBusUtil.send(new TaskRewardHomeGuideEvent(true));
    }
}
