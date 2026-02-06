package com.xh.module.taskrewardstu.modules.quality.dialog;

import android.view.View;
import android.widget.TextView;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.widget.time.TimeSelectComView;
import com.xh.response.libcommon.base.BaseDialog;
import com.xh.response.libcommon.extension.DateExtendKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.joda.time.LocalTime;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0002HIB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u00107\u001a\u0002022\u0006\u00108\u001a\u00020\u0004H\u0002J\u0014\u00109\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010<\u001a\u00020\nH\u0002J\b\u0010=\u001a\u00020\u0004H\u0016J\b\u0010>\u001a\u000202H\u0016J\b\u0010?\u001a\u000202H\u0002J\u0010\u0010@\u001a\u0002022\u0006\u0010;\u001a\u00020\u0016H\u0016J\b\u0010A\u001a\u000202H\u0002J\"\u0010B\u001a\u0002022\b\u0010C\u001a\u0004\u0018\u00010\u00102\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u0004H\u0003J\u0018\u0010F\u001a\u0002022\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u0004H\u0002J\b\u0010G\u001a\u000202H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\u001d\u0010'\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u0014\u001a\u0004\b(\u0010\u0012R\u001d\u0010*\u001a\u0004\u0018\u00010\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0014\u001a\u0004\b+\u0010\u0018R\u001d\u0010-\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u0014\u001a\u0004\b.\u0010\u001dR*\u00100\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u000202\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u0006J"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskChoiceTimeStarAndEndDialog;", "Lcom/xh/response/libcommon/base/BaseDialog;", "()V", "curIndex", "", "getCurIndex", "()I", "setCurIndex", "(I)V", "defResult", "Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskChoiceTimeStarAndEndDialog$Result;", "getDefResult", "()Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskChoiceTimeStarAndEndDialog$Result;", "setDefResult", "(Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskChoiceTimeStarAndEndDialog$Result;)V", "endTimeTv", "Landroid/widget/TextView;", "getEndTimeTv", "()Landroid/widget/TextView;", "endTimeTv$delegate", "Lkotlin/Lazy;", "endTimeV", "Landroid/view/View;", "getEndTimeV", "()Landroid/view/View;", "endTimeV$delegate", "endTimeView", "Lcom/xh/module/taskrewardstu/widget/time/TimeSelectComView;", "getEndTimeView", "()Lcom/xh/module/taskrewardstu/widget/time/TimeSelectComView;", "endTimeView$delegate", "isSetEndTime", "", "()Z", "setSetEndTime", "(Z)V", "singleChoiceDate", "getSingleChoiceDate", "setSingleChoiceDate", "startTimeTv", "getStartTimeTv", "startTimeTv$delegate", "startTimeV", "getStartTimeV", "startTimeV$delegate", "startTimeView", "getStartTimeView", "startTimeView$delegate", "timeCallBack", "Lkotlin/Function1;", "", "getTimeCallBack", "()Lkotlin/jvm/functions/Function1;", "setTimeCallBack", "(Lkotlin/jvm/functions/Function1;)V", "changeTab", "index", "getChoiceTime", "Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskChoiceTimeStarAndEndDialog$ChoiceTime;", "view", "getDef", "getLayoutId", "initListener", "initTimeView", "initView", "onConfirm", "setTimeToView", "textView", "hour", "minute", "updateEndTime", "updateTabIndex", "ChoiceTime", "Result", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskChoiceTimeStarAndEndDialog extends BaseDialog {
    private Result defResult;
    private boolean isSetEndTime;
    private boolean singleChoiceDate;
    private Function1<? super Result, Unit> timeCallBack;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy startTimeTv = LazyKt.lazy(new Function0<TextView>() {
        {
            super(0);
        }

        @Override
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R.id.tv_time_start);
        }
    });

    private final Lazy startTimeV = LazyKt.lazy(new Function0<View>() {
        {
            super(0);
        }

        @Override
        public final View invoke() {
            return this.this$0.findViewById(R.id.v_time_start);
        }
    });

    private final Lazy startTimeView = LazyKt.lazy(new Function0<TimeSelectComView>() {
        {
            super(0);
        }

        @Override
        public final TimeSelectComView invoke() {
            return (TimeSelectComView) this.this$0.findViewById(R.id.tscv_start);
        }
    });

    private final Lazy endTimeTv = LazyKt.lazy(new Function0<TextView>() {
        {
            super(0);
        }

        @Override
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R.id.tv_time_end);
        }
    });

    private final Lazy endTimeV = LazyKt.lazy(new Function0<View>() {
        {
            super(0);
        }

        @Override
        public final View invoke() {
            return this.this$0.findViewById(R.id.v_time_end);
        }
    });

    private final Lazy endTimeView = LazyKt.lazy(new Function0<TimeSelectComView>() {
        {
            super(0);
        }

        @Override
        public final TimeSelectComView invoke() {
            return (TimeSelectComView) this.this$0.findViewById(R.id.tscv_end);
        }
    });
    private int curIndex = -1;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\t\u0010\u0014\u001a\u00020\u0013HÖ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskChoiceTimeStarAndEndDialog$ChoiceTime;", "", "hour", "", "minute", "(II)V", "getHour", "()I", "getMinute", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toLocal", "Lorg/joda/time/LocalTime;", "toShow", "", "toString", "toTime", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ChoiceTime {
        private final int hour;
        private final int minute;

        public ChoiceTime(int i, int i2) {
            this.hour = i;
            this.minute = i2;
        }

        public static ChoiceTime copy$default(ChoiceTime choiceTime, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = choiceTime.hour;
            }
            if ((i3 & 2) != 0) {
                i2 = choiceTime.minute;
            }
            return choiceTime.copy(i, i2);
        }

        public final int getHour() {
            return this.hour;
        }

        public final int getMinute() {
            return this.minute;
        }

        public final ChoiceTime copy(int hour, int minute) {
            return new ChoiceTime(hour, minute);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChoiceTime)) {
                return false;
            }
            ChoiceTime choiceTime = (ChoiceTime) other;
            return this.hour == choiceTime.hour && this.minute == choiceTime.minute;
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

        public final LocalTime toLocal() {
            return new LocalTime(this.hour, this.minute);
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
            return "ChoiceTime(hour=" + this.hour + ", minute=" + this.minute + ')';
        }

        public final long toTime() {
            return ((this.hour * 60) + this.minute) * 60 * 1000;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskChoiceTimeStarAndEndDialog$Result;", "", "start", "Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskChoiceTimeStarAndEndDialog$ChoiceTime;", "end", "(Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskChoiceTimeStarAndEndDialog$ChoiceTime;Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskChoiceTimeStarAndEndDialog$ChoiceTime;)V", "getEnd", "()Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskChoiceTimeStarAndEndDialog$ChoiceTime;", "setEnd", "(Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskChoiceTimeStarAndEndDialog$ChoiceTime;)V", "getStart", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Result {

        public static final Companion INSTANCE = new Companion(null);
        private ChoiceTime end;
        private final ChoiceTime start;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskChoiceTimeStarAndEndDialog$Result$Companion;", "", "()V", "toResult", "Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskChoiceTimeStarAndEndDialog$Result;", "start", "", "end", "(Ljava/lang/Long;Ljava/lang/Long;)Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskChoiceTimeStarAndEndDialog$Result;", "toResultTime", "Lcom/xh/module/taskrewardstu/modules/quality/dialog/TaskChoiceTimeStarAndEndDialog$ChoiceTime;", "time", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Result toResult(Long start, Long end) {
                if (start == null) {
                    return null;
                }
                start.longValue();
                if (end == null) {
                    return null;
                }
                end.longValue();
                return new Result(toResultTime(start.longValue()), toResultTime(end.longValue()));
            }

            public final ChoiceTime toResultTime(long time) {
                Pair<Integer, Integer> millisecondToHourAndMinutePair = DateExtendKt.formatMillisecondToHourAndMinutePair(time);
                return new ChoiceTime(millisecondToHourAndMinutePair.getFirst().intValue(), millisecondToHourAndMinutePair.getSecond().intValue());
            }
        }

        public Result(ChoiceTime choiceTime, ChoiceTime choiceTime2) {
            Intrinsics.checkNotNullParameter(choiceTime, "start");
            this.start = choiceTime;
            this.end = choiceTime2;
        }

        public static Result copy$default(Result result, ChoiceTime choiceTime, ChoiceTime choiceTime2, int i, Object obj) {
            if ((i & 1) != 0) {
                choiceTime = result.start;
            }
            if ((i & 2) != 0) {
                choiceTime2 = result.end;
            }
            return result.copy(choiceTime, choiceTime2);
        }

        public final ChoiceTime getStart() {
            return this.start;
        }

        public final ChoiceTime getEnd() {
            return this.end;
        }

        public final Result copy(ChoiceTime start, ChoiceTime end) {
            Intrinsics.checkNotNullParameter(start, "start");
            return new Result(start, end);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.start, result.start) && Intrinsics.areEqual(this.end, result.end);
        }

        public final ChoiceTime getEnd() {
            return this.end;
        }

        public final ChoiceTime getStart() {
            return this.start;
        }

        public int hashCode() {
            int iHashCode = this.start.hashCode() * 31;
            ChoiceTime choiceTime = this.end;
            return iHashCode + (choiceTime == null ? 0 : choiceTime.hashCode());
        }

        public final void setEnd(ChoiceTime choiceTime) {
            this.end = choiceTime;
        }

        public String toString() {
            return "Result(start=" + this.start + ", end=" + this.end + ')';
        }
    }

    private final void changeTab(int index) {
        ChoiceTime choiceTime;
        if (this.curIndex != index) {
            this.curIndex = index;
            if (index == 1 && !this.isSetEndTime && (choiceTime = getChoiceTime(getStartTimeView())) != null) {
                LocalTime localTimePlusMinutes = choiceTime.toLocal().plusMinutes(15);
                updateEndTime(localTimePlusMinutes.getHourOfDay(), localTimePlusMinutes.getMinuteOfHour());
            }
            updateTabIndex();
        }
    }

    private final ChoiceTime getChoiceTime(TimeSelectComView view) {
        if (view == null) {
            return null;
        }
        return new ChoiceTime(view.getCurHour(), view.getCurMinute());
    }

    private final Result getDef() {
        return this.singleChoiceDate ? new Result(new ChoiceTime(LocalTime.now().plusHours(1).getHourOfDay(), 0), null) : new Result(new ChoiceTime(0, 0), new ChoiceTime(0, 15));
    }

    private final TextView getEndTimeTv() {
        return (TextView) this.endTimeTv.getValue();
    }

    private final View getEndTimeV() {
        return (View) this.endTimeV.getValue();
    }

    private final TimeSelectComView getEndTimeView() {
        return (TimeSelectComView) this.endTimeView.getValue();
    }

    private final TextView getStartTimeTv() {
        return (TextView) this.startTimeTv.getValue();
    }

    private final View getStartTimeV() {
        return (View) this.startTimeV.getValue();
    }

    private final TimeSelectComView getStartTimeView() {
        return (TimeSelectComView) this.startTimeView.getValue();
    }

    private final void initTimeView() {
        TimeSelectComView startTimeView = getStartTimeView();
        if (startTimeView != null) {
            startTimeView.setOnTimeChange(new Function2<Integer, Integer, Unit>() {
                {
                    super(2);
                }

                @Override
                public Unit invoke(Integer num, Integer num2) {
                    invoke(num.intValue(), num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i, int i2) {
                    TaskChoiceTimeStarAndEndDialog taskChoiceTimeStarAndEndDialog = this.this$0;
                    taskChoiceTimeStarAndEndDialog.setTimeToView(taskChoiceTimeStarAndEndDialog.getStartTimeTv(), i, i2);
                }
            });
            TimeSelectComView.init$default(startTimeView, 0, 0, 3, null);
        }
        TimeSelectComView endTimeView = getEndTimeView();
        if (endTimeView != null) {
            endTimeView.setOnTimeChange(new Function2<Integer, Integer, Unit>() {
                {
                    super(2);
                }

                @Override
                public Unit invoke(Integer num, Integer num2) {
                    invoke(num.intValue(), num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i, int i2) {
                    this.this$0.setSetEndTime(true);
                    TaskChoiceTimeStarAndEndDialog taskChoiceTimeStarAndEndDialog = this.this$0;
                    taskChoiceTimeStarAndEndDialog.setTimeToView(taskChoiceTimeStarAndEndDialog.getEndTimeTv(), i, i2);
                }
            });
            TimeSelectComView.init$default(endTimeView, 0, 0, 3, null);
        }
        Result def = this.defResult;
        if (def == null) {
            def = getDef();
        }
        TimeSelectComView startTimeView2 = getStartTimeView();
        if (startTimeView2 != null) {
            ChoiceTime start = def.getStart();
            startTimeView2.setCurHour(start.getHour());
            startTimeView2.setCurMinute(start.getMinute());
            startTimeView2.notifyChanging();
        }
        ChoiceTime end = def.getEnd();
        if (end == null) {
            return;
        }
        updateEndTime(end.getHour(), end.getMinute());
    }

    private final void onConfirm() {
        ChoiceTime choiceTime;
        if (!this.isSetEndTime) {
            ToastExtendKt.toast$default("请设置结束时间", false, 1, (Object) null);
            return;
        }
        ChoiceTime choiceTime2 = getChoiceTime(getStartTimeView());
        if (choiceTime2 == null || (choiceTime = getChoiceTime(getEndTimeView())) == null) {
            return;
        }
        if (choiceTime.toTime() <= choiceTime2.toTime()) {
            ToastExtendKt.toast$default("结束时间不能小于开始时间", false, 1, (Object) null);
            return;
        }
        Function1<? super Result, Unit> function1 = this.timeCallBack;
        if (function1 != null) {
            function1.invoke(new Result(choiceTime2, choiceTime));
        }
        dismissDialog();
    }

    private final void setTimeToView(TextView textView, int hour, int minute) {
        if (textView == null) {
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(hour)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(minute)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        textView.setText(str + ':' + str2);
    }

    private final void updateEndTime(int hour, int minute) {
        TimeSelectComView endTimeView = getEndTimeView();
        if (endTimeView == null) {
            return;
        }
        endTimeView.setCurHour(hour);
        endTimeView.setCurMinute(minute);
        endTimeView.notifyChanging();
    }

    private final void updateTabIndex() {
        TextView startTimeTv = getStartTimeTv();
        if (startTimeTv != null) {
            startTimeTv.setSelected(this.curIndex == 0);
        }
        TextView endTimeTv = getEndTimeTv();
        if (endTimeTv != null) {
            endTimeTv.setSelected(this.curIndex == 1);
        }
        TimeSelectComView startTimeView = getStartTimeView();
        if (startTimeView != null) {
            ViewExtendKt.show(startTimeView, this.curIndex == 0);
        }
        TimeSelectComView endTimeView = getEndTimeView();
        if (endTimeView != null) {
            ViewExtendKt.show(endTimeView, this.curIndex == 1);
        }
        View startTimeV = getStartTimeV();
        if (startTimeV != null) {
            ViewExtendKt.showOrInvisible(startTimeV, this.curIndex == 0);
        }
        View endTimeV = getEndTimeV();
        if (endTimeV == null) {
            return;
        }
        ViewExtendKt.showOrInvisible(endTimeV, this.curIndex == 1);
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

    public final int getCurIndex() {
        return this.curIndex;
    }

    public final Result getDefResult() {
        return this.defResult;
    }

    @Override
    public int getLayoutId() {
        return R.layout.taskrewardstu_dialog_task_choice_time_start_and_end;
    }

    public final boolean getSingleChoiceDate() {
        return this.singleChoiceDate;
    }

    public final Function1<Result, Unit> getTimeCallBack() {
        return this.timeCallBack;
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
                    TaskChoiceTimeStarAndEndDialog.this.dismissDialog();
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
                    TaskChoiceTimeStarAndEndDialog.this.onConfirm();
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
                    Function1<Result, Unit> timeCallBack = TaskChoiceTimeStarAndEndDialog.this.getTimeCallBack();
                    if (timeCallBack != null) {
                        timeCallBack.invoke(null);
                    }
                    TaskChoiceTimeStarAndEndDialog.this.dismissDialog();
                }
            });
        }
        View viewFindViewById4 = findViewById(R.id.ll_start_time);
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
                    TaskChoiceTimeStarAndEndDialog.this.changeTab(0);
                }
            });
        }
        View viewFindViewById5 = findViewById(R.id.ll_end_time);
        if (viewFindViewById5 == null) {
            return;
        }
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
                TaskChoiceTimeStarAndEndDialog.this.changeTab(1);
            }
        });
    }

    @Override
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        initTimeView();
        changeTab(0);
    }

    public final boolean getIsSetEndTime() {
        return this.isSetEndTime;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setCurIndex(int i) {
        this.curIndex = i;
    }

    public final void setDefResult(Result result) {
        this.defResult = result;
    }

    public final void setSetEndTime(boolean z) {
        this.isSetEndTime = z;
    }

    public final void setSingleChoiceDate(boolean z) {
        this.singleChoiceDate = z;
    }

    public final void setTimeCallBack(Function1<? super Result, Unit> function1) {
        this.timeCallBack = function1;
    }
}
