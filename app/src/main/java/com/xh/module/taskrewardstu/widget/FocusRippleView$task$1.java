package com.xh.module.taskrewardstu.widget;

import android.os.Handler;
import android.os.PowerManager;
import com.xh.module.taskrewardstu.widget.FocusRippleView;
import com.xh.xhcore.common.base.XhBaseApplication;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/xh/module/taskrewardstu/widget/FocusRippleView$task$1", "Ljava/util/TimerTask;", "run", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FocusRippleView$task$1 extends TimerTask {
    final FocusRippleView this$0;

    FocusRippleView$task$1(FocusRippleView focusRippleView) {
        this.this$0 = focusRippleView;
    }

    private static final void m244run$lambda0(FocusRippleView focusRippleView) {
        Intrinsics.checkNotNullParameter(focusRippleView, "this$0");
        focusRippleView.total++;
        if (focusRippleView.total == focusRippleView.maxTime) {
            Object systemService = XhBaseApplication.getXhBaseApplication().getSystemService("power");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.os.PowerManager");
            }
            PowerManager powerManager = (PowerManager) systemService;
            FocusRippleView.IMaxTimeEndBack timeEnd = focusRippleView.getTimeEnd();
            if (timeEnd != null) {
                timeEnd.timeEnd(focusRippleView.maxTime, focusRippleView.isAppOnForeground() && powerManager.isInteractive());
            }
        }
        focusRippleView.invalidate();
    }

    @Override
    public void run() {
        Handler handler = XhBaseApplication.mMainHandler;
        final FocusRippleView focusRippleView = this.this$0;
        handler.post(new Runnable() {
            @Override
            public final void run() {
                FocusRippleView$task$1.m244run$lambda0(focusRippleView);
            }
        });
    }
}
