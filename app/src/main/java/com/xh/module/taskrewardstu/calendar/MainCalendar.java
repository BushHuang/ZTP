package com.xh.module.taskrewardstu.calendar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.necer.calendar.BaseCalendar;
import com.necer.calendar.Miui9Calendar;
import com.necer.enumeration.CalendarState;
import com.necer.enumeration.CheckModel;
import com.necer.enumeration.DateChangeBehavior;
import com.necer.listener.OnCalendarChangedListener;
import com.necer.listener.OnCalendarStateChangedListener;
import com.necer.painter.CalendarBackground;
import com.necer.painter.XHPainter;
import com.xh.module.taskrewardstu.helper.CalendarHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\nH\u0014J*\u0010\u001a\u001a\u00020\n2\"\b\u0002\u0010\u001b\u001a\u001c\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u001cJ\u0012\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J&\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\tH\u0002R(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR(\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000e¨\u0006#"}, d2 = {"Lcom/xh/module/taskrewardstu/calendar/MainCalendar;", "Lcom/necer/calendar/Miui9Calendar;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "onDateChangedListener", "Lkotlin/Function1;", "Lorg/joda/time/LocalDate;", "", "getOnDateChangedListener", "()Lkotlin/jvm/functions/Function1;", "setOnDateChangedListener", "(Lkotlin/jvm/functions/Function1;)V", "onStateChangedListener", "Lcom/xh/module/taskrewardstu/calendar/CalendarModel;", "getOnStateChangedListener", "setOnStateChangedListener", "dispatchTouchEvent", "", "ev", "Landroid/view/MotionEvent;", "getCalendarHeight", "", "initCalendarPainter", "initView", "block", "Lkotlin/Function3;", "setWeekCalendarBackground", "calendarBackground", "Lcom/necer/painter/CalendarBackground;", "updateDateInterval", "Lkotlin/Triple;", "select", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MainCalendar extends Miui9Calendar {
    public Map<Integer, View> _$_findViewCache;
    private Function1<? super LocalDate, Unit> onDateChangedListener;
    private Function1<? super CalendarModel, Unit> onStateChangedListener;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CalendarState.values().length];
            iArr[CalendarState.WEEK.ordinal()] = 1;
            iArr[CalendarState.MONTH.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MainCalendar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
    }

    private final int getCalendarHeight() {
        CalendarState calendarState = this.calendarState;
        int i = calendarState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[calendarState.ordinal()];
        return i != 1 ? i != 2 ? this.stretchMonthHeight : this.monthHeight : this.weekHeight;
    }

    public static void initView$default(MainCalendar mainCalendar, Function3 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            function3 = null;
        }
        mainCalendar.initView(function3);
    }

    private static final void m69initView$lambda0(MainCalendar mainCalendar, BaseCalendar baseCalendar, int i, int i2, LocalDate localDate, DateChangeBehavior dateChangeBehavior) {
        Intrinsics.checkNotNullParameter(mainCalendar, "this$0");
        if (dateChangeBehavior == DateChangeBehavior.PAGE || localDate == null) {
            return;
        }
        Function1<? super LocalDate, Unit> function1 = mainCalendar.onDateChangedListener;
        if (function1 != null) {
            function1.invoke(localDate);
        }
        if (dateChangeBehavior == DateChangeBehavior.CLICK) {
            mainCalendar.toWeek();
        }
    }

    private static final void m70initView$lambda1(MainCalendar mainCalendar, CalendarState calendarState) {
        Intrinsics.checkNotNullParameter(mainCalendar, "this$0");
        Function1<? super CalendarModel, Unit> function1 = mainCalendar.onStateChangedListener;
        if (function1 == null) {
            return;
        }
        function1.invoke(calendarState == CalendarState.WEEK ? CalendarModel.WEEK : CalendarModel.MONTH);
    }

    private static final void m71initView$lambda2(MainCalendar mainCalendar, LocalDate localDate) {
        Intrinsics.checkNotNullParameter(mainCalendar, "this$0");
        Intrinsics.checkNotNullParameter(localDate, "$current");
        mainCalendar.jumpDate(localDate);
    }

    private final Triple<LocalDate, LocalDate, LocalDate> updateDateInterval(LocalDate select) {
        Triple mainDateInterval$default = CalendarHelper.getMainDateInterval$default(CalendarHelper.INSTANCE, null, 1, null);
        LocalDate localDate = (LocalDate) mainDateInterval$default.component1();
        LocalDate localDate2 = (LocalDate) mainDateInterval$default.component2();
        LocalDate localDate3 = (LocalDate) mainDateInterval$default.component3();
        CalendarHelper.INSTANCE.toDateIntervalText(localDate);
        CalendarHelper.INSTANCE.toDateIntervalText(localDate3);
        if (select != null) {
            setInitializeDate(CalendarHelper.INSTANCE.toDateIntervalText(select));
        } else {
            setInitializeDate(CalendarHelper.INSTANCE.toDateIntervalText(localDate2));
        }
        return new Triple<>(localDate, localDate2, localDate3);
    }

    static Triple updateDateInterval$default(MainCalendar mainCalendar, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = null;
        }
        return mainCalendar.updateDateInterval(localDate);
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
    public boolean dispatchTouchEvent(MotionEvent ev) {
        ViewParent parent;
        boolean z = false;
        if (ev != null && ev.getAction() == 0) {
            z = true;
        }
        if (z && getCalendarHeight() >= ev.getY() && (parent = getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(ev);
    }

    public final Function1<LocalDate, Unit> getOnDateChangedListener() {
        return this.onDateChangedListener;
    }

    public final Function1<CalendarModel, Unit> getOnStateChangedListener() {
        return this.onStateChangedListener;
    }

    @Override
    protected void initCalendarPainter() {
        setCalendarPainter(new XHPainter(getContext(), this));
    }

    public final void initView(Function3<? super LocalDate, ? super LocalDate, ? super LocalDate, Unit> block) {
        Triple tripleUpdateDateInterval$default = updateDateInterval$default(this, null, 1, null);
        LocalDate localDate = (LocalDate) tripleUpdateDateInterval$default.component1();
        final LocalDate localDate2 = (LocalDate) tripleUpdateDateInterval$default.component2();
        LocalDate localDate3 = (LocalDate) tripleUpdateDateInterval$default.component3();
        setWeekHoldEnable(true);
        setCheckMode(CheckModel.SINGLE_DEFAULT_UNCHECKED);
        setOnCalendarChangedListener(new OnCalendarChangedListener() {
            @Override
            public final void onCalendarChange(BaseCalendar baseCalendar, int i, int i2, LocalDate localDate4, DateChangeBehavior dateChangeBehavior) {
                MainCalendar.m69initView$lambda0(this.f$0, baseCalendar, i, i2, localDate4, dateChangeBehavior);
            }
        });
        setOnCalendarStateChangedListener(new OnCalendarStateChangedListener() {
            @Override
            public final void onCalendarStateChange(CalendarState calendarState) {
                MainCalendar.m70initView$lambda1(this.f$0, calendarState);
            }
        });
        post(new Runnable() {
            @Override
            public final void run() {
                MainCalendar.m71initView$lambda2(this.f$0, localDate2);
            }
        });
        if (block == null) {
            return;
        }
        block.invoke(localDate, localDate2, localDate3);
    }

    public final void setOnDateChangedListener(Function1<? super LocalDate, Unit> function1) {
        this.onDateChangedListener = function1;
    }

    public final void setOnStateChangedListener(Function1<? super CalendarModel, Unit> function1) {
        this.onStateChangedListener = function1;
    }

    @Override
    public void setWeekCalendarBackground(CalendarBackground calendarBackground) {
    }
}
