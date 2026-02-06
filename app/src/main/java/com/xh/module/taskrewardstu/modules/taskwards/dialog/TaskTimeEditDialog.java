package com.xh.module.taskrewardstu.modules.taskwards.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.kyleduo.switchbutton.SwitchButton;
import com.necer.calendar.BaseCalendar;
import com.necer.calendar.MonthCalendar;
import com.necer.enumeration.CheckModel;
import com.necer.enumeration.DateChangeBehavior;
import com.necer.listener.OnCalendarMultipleChangedListener;
import com.necer.utils.CalendarUtil;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.operate.dialog.TaskRepeatDialog;
import com.xh.module.taskrewardstu.modules.taskwards.dialog.TaskChoiceContinueTimeDialog;
import com.xh.module.taskrewardstu.modules.taskwards.dialog.TaskChoiceStartTimeDialog;
import com.xh.module.taskrewardstu.modules.taskwards.dialog.TaskTimeEditDialog;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.response.libcommon.base.BaseDialog;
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

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 R2\u00020\u0001:\u0003RSTB\u0005¢\u0006\u0002\u0010\u0002J\n\u0010;\u001a\u0004\u0018\u00010<H\u0002J\b\u0010=\u001a\u00020>H\u0016J\b\u0010?\u001a\u00020\u0006H\u0016J\b\u0010@\u001a\u00020\u0006H\u0003J\u0010\u0010A\u001a\u00020\u00062\u0006\u0010B\u001a\u00020)H\u0016J\u0010\u0010C\u001a\u00020\u00062\u0006\u0010D\u001a\u00020EH\u0016J\b\u0010F\u001a\u00020\u0006H\u0002J\b\u0010G\u001a\u00020\u0006H\u0002J\b\u0010H\u001a\u00020\u0006H\u0002J\u0016\u0010I\u001a\u00020\u00062\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\b\u0010K\u001a\u00020\u0006H\u0002J\u0012\u0010L\u001a\u00020\u00062\b\u0010M\u001a\u0004\u0018\u00010NH\u0002J\u0016\u0010O\u001a\u00020\u00062\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\u0012\u0010P\u001a\u00020\u00062\b\u0010Q\u001a\u0004\u0018\u00010NH\u0002R(\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\u0011R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0018\u0010\u0011R\u001a\u0010\u001a\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001b\u0010\u001f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0013\u001a\u0004\b \u0010!R\u001d\u0010#\u001a\u0004\u0018\u00010$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0013\u001a\u0004\b%\u0010&R\u001d\u0010(\u001a\u0004\u0018\u00010)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0013\u001a\u0004\b*\u0010+R\u001b\u0010-\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u0013\u001a\u0004\b.\u0010\u001cR\u001d\u00100\u001a\u0004\u0018\u0001018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u0013\u001a\u0004\b2\u00103R\u001b\u00105\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u0013\u001a\u0004\b6\u0010!R\u001d\u00108\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u0013\u001a\u0004\b9\u0010\u0011¨\u0006U"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog;", "Lcom/xh/response/libcommon/base/BaseDialog;", "()V", "callBack", "Lkotlin/Function1;", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$Result;", "", "getCallBack", "()Lkotlin/jvm/functions/Function1;", "setCallBack", "(Lkotlin/jvm/functions/Function1;)V", "clearDate", "", "Lorg/joda/time/LocalDate;", "confirmTv", "Landroid/widget/TextView;", "getConfirmTv", "()Landroid/widget/TextView;", "confirmTv$delegate", "Lkotlin/Lazy;", "continueTimeTv", "getContinueTimeTv", "continueTimeTv$delegate", "dateTimeTv", "getDateTimeTv", "dateTimeTv$delegate", "defResult", "getDefResult", "()Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$Result;", "setDefResult", "(Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$Result;)V", "endDate", "getEndDate", "()Lorg/joda/time/LocalDate;", "endDate$delegate", "monthCalendar", "Lcom/necer/calendar/MonthCalendar;", "getMonthCalendar", "()Lcom/necer/calendar/MonthCalendar;", "monthCalendar$delegate", "repeatView", "Landroid/view/View;", "getRepeatView", "()Landroid/view/View;", "repeatView$delegate", "result", "getResult", "result$delegate", "sbRepeat", "Lcom/kyleduo/switchbutton/SwitchButton;", "getSbRepeat", "()Lcom/kyleduo/switchbutton/SwitchButton;", "sbRepeat$delegate", "startDate", "getStartDate", "startDate$delegate", "startTimeTv", "getStartTimeTv", "startTimeTv$delegate", "checkCanConfirm", "", "getLayoutId", "", "initListener", "initMonthCalendar", "initView", "view", "onCancel", "dialog", "Landroid/content/DialogInterface;", "onConfirm", "onContinueTime", "onStartTime", "setSelectDataList", "dateList", "updateCheckCanConfirm", "updateContinueTime", "continueTime", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$TimeResult;", "updateDataList", "updateStartTime", "startTime", "Companion", "Result", "TimeResult", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskTimeEditDialog extends BaseDialog {

    public static final Companion INSTANCE = new Companion(null);
    private Function1<? super Result, Unit> callBack;
    private List<LocalDate> clearDate;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Result defResult = Result.Companion.create$default(Result.INSTANCE, CollectionsKt.arrayListOf(LocalDate.now()), null, null, 6, null);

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

    private final Lazy startTimeTv = LazyKt.lazy(new Function0<TextView>() {
        {
            super(0);
        }

        @Override
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R.id.tv_start_time);
        }
    });

    private final Lazy continueTimeTv = LazyKt.lazy(new Function0<TextView>() {
        {
            super(0);
        }

        @Override
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R.id.tv_continue_time);
        }
    });

    private final Lazy repeatView = LazyKt.lazy(new Function0<View>() {
        {
            super(0);
        }

        @Override
        public final View invoke() {
            return this.this$0.findViewById(R.id.ll_repeat);
        }
    });

    private final Lazy sbRepeat = LazyKt.lazy(new Function0<SwitchButton>() {
        {
            super(0);
        }

        @Override
        public final SwitchButton invoke() {
            return (SwitchButton) this.this$0.findViewById(R.id.sbRepeat);
        }
    });

    private final Lazy confirmTv = LazyKt.lazy(new Function0<TextView>() {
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
        public final TaskTimeEditDialog.Result invoke() {
            return TaskTimeEditDialog.Result.copy$default(this.this$0.getDefResult(), null, null, null, null, null, null, 63, null);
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

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\b¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$Companion;", "", "()V", "newInstance", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog;", "defResult", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$Result;", "callBack", "Lkotlin/Function1;", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static TaskTimeEditDialog newInstance$default(Companion companion, Result result, Function1 function1, int i, Object obj) {
            if ((i & 2) != 0) {
                function1 = null;
            }
            return companion.newInstance(result, function1);
        }

        public final TaskTimeEditDialog newInstance(Result defResult, Function1<? super Result, Unit> callBack) {
            Intrinsics.checkNotNullParameter(defResult, "defResult");
            TaskTimeEditDialog taskTimeEditDialog = new TaskTimeEditDialog();
            taskTimeEditDialog.setDefResult(defResult);
            taskTimeEditDialog.setCallBack(callBack);
            return taskTimeEditDialog;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00010BC\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0004HÆ\u0003J\t\u0010&\u001a\u00020\u0004HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001aJV\u0010(\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u0010¨\u00061"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$Result;", "", "dateList", "", "Lorg/joda/time/LocalDate;", "startTime", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$TimeResult;", "continueTime", "startDate", "endDate", "repeat", "", "(Ljava/util/List;Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$TimeResult;Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$TimeResult;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/Boolean;)V", "getContinueTime", "()Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$TimeResult;", "setContinueTime", "(Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$TimeResult;)V", "getDateList", "()Ljava/util/List;", "setDateList", "(Ljava/util/List;)V", "getEndDate", "()Lorg/joda/time/LocalDate;", "setEndDate", "(Lorg/joda/time/LocalDate;)V", "getRepeat", "()Ljava/lang/Boolean;", "setRepeat", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getStartDate", "setStartDate", "getStartTime", "setStartTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/List;Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$TimeResult;Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$TimeResult;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/Boolean;)Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$Result;", "equals", "other", "hashCode", "", "toString", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Result {

        public static final Companion INSTANCE = new Companion(null);
        private TimeResult continueTime;
        private List<LocalDate> dateList;
        private LocalDate endDate;
        private Boolean repeat;
        private LocalDate startDate;
        private TimeResult startTime;

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J1\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$Result$Companion;", "", "()V", "create", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$Result;", "date", "", "Lorg/joda/time/LocalDate;", "startTime", "", "continueTime", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;)Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$Result;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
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

            public final Result create(List<LocalDate> date, Long startTime, Long continueTime) {
                Intrinsics.checkNotNullParameter(date, "date");
                LocalDate localDateNow = LocalDate.now();
                TimeResult timeResultCreate$default = TimeResult.Companion.create$default(TimeResult.INSTANCE, startTime, false, 2, null);
                TimeResult timeResultCreate = TimeResult.INSTANCE.create(continueTime, true);
                Intrinsics.checkNotNullExpressionValue(localDateNow, "now");
                LocalDate localDatePlusYears = localDateNow.plusYears(1);
                Intrinsics.checkNotNullExpressionValue(localDatePlusYears, "now.plusYears(1)");
                return new Result(date, timeResultCreate$default, timeResultCreate, localDateNow, localDatePlusYears, date.size() > 1 ? true : null);
            }
        }

        public Result(List<LocalDate> list, TimeResult timeResult, TimeResult timeResult2, LocalDate localDate, LocalDate localDate2, Boolean bool) {
            Intrinsics.checkNotNullParameter(list, "dateList");
            Intrinsics.checkNotNullParameter(localDate, "startDate");
            Intrinsics.checkNotNullParameter(localDate2, "endDate");
            this.dateList = list;
            this.startTime = timeResult;
            this.continueTime = timeResult2;
            this.startDate = localDate;
            this.endDate = localDate2;
            this.repeat = bool;
        }

        public Result(List list, TimeResult timeResult, TimeResult timeResult2, LocalDate localDate, LocalDate localDate2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, timeResult, timeResult2, localDate, localDate2, (i & 32) != 0 ? null : bool);
        }

        public static Result copy$default(Result result, List list, TimeResult timeResult, TimeResult timeResult2, LocalDate localDate, LocalDate localDate2, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                list = result.dateList;
            }
            if ((i & 2) != 0) {
                timeResult = result.startTime;
            }
            TimeResult timeResult3 = timeResult;
            if ((i & 4) != 0) {
                timeResult2 = result.continueTime;
            }
            TimeResult timeResult4 = timeResult2;
            if ((i & 8) != 0) {
                localDate = result.startDate;
            }
            LocalDate localDate3 = localDate;
            if ((i & 16) != 0) {
                localDate2 = result.endDate;
            }
            LocalDate localDate4 = localDate2;
            if ((i & 32) != 0) {
                bool = result.repeat;
            }
            return result.copy(list, timeResult3, timeResult4, localDate3, localDate4, bool);
        }

        public final List<LocalDate> component1() {
            return this.dateList;
        }

        public final TimeResult getStartTime() {
            return this.startTime;
        }

        public final TimeResult getContinueTime() {
            return this.continueTime;
        }

        public final LocalDate getStartDate() {
            return this.startDate;
        }

        public final LocalDate getEndDate() {
            return this.endDate;
        }

        public final Boolean getRepeat() {
            return this.repeat;
        }

        public final Result copy(List<LocalDate> dateList, TimeResult startTime, TimeResult continueTime, LocalDate startDate, LocalDate endDate, Boolean repeat) {
            Intrinsics.checkNotNullParameter(dateList, "dateList");
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            return new Result(dateList, startTime, continueTime, startDate, endDate, repeat);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.dateList, result.dateList) && Intrinsics.areEqual(this.startTime, result.startTime) && Intrinsics.areEqual(this.continueTime, result.continueTime) && Intrinsics.areEqual(this.startDate, result.startDate) && Intrinsics.areEqual(this.endDate, result.endDate) && Intrinsics.areEqual(this.repeat, result.repeat);
        }

        public final TimeResult getContinueTime() {
            return this.continueTime;
        }

        public final List<LocalDate> getDateList() {
            return this.dateList;
        }

        public final LocalDate getEndDate() {
            return this.endDate;
        }

        public final Boolean getRepeat() {
            return this.repeat;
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
            TimeResult timeResult2 = this.continueTime;
            int iHashCode3 = (((((iHashCode2 + (timeResult2 == null ? 0 : timeResult2.hashCode())) * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode()) * 31;
            Boolean bool = this.repeat;
            return iHashCode3 + (bool != null ? bool.hashCode() : 0);
        }

        public final void setContinueTime(TimeResult timeResult) {
            this.continueTime = timeResult;
        }

        public final void setDateList(List<LocalDate> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.dateList = list;
        }

        public final void setEndDate(LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "<set-?>");
            this.endDate = localDate;
        }

        public final void setRepeat(Boolean bool) {
            this.repeat = bool;
        }

        public final void setStartDate(LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "<set-?>");
            this.startDate = localDate;
        }

        public final void setStartTime(TimeResult timeResult) {
            this.startTime = timeResult;
        }

        public String toString() {
            return "Result(dateList=" + this.dateList + ", startTime=" + this.startTime + ", continueTime=" + this.continueTime + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", repeat=" + this.repeat + ')';
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0011HÖ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$TimeResult;", "", "hour", "", "minute", "(II)V", "getHour", "()I", "getMinute", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toShow", "", "toString", "toTime", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class TimeResult {

        public static final Companion INSTANCE = new Companion(null);
        private final int hour;
        private final int minute;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$TimeResult$Companion;", "", "()V", "create", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$TimeResult;", "time", "", "continueTime", "", "(Ljava/lang/Long;Z)Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskTimeEditDialog$TimeResult;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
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

    private final TextView getConfirmTv() {
        return (TextView) this.confirmTv.getValue();
    }

    private final TextView getContinueTimeTv() {
        return (TextView) this.continueTimeTv.getValue();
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

    private final View getRepeatView() {
        return (View) this.repeatView.getValue();
    }

    private final Result getResult() {
        return (Result) this.result.getValue();
    }

    private final SwitchButton getSbRepeat() {
        return (SwitchButton) this.sbRepeat.getValue();
    }

    private final LocalDate getStartDate() {
        return (LocalDate) this.startDate.getValue();
    }

    private final TextView getStartTimeTv() {
        return (TextView) this.startTimeTv.getValue();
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
                TaskTimeEditDialog.m190initMonthCalendar$lambda3$lambda2(this.f$0, baseCalendar, i, i2, list, list2, dateChangeBehavior);
            }
        });
    }

    private static final void m190initMonthCalendar$lambda3$lambda2(TaskTimeEditDialog taskTimeEditDialog, BaseCalendar baseCalendar, int i, int i2, List list, List list2, DateChangeBehavior dateChangeBehavior) {
        Intrinsics.checkNotNullParameter(taskTimeEditDialog, "this$0");
        TextView dateTimeTv = taskTimeEditDialog.getDateTimeTv();
        if (dateTimeTv != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append((char) 24180);
            sb.append(i2);
            sb.append((char) 26376);
            dateTimeTv.setText(sb.toString());
        }
        Intrinsics.checkNotNullExpressionValue(list2, "totalCheckedList");
        taskTimeEditDialog.updateDataList(list2);
    }

    private final void onConfirm() {
        Boolean boolValueOf;
        String strCheckCanConfirm = checkCanConfirm();
        Result result = getResult();
        View repeatView = getRepeatView();
        if (repeatView != null && repeatView.getVisibility() == 0) {
            SwitchButton sbRepeat = getSbRepeat();
            boolValueOf = sbRepeat == null ? null : Boolean.valueOf(sbRepeat.isChecked());
        } else {
            boolValueOf = (Boolean) null;
        }
        result.setRepeat(boolValueOf);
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

    private final void onContinueTime() {
        TaskChoiceContinueTimeDialog taskChoiceContinueTimeDialog = new TaskChoiceContinueTimeDialog();
        TimeResult continueTime = getResult().getContinueTime();
        if (continueTime != null) {
            taskChoiceContinueTimeDialog.setDefResult(new TaskChoiceContinueTimeDialog.Result(continueTime.getHour(), continueTime.getMinute()));
        }
        taskChoiceContinueTimeDialog.setCallBack(new Function1<TaskChoiceContinueTimeDialog.Result, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(TaskChoiceContinueTimeDialog.Result result) {
                invoke2(result);
                return Unit.INSTANCE;
            }

            public final void invoke2(TaskChoiceContinueTimeDialog.Result result) {
                this.this$0.updateContinueTime(result != null ? new TaskTimeEditDialog.TimeResult(result.getHour(), result.getMinute()) : (TaskTimeEditDialog.TimeResult) null);
            }
        });
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        taskChoiceContinueTimeDialog.show(childFragmentManager);
    }

    private final void onStartTime() {
        TaskChoiceStartTimeDialog taskChoiceStartTimeDialog = new TaskChoiceStartTimeDialog();
        TimeResult startTime = getResult().getStartTime();
        if (startTime != null) {
            taskChoiceStartTimeDialog.setDefResult(new TaskChoiceStartTimeDialog.Result(startTime.getHour(), startTime.getMinute()));
        }
        taskChoiceStartTimeDialog.setCallBack(new Function1<TaskChoiceStartTimeDialog.Result, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(TaskChoiceStartTimeDialog.Result result) {
                invoke2(result);
                return Unit.INSTANCE;
            }

            public final void invoke2(TaskChoiceStartTimeDialog.Result result) {
                this.this$0.updateStartTime(result != null ? new TaskTimeEditDialog.TimeResult(result.getHour(), result.getMinute()) : (TaskTimeEditDialog.TimeResult) null);
            }
        });
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        taskChoiceStartTimeDialog.show(childFragmentManager);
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

    private final void updateCheckCanConfirm() {
        String strCheckCanConfirm = checkCanConfirm();
        boolean z = strCheckCanConfirm == null || StringsKt.isBlank(strCheckCanConfirm);
        TextView confirmTv = getConfirmTv();
        if (confirmTv == null) {
            return;
        }
        confirmTv.setEnabled(z);
    }

    private final void updateContinueTime(TimeResult continueTime) {
        getResult().setContinueTime(continueTime);
        if (continueTime == null) {
            TextView continueTimeTv = getContinueTimeTv();
            if (continueTimeTv == null) {
                return;
            }
            continueTimeTv.setText("持续时长");
            return;
        }
        TextView continueTimeTv2 = getContinueTimeTv();
        if (continueTimeTv2 == null) {
            return;
        }
        continueTimeTv2.setText(TimeUtils.INSTANCE.getHourAndMinite(continueTime.toTime()));
    }

    private final void updateDataList(List<LocalDate> dateList) {
        getResult().setDateList(dateList);
        View repeatView = getRepeatView();
        if (repeatView != null) {
            ViewExtendKt.show(repeatView, dateList.size() > 1);
        }
        updateCheckCanConfirm();
    }

    private final void updateStartTime(TimeResult startTime) {
        getResult().setStartTime(startTime);
        if (startTime == null) {
            TextView startTimeTv = getStartTimeTv();
            if (startTimeTv == null) {
                return;
            }
            startTimeTv.setText("开始时间");
            return;
        }
        TextView startTimeTv2 = getStartTimeTv();
        if (startTimeTv2 == null) {
            return;
        }
        startTimeTv2.setText(TimeUtils.INSTANCE.getHourAndMinite(startTime.toTime()));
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
        return R.layout.taskrewardstu_dialog_task_time_edit;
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
                    TaskTimeEditDialog.this.dismissDialog();
                    Function1<Result, Unit> callBack = TaskTimeEditDialog.this.getCallBack();
                    if (callBack == null) {
                        return;
                    }
                    callBack.invoke(TaskTimeEditDialog.this.getDefResult());
                }
            });
        }
        View viewFindViewById2 = findViewById(R.id.tv_dialog_confirm);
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
                    TaskTimeEditDialog.this.onConfirm();
                }
            });
        }
        View viewFindViewById3 = findViewById(R.id.tv_clear);
        if (viewFindViewById3 != null) {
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
                    TaskTimeEditDialog taskTimeEditDialog = TaskTimeEditDialog.this;
                    ArrayList arrayList = taskTimeEditDialog.clearDate;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    taskTimeEditDialog.setSelectDataList(arrayList);
                }
            });
        }
        View viewFindViewById4 = findViewById(R.id.ivRepeatHelp);
        if (viewFindViewById4 != null) {
            ViewExtendKt.shakeClickNoMsg(viewFindViewById4, new Function1<View, Unit>() {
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
                    TaskRepeatDialog taskRepeatDialogNewInstance = TaskRepeatDialog.INSTANCE.newInstance();
                    FragmentManager childFragmentManager = TaskTimeEditDialog.this.getChildFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
                    taskRepeatDialogNewInstance.show(childFragmentManager);
                }
            });
        }
        View viewFindViewById5 = findViewById(R.id.v_start_time);
        if (viewFindViewById5 != null) {
            ViewExtendKt.shakeClickNoMsg(viewFindViewById5, new Function1<View, Unit>() {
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
                    TaskTimeEditDialog.this.onStartTime();
                }
            });
        }
        View viewFindViewById6 = findViewById(R.id.v_continue_time);
        if (viewFindViewById6 == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(viewFindViewById6, new Function1<View, Unit>() {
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
                TaskTimeEditDialog.this.onContinueTime();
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
        updateStartTime(result.getStartTime());
        updateContinueTime(result.getContinueTime());
        SwitchButton sbRepeat = getSbRepeat();
        if (sbRepeat == null) {
            return;
        }
        Boolean repeat = result.getRepeat();
        sbRepeat.setChecked(repeat == null ? true : repeat.booleanValue());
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
