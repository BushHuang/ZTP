package com.xh.module.taskrewardstu.modules.stopwatch;

import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0014J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J\u0010\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/stopwatch/StopwatchActivity;", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "isReset", "", "start", "", "task", "Ljava/util/TimerTask;", "timer", "Ljava/util/Timer;", "totalDelay", "cancel", "", "getLayoutResId", "", "initStatusBar", "initView", "onDestroy", "reset", "setTime", "time", "delay", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StopwatchActivity extends BaseActivity<BaseViewModel> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private boolean isReset;
    private long start;
    private TimerTask task;
    private Timer timer;
    private long totalDelay;

    private final void cancel() {
        TimerTask timerTask = null;
        try {
            Timer timer = this.timer;
            if (timer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timer");
                timer = null;
            }
            timer.cancel();
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            TimerTask timerTask2 = this.task;
            if (timerTask2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("task");
            } else {
                timerTask = timerTask2;
            }
            timerTask.cancel();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private final void reset() {
        cancel();
        this.timer = new Timer();
        this.task = new TimerTask() {
            @Override
            public void run() {
                StopwatchActivity.this.setTime();
            }
        };
        this.totalDelay = System.currentTimeMillis() - this.start;
    }

    private final void setTime() {
        runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                StopwatchActivity.m151setTime$lambda0(this.f$0);
            }
        });
    }

    private final void setTime(long time) {
        if (!this.isReset || 0 == time) {
            long min = time / TimeUtils.INSTANCE.getMIN();
            if (min > 99) {
                ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_timing)).setText("99:99:99");
                ViewExtendKt.gone((CardView) _$_findCachedViewById(R.id.ll_parent));
                cancel();
            } else {
                FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.tv_timing);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(min), Long.valueOf((time / TimeUtils.INSTANCE.getSECOND()) % TimeUtils.INSTANCE.getSIXTY()), Long.valueOf((time % TimeUtils.INSTANCE.getSECOND()) / 10)}, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                fontAdjustTextView.setText(str);
            }
        }
    }

    private static final void m151setTime$lambda0(StopwatchActivity stopwatchActivity) {
        Intrinsics.checkNotNullParameter(stopwatchActivity, "this$0");
        stopwatchActivity.setTime(System.currentTimeMillis() - stopwatchActivity.start);
    }

    private final void start(long delay) {
        Timer timer;
        TimerTask timerTask;
        Timer timer2 = this.timer;
        if (timer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timer");
            timer = null;
        } else {
            timer = timer2;
        }
        TimerTask timerTask2 = this.task;
        if (timerTask2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("task");
            timerTask = null;
        } else {
            timerTask = timerTask2;
        }
        timer.scheduleAtFixedRate(timerTask, delay, 40L);
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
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
    public int getLayoutResId() {
        return R.layout.taskrewardstu_activity_stopwatch;
    }

    @Override
    public void initStatusBar() {
        ImmersionBar.with(this).statusBarDarkFont(false).transparentStatusBar().hideBar(BarHide.FLAG_HIDE_NAVIGATION_BAR).init();
    }

    @Override
    public void initView() {
        reset();
        this.totalDelay = 0L;
        ViewExtendKt.shakeClickNoMsg((FontAdjustTextView) _$_findCachedViewById(R.id.tv_reset), new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                if (Intrinsics.areEqual(((FontAdjustTextView) StopwatchActivity.this._$_findCachedViewById(R.id.tv_start)).getText(), StopwatchActivity.this.getResources().getText(R.string.taskrewardstu_pause))) {
                    ((FontAdjustTextView) StopwatchActivity.this._$_findCachedViewById(R.id.tv_start)).setText(StopwatchActivity.this.getResources().getText(R.string.taskrewardstu_start));
                    StopwatchActivity.this.reset();
                }
                if (((CardView) StopwatchActivity.this._$_findCachedViewById(R.id.ll_parent)).getVisibility() == 8) {
                    ViewExtendKt.visible((CardView) StopwatchActivity.this._$_findCachedViewById(R.id.ll_parent));
                }
                StopwatchActivity.this.start = System.currentTimeMillis();
                StopwatchActivity.this.totalDelay = 0L;
                StopwatchActivity.this.isReset = true;
                StopwatchActivity.this.setTime(0L);
            }
        });
        ViewExtendKt.shakeClickNoMsg((FontAdjustTextView) _$_findCachedViewById(R.id.tv_start1), new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                ViewExtendKt.gone((CardView) StopwatchActivity.this._$_findCachedViewById(R.id.ll_parent1));
                ViewExtendKt.visible((CardView) StopwatchActivity.this._$_findCachedViewById(R.id.ll_parent));
                ViewExtendKt.visible((CardView) StopwatchActivity.this._$_findCachedViewById(R.id.ll_reset));
                StopwatchActivity.this.start = System.currentTimeMillis();
                StopwatchActivity.this.setTime(1L);
                StopwatchActivity.this.start(40L);
            }
        });
        ViewExtendKt.shakeClickNoMsg((FontAdjustTextView) _$_findCachedViewById(R.id.tv_start), new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                if (Intrinsics.areEqual(((FontAdjustTextView) StopwatchActivity.this._$_findCachedViewById(R.id.tv_start)).getText(), StopwatchActivity.this.getResources().getText(R.string.taskrewardstu_pause))) {
                    ((FontAdjustTextView) StopwatchActivity.this._$_findCachedViewById(R.id.tv_start)).setText(StopwatchActivity.this.getResources().getText(R.string.taskrewardstu_start));
                    StopwatchActivity.this.reset();
                    return;
                }
                StopwatchActivity.this.isReset = false;
                ((FontAdjustTextView) StopwatchActivity.this._$_findCachedViewById(R.id.tv_start)).setText(StopwatchActivity.this.getResources().getText(R.string.taskrewardstu_pause));
                StopwatchActivity.this.start = System.currentTimeMillis() - StopwatchActivity.this.totalDelay;
                StopwatchActivity stopwatchActivity = StopwatchActivity.this;
                stopwatchActivity.setTime(stopwatchActivity.totalDelay + 1);
                StopwatchActivity stopwatchActivity2 = StopwatchActivity.this;
                long j = 40;
                stopwatchActivity2.start(j - (stopwatchActivity2.totalDelay % j));
            }
        });
        ViewExtendKt.shakeClickNoMsg((ImageView) _$_findCachedViewById(R.id.iv_close), new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                StopwatchActivity.this.finish();
            }
        });
    }

    @Override
    protected void onDestroy() {
        cancel();
        super.onDestroy();
    }
}
