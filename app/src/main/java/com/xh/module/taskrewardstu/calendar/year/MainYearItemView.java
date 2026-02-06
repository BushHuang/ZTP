package com.xh.module.taskrewardstu.calendar.year;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.calendar.month.MainYearMonthView;
import com.xh.module.taskrewardstu.calendar.year.MainYearItemView;
import com.xh.response.calendar.MonthDate;
import com.xh.response.calendar.YearDate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\"#B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!H\u0007R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001a\u0010\u001b¨\u0006$"}, d2 = {"Lcom/xh/module/taskrewardstu/calendar/year/MainYearItemView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mCallBack", "Lcom/xh/module/taskrewardstu/calendar/year/MainYearItemView$CallBack;", "getMCallBack", "()Lcom/xh/module/taskrewardstu/calendar/year/MainYearItemView$CallBack;", "setMCallBack", "(Lcom/xh/module/taskrewardstu/calendar/year/MainYearItemView$CallBack;)V", "monthAdapter", "Lcom/xh/module/taskrewardstu/calendar/year/MainYearItemView$MonthAdapter;", "getMonthAdapter", "()Lcom/xh/module/taskrewardstu/calendar/year/MainYearItemView$MonthAdapter;", "monthAdapter$delegate", "Lkotlin/Lazy;", "monthRcv", "Landroidx/recyclerview/widget/RecyclerView;", "getMonthRcv", "()Landroidx/recyclerview/widget/RecyclerView;", "monthRcv$delegate", "yearTv", "Landroid/widget/TextView;", "getYearTv", "()Landroid/widget/TextView;", "yearTv$delegate", "initRcv", "", "setDate", "date", "Lcom/xh/response/calendar/YearDate;", "CallBack", "MonthAdapter", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MainYearItemView extends FrameLayout {
    public Map<Integer, View> _$_findViewCache;
    private CallBack mCallBack;

    private final Lazy monthAdapter;

    private final Lazy monthRcv;

    private final Lazy yearTv;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/xh/module/taskrewardstu/calendar/year/MainYearItemView$CallBack;", "", "onClickMonth", "", "monthDate", "Lcom/xh/response/calendar/MonthDate;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface CallBack {
        void onClickMonth(MonthDate monthDate);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/xh/module/taskrewardstu/calendar/year/MainYearItemView$MonthAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/xh/response/calendar/MonthDate;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class MonthAdapter extends BaseQuickAdapter<MonthDate, BaseViewHolder> {
        public MonthAdapter() {
            super(R.layout.taskrewardstu_rcv_item_year_month_main, null, 2, null);
        }

        @Override
        protected void convert(BaseViewHolder holder, MonthDate item) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(item, "item");
            ((MainYearMonthView) holder.getView(R.id.mymv)).setMonth(item);
        }
    }

    public MainYearItemView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public MainYearItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        View.inflate(context, R.layout.taskrewardstu_view_year_main_item, this);
        this.monthRcv = LazyKt.lazy(new Function0<RecyclerView>() {
            {
                super(0);
            }

            @Override
            public final RecyclerView invoke() {
                return (RecyclerView) this.this$0.findViewById(R.id.rcv_month);
            }
        });
        this.yearTv = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tv_year);
            }
        });
        this.monthAdapter = LazyKt.lazy(new Function0<MonthAdapter>() {
            @Override
            public final MainYearItemView.MonthAdapter invoke() {
                return new MainYearItemView.MonthAdapter();
            }
        });
        initRcv();
    }

    public MainYearItemView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final MonthAdapter getMonthAdapter() {
        return (MonthAdapter) this.monthAdapter.getValue();
    }

    private final RecyclerView getMonthRcv() {
        Object value = this.monthRcv.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-monthRcv>(...)");
        return (RecyclerView) value;
    }

    private final TextView getYearTv() {
        Object value = this.yearTv.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-yearTv>(...)");
        return (TextView) value;
    }

    private final void initRcv() {
        RecyclerView monthRcv = getMonthRcv();
        monthRcv.setLayoutManager(new GridLayoutManager(monthRcv.getContext(), 3));
        monthRcv.setAnimation(null);
        monthRcv.setAdapter(getMonthAdapter());
        getMonthAdapter().setOnItemClickListener(new OnItemClickListener() {
            @Override
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MainYearItemView.m74initRcv$lambda1(this.f$0, baseQuickAdapter, view, i);
            }
        });
    }

    private static final void m74initRcv$lambda1(MainYearItemView mainYearItemView, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CallBack callBack;
        Intrinsics.checkNotNullParameter(mainYearItemView, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        Object itemOrNull = baseQuickAdapter.getItemOrNull(i);
        MonthDate monthDate = itemOrNull instanceof MonthDate ? (MonthDate) itemOrNull : null;
        if (monthDate == null || (callBack = mainYearItemView.mCallBack) == null) {
            return;
        }
        callBack.onClickMonth(monthDate);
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

    public final CallBack getMCallBack() {
        return this.mCallBack;
    }

    public final void setDate(YearDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        TextView yearTv = getYearTv();
        StringBuilder sb = new StringBuilder();
        sb.append(date.getYear().getYear());
        sb.append((char) 24180);
        yearTv.setText(sb.toString());
        getMonthAdapter().setList(date.getMonths());
    }

    public final void setMCallBack(CallBack callBack) {
        this.mCallBack = callBack;
    }
}
