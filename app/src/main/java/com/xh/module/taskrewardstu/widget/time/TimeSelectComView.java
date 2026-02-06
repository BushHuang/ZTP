package com.xh.module.taskrewardstu.widget.time;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.usertask.adapter.FiveStepWheelAdapter;
import com.xh.module.taskrewardstu.widget.wheel.OnWheelChangedListener;
import com.xh.module.taskrewardstu.widget.wheel.OnWheelScrollListener;
import com.xh.module.taskrewardstu.widget.wheel.WheelView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u001e\u001a\u00020\bJ\u0006\u0010\u001f\u001a\u00020\bJ\u001a\u0010 \u001a\u00020\u00102\b\b\u0002\u0010!\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020\bJ\b\u0010#\u001a\u00020\u0010H\u0002J\b\u0010$\u001a\u00020\u0010H\u0002J\u0006\u0010%\u001a\u00020\u0010J\u000e\u0010&\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\bJ\u000e\u0010'\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\bR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000RL\u0010\n\u001a4\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001c\u0010\u0018¨\u0006("}, d2 = {"Lcom/xh/module/taskrewardstu/widget/time/TimeSelectComView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "hourStepNum", "", "minuteStepNum", "onTimeChange", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "hour", "minute", "", "getOnTimeChange", "()Lkotlin/jvm/functions/Function2;", "setOnTimeChange", "(Lkotlin/jvm/functions/Function2;)V", "oneWheelView", "Lcom/xh/module/taskrewardstu/widget/wheel/WheelView;", "getOneWheelView", "()Lcom/xh/module/taskrewardstu/widget/wheel/WheelView;", "oneWheelView$delegate", "Lkotlin/Lazy;", "twoWheelView", "getTwoWheelView", "twoWheelView$delegate", "getCurHour", "getCurMinute", "init", "hourStep", "minuteStep", "initHour", "initMinute", "notifyChanging", "setCurHour", "setCurMinute", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TimeSelectComView extends FrameLayout {
    public Map<Integer, View> _$_findViewCache;
    private int hourStepNum;
    private int minuteStepNum;
    private Function2<? super Integer, ? super Integer, Unit> onTimeChange;

    private final Lazy oneWheelView;

    private final Lazy twoWheelView;

    public TimeSelectComView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public TimeSelectComView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.hourStepNum = 1;
        this.minuteStepNum = 5;
        View.inflate(context, R.layout.taskrewardstu_view_time_select_com, this);
        this.oneWheelView = LazyKt.lazy(new Function0<WheelView>() {
            {
                super(0);
            }

            @Override
            public final WheelView invoke() {
                return (WheelView) this.this$0.findViewById(R.id.wheel_one_view);
            }
        });
        this.twoWheelView = LazyKt.lazy(new Function0<WheelView>() {
            {
                super(0);
            }

            @Override
            public final WheelView invoke() {
                return (WheelView) this.this$0.findViewById(R.id.wheel_two_view);
            }
        });
    }

    public TimeSelectComView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final WheelView getOneWheelView() {
        Object value = this.oneWheelView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-oneWheelView>(...)");
        return (WheelView) value;
    }

    private final WheelView getTwoWheelView() {
        Object value = this.twoWheelView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-twoWheelView>(...)");
        return (WheelView) value;
    }

    public static void init$default(TimeSelectComView timeSelectComView, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = timeSelectComView.hourStepNum;
        }
        if ((i3 & 2) != 0) {
            i2 = timeSelectComView.minuteStepNum;
        }
        timeSelectComView.init(i, i2);
    }

    private final void initHour() {
        Context context = getOneWheelView().getContext();
        getOneWheelView().setCyclic(true);
        ArrayList arrayList = new ArrayList();
        long j = this.hourStepNum;
        long j2 = 0;
        if (j <= 0) {
            throw new IllegalArgumentException("Step must be positive, was: " + j + '.');
        }
        long progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0L, 23L, j);
        if (0 <= progressionLastElement) {
            while (true) {
                long j3 = j2 + j;
                arrayList.add(Long.valueOf(j2));
                if (j2 == progressionLastElement) {
                    break;
                } else {
                    j2 = j3;
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(context, "context");
        final FiveStepWheelAdapter fiveStepWheelAdapter = new FiveStepWheelAdapter(context, arrayList);
        fiveStepWheelAdapter.setTextSize(24);
        fiveStepWheelAdapter.setTextColor(ContextCompat.getColor(context, R.color.taskrewardstu_000000_80));
        getOneWheelView().setViewAdapter(fiveStepWheelAdapter);
        getOneWheelView().setDrawLine(false);
        getOneWheelView().addChangingListener(new OnWheelChangedListener() {
            @Override
            public final void onChanged(WheelView wheelView, int i, int i2) {
                TimeSelectComView.m252initHour$lambda1(this.f$0, wheelView, i, i2);
            }
        });
        getOneWheelView().addScrollingListener(new OnWheelScrollListener() {
            @Override
            public void onScrollingFinished(WheelView wheel) {
                fiveStepWheelAdapter.setPosition(this.getOneWheelView().getCurrentItem());
            }

            @Override
            public void onScrollingStarted(WheelView wheel) {
            }
        });
    }

    private static final void m252initHour$lambda1(TimeSelectComView timeSelectComView, WheelView wheelView, int i, int i2) {
        Intrinsics.checkNotNullParameter(timeSelectComView, "this$0");
        timeSelectComView.notifyChanging();
    }

    private final void initMinute() {
        Context context = getTwoWheelView().getContext();
        getTwoWheelView().setCyclic(true);
        ArrayList arrayList = new ArrayList();
        long j = this.minuteStepNum;
        long j2 = 0;
        if (j <= 0) {
            throw new IllegalArgumentException("Step must be positive, was: " + j + '.');
        }
        long progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0L, 59L, j);
        if (0 <= progressionLastElement) {
            while (true) {
                long j3 = j2 + j;
                arrayList.add(Long.valueOf(j2));
                if (j2 == progressionLastElement) {
                    break;
                } else {
                    j2 = j3;
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(context, "context");
        final FiveStepWheelAdapter fiveStepWheelAdapter = new FiveStepWheelAdapter(context, arrayList);
        fiveStepWheelAdapter.setTextSize(24);
        fiveStepWheelAdapter.setTextColor(ContextCompat.getColor(context, R.color.taskrewardstu_000000_80));
        getTwoWheelView().setViewAdapter(fiveStepWheelAdapter);
        getTwoWheelView().setDrawLine(false);
        getTwoWheelView().addChangingListener(new OnWheelChangedListener() {
            @Override
            public final void onChanged(WheelView wheelView, int i, int i2) {
                TimeSelectComView.m253initMinute$lambda3(this.f$0, wheelView, i, i2);
            }
        });
        getTwoWheelView().addScrollingListener(new OnWheelScrollListener() {
            @Override
            public void onScrollingFinished(WheelView wheel) {
                fiveStepWheelAdapter.setPosition(this.getTwoWheelView().getCurrentItem());
            }

            @Override
            public void onScrollingStarted(WheelView wheel) {
            }
        });
    }

    private static final void m253initMinute$lambda3(TimeSelectComView timeSelectComView, WheelView wheelView, int i, int i2) {
        Intrinsics.checkNotNullParameter(timeSelectComView, "this$0");
        timeSelectComView.notifyChanging();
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

    public final int getCurHour() {
        return getOneWheelView().getCurrentItem() * this.hourStepNum;
    }

    public final int getCurMinute() {
        return getTwoWheelView().getCurrentItem() * this.minuteStepNum;
    }

    public final Function2<Integer, Integer, Unit> getOnTimeChange() {
        return this.onTimeChange;
    }

    public final void init(int hourStep, int minuteStep) {
        this.hourStepNum = hourStep;
        this.minuteStepNum = minuteStep;
        initHour();
        initMinute();
    }

    public final void notifyChanging() {
        Function2<? super Integer, ? super Integer, Unit> function2 = this.onTimeChange;
        if (function2 == null) {
            return;
        }
        function2.invoke(Integer.valueOf(getCurHour()), Integer.valueOf(getCurMinute()));
    }

    public final void setCurHour(int hour) {
        getOneWheelView().setCurrentItem(hour / this.hourStepNum);
    }

    public final void setCurMinute(int minute) {
        getTwoWheelView().setCurrentItem(minute / this.minuteStepNum);
    }

    public final void setOnTimeChange(Function2<? super Integer, ? super Integer, Unit> function2) {
        this.onTimeChange = function2;
    }
}
