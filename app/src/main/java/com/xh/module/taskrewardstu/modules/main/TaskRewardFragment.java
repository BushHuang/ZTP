package com.xh.module.taskrewardstu.modules.main;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.os.BundleKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import com.xh.module.taskrewardstu.OnTaskRewardPlatformListener;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseFragment;
import com.xh.module.taskrewardstu.calendar.CalendarModel;
import com.xh.module.taskrewardstu.calendar.MainCalendar;
import com.xh.module.taskrewardstu.calendar.year.MainYearView;
import com.xh.module.taskrewardstu.event.NotifyMsgEvent;
import com.xh.module.taskrewardstu.event.NotifyStarEvent;
import com.xh.module.taskrewardstu.event.OpenAiClassRoomEvent;
import com.xh.module.taskrewardstu.event.StarNumEvent;
import com.xh.module.taskrewardstu.helper.DateChangeHelper;
import com.xh.module.taskrewardstu.helper.PlatformMainHelper;
import com.xh.module.taskrewardstu.helper.TaskRewardComHelper;
import com.xh.module.taskrewardstu.manager.TaskRewardAppJumpManager;
import com.xh.module.taskrewardstu.modules.IFragmentBack;
import com.xh.module.taskrewardstu.modules.RouterManager;
import com.xh.module.taskrewardstu.modules.notification.NotificationListActivity;
import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskHelper;
import com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListFragment;
import com.xh.module.taskrewardstu.pop.MenuPopupWindow;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.module.taskrewardstu.widget.calendar.WeekBarMainView;
import com.xh.response.calendar.MonthDate;
import com.xh.response.libcommon.extension.CommonExtendKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001;B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\bH\u0002J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0006H\u0002J\b\u0010\u0016\u001a\u00020\u0012H\u0002J\b\u0010\u0017\u001a\u00020\u0012H\u0002J\b\u0010\u0018\u001a\u00020\u0012H\u0002J\b\u0010\u0019\u001a\u00020\u0012H\u0014J \u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u0006H\u0002J\b\u0010 \u001a\u00020!H\u0014J\b\u0010\"\u001a\u00020\u001fH\u0016J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0006H\u0002J\u0010\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020&H\u0007J\u0010\u0010'\u001a\u00020\u00122\u0006\u0010%\u001a\u00020(H\u0007J\u0010\u0010'\u001a\u00020\u00122\u0006\u0010%\u001a\u00020)H\u0007J\u0010\u0010*\u001a\u00020\u00122\u0006\u0010%\u001a\u00020+H\u0007J\b\u0010,\u001a\u00020\u0012H\u0016J\b\u0010-\u001a\u00020\u0012H\u0016J\u0012\u0010.\u001a\u00020\u00122\b\u0010/\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u00100\u001a\u00020\u0012H\u0002J\b\u00101\u001a\u00020\u0012H\u0002J\u0010\u00102\u001a\u00020\u00122\u0006\u00103\u001a\u000204H\u0002J\b\u00105\u001a\u00020\u0012H\u0002J\b\u00106\u001a\u00020\u001fH\u0016J\u001c\u00107\u001a\u00020\u00122\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u001209H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/main/TaskRewardFragment;", "Lcom/xh/module/taskrewardstu/base/BaseFragment;", "Lcom/xh/module/taskrewardstu/modules/main/TaskRewardViewModel;", "Lcom/xh/module/taskrewardstu/modules/IFragmentBack;", "()V", "currentCalendarModel", "Lcom/xh/module/taskrewardstu/calendar/CalendarModel;", "currentShowLocalDate", "Lorg/joda/time/LocalDate;", "fragment", "Lcom/xh/module/taskrewardstu/modules/taskwards/TaskRewardListFragment;", "getFragment", "()Lcom/xh/module/taskrewardstu/modules/taskwards/TaskRewardListFragment;", "fragment$delegate", "Lkotlin/Lazy;", "onTaskRewardPlatformListener", "Lcom/xh/module/taskrewardstu/OnTaskRewardPlatformListener;", "changeDate", "", "localDate", "changeModel", "model", "initCalendar", "initListener", "initOnDateChange", "initView", "initYear", "start", "current", "end", "isSelect", "", "layoutId", "", "onBackPressed", "onMenuModeChange", "onNotifyMsgEvent", "event", "Lcom/xh/module/taskrewardstu/event/NotifyMsgEvent;", "onNotifyStarEvent", "Lcom/xh/module/taskrewardstu/event/NotifyStarEvent;", "Lcom/xh/module/taskrewardstu/event/StarNumEvent;", "onOpenAiClassRoomEvent", "Lcom/xh/module/taskrewardstu/event/OpenAiClassRoomEvent;", "onResume", "registerLiveData", "setOnTaskRewardPlatformListener", "listener", "showModelSelect", "showYear", "updateStarCount", "count", "", "updateTodayView", "useEventBus", "withTaskListControl", "block", "Lkotlin/Function1;", "Lcom/xh/module/taskrewardstu/modules/main/TaskListController;", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskRewardFragment extends BaseFragment<TaskRewardViewModel> implements IFragmentBack {

    public static final Companion INSTANCE = new Companion(null);
    public static final String EXT_PLATFORM_MAIN = "ext_platform_main";
    private LocalDate currentShowLocalDate;
    private OnTaskRewardPlatformListener onTaskRewardPlatformListener;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private CalendarModel currentCalendarModel = CalendarModel.WEEK;

    private final Lazy fragment = LazyKt.lazy(new Function0<TaskRewardListFragment>() {
        {
            super(0);
        }

        @Override
        public final TaskRewardListFragment invoke() {
            TaskRewardListFragment taskRewardListFragment = new TaskRewardListFragment();
            TaskRewardFragment taskRewardFragment = this.this$0;
            taskRewardListFragment.setOnTaskRewardPlatformListener(taskRewardFragment.onTaskRewardPlatformListener);
            taskRewardListFragment.setArguments(taskRewardFragment.getArguments());
            return taskRewardListFragment;
        }
    });

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/main/TaskRewardFragment$Companion;", "", "()V", "EXT_PLATFORM_MAIN", "", "newInstance", "Lcom/xh/module/taskrewardstu/modules/main/TaskRewardFragment;", "platformMain", "", "listener", "Lcom/xh/module/taskrewardstu/OnTaskRewardPlatformListener;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TaskRewardFragment newInstance(boolean platformMain) {
            return newInstance(platformMain, null);
        }

        public final TaskRewardFragment newInstance(boolean platformMain, OnTaskRewardPlatformListener listener) {
            TaskRewardFragment taskRewardFragment = new TaskRewardFragment();
            taskRewardFragment.setOnTaskRewardPlatformListener(listener);
            taskRewardFragment.setArguments(BundleKt.bundleOf(TuplesKt.to("ext_platform_main", Boolean.valueOf(platformMain))));
            return taskRewardFragment;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CalendarModel.values().length];
            iArr[CalendarModel.WEEK.ordinal()] = 1;
            iArr[CalendarModel.MONTH.ordinal()] = 2;
            iArr[CalendarModel.YEAR.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void changeDate(final LocalDate localDate) {
        this.currentShowLocalDate = localDate;
        updateTodayView();
        withTaskListControl(new Function1<TaskListController, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(TaskListController taskListController) {
                invoke2(taskListController);
                return Unit.INSTANCE;
            }

            public final void invoke2(TaskListController taskListController) {
                Intrinsics.checkNotNullParameter(taskListController, "it");
                taskListController.changeData(localDate);
            }
        });
    }

    private final void changeModel(CalendarModel model) {
        ImageView imageView;
        int i;
        this.currentCalendarModel = model;
        View view = this.mRootView;
        if (view == null || (imageView = (ImageView) view.findViewById(R.id.iv_calendar_model)) == null) {
            return;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[model.ordinal()];
        if (i2 == 1) {
            i = R.mipmap.taskrewardstu_ic_date_week;
        } else if (i2 == 2) {
            i = R.mipmap.taskrewardstu_ic_date_month;
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.mipmap.taskrewardstu_ic_date_year;
        }
        imageView.setImageResource(i);
    }

    private final TaskRewardListFragment getFragment() {
        return (TaskRewardListFragment) this.fragment.getValue();
    }

    private final void initCalendar() {
        MainCalendar mainCalendar;
        getChildFragmentManager().beginTransaction().setReorderingAllowed(true).add(R.id.fl_calendar_content, getFragment()).commitNowAllowingStateLoss();
        View view = this.mRootView;
        if (view != null && (mainCalendar = (MainCalendar) view.findViewById(R.id.calendar)) != null) {
            mainCalendar.setOnDateChangedListener(new Function1<LocalDate, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(LocalDate localDate) {
                    invoke2(localDate);
                    return Unit.INSTANCE;
                }

                public final void invoke2(LocalDate localDate) {
                    Intrinsics.checkNotNullParameter(localDate, "it");
                    this.this$0.changeDate(localDate);
                }
            });
            mainCalendar.setOnStateChangedListener(new Function1<CalendarModel, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(CalendarModel calendarModel) {
                    invoke2(calendarModel);
                    return Unit.INSTANCE;
                }

                public final void invoke2(CalendarModel calendarModel) {
                    Intrinsics.checkNotNullParameter(calendarModel, "it");
                    this.this$0.changeModel(calendarModel);
                }
            });
            mainCalendar.initView(new Function3<LocalDate, LocalDate, LocalDate, Unit>() {
                {
                    super(3);
                }

                @Override
                public Unit invoke(LocalDate localDate, LocalDate localDate2, LocalDate localDate3) throws Resources.NotFoundException {
                    invoke2(localDate, localDate2, localDate3);
                    return Unit.INSTANCE;
                }

                public final void invoke2(LocalDate localDate, LocalDate localDate2, LocalDate localDate3) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(localDate, "start");
                    Intrinsics.checkNotNullParameter(localDate2, "current");
                    Intrinsics.checkNotNullParameter(localDate3, "end");
                    this.this$0.initYear(localDate, localDate2, localDate3);
                }
            });
        }
        initOnDateChange();
    }

    private final void initListener() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        RelativeLayout relativeLayout;
        ImageView imageView;
        ImageView imageView2;
        PlatformMainHelper platformMainHelper = PlatformMainHelper.INSTANCE;
        View view = this.mRootView;
        platformMainHelper.onViewSwitch(view == null ? null : (FontAdjustTextView) view.findViewById(R.id.tv_main_title));
        View view2 = this.mRootView;
        if (view2 != null && (imageView2 = (ImageView) view2.findViewById(R.id.iv_calendar_today)) != null) {
            ViewExtendKt.shakeClickNoMsg(imageView2, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view3) {
                    invoke2(view3);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view3) {
                    MainCalendar mainCalendar;
                    Intrinsics.checkNotNullParameter(view3, "it");
                    View view4 = TaskRewardFragment.this.mRootView;
                    if (view4 == null || (mainCalendar = (MainCalendar) view4.findViewById(R.id.calendar)) == null) {
                        return;
                    }
                    mainCalendar.toToday();
                }
            });
        }
        View view3 = this.mRootView;
        if (view3 != null && (imageView = (ImageView) view3.findViewById(R.id.iv_calendar_model)) != null) {
            ViewExtendKt.shakeClickNoMsg(imageView, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view4) {
                    invoke2(view4);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view4) {
                    Intrinsics.checkNotNullParameter(view4, "it");
                    TaskRewardFragment.this.showModelSelect();
                }
            });
        }
        View view4 = this.mRootView;
        if (view4 != null && (relativeLayout = (RelativeLayout) view4.findViewById(R.id.ll_star)) != null) {
            ViewExtendKt.shakeClickNoMsg(relativeLayout, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view5) {
                    invoke2(view5);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view5) {
                    Intrinsics.checkNotNullParameter(view5, "it");
                    EventBus.getDefault().post(new NotifyStarEvent());
                    TaskRewardComHelper.INSTANCE.openTreasure(TaskRewardFragment.this.getActivity(), TaskRewardFragment.this.getMViewModel());
                }
            });
        }
        View view5 = this.mRootView;
        if (view5 != null && (frameLayout2 = (FrameLayout) view5.findViewById(R.id.flMessage)) != null) {
            ViewExtendKt.shakeClickNoMsg(frameLayout2, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view6) {
                    invoke2(view6);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view6) {
                    Intrinsics.checkNotNullParameter(view6, "it");
                    TaskRewardFragment.this.startActivity(new Intent(TaskRewardFragment.this.getActivity(), (Class<?>) NotificationListActivity.class));
                }
            });
        }
        View view6 = this.mRootView;
        ViewExtendKt.invisible(view6 != null ? view6.findViewById(R.id.unReadView) : null);
        View view7 = this.mRootView;
        if (view7 == null || (frameLayout = (FrameLayout) view7.findViewById(R.id.iv_study_plan)) == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(frameLayout, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view8) {
                invoke2(view8);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view8) {
                Intrinsics.checkNotNullParameter(view8, "it");
                Context context = TaskRewardFragment.this.getContext();
                if (context == null) {
                    return;
                }
                RouterManager.INSTANCE.openMyStudyPlan(context);
            }
        });
    }

    private final void initOnDateChange() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        DateChangeHelper dateChangeHelper = DateChangeHelper.INSTANCE;
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "lifecycle");
        DateChangeHelper.onDateChange$default(dateChangeHelper, context, lifecycle, null, new Function2<LocalDate, LocalDate, Unit>() {
            {
                super(2);
            }

            @Override
            public Unit invoke(LocalDate localDate, LocalDate localDate2) {
                invoke2(localDate, localDate2);
                return Unit.INSTANCE;
            }

            public final void invoke2(LocalDate localDate, LocalDate localDate2) {
                MainCalendar mainCalendar;
                MainCalendar mainCalendar2;
                Intrinsics.checkNotNullParameter(localDate, "$noName_0");
                Intrinsics.checkNotNullParameter(localDate2, "newDate");
                View view = this.this$0.mRootView;
                if (view != null && (mainCalendar2 = (MainCalendar) view.findViewById(R.id.calendar)) != null) {
                    mainCalendar2.notifyCalendar();
                }
                View view2 = this.this$0.mRootView;
                if (view2 == null || (mainCalendar = (MainCalendar) view2.findViewById(R.id.calendar)) == null) {
                    return;
                }
                mainCalendar.jumpDate(localDate2);
            }
        }, 4, null);
    }

    private final void initYear(LocalDate start, LocalDate current, LocalDate end) throws Resources.NotFoundException {
        MainYearView mainYearView = (MainYearView) this.mRootView.findViewById(R.id.mainYearView);
        if (mainYearView == null) {
            return;
        }
        mainYearView.init(start, end, new MainYearView.CallBack() {
            @Override
            public void onClickMonth(MonthDate monthDate) {
                Intrinsics.checkNotNullParameter(monthDate, "monthDate");
                this.this$0.onMenuModeChange(CalendarModel.MONTH);
                MainCalendar mainCalendar = (MainCalendar) this.this$0.mRootView.findViewById(R.id.calendar);
                if (mainCalendar == null) {
                    return;
                }
                mainCalendar.jumpDate(monthDate.getMonth());
            }
        });
        mainYearView.jumpTo(current);
    }

    private final boolean isSelect(CalendarModel model) {
        return model == this.currentCalendarModel;
    }

    private final void onMenuModeChange(CalendarModel model) {
        MainCalendar mainCalendar;
        MainCalendar mainCalendar2;
        changeModel(model);
        int i = WhenMappings.$EnumSwitchMapping$0[model.ordinal()];
        if (i == 1) {
            ViewExtendKt.visible((FrameLayout) this.mRootView.findViewById(R.id.fl_calendar_content));
            ViewExtendKt.visible((WeekBarMainView) this.mRootView.findViewById(R.id.weekBarView));
            ViewExtendKt.visible((MainCalendar) this.mRootView.findViewById(R.id.calendar));
            ViewExtendKt.gone((MainYearView) this.mRootView.findViewById(R.id.mainYearView));
            View view = this.mRootView;
            if (view != null && (mainCalendar = (MainCalendar) view.findViewById(R.id.calendar)) != null) {
                mainCalendar.toWeek();
            }
            updateTodayView();
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            ViewExtendKt.gone((WeekBarMainView) this.mRootView.findViewById(R.id.weekBarView));
            ViewExtendKt.gone((MainCalendar) this.mRootView.findViewById(R.id.calendar));
            ViewExtendKt.gone((FrameLayout) this.mRootView.findViewById(R.id.fl_calendar_content));
            ViewExtendKt.visible((MainYearView) this.mRootView.findViewById(R.id.mainYearView));
            ViewExtendKt.gone((ImageView) this.mRootView.findViewById(R.id.iv_calendar_today));
            showYear();
            return;
        }
        ViewExtendKt.visible((WeekBarMainView) this.mRootView.findViewById(R.id.weekBarView));
        ViewExtendKt.visible((MainCalendar) this.mRootView.findViewById(R.id.calendar));
        ViewExtendKt.visible((FrameLayout) this.mRootView.findViewById(R.id.fl_calendar_content));
        ViewExtendKt.gone((MainYearView) this.mRootView.findViewById(R.id.mainYearView));
        View view2 = this.mRootView;
        if (view2 != null && (mainCalendar2 = (MainCalendar) view2.findViewById(R.id.calendar)) != null) {
            mainCalendar2.toMonth();
        }
        updateTodayView();
    }

    private static final void m86registerLiveData$lambda1(TaskRewardFragment taskRewardFragment, String str) {
        Intrinsics.checkNotNullParameter(taskRewardFragment, "this$0");
        Intrinsics.checkNotNullExpressionValue(str, "it");
        taskRewardFragment.updateStarCount(str);
    }

    private static final void m87registerLiveData$lambda2(TaskRewardFragment taskRewardFragment, Integer num) {
        Intrinsics.checkNotNullParameter(taskRewardFragment, "this$0");
        View view = taskRewardFragment.mRootView;
        View viewFindViewById = view == null ? null : view.findViewById(R.id.unReadView);
        Intrinsics.checkNotNullExpressionValue(num, "it");
        ViewExtendKt.show(viewFindViewById, num.intValue() > 0);
    }

    private final void setOnTaskRewardPlatformListener(OnTaskRewardPlatformListener listener) {
        this.onTaskRewardPlatformListener = listener;
        TaskRewardAppJumpManager.INSTANCE.get().bindPlatformListener(listener);
    }

    private final void showModelSelect() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        View view = this.mRootView;
        ImageView imageView = view == null ? null : (ImageView) view.findViewById(R.id.iv_calendar_model);
        if (imageView == null) {
            return;
        }
        MenuPopupWindow<MenuPopupWindow.MenuItemSimple> menuPopupWindowOf = MenuPopupWindow.INSTANCE.of(context, CollectionsKt.arrayListOf(new MenuPopupWindow.MenuItemSimple("周历", isSelect(CalendarModel.WEEK), new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                this.this$0.onMenuModeChange(CalendarModel.WEEK);
            }
        }), new MenuPopupWindow.MenuItemSimple("月历", isSelect(CalendarModel.MONTH), new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                this.this$0.onMenuModeChange(CalendarModel.MONTH);
            }
        }), new MenuPopupWindow.MenuItemSimple("年历", isSelect(CalendarModel.YEAR), new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                this.this$0.onMenuModeChange(CalendarModel.YEAR);
            }
        })));
        menuPopupWindowOf.setWidth(CommonExtendKt.dp2px(Float.valueOf(128.0f)));
        menuPopupWindowOf.createPopup();
        menuPopupWindowOf.showAtAnchorView(imageView, 2, 3, 0, CommonExtendKt.dp2px(Float.valueOf(15.0f)));
    }

    private final void showYear() {
        changeModel(CalendarModel.YEAR);
        MainYearView mainYearView = (MainYearView) this.mRootView.findViewById(R.id.mainYearView);
        if (mainYearView == null) {
            return;
        }
        LocalDate localDateNow = this.currentShowLocalDate;
        if (localDateNow == null) {
            localDateNow = LocalDate.now();
        }
        Intrinsics.checkNotNullExpressionValue(localDateNow, "currentShowLocalDate ?: LocalDate.now()");
        mainYearView.jumpTo(localDateNow);
    }

    private final void updateStarCount(String count) {
        View view = this.mRootView;
        FontAdjustTextView fontAdjustTextView = view == null ? null : (FontAdjustTextView) view.findViewById(R.id.tv_star_count);
        if (fontAdjustTextView == null) {
            return;
        }
        fontAdjustTextView.setText(count);
    }

    private final void updateTodayView() {
        ImageView imageView;
        LocalDate localDate = this.currentShowLocalDate;
        boolean zIsEqual = localDate == null ? false : localDate.isEqual(LocalDate.now());
        View view = this.mRootView;
        if (view == null || (imageView = (ImageView) view.findViewById(R.id.iv_calendar_today)) == null) {
            return;
        }
        ViewExtendKt.show(imageView, !zIsEqual);
    }

    private final void withTaskListControl(Function1<? super TaskListController, Unit> block) {
        block.invoke(getFragment());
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

    @Override
    protected void initView() {
        initCalendar();
        initListener();
    }

    @Override
    protected int layoutId() {
        return R.layout.taskrewardstu_fragment_task_reward;
    }

    @Override
    public boolean onBackPressed() {
        ActivityResultCaller activityResultCallerFindFragmentById = getChildFragmentManager().findFragmentById(R.id.taskrewardstu_fragment_calendar);
        return (activityResultCallerFindFragmentById instanceof IFragmentBack) && ((IFragmentBack) activityResultCallerFindFragmentById).onBackPressed();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNotifyMsgEvent(NotifyMsgEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((TaskRewardViewModel) getMViewModel()).m88getUnReadCount();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNotifyStarEvent(NotifyStarEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((TaskRewardViewModel) getMViewModel()).getUserStar();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNotifyStarEvent(StarNumEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        View view = this.mRootView;
        FontAdjustTextView fontAdjustTextView = view == null ? null : (FontAdjustTextView) view.findViewById(R.id.tv_star_count);
        if (fontAdjustTextView == null) {
            return;
        }
        fontAdjustTextView.setText(String.valueOf(event.getStar()));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onOpenAiClassRoomEvent(OpenAiClassRoomEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Context context = getContext();
        if (context == null) {
            return;
        }
        QualityTaskHelper.INSTANCE.openAiClassroom(context, event.getClassId(), this.onTaskRewardPlatformListener);
    }

    @Override
    public void onResume() {
        super.onResume();
        ((TaskRewardViewModel) getMViewModel()).getUserStar();
        ((TaskRewardViewModel) getMViewModel()).m88getUnReadCount();
    }

    @Override
    public void registerLiveData() {
        super.registerLiveData();
        TaskRewardFragment taskRewardFragment = this;
        ((TaskRewardViewModel) getMViewModel()).getTestState().observe(taskRewardFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ToastExtendKt.toast$default((String) obj, false, 1, (Object) null);
            }
        });
        ((TaskRewardViewModel) getMViewModel()).getUserStarNum().observe(taskRewardFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                TaskRewardFragment.m86registerLiveData$lambda1(this.f$0, (String) obj);
            }
        });
        ((TaskRewardViewModel) getMViewModel()).getUnReadCount().observe(taskRewardFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                TaskRewardFragment.m87registerLiveData$lambda2(this.f$0, (Integer) obj);
            }
        });
    }

    @Override
    public boolean useEventBus() {
        return true;
    }
}
