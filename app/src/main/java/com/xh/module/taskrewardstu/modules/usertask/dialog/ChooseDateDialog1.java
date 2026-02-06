package com.xh.module.taskrewardstu.modules.usertask.dialog;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.necer.calendar.BaseCalendar;
import com.necer.enumeration.DateChangeBehavior;
import com.necer.listener.OnCalendarChangedListener;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.usertask.helper.RepeatHelper;
import com.xh.module.taskrewardstu.widget.FontTextView;
import com.xh.response.helper.CalendarRepeatHelper;
import com.xh.response.helper.CalendarRepeatModel;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.month.RepeatMonthCalendar;
import java.util.ArrayList;
import java.util.Calendar;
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

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002:\u00012B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J!\u0010\"\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u001d2\b\u0010$\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0002\u0010%J\b\u0010&\u001a\u00020\u000fH\u0014J\b\u0010'\u001a\u00020(H\u0014J\b\u0010)\u001a\u00020*H\u0014J\u0012\u0010+\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0002J\b\u0010,\u001a\u00020\tH\u0014J\b\u0010-\u001a\u00020\tH\u0014J\u0010\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u001aH\u0016J\b\u00100\u001a\u00020\tH\u0014J\b\u00101\u001a\u00020\tH\u0014R(\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001f¨\u00063"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseDateDialog1;", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/BaseDialog;", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnRepeatCallBackListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "callBack", "Lkotlin/Function1;", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseDateDialog1$Result;", "", "getCallBack", "()Lkotlin/jvm/functions/Function1;", "setCallBack", "(Lkotlin/jvm/functions/Function1;)V", "currentModelIndex", "", "Ljava/lang/Integer;", "defResult", "getDefResult", "()Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseDateDialog1$Result;", "setDefResult", "(Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseDateDialog1$Result;)V", "repeatDialog", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/RepeatDialog;", "repeatList", "", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/RepeatBean;", "repeatModelList", "", "Lcom/xh/response/helper/CalendarRepeatModel;", "getRepeatModelList", "()Ljava/util/List;", "repeatModelList$delegate", "Lkotlin/Lazy;", "changeRepeatModel", "model", "selectIndex", "(Lcom/xh/response/helper/CalendarRepeatModel;Ljava/lang/Integer;)V", "getContentResId", "getTitle", "", "hideTopLine", "", "initDefRepeatModel", "initListener", "initView", "onCheckRepeatMode", "repeatBean", "onConfirmClick", "onLeftClick", "Result", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChooseDateDialog1 extends BaseDialog implements OnRepeatCallBackListener {
    private Function1<? super Result, Unit> callBack;
    private Integer currentModelIndex;
    private Result defResult;
    private RepeatDialog repeatDialog;
    private final List<RepeatBean> repeatList;

    private final Lazy repeatModelList;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseDateDialog1$Result;", "", "dateList", "", "Lorg/joda/time/LocalDate;", "modelData", "Lcom/xh/response/month/RepeatMonthCalendar$RepeatModelData;", "(Ljava/util/List;Lcom/xh/response/month/RepeatMonthCalendar$RepeatModelData;)V", "getDateList", "()Ljava/util/List;", "getModelData", "()Lcom/xh/response/month/RepeatMonthCalendar$RepeatModelData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Result {

        public static final Companion INSTANCE = new Companion(null);
        private final List<LocalDate> dateList;
        private final RepeatMonthCalendar.RepeatModelData modelData;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseDateDialog1$Result$Companion;", "", "()V", "createDef", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/ChooseDateDialog1$Result;", "curTime", "Lorg/joda/time/LocalDate;", "startDate", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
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
                RepeatMonthCalendar.RepeatModelData repeatModelData = new RepeatMonthCalendar.RepeatModelData(curTime.isAfter(localDatePlusYears) ? localDatePlusYears : curTime, startDate, localDatePlusYears, null, 8, null);
                return new Result(repeatModelData.getTime(), repeatModelData);
            }
        }

        public Result(List<LocalDate> list, RepeatMonthCalendar.RepeatModelData repeatModelData) {
            Intrinsics.checkNotNullParameter(list, "dateList");
            this.dateList = list;
            this.modelData = repeatModelData;
        }

        public Result(List list, RepeatMonthCalendar.RepeatModelData repeatModelData, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i & 2) != 0 ? null : repeatModelData);
        }

        public static Result copy$default(Result result, List list, RepeatMonthCalendar.RepeatModelData repeatModelData, int i, Object obj) {
            if ((i & 1) != 0) {
                list = result.dateList;
            }
            if ((i & 2) != 0) {
                repeatModelData = result.modelData;
            }
            return result.copy(list, repeatModelData);
        }

        public final List<LocalDate> component1() {
            return this.dateList;
        }

        public final RepeatMonthCalendar.RepeatModelData getModelData() {
            return this.modelData;
        }

        public final Result copy(List<LocalDate> dateList, RepeatMonthCalendar.RepeatModelData modelData) {
            Intrinsics.checkNotNullParameter(dateList, "dateList");
            return new Result(dateList, modelData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.dateList, result.dateList) && Intrinsics.areEqual(this.modelData, result.modelData);
        }

        public final List<LocalDate> getDateList() {
            return this.dateList;
        }

        public final RepeatMonthCalendar.RepeatModelData getModelData() {
            return this.modelData;
        }

        public int hashCode() {
            int iHashCode = this.dateList.hashCode() * 31;
            RepeatMonthCalendar.RepeatModelData repeatModelData = this.modelData;
            return iHashCode + (repeatModelData == null ? 0 : repeatModelData.hashCode());
        }

        public String toString() {
            return "Result(dateList=" + this.dateList + ", modelData=" + this.modelData + ')';
        }
    }

    public ChooseDateDialog1(Context context) {
        super(context, 0, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.repeatList = RepeatHelper.getRepeatList(context);
        this.repeatModelList = LazyKt.lazy(new Function0<ArrayList<CalendarRepeatModel>>() {
            @Override
            public final ArrayList<CalendarRepeatModel> invoke() {
                return CollectionsKt.arrayListOf(CalendarRepeatModel.JustOne.INSTANCE, CalendarRepeatModel.Weekend.INSTANCE, CalendarRepeatModel.Weekdays.INSTANCE, CalendarRepeatModel.EveryDay.INSTANCE, CalendarRepeatModel.EveryWeek.INSTANCE, CalendarRepeatModel.EveryMonth.INSTANCE);
            }
        });
    }

    private final void changeRepeatModel(CalendarRepeatModel model, Integer selectIndex) {
        this.currentModelIndex = selectIndex;
        RepeatBean repeatBean = (RepeatBean) CollectionsKt.getOrNull(this.repeatList, selectIndex == null ? -1 : selectIndex.intValue());
        if (repeatBean == null) {
            FontTextView fontTextView = (FontTextView) findViewById(R.id.repeatNameTv);
            if (fontTextView != null) {
                fontTextView.setText("");
            }
        } else {
            FontTextView fontTextView2 = (FontTextView) findViewById(R.id.repeatNameTv);
            if (fontTextView2 != null) {
                fontTextView2.setText(Intrinsics.stringPlus("·", repeatBean.getText()));
            }
        }
        RepeatMonthCalendar repeatMonthCalendar = (RepeatMonthCalendar) findViewById(R.id.monthCalendar);
        if (repeatMonthCalendar == null) {
            return;
        }
        if (model == null) {
            model = CalendarRepeatModel.JustOne.INSTANCE;
        }
        repeatMonthCalendar.changeRepeatModel(model);
    }

    private final List<CalendarRepeatModel> getRepeatModelList() {
        return (List) this.repeatModelList.getValue();
    }

    private final void initDefRepeatModel(CalendarRepeatModel model) {
        changeRepeatModel(model, Integer.valueOf(CollectionsKt.indexOf((List<? extends CalendarRepeatModel>) getRepeatModelList(), model)));
    }

    private static final void m204initListener$lambda0(ChooseDateDialog1 chooseDateDialog1, View view) {
        Intrinsics.checkNotNullParameter(chooseDateDialog1, "this$0");
        if (chooseDateDialog1.repeatDialog == null) {
            Context context = chooseDateDialog1.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            chooseDateDialog1.repeatDialog = new RepeatDialog(context, chooseDateDialog1);
        }
        RepeatDialog repeatDialog = chooseDateDialog1.repeatDialog;
        if (repeatDialog == null) {
            return;
        }
        repeatDialog.show();
    }

    private static final void m205initListener$lambda2$lambda1(ChooseDateDialog1 chooseDateDialog1, RepeatMonthCalendar repeatMonthCalendar, BaseCalendar baseCalendar, int i, int i2, LocalDate localDate, DateChangeBehavior dateChangeBehavior) {
        Intrinsics.checkNotNullParameter(chooseDateDialog1, "this$0");
        Intrinsics.checkNotNullParameter(repeatMonthCalendar, "$this_apply");
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append((char) 26376);
        chooseDateDialog1.setDialogTitle(sb.toString());
        if (localDate != null) {
            repeatMonthCalendar.changeSelectDate(localDate);
        }
    }

    public final Function1<Result, Unit> getCallBack() {
        return this.callBack;
    }

    @Override
    protected int getContentResId() {
        return R.layout.taskrewardstu_dialog_choose_date1;
    }

    public final Result getDefResult() {
        return this.defResult;
    }

    @Override
    protected String getTitle() {
        StringBuilder sb = new StringBuilder();
        sb.append(Calendar.getInstance().get(2) + 1);
        sb.append((char) 26376);
        return sb.toString();
    }

    @Override
    protected boolean hideTopLine() {
        return true;
    }

    @Override
    protected void initListener() {
        RepeatMonthCalendar.RepeatModelData modelData;
        super.initListener();
        ((LinearLayout) findViewById(R.id.ll_repeat)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ChooseDateDialog1.m204initListener$lambda0(this.f$0, view);
            }
        });
        final RepeatMonthCalendar repeatMonthCalendar = (RepeatMonthCalendar) findViewById(R.id.monthCalendar);
        if (repeatMonthCalendar == null) {
            return;
        }
        repeatMonthCalendar.setRepeatBackground(R.drawable.taskrewardstu_bg_calendar_checked_repeat);
        Result defResult = getDefResult();
        initDefRepeatModel((defResult == null || (modelData = defResult.getModelData()) == null) ? null : modelData.getModel());
        Result defResult2 = getDefResult();
        RepeatMonthCalendar.RepeatModelData modelData2 = defResult2 != null ? defResult2.getModelData() : null;
        if (modelData2 == null) {
            modelData2 = CalendarRepeatHelper.INSTANCE.createRepeatModelData();
        }
        repeatMonthCalendar.initModelData(modelData2);
        repeatMonthCalendar.changeRepeatModel(modelData2.getModel());
        repeatMonthCalendar.setOnCalendarChangedListener(new OnCalendarChangedListener() {
            @Override
            public final void onCalendarChange(BaseCalendar baseCalendar, int i, int i2, LocalDate localDate, DateChangeBehavior dateChangeBehavior) {
                ChooseDateDialog1.m205initListener$lambda2$lambda1(this.f$0, repeatMonthCalendar, baseCalendar, i, i2, localDate, dateChangeBehavior);
            }
        });
    }

    @Override
    protected void initView() {
        super.initView();
        String string = getContext().getString(R.string.taskrewardstu_clear);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.taskrewardstu_clear)");
        setLeft(string);
    }

    @Override
    public void onCheckRepeatMode(RepeatBean repeatBean) {
        Intrinsics.checkNotNullParameter(repeatBean, "repeatBean");
        changeRepeatModel(getRepeatModelList().get(repeatBean.getIndex()), Integer.valueOf(repeatBean.getIndex()));
    }

    @Override
    protected void onConfirmClick() {
        RepeatMonthCalendar repeatMonthCalendar = (RepeatMonthCalendar) findViewById(R.id.monthCalendar);
        if (repeatMonthCalendar == null) {
            return;
        }
        List<LocalDate> repeatList = repeatMonthCalendar.getRepeatList();
        if (repeatList.isEmpty()) {
            ToastExtendKt.toast$default("所选时间不能为空", false, 1, (Object) null);
            return;
        }
        Function1<? super Result, Unit> function1 = this.callBack;
        if (function1 != null) {
            function1.invoke(new Result(repeatList, this.currentModelIndex != null ? repeatMonthCalendar.getCurrentModelData() : null));
        }
        super.onConfirmClick();
    }

    @Override
    protected void onLeftClick() {
        super.onLeftClick();
        changeRepeatModel(CalendarRepeatModel.Null.INSTANCE, null);
    }

    public final void setCallBack(Function1<? super Result, Unit> function1) {
        this.callBack = function1;
    }

    public final void setDefResult(Result result) {
        this.defResult = result;
    }
}
