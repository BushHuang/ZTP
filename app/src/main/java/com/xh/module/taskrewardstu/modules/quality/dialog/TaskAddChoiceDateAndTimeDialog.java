package com.xh.module.taskrewardstu.modules.quality.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import com.necer.calendar.BaseCalendar;
import com.necer.calendar.MonthCalendar;
import com.necer.enumeration.CheckModel;
import com.necer.enumeration.DateChangeBehavior;
import com.necer.listener.OnCalendarMultipleChangedListener;
import com.necer.utils.CalendarUtil;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.base.dialog.BaseDialogWithViewModel;
import com.xh.module.taskrewardstu.modules.quality.dialog.TaskAddChoiceDateAndTimeDialog;
import com.xh.module.taskrewardstu.modules.quality.dialog.TaskChoiceTimeStarAndEndDialog;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.response.ext.LocalDateExtKt;
import com.xh.response.libcommon.extension.DateExtendKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.painter.CalendarDisableDateSelectPainter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003IJKB\u0005¢\u0006\u0002\u0010\u0003J\n\u00101\u001a\u0004\u0018\u000102H\u0002J\b\u00103\u001a\u000204H\u0016J\b\u00105\u001a\u00020\u0007H\u0016J\b\u00106\u001a\u00020\u0007H\u0003J\u0010\u00107\u001a\u00020\u00072\u0006\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u00020;H\u0002J\u0010\u0010<\u001a\u00020\u00072\u0006\u0010=\u001a\u00020>H\u0016J\b\u0010?\u001a\u00020\u0007H\u0002J\b\u0010@\u001a\u00020\u0007H\u0002J\u0016\u0010A\u001a\u00020\u00072\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u001c\u0010C\u001a\u00020\u00072\b\u0010D\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010EH\u0002J\b\u0010G\u001a\u00020\u0007H\u0002J\u0016\u0010H\u001a\u00020\u00072\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002R(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001a\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010 \u001a\u0004\u0018\u00010!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0014\u001a\u0004\b\"\u0010#R\u001b\u0010%\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0014\u001a\u0004\b&\u0010\u0017R\u001b\u0010(\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0014\u001a\u0004\b)\u0010\u001cR\u001d\u0010+\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0014\u001a\u0004\b,\u0010\u0012R\u001d\u0010.\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u0014\u001a\u0004\b/\u0010\u0012¨\u0006L"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog;", "Lcom/xh/module/taskrewardstu/base/dialog/BaseDialogWithViewModel;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "callBack", "Lkotlin/Function1;", "Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$Result;", "", "getCallBack", "()Lkotlin/jvm/functions/Function1;", "setCallBack", "(Lkotlin/jvm/functions/Function1;)V", "clearDate", "", "Lorg/joda/time/LocalDate;", "dateTimeTv", "Landroid/widget/TextView;", "getDateTimeTv", "()Landroid/widget/TextView;", "dateTimeTv$delegate", "Lkotlin/Lazy;", "defResult", "getDefResult", "()Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$Result;", "setDefResult", "(Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$Result;)V", "endDate", "getEndDate", "()Lorg/joda/time/LocalDate;", "endDate$delegate", "manager", "Landroidx/fragment/app/FragmentManager;", "monthCalendar", "Lcom/necer/calendar/MonthCalendar;", "getMonthCalendar", "()Lcom/necer/calendar/MonthCalendar;", "monthCalendar$delegate", "result", "getResult", "result$delegate", "startDate", "getStartDate", "startDate$delegate", "tvConfirm", "getTvConfirm", "tvConfirm$delegate", "tvTime", "getTvTime", "tvTime$delegate", "checkCanConfirm", "", "getLayoutId", "", "initListener", "initMonthCalendar", "initView", "view", "Landroid/view/View;", "isChoiceToday", "", "onCancel", "dialog", "Landroid/content/DialogInterface;", "onConfirm", "onStartTime", "setSelectDataList", "dateList", "setTaskTime", "startResult", "Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$TimeResult;", "endResult", "updateCheckCanConfirm", "updateDataList", "Companion", "Result", "TimeResult", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskAddChoiceDateAndTimeDialog extends BaseDialogWithViewModel<BaseViewModel> {

    public static final Companion INSTANCE = new Companion(null);
    private Function1<? super Result, Unit> callBack;
    private List<LocalDate> clearDate;
    private FragmentManager manager;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Result defResult = Result.INSTANCE.createDef();

    private final Lazy monthCalendar = LazyKt.lazy(new Function0<MonthCalendar>() {
        {
            super(0);
        }

        @Override
        public final MonthCalendar invoke() {
            return (MonthCalendar) this.this$0.findViewById(R.id.calendar);
        }
    });

    private final Lazy dateTimeTv = LazyKt.lazy(new Function0<TextView>() {
        {
            super(0);
        }

        @Override
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R.id.tv_date_time);
        }
    });

    private final Lazy tvTime = LazyKt.lazy(new Function0<TextView>() {
        {
            super(0);
        }

        @Override
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R.id.tv_time);
        }
    });

    private final Lazy tvConfirm = LazyKt.lazy(new Function0<TextView>() {
        {
            super(0);
        }

        @Override
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R.id.tv_dialog_confirm);
        }
    });

    private final Lazy result = LazyKt.lazy(new Function0<Result>() {
        {
            super(0);
        }

        @Override
        public final TaskAddChoiceDateAndTimeDialog.Result invoke() {
            return TaskAddChoiceDateAndTimeDialog.Result.copy$default(this.this$0.getDefResult(), null, null, null, null, null, 31, null);
        }
    });

    private final Lazy startDate = LazyKt.lazy(new Function0<LocalDate>() {
        {
            super(0);
        }

        @Override
        public final LocalDate invoke() {
            return this.this$0.getResult().getStartDate();
        }
    });

    private final Lazy endDate = LazyKt.lazy(new Function0<LocalDate>() {
        {
            super(0);
        }

        @Override
        public final LocalDate invoke() {
            return this.this$0.getResult().getEndDate();
        }
    });

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JB\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f¨\u0006\r"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$Companion;", "", "()V", "show", "", "manager", "Landroidx/fragment/app/FragmentManager;", "defResult", "Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$Result;", "callBack", "Lkotlin/Function1;", "dismissAction", "Lkotlin/Function0;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void show$default(Companion companion, FragmentManager fragmentManager, Result result, Function1 function1, Function0 function0, int i, Object obj) {
            if ((i & 4) != 0) {
                function1 = null;
            }
            if ((i & 8) != 0) {
                function0 = null;
            }
            companion.show(fragmentManager, result, function1, function0);
        }

        public final void show(FragmentManager manager, Result defResult, Function1<? super Result, Unit> callBack, Function0<Unit> dismissAction) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            TaskAddChoiceDateAndTimeDialog taskAddChoiceDateAndTimeDialog = new TaskAddChoiceDateAndTimeDialog();
            taskAddChoiceDateAndTimeDialog.manager = manager;
            taskAddChoiceDateAndTimeDialog.setDismissAction(dismissAction);
            if (defResult == null) {
                defResult = Result.INSTANCE.createDef();
            }
            taskAddChoiceDateAndTimeDialog.setDefResult(defResult);
            taskAddChoiceDateAndTimeDialog.setCallBack(callBack);
            taskAddChoiceDateAndTimeDialog.show(manager);
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0002\u0010\nJ\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0004HÆ\u0003JE\u0010 \u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016¨\u0006)"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$Result;", "", "dateList", "", "Lorg/joda/time/LocalDate;", "startTime", "Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$TimeResult;", "endTime", "startDate", "endDate", "(Ljava/util/List;Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$TimeResult;Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$TimeResult;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "getDateList", "()Ljava/util/List;", "setDateList", "(Ljava/util/List;)V", "getEndDate", "()Lorg/joda/time/LocalDate;", "setEndDate", "(Lorg/joda/time/LocalDate;)V", "getEndTime", "()Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$TimeResult;", "setEndTime", "(Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$TimeResult;)V", "getStartDate", "setStartDate", "getStartTime", "setStartTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Result {

        public static final Companion INSTANCE = new Companion(null);
        private List<LocalDate> dateList;
        private LocalDate endDate;
        private TimeResult endTime;
        private LocalDate startDate;
        private TimeResult startTime;

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J1\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000bJ\u0006\u0010\f\u001a\u00020\u0004¨\u0006\r"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$Result$Companion;", "", "()V", "create", "Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$Result;", "date", "", "Lorg/joda/time/LocalDate;", "startTime", "", "endTime", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;)Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$Result;", "createDef", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static Result create$default(Companion companion, List list, Long l, Long l2, int i, Object obj) {
                if ((i & 2) != 0) {
                    l = null;
                }
                if ((i & 4) != 0) {
                    l2 = null;
                }
                return companion.create(list, l, l2);
            }

            public final Result create(List<LocalDate> date, Long startTime, Long endTime) {
                Intrinsics.checkNotNullParameter(date, "date");
                LocalDate localDateNow = LocalDate.now();
                TimeResult timeResultCreate$default = TimeResult.Companion.create$default(TimeResult.INSTANCE, startTime, false, 2, null);
                LocalDate localDatePlusYears = localDateNow.plusYears(1);
                TimeResult timeResultCreate$default2 = TimeResult.Companion.create$default(TimeResult.INSTANCE, endTime, false, 2, null);
                Intrinsics.checkNotNullExpressionValue(localDateNow, "now");
                Intrinsics.checkNotNullExpressionValue(localDatePlusYears, "plusYears(1)");
                return new Result(date, timeResultCreate$default, timeResultCreate$default2, localDateNow, localDatePlusYears);
            }

            public final Result createDef() {
                return create$default(this, CollectionsKt.arrayListOf(LocalDate.now()), null, null, 6, null);
            }
        }

        public Result(List<LocalDate> list, TimeResult timeResult, TimeResult timeResult2, LocalDate localDate, LocalDate localDate2) {
            Intrinsics.checkNotNullParameter(list, "dateList");
            Intrinsics.checkNotNullParameter(localDate, "startDate");
            Intrinsics.checkNotNullParameter(localDate2, "endDate");
            this.dateList = list;
            this.startTime = timeResult;
            this.endTime = timeResult2;
            this.startDate = localDate;
            this.endDate = localDate2;
        }

        public Result(List list, TimeResult timeResult, TimeResult timeResult2, LocalDate localDate, LocalDate localDate2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, timeResult, (i & 4) != 0 ? null : timeResult2, localDate, localDate2);
        }

        public static Result copy$default(Result result, List list, TimeResult timeResult, TimeResult timeResult2, LocalDate localDate, LocalDate localDate2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = result.dateList;
            }
            if ((i & 2) != 0) {
                timeResult = result.startTime;
            }
            TimeResult timeResult3 = timeResult;
            if ((i & 4) != 0) {
                timeResult2 = result.endTime;
            }
            TimeResult timeResult4 = timeResult2;
            if ((i & 8) != 0) {
                localDate = result.startDate;
            }
            LocalDate localDate3 = localDate;
            if ((i & 16) != 0) {
                localDate2 = result.endDate;
            }
            return result.copy(list, timeResult3, timeResult4, localDate3, localDate2);
        }

        public final List<LocalDate> component1() {
            return this.dateList;
        }

        public final TimeResult getStartTime() {
            return this.startTime;
        }

        public final TimeResult getEndTime() {
            return this.endTime;
        }

        public final LocalDate getStartDate() {
            return this.startDate;
        }

        public final LocalDate getEndDate() {
            return this.endDate;
        }

        public final Result copy(List<LocalDate> dateList, TimeResult startTime, TimeResult endTime, LocalDate startDate, LocalDate endDate) {
            Intrinsics.checkNotNullParameter(dateList, "dateList");
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            return new Result(dateList, startTime, endTime, startDate, endDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.dateList, result.dateList) && Intrinsics.areEqual(this.startTime, result.startTime) && Intrinsics.areEqual(this.endTime, result.endTime) && Intrinsics.areEqual(this.startDate, result.startDate) && Intrinsics.areEqual(this.endDate, result.endDate);
        }

        public final List<LocalDate> getDateList() {
            return this.dateList;
        }

        public final LocalDate getEndDate() {
            return this.endDate;
        }

        public final TimeResult getEndTime() {
            return this.endTime;
        }

        public final LocalDate getStartDate() {
            return this.startDate;
        }

        public final TimeResult getStartTime() {
            return this.startTime;
        }

        public int hashCode() {
            int iHashCode = this.dateList.hashCode() * 31;
            TimeResult timeResult = this.startTime;
            int iHashCode2 = (iHashCode + (timeResult == null ? 0 : timeResult.hashCode())) * 31;
            TimeResult timeResult2 = this.endTime;
            return ((((iHashCode2 + (timeResult2 != null ? timeResult2.hashCode() : 0)) * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode();
        }

        public final void setDateList(List<LocalDate> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.dateList = list;
        }

        public final void setEndDate(LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "<set-?>");
            this.endDate = localDate;
        }

        public final void setEndTime(TimeResult timeResult) {
            this.endTime = timeResult;
        }

        public final void setStartDate(LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "<set-?>");
            this.startDate = localDate;
        }

        public final void setStartTime(TimeResult timeResult) {
            this.startTime = timeResult;
        }

        public String toString() {
            return "Result(dateList=" + this.dateList + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ')';
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0011HÖ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$TimeResult;", "", "hour", "", "minute", "(II)V", "getHour", "()I", "getMinute", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toShow", "", "toString", "toTime", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class TimeResult {

        public static final Companion INSTANCE = new Companion(null);
        private final int hour;
        private final int minute;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$TimeResult$Companion;", "", "()V", "create", "Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$TimeResult;", "time", "", "continueTime", "", "(Ljava/lang/Long;Z)Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskAddChoiceDateAndTimeDialog$TimeResult;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static TimeResult create$default(Companion companion, Long l, boolean z, int i, Object obj) {
                if ((i & 2) != 0) {
                    z = false;
                }
                return companion.create(l, z);
            }

            public final TimeResult create(Long time, boolean continueTime) {
                if (time == null) {
                    return null;
                }
                if (time.longValue() == 0 && continueTime) {
                    return null;
                }
                return new TimeResult(TimeUtils.INSTANCE.getHourInt(time.longValue()), TimeUtils.INSTANCE.getMinuteInt(time.longValue()));
            }
        }

        public TimeResult(int i, int i2) {
            this.hour = i;
            this.minute = i2;
        }

        public static TimeResult copy$default(TimeResult timeResult, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = timeResult.hour;
            }
            if ((i3 & 2) != 0) {
                i2 = timeResult.minute;
            }
            return timeResult.copy(i, i2);
        }

        public final int getHour() {
            return this.hour;
        }

        public final int getMinute() {
            return this.minute;
        }

        public final TimeResult copy(int hour, int minute) {
            return new TimeResult(hour, minute);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimeResult)) {
                return false;
            }
            TimeResult timeResult = (TimeResult) other;
            return this.hour == timeResult.hour && this.minute == timeResult.minute;
        }

        public final int getHour() {
            return this.hour;
        }

        public final int getMinute() {
            return this.minute;
        }

        public int hashCode() {
            return (this.hour * 31) + this.minute;
        }

        public final String toShow() {
            String str = "";
            if (this.hour > 0) {
                str = "" + this.hour + "小时";
            }
            if (this.minute <= 0) {
                return str;
            }
            return str + this.minute + "分钟";
        }

        public String toString() {
            return "TimeResult(hour=" + this.hour + ", minute=" + this.minute + ')';
        }

        public final long toTime() {
            return TimeUtils.INSTANCE.toTimeStamp(this.hour, this.minute);
        }
    }

    private final String checkCanConfirm() {
        if (getResult().getDateList().isEmpty()) {
            return "所选日期不能为空";
        }
        return null;
    }

    private final TextView getDateTimeTv() {
        return (TextView) this.dateTimeTv.getValue();
    }

    private final LocalDate getEndDate() {
        return (LocalDate) this.endDate.getValue();
    }

    private final MonthCalendar getMonthCalendar() {
        return (MonthCalendar) this.monthCalendar.getValue();
    }

    private final Result getResult() {
        return (Result) this.result.getValue();
    }

    private final LocalDate getStartDate() {
        return (LocalDate) this.startDate.getValue();
    }

    private final TextView getTvConfirm() {
        return (TextView) this.tvConfirm.getValue();
    }

    private final TextView getTvTime() {
        return (TextView) this.tvTime.getValue();
    }

    private final void initMonthCalendar() {
        MonthCalendar monthCalendar = getMonthCalendar();
        if (monthCalendar == null) {
            return;
        }
        monthCalendar.setLastNextMonthClickEnable(false);
        monthCalendar.setLastNextMonthShow(false);
        Context context = monthCalendar.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        monthCalendar.setCalendarPainter(new CalendarDisableDateSelectPainter(context, monthCalendar, R.drawable.taskrewardstu_bg_calendar_dis_checked_48));
        monthCalendar.setCheckMode(CheckModel.MULTIPLE);
        monthCalendar.setDateInterval(CalendarUtil.toFormat(getStartDate()), CalendarUtil.toFormat(getEndDate()), CalendarUtil.toFormat(getStartDate()));
        TextView dateTimeTv = getDateTimeTv();
        if (dateTimeTv != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(getStartDate().getYear());
            sb.append((char) 24180);
            sb.append(getStartDate().getMonthOfYear());
            sb.append((char) 26376);
            dateTimeTv.setText(sb.toString());
        }
        monthCalendar.setOnCalendarMultipleChangedListener(new OnCalendarMultipleChangedListener() {
            @Override
            public final void onCalendarChange(BaseCalendar baseCalendar, int i, int i2, List list, List list2, DateChangeBehavior dateChangeBehavior) {
                TaskAddChoiceDateAndTimeDialog.m144initMonthCalendar$lambda3$lambda2(this.f$0, baseCalendar, i, i2, list, list2, dateChangeBehavior);
            }
        });
    }

    private static final void m144initMonthCalendar$lambda3$lambda2(TaskAddChoiceDateAndTimeDialog taskAddChoiceDateAndTimeDialog, BaseCalendar baseCalendar, int i, int i2, List list, List list2, DateChangeBehavior dateChangeBehavior) {
        Intrinsics.checkNotNullParameter(taskAddChoiceDateAndTimeDialog, "this$0");
        TextView dateTimeTv = taskAddChoiceDateAndTimeDialog.getDateTimeTv();
        if (dateTimeTv != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append((char) 24180);
            sb.append(i2);
            sb.append((char) 26376);
            dateTimeTv.setText(sb.toString());
        }
        Intrinsics.checkNotNullExpressionValue(list2, "totalCheckedList");
        taskAddChoiceDateAndTimeDialog.updateDataList(list2);
    }

    private final boolean isChoiceToday() {
        LocalDate localDate;
        MonthCalendar monthCalendar = getMonthCalendar();
        List<LocalDate> totalCheckedDateList = monthCalendar == null ? null : monthCalendar.getTotalCheckedDateList();
        List<LocalDate> list = totalCheckedDateList;
        if ((list == null || list.isEmpty()) || totalCheckedDateList.size() != 1 || (localDate = (LocalDate) CollectionsKt.firstOrNull((List) totalCheckedDateList)) == null) {
            return false;
        }
        return LocalDateExtKt.isEqualNow(localDate);
    }

    private final void onConfirm() {
        String strCheckCanConfirm = checkCanConfirm();
        String str = strCheckCanConfirm;
        if (!(str == null || StringsKt.isBlank(str))) {
            ToastExtendKt.toast$default(strCheckCanConfirm, false, 1, (Object) null);
            return;
        }
        getResult().setDateList(CollectionsKt.sorted(getResult().getDateList()));
        Function1<? super Result, Unit> function1 = this.callBack;
        if (function1 != null) {
            function1.invoke(getResult());
        }
        dismissDialog();
    }

    private final void onStartTime() {
        FragmentManager fragmentManager = this.manager;
        if (fragmentManager == null) {
            return;
        }
        TaskChoiceTimeStarAndEndDialog.Result.Companion companion = TaskChoiceTimeStarAndEndDialog.Result.INSTANCE;
        TimeResult startTime = getResult().getStartTime();
        Long lValueOf = startTime == null ? null : Long.valueOf(startTime.toTime());
        TimeResult endTime = getResult().getEndTime();
        TaskChoiceTimeStarAndEndDialog.Result result = companion.toResult(lValueOf, endTime != null ? Long.valueOf(endTime.toTime()) : null);
        TaskChoiceTimeStarAndEndDialog taskChoiceTimeStarAndEndDialog = new TaskChoiceTimeStarAndEndDialog();
        taskChoiceTimeStarAndEndDialog.setDefResult(result);
        taskChoiceTimeStarAndEndDialog.setSingleChoiceDate(isChoiceToday());
        taskChoiceTimeStarAndEndDialog.setTimeCallBack(new Function1<TaskChoiceTimeStarAndEndDialog.Result, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(TaskChoiceTimeStarAndEndDialog.Result result2) {
                invoke2(result2);
                return Unit.INSTANCE;
            }

            public final void invoke2(TaskChoiceTimeStarAndEndDialog.Result result2) {
                TaskChoiceTimeStarAndEndDialog.ChoiceTime start;
                TaskChoiceTimeStarAndEndDialog.ChoiceTime end;
                this.this$0.setTaskTime(TaskAddChoiceDateAndTimeDialog.TimeResult.Companion.create$default(TaskAddChoiceDateAndTimeDialog.TimeResult.INSTANCE, (result2 == null || (start = result2.getStart()) == null) ? null : Long.valueOf(start.toTime()), false, 2, null), TaskAddChoiceDateAndTimeDialog.TimeResult.Companion.create$default(TaskAddChoiceDateAndTimeDialog.TimeResult.INSTANCE, (result2 == null || (end = result2.getEnd()) == null) ? null : Long.valueOf(end.toTime()), false, 2, null));
            }
        });
        taskChoiceTimeStarAndEndDialog.show(fragmentManager);
    }

    private final void setSelectDataList(List<LocalDate> dateList) {
        MonthCalendar monthCalendar = getMonthCalendar();
        if (monthCalendar != null) {
            List<LocalDate> list = dateList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(CalendarUtil.toFormat((LocalDate) it.next()));
            }
            monthCalendar.setCheckedDates(arrayList);
            monthCalendar.notifyCalendar();
        }
        updateDataList(dateList);
    }

    private final void setTaskTime(TimeResult startResult, TimeResult endResult) {
        getResult().setStartTime(startResult);
        getResult().setEndTime(endResult);
        if (startResult == null || endResult == null) {
            TextView tvTime = getTvTime();
            if (tvTime == null) {
                return;
            }
            tvTime.setText("任务时间");
            tvTime.setTextColor(ContextCompat.getColor(tvTime.getContext(), R.color.taskrewardstu_000000_60));
            return;
        }
        String str = DateExtendKt.formatMillisecondToHourAndMinute(startResult.toTime()) + (char) 65374 + DateExtendKt.formatMillisecondToHourAndMinute(endResult.toTime());
        TextView tvTime2 = getTvTime();
        if (tvTime2 == null) {
            return;
        }
        tvTime2.setText(str);
        tvTime2.setTextColor(ContextCompat.getColor(tvTime2.getContext(), R.color.taskrewardstu_000000_80));
    }

    private final void updateCheckCanConfirm() {
        String strCheckCanConfirm = checkCanConfirm();
        boolean z = strCheckCanConfirm == null || StringsKt.isBlank(strCheckCanConfirm);
        TextView tvConfirm = getTvConfirm();
        if (tvConfirm == null) {
            return;
        }
        tvConfirm.setEnabled(z);
    }

    private final void updateDataList(List<LocalDate> dateList) {
        getResult().setDateList(dateList);
        updateCheckCanConfirm();
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final Function1<Result, Unit> getCallBack() {
        return this.callBack;
    }

    public final Result getDefResult() {
        return this.defResult;
    }

    @Override
    public int getLayoutId() {
        return R.layout.taskrewardstu_dialog_quality_task_time_edit;
    }

    @Override
    public void initListener() {
        super.initListener();
        View viewFindViewById = findViewById(R.id.tv_dialog_cancel);
        if (viewFindViewById != null) {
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
                    TaskAddChoiceDateAndTimeDialog.this.dismissDialog();
                    Function1<Result, Unit> callBack = TaskAddChoiceDateAndTimeDialog.this.getCallBack();
                    if (callBack == null) {
                        return;
                    }
                    callBack.invoke(TaskAddChoiceDateAndTimeDialog.this.getDefResult());
                }
            });
        }
        TextView tvConfirm = getTvConfirm();
        if (tvConfirm != null) {
            ViewExtendKt.shakeClickNoMsg(tvConfirm, new Function1<View, Unit>() {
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
                    TaskAddChoiceDateAndTimeDialog.this.onConfirm();
                }
            });
        }
        View viewFindViewById2 = findViewById(R.id.v_time);
        if (viewFindViewById2 != null) {
            ViewExtendKt.shakeClickNoMsg(viewFindViewById2, new Function1<View, Unit>() {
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
                    TaskAddChoiceDateAndTimeDialog.this.onStartTime();
                }
            });
        }
        View viewFindViewById3 = findViewById(R.id.tv_clear);
        if (viewFindViewById3 == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(viewFindViewById3, new Function1<View, Unit>() {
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
                TaskAddChoiceDateAndTimeDialog taskAddChoiceDateAndTimeDialog = TaskAddChoiceDateAndTimeDialog.this;
                ArrayList arrayList = taskAddChoiceDateAndTimeDialog.clearDate;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                taskAddChoiceDateAndTimeDialog.setSelectDataList(arrayList);
            }
        });
    }

    @Override
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        initMonthCalendar();
        Result result = getResult();
        LocalDate localDateNow = LocalDate.now();
        List<LocalDate> dateList = result.getDateList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : dateList) {
            if (((LocalDate) obj).isBefore(localDateNow)) {
                arrayList.add(obj);
            }
        }
        this.clearDate = arrayList;
        setSelectDataList(result.getDateList());
        setTaskTime(result.getStartTime(), result.getEndTime());
    }

    @Override
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        Function1<? super Result, Unit> function1 = this.callBack;
        if (function1 == null) {
            return;
        }
        function1.invoke(this.defResult);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setCallBack(Function1<? super Result, Unit> function1) {
        this.callBack = function1;
    }

    public final void setDefResult(Result result) {
        Intrinsics.checkNotNullParameter(result, "<set-?>");
        this.defResult = result;
    }
}
