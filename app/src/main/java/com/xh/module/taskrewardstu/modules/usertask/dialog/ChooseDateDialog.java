package com.xh.module.taskrewardstu.modules.usertask.dialog;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.necer.calendar.BaseCalendar;
import com.necer.calendar.MonthCalendar;
import com.necer.enumeration.CheckModel;
import com.necer.enumeration.DateChangeBehavior;
import com.necer.listener.OnCalendarMultipleChangedListener;
import com.necer.utils.CalendarUtil;
import com.xh.module.taskrewardstu.R;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.month.RepeatMonthCalendar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001/B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010%\u001a\u00020&H\u0014J\b\u0010'\u001a\u00020(H\u0014J\b\u0010)\u001a\u00020*H\u0014J\b\u0010+\u001a\u00020\bH\u0014J\b\u0010,\u001a\u00020\bH\u0003J\b\u0010-\u001a\u00020\bH\u0014J\b\u0010.\u001a\u00020\bH\u0014R(\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u0004\u0018\u00010\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0012\u001a\u0004\b\u001f\u0010 R\u001b\u0010\"\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0012\u001a\u0004\b#\u0010\u001b¨\u00060"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseDateDialog;", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/BaseDialog;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "callBack", "Lkotlin/Function1;", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseDateDialog$Result;", "", "getCallBack", "()Lkotlin/jvm/functions/Function1;", "setCallBack", "(Lkotlin/jvm/functions/Function1;)V", "dateTimeTv", "Landroid/widget/TextView;", "getDateTimeTv", "()Landroid/widget/TextView;", "dateTimeTv$delegate", "Lkotlin/Lazy;", "defResult", "getDefResult", "()Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseDateDialog$Result;", "setDefResult", "(Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseDateDialog$Result;)V", "endDate", "Lorg/joda/time/LocalDate;", "getEndDate", "()Lorg/joda/time/LocalDate;", "endDate$delegate", "monthCalendar", "Lcom/necer/calendar/MonthCalendar;", "getMonthCalendar", "()Lcom/necer/calendar/MonthCalendar;", "monthCalendar$delegate", "startDate", "getStartDate", "startDate$delegate", "getContentResId", "", "getTitle", "", "hideTopLine", "", "initListener", "initMonthCalendar", "initView", "onConfirmClick", "Result", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChooseDateDialog extends BaseDialog {
    private Function1<? super Result, Unit> callBack;

    private final Lazy dateTimeTv;
    private Result defResult;

    private final Lazy endDate;

    private final Lazy monthCalendar;

    private final Lazy startDate;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseDateDialog$Result;", "", "dateList", "", "Lorg/joda/time/LocalDate;", "curDate", "modelData", "Lcom/xh/response/month/RepeatMonthCalendar$RepeatModelData;", "(Ljava/util/List;Lorg/joda/time/LocalDate;Lcom/xh/response/month/RepeatMonthCalendar$RepeatModelData;)V", "getCurDate", "()Lorg/joda/time/LocalDate;", "setCurDate", "(Lorg/joda/time/LocalDate;)V", "getDateList", "()Ljava/util/List;", "getModelData", "()Lcom/xh/response/month/RepeatMonthCalendar$RepeatModelData;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Result {

        public static final Companion INSTANCE = new Companion(null);
        private LocalDate curDate;
        private final List<LocalDate> dateList;
        private final RepeatMonthCalendar.RepeatModelData modelData;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseDateDialog$Result$Companion;", "", "()V", "createDef", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseDateDialog$Result;", "curTime", "Lorg/joda/time/LocalDate;", "startDate", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static Result createDef$default(Companion companion, LocalDate localDate, LocalDate localDate2, int i, Object obj) {
                if ((i & 2) != 0) {
                    localDate2 = LocalDate.now();
                    Intrinsics.checkNotNullExpressionValue(localDate2, "now()");
                }
                return companion.createDef(localDate, localDate2);
            }

            public final Result createDef(LocalDate curTime, LocalDate startDate) {
                Intrinsics.checkNotNullParameter(curTime, "curTime");
                Intrinsics.checkNotNullParameter(startDate, "startDate");
                LocalDate localDatePlusYears = startDate.plusYears(1);
                Intrinsics.checkNotNullExpressionValue(localDatePlusYears, "startDate.plusYears(1)");
                if (curTime.isAfter(localDatePlusYears)) {
                    curTime = localDatePlusYears;
                } else if (curTime.isBefore(startDate)) {
                    curTime = startDate;
                }
                RepeatMonthCalendar.RepeatModelData repeatModelData = new RepeatMonthCalendar.RepeatModelData(curTime, startDate, localDatePlusYears, null, 8, null);
                return new Result(repeatModelData.getTime(), curTime, repeatModelData);
            }
        }

        public Result(List<LocalDate> list, LocalDate localDate, RepeatMonthCalendar.RepeatModelData repeatModelData) {
            Intrinsics.checkNotNullParameter(list, "dateList");
            Intrinsics.checkNotNullParameter(localDate, "curDate");
            this.dateList = list;
            this.curDate = localDate;
            this.modelData = repeatModelData;
        }

        public Result(List list, LocalDate localDate, RepeatMonthCalendar.RepeatModelData repeatModelData, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, localDate, (i & 4) != 0 ? null : repeatModelData);
        }

        public static Result copy$default(Result result, List list, LocalDate localDate, RepeatMonthCalendar.RepeatModelData repeatModelData, int i, Object obj) {
            if ((i & 1) != 0) {
                list = result.dateList;
            }
            if ((i & 2) != 0) {
                localDate = result.curDate;
            }
            if ((i & 4) != 0) {
                repeatModelData = result.modelData;
            }
            return result.copy(list, localDate, repeatModelData);
        }

        public final List<LocalDate> component1() {
            return this.dateList;
        }

        public final LocalDate getCurDate() {
            return this.curDate;
        }

        public final RepeatMonthCalendar.RepeatModelData getModelData() {
            return this.modelData;
        }

        public final Result copy(List<LocalDate> dateList, LocalDate curDate, RepeatMonthCalendar.RepeatModelData modelData) {
            Intrinsics.checkNotNullParameter(dateList, "dateList");
            Intrinsics.checkNotNullParameter(curDate, "curDate");
            return new Result(dateList, curDate, modelData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.dateList, result.dateList) && Intrinsics.areEqual(this.curDate, result.curDate) && Intrinsics.areEqual(this.modelData, result.modelData);
        }

        public final LocalDate getCurDate() {
            return this.curDate;
        }

        public final List<LocalDate> getDateList() {
            return this.dateList;
        }

        public final RepeatMonthCalendar.RepeatModelData getModelData() {
            return this.modelData;
        }

        public int hashCode() {
            int iHashCode = ((this.dateList.hashCode() * 31) + this.curDate.hashCode()) * 31;
            RepeatMonthCalendar.RepeatModelData repeatModelData = this.modelData;
            return iHashCode + (repeatModelData == null ? 0 : repeatModelData.hashCode());
        }

        public final void setCurDate(LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "<set-?>");
            this.curDate = localDate;
        }

        public String toString() {
            return "Result(dateList=" + this.dateList + ", curDate=" + this.curDate + ", modelData=" + this.modelData + ')';
        }
    }

    public ChooseDateDialog(Context context) {
        super(context, 0, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.startDate = LazyKt.lazy(new Function0<LocalDate>() {
            @Override
            public final LocalDate invoke() {
                return LocalDate.now();
            }
        });
        this.endDate = LazyKt.lazy(new Function0<LocalDate>() {
            {
                super(0);
            }

            @Override
            public final LocalDate invoke() {
                return this.this$0.getStartDate().plusYears(1);
            }
        });
        this.monthCalendar = LazyKt.lazy(new Function0<MonthCalendar>() {
            {
                super(0);
            }

            @Override
            public final MonthCalendar invoke() {
                return (MonthCalendar) this.this$0.findViewById(R.id.monthCalendar);
            }
        });
        this.dateTimeTv = LazyKt.lazy(new Function0<TextView>() {
            {
                super(0);
            }

            @Override
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R.id.tv_date_time);
            }
        });
    }

    private final TextView getDateTimeTv() {
        return (TextView) this.dateTimeTv.getValue();
    }

    private final LocalDate getEndDate() {
        Object value = this.endDate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-endDate>(...)");
        return (LocalDate) value;
    }

    private final MonthCalendar getMonthCalendar() {
        return (MonthCalendar) this.monthCalendar.getValue();
    }

    private final LocalDate getStartDate() {
        Object value = this.startDate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-startDate>(...)");
        return (LocalDate) value;
    }

    private final void initMonthCalendar() {
        List<LocalDate> dateList;
        MonthCalendar monthCalendar = getMonthCalendar();
        if (monthCalendar == null) {
            return;
        }
        Result defResult = getDefResult();
        LocalDate startDate = null;
        if (defResult == null) {
            Result.Companion companion = Result.INSTANCE;
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now()");
            defResult = Result.Companion.createDef$default(companion, localDateNow, null, 2, null);
        }
        setDefResult(defResult);
        monthCalendar.setCheckMode(CheckModel.MULTIPLE);
        Result defResult2 = getDefResult();
        List<LocalDate> dateList2 = defResult2 == null ? null : defResult2.getDateList();
        if (dateList2 == null || dateList2.isEmpty()) {
            startDate = getStartDate();
        } else {
            Result defResult3 = getDefResult();
            if (defResult3 != null && (dateList = defResult3.getDateList()) != null) {
                startDate = dateList.get(0);
            }
            Intrinsics.checkNotNull(startDate);
        }
        Result defResult4 = getDefResult();
        if (defResult4 != null) {
            monthCalendar.setDateInterval(CalendarUtil.toFormat(getStartDate()), CalendarUtil.toFormat(getEndDate()), CalendarUtil.toFormat(startDate));
            if (!defResult4.getDateList().isEmpty()) {
                List<LocalDate> dateList3 = defResult4.getDateList();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(dateList3, 10));
                Iterator<T> it = dateList3.iterator();
                while (it.hasNext()) {
                    arrayList.add(CalendarUtil.toFormat((LocalDate) it.next()));
                }
                monthCalendar.setCheckedDates(arrayList);
            }
            TextView dateTimeTv = getDateTimeTv();
            if (dateTimeTv != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(startDate.getYear());
                sb.append((char) 24180);
                sb.append(startDate.getMonthOfYear());
                sb.append((char) 26376);
                dateTimeTv.setText(sb.toString());
            }
        }
        monthCalendar.setOnCalendarMultipleChangedListener(new OnCalendarMultipleChangedListener() {
            @Override
            public final void onCalendarChange(BaseCalendar baseCalendar, int i, int i2, List list, List list2, DateChangeBehavior dateChangeBehavior) {
                ChooseDateDialog.m203initMonthCalendar$lambda3$lambda2(this.f$0, baseCalendar, i, i2, list, list2, dateChangeBehavior);
            }
        });
    }

    private static final void m203initMonthCalendar$lambda3$lambda2(ChooseDateDialog chooseDateDialog, BaseCalendar baseCalendar, int i, int i2, List list, List list2, DateChangeBehavior dateChangeBehavior) {
        Intrinsics.checkNotNullParameter(chooseDateDialog, "this$0");
        TextView dateTimeTv = chooseDateDialog.getDateTimeTv();
        if (dateTimeTv == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append((char) 24180);
        sb.append(i2);
        sb.append((char) 26376);
        dateTimeTv.setText(sb.toString());
    }

    public final Function1<Result, Unit> getCallBack() {
        return this.callBack;
    }

    @Override
    protected int getContentResId() {
        return R.layout.taskrewardstu_dialog_choose_date;
    }

    public final Result getDefResult() {
        return this.defResult;
    }

    @Override
    protected String getTitle() {
        return "任务日期";
    }

    @Override
    protected boolean hideTopLine() {
        return true;
    }

    @Override
    protected void initListener() {
        super.initListener();
        View viewFindViewById = findViewById(R.id.tv_clear);
        if (viewFindViewById == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(viewFindViewById, new Function1<View, Unit>() {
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
                MonthCalendar monthCalendar = ChooseDateDialog.this.getMonthCalendar();
                if (monthCalendar != null) {
                    monthCalendar.setCheckedDates(new ArrayList());
                }
                MonthCalendar monthCalendar2 = ChooseDateDialog.this.getMonthCalendar();
                if (monthCalendar2 == null) {
                    return;
                }
                monthCalendar2.notifyCalendar();
            }
        });
    }

    @Override
    protected void initView() {
        super.initView();
        initMonthCalendar();
    }

    @Override
    protected void onConfirmClick() {
        MonthCalendar monthCalendar = getMonthCalendar();
        if (monthCalendar == null) {
            return;
        }
        List<LocalDate> totalCheckedDateList = monthCalendar.getTotalCheckedDateList();
        if (totalCheckedDateList.isEmpty()) {
            ToastExtendKt.toast$default("所选时间不能为空", false, 1, (Object) null);
            return;
        }
        Function1<? super Result, Unit> function1 = this.callBack;
        if (function1 != null) {
            Intrinsics.checkNotNullExpressionValue(totalCheckedDateList, "listDate");
            List listSorted = CollectionsKt.sorted(totalCheckedDateList);
            Result result = this.defResult;
            LocalDate curDate = result == null ? null : result.getCurDate();
            if (curDate == null) {
                curDate = getStartDate();
            }
            function1.invoke(new Result(listSorted, curDate, null));
        }
        super.onConfirmClick();
    }

    public final void setCallBack(Function1<? super Result, Unit> function1) {
        this.callBack = function1;
    }

    public final void setDefResult(Result result) {
        this.defResult = result;
    }
}
