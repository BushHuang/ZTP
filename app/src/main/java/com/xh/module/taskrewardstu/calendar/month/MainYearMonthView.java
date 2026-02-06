package com.xh.module.taskrewardstu.calendar.month;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xh.module.taskrewardstu.R;
import com.xh.response.calendar.MonthDate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/xh/module/taskrewardstu/calendar/month/MainYearMonthView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mainYearMonthView", "Lcom/xh/module/taskrewardstu/calendar/month/MainYearMonthDayView;", "getMainYearMonthView", "()Lcom/xh/module/taskrewardstu/calendar/month/MainYearMonthDayView;", "mainYearMonthView$delegate", "Lkotlin/Lazy;", "month", "Landroid/widget/TextView;", "getMonth", "()Landroid/widget/TextView;", "month$delegate", "setMonth", "", "monthDate", "Lcom/xh/response/calendar/MonthDate;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MainYearMonthView extends LinearLayout {
    public Map<Integer, View> _$_findViewCache;

    private final Lazy mainYearMonthView;

    private final Lazy month;

    public MainYearMonthView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public MainYearMonthView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        View.inflate(context, R.layout.taskrewardstu_view_year_month_main, this);
        this.month = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tv_month);
            }
        });
        this.mainYearMonthView = LazyKt.lazy(new Function0<MainYearMonthDayView>() {
            {
                super(0);
            }

            @Override
            public final MainYearMonthDayView invoke() {
                return (MainYearMonthDayView) this.this$0.findViewById(R.id.mymd);
            }
        });
    }

    public MainYearMonthView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final MainYearMonthDayView getMainYearMonthView() {
        Object value = this.mainYearMonthView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mainYearMonthView>(...)");
        return (MainYearMonthDayView) value;
    }

    private final TextView getMonth() {
        Object value = this.month.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-month>(...)");
        return (TextView) value;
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

    public final void setMonth(MonthDate monthDate) {
        Intrinsics.checkNotNullParameter(monthDate, "monthDate");
        TextView month = getMonth();
        StringBuilder sb = new StringBuilder();
        sb.append(monthDate.getMonth().getMonthOfYear());
        sb.append((char) 26376);
        month.setText(sb.toString());
        getMainYearMonthView().setData(monthDate);
    }
}
