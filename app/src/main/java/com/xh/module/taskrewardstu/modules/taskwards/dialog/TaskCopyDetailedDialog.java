package com.xh.module.taskrewardstu.modules.taskwards.dialog;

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
import com.xh.response.libcommon.base.BaseDialog;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.ArrayList;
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
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0006H\u0016J\b\u0010%\u001a\u00020\u0006H\u0003J\u0010\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u0006H\u0002R(\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0018\u0010\u000eR\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001f\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b \u0010\u000e¨\u0006+"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskCopyDetailedDialog;", "Lcom/xh/response/libcommon/base/BaseDialog;", "()V", "callBack", "Lkotlin/Function1;", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskCopyDetailedDialog$Result;", "", "getCallBack", "()Lkotlin/jvm/functions/Function1;", "setCallBack", "(Lkotlin/jvm/functions/Function1;)V", "curDate", "Lorg/joda/time/LocalDate;", "getCurDate", "()Lorg/joda/time/LocalDate;", "setCurDate", "(Lorg/joda/time/LocalDate;)V", "dateTimeTv", "Landroid/widget/TextView;", "getDateTimeTv", "()Landroid/widget/TextView;", "dateTimeTv$delegate", "Lkotlin/Lazy;", "endDate", "getEndDate", "endDate$delegate", "monthCalendar", "Lcom/necer/calendar/MonthCalendar;", "getMonthCalendar", "()Lcom/necer/calendar/MonthCalendar;", "monthCalendar$delegate", "startDate", "getStartDate", "startDate$delegate", "getLayoutId", "", "initListener", "initMonthCalendar", "initView", "view", "Landroid/view/View;", "onConfirm", "Result", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskCopyDetailedDialog extends BaseDialog {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Function1<? super Result, Unit> callBack;
    private LocalDate curDate;

    private final Lazy dateTimeTv;

    private final Lazy endDate;

    private final Lazy monthCalendar;

    private final Lazy startDate;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskCopyDetailedDialog$Result;", "", "dateList", "", "Lorg/joda/time/LocalDate;", "repeat", "", "(Ljava/util/List;Z)V", "getDateList", "()Ljava/util/List;", "getRepeat", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Result {
        private final List<LocalDate> dateList;
        private final boolean repeat;

        public Result(List<LocalDate> list, boolean z) {
            Intrinsics.checkNotNullParameter(list, "dateList");
            this.dateList = list;
            this.repeat = z;
        }

        public static Result copy$default(Result result, List list, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = result.dateList;
            }
            if ((i & 2) != 0) {
                z = result.repeat;
            }
            return result.copy(list, z);
        }

        public final List<LocalDate> component1() {
            return this.dateList;
        }

        public final boolean getRepeat() {
            return this.repeat;
        }

        public final Result copy(List<LocalDate> dateList, boolean repeat) {
            Intrinsics.checkNotNullParameter(dateList, "dateList");
            return new Result(dateList, repeat);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.dateList, result.dateList) && this.repeat == result.repeat;
        }

        public final List<LocalDate> getDateList() {
            return this.dateList;
        }

        public final boolean getRepeat() {
            return this.repeat;
        }

        public int hashCode() {
            int iHashCode = this.dateList.hashCode() * 31;
            boolean z = this.repeat;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return iHashCode + i;
        }

        public String toString() {
            return "Result(dateList=" + this.dateList + ", repeat=" + this.repeat + ')';
        }
    }

    public TaskCopyDetailedDialog() {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now()");
        this.curDate = localDateNow;
        this.monthCalendar = LazyKt.lazy(new Function0<MonthCalendar>() {
            {
                super(0);
            }

            @Override
            public final MonthCalendar invoke() {
                return (MonthCalendar) this.this$0.findViewById(R.id.calendar);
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
        MonthCalendar monthCalendar = getMonthCalendar();
        if (monthCalendar == null) {
            return;
        }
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
                TaskCopyDetailedDialog.m186initMonthCalendar$lambda1$lambda0(this.f$0, baseCalendar, i, i2, list, list2, dateChangeBehavior);
            }
        });
    }

    private static final void m186initMonthCalendar$lambda1$lambda0(TaskCopyDetailedDialog taskCopyDetailedDialog, BaseCalendar baseCalendar, int i, int i2, List list, List list2, DateChangeBehavior dateChangeBehavior) {
        Intrinsics.checkNotNullParameter(taskCopyDetailedDialog, "this$0");
        TextView dateTimeTv = taskCopyDetailedDialog.getDateTimeTv();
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

    private final void onConfirm() {
        MonthCalendar monthCalendar = getMonthCalendar();
        if (monthCalendar == null) {
            return;
        }
        List<LocalDate> totalCheckedDateList = monthCalendar.getTotalCheckedDateList();
        boolean zRemove = totalCheckedDateList.remove(this.curDate);
        if (totalCheckedDateList.isEmpty()) {
            if (zRemove) {
                ToastExtendKt.toast$default("不能复制到任务所在的日期", false, 1, (Object) null);
                return;
            } else {
                ToastExtendKt.toast$default("请选择要复制的日期", false, 1, (Object) null);
                return;
            }
        }
        boolean zIsChecked = ((SwitchButton) _$_findCachedViewById(R.id.sbRepeat)).isChecked();
        Function1<? super Result, Unit> function1 = this.callBack;
        if (function1 != null) {
            Intrinsics.checkNotNullExpressionValue(totalCheckedDateList, "listDate");
            function1.invoke(new Result(CollectionsKt.sorted(totalCheckedDateList), zIsChecked));
        }
        dismissDialog();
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

    public final LocalDate getCurDate() {
        return this.curDate;
    }

    @Override
    public int getLayoutId() {
        return R.layout.taskrewardstu_dialog_task_copy_detailed;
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
                    TaskCopyDetailedDialog.this.dismissDialog();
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
                    TaskCopyDetailedDialog.this.onConfirm();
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
                    MonthCalendar monthCalendar = TaskCopyDetailedDialog.this.getMonthCalendar();
                    if (monthCalendar != null) {
                        monthCalendar.setCheckedDates(new ArrayList());
                    }
                    MonthCalendar monthCalendar2 = TaskCopyDetailedDialog.this.getMonthCalendar();
                    if (monthCalendar2 == null) {
                        return;
                    }
                    monthCalendar2.notifyCalendar();
                }
            });
        }
        View viewFindViewById4 = findViewById(R.id.ivRepeatHelp);
        if (viewFindViewById4 == null) {
            return;
        }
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
                FragmentManager childFragmentManager = TaskCopyDetailedDialog.this.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
                taskRepeatDialogNewInstance.show(childFragmentManager);
            }
        });
    }

    @Override
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        initMonthCalendar();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setCallBack(Function1<? super Result, Unit> function1) {
        this.callBack = function1;
    }

    public final void setCurDate(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<set-?>");
        this.curDate = localDate;
    }
}
