package com.xh.module.taskrewardstu.modules.taskwards;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.DragEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.oneday.text.PowerTextCore;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.xh.module.taskrewardstu.OnTaskRewardPlatformListener;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseFragment;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.event.RefreshDailyTaskListEvent;
import com.xh.module.taskrewardstu.event.RefreshTaskListEvent;
import com.xh.module.taskrewardstu.event.TaskRewardHomeGuideEvent;
import com.xh.module.taskrewardstu.ext.SmartRefreshLayoutExtKt;
import com.xh.module.taskrewardstu.ext.TextViewExtKt;
import com.xh.module.taskrewardstu.guide.CommonHomeGuideView;
import com.xh.module.taskrewardstu.helper.AcademicGuidanceHelper;
import com.xh.module.taskrewardstu.helper.CalendarHelper;
import com.xh.module.taskrewardstu.helper.SmartRefreshLayoutHelper;
import com.xh.module.taskrewardstu.helper.TranscriptsHelper;
import com.xh.module.taskrewardstu.http.response.DailyTaskDto;
import com.xh.module.taskrewardstu.http.response.MessageDto;
import com.xh.module.taskrewardstu.mmkv.MMKVHelper;
import com.xh.module.taskrewardstu.modules.IAdapterClick;
import com.xh.module.taskrewardstu.modules.IFragmentBack;
import com.xh.module.taskrewardstu.modules.RouterManager;
import com.xh.module.taskrewardstu.modules.focus.FocusActivity;
import com.xh.module.taskrewardstu.modules.main.TaskListController;
import com.xh.module.taskrewardstu.modules.message.MessageInputDialogFragment;
import com.xh.module.taskrewardstu.modules.message.MessageListDialogFragment;
import com.xh.module.taskrewardstu.modules.message.TaskMessageDialogFragment;
import com.xh.module.taskrewardstu.modules.message.model.MessageListResp;
import com.xh.module.taskrewardstu.modules.message.view.DayChosenView;
import com.xh.module.taskrewardstu.modules.message.view.HeadView;
import com.xh.module.taskrewardstu.modules.message.view.HomeMessageView;
import com.xh.module.taskrewardstu.modules.message.view.InputFrameLayout;
import com.xh.module.taskrewardstu.modules.operate.dialog.AddTaskDialogFragment;
import com.xh.module.taskrewardstu.modules.operate.dialog.ChooseRangDialog;
import com.xh.module.taskrewardstu.modules.operate.dialog.ChooseRangeType;
import com.xh.module.taskrewardstu.modules.plan.helper.StudyPlanDownHelper;
import com.xh.module.taskrewardstu.modules.quality.QualityTaskTypeEnum;
import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskHelper;
import com.xh.module.taskrewardstu.modules.stopwatch.StopwatchActivity;
import com.xh.module.taskrewardstu.modules.taskwards.Dialogs;
import com.xh.module.taskrewardstu.modules.taskwards.dialog.TaskCopyDetailedDialog;
import com.xh.module.taskrewardstu.modules.taskwards.dialog.TaskRewardDonePromptDialog;
import com.xh.module.taskrewardstu.modules.webview.DailyRecommendRes;
import com.xh.module.taskrewardstu.utils.CenterAlignImageSpan;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.module.taskrewardstu.widget.BottomView;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.module.taskrewardstu.widget.PressEffectImageView;
import com.xh.module.taskrewardstu.widget.ScaleView;
import com.xh.response.ext.LocalDateExtKt;
import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.extension.DateExtendKt;
import com.xh.response.libcommon.extension.SmartRefreshLayoutExtendKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.utils.EventBusUtil;
import com.xh.view.ToastUtil;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 \u0088\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u00042\u00020\u0006:\u0002\u0088\u0001B\u0005¢\u0006\u0002\u0010\u0007J\b\u0010<\u001a\u00020=H\u0002J\b\u0010>\u001a\u00020=H\u0002J\b\u0010?\u001a\u00020=H\u0002J\b\u0010\f\u001a\u00020=H\u0002J\b\u0010@\u001a\u00020\rH\u0002J\u0010\u0010A\u001a\u00020=2\u0006\u0010B\u001a\u00020CH\u0016J\u0010\u0010D\u001a\u00020=2\u0006\u0010B\u001a\u00020CH\u0016J\b\u0010E\u001a\u00020=H\u0002J(\u0010F\u001a\u00020=2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u00052\u0006\u0010J\u001a\u00020\t2\u0006\u0010K\u001a\u00020\u0010H\u0016J\b\u0010L\u001a\u00020CH\u0002J\u0018\u0010M\u001a\u00020=2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010J\u001a\u00020\tH\u0016J\u0010\u0010N\u001a\u00020=2\u0006\u0010$\u001a\u00020\u0005H\u0016J\u0010\u0010O\u001a\u00020\r2\u0006\u0010P\u001a\u00020QH\u0002J!\u0010R\u001a\u0004\u0018\u0001HS\"\b\b\u0000\u0010S*\u00020\u00102\u0006\u0010T\u001a\u00020\tH\u0002¢\u0006\u0002\u0010UJ\u001c\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00050W2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00050WH\u0002J\u0010\u0010Y\u001a\u00020Z2\u0006\u0010I\u001a\u00020[H\u0002J\b\u0010\\\u001a\u00020CH\u0002J\u0010\u0010]\u001a\u00020=2\u0006\u0010$\u001a\u00020\u0005H\u0016J\u0010\u0010^\u001a\u00020=2\u0006\u0010$\u001a\u00020\u0005H\u0016J\b\u0010_\u001a\u00020=H\u0002J\u0006\u0010`\u001a\u00020=J\b\u0010a\u001a\u00020=H\u0014J\b\u0010b\u001a\u00020\tH\u0014J(\u0010c\u001a\u00020=2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u0005H\u0016J\"\u0010d\u001a\u00020=2\u0006\u0010e\u001a\u00020\t2\u0006\u0010f\u001a\u00020\t2\b\u0010I\u001a\u0004\u0018\u00010gH\u0016J\b\u0010h\u001a\u00020\rH\u0016J\b\u0010i\u001a\u00020=H\u0002J\u0012\u0010j\u001a\u00020=2\b\u0010k\u001a\u0004\u0018\u00010lH\u0016J\b\u0010m\u001a\u00020=H\u0002J\u0010\u0010n\u001a\u00020=2\u0006\u0010o\u001a\u00020\rH\u0016J\b\u0010p\u001a\u00020=H\u0016J\u0010\u0010q\u001a\u00020=2\u0006\u0010r\u001a\u00020sH\u0007J\b\u0010t\u001a\u00020=H\u0016J\u0010\u0010u\u001a\u00020=2\u0006\u0010I\u001a\u00020\u0005H\u0016J\u0018\u0010v\u001a\u00020=2\u0006\u0010w\u001a\u00020x2\u0006\u0010I\u001a\u00020\u0005H\u0016J\u0018\u0010y\u001a\u00020=2\u0006\u0010w\u001a\u00020x2\u0006\u0010I\u001a\u00020\u0005H\u0016J\b\u0010z\u001a\u00020=H\u0016J\b\u0010{\u001a\u00020=H\u0002J\u001c\u0010|\u001a\u00020=2\b\b\u0002\u00107\u001a\u0002082\b\b\u0002\u0010}\u001a\u00020\rH\u0002J\b\u0010~\u001a\u00020=H\u0002J\u0011\u0010\u007f\u001a\u00020=2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010/J\u0011\u0010\u0081\u0001\u001a\u00020=2\u0006\u0010I\u001a\u00020\u0005H\u0016J\t\u0010\u0082\u0001\u001a\u00020=H\u0002J\u0019\u0010\u0083\u0001\u001a\u00020=2\u000e\b\u0002\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00050WH\u0002J\u0011\u0010\u0084\u0001\u001a\u00020=2\u0006\u0010B\u001a\u00020CH\u0002J\u0014\u0010\u0085\u0001\u001a\u00020=2\t\b\u0002\u0010\u0086\u0001\u001a\u000208H\u0003J\t\u0010\u0087\u0001\u001a\u00020\rH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010 \u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u0010\u0010$\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010'\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b)\u0010*R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u00100\u001a\u0004\u0018\u0001018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010#\u001a\u0004\b2\u00103R\u000e\u00105\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0089\u0001"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/TaskRewardListFragment;", "Lcom/xh/module/taskrewardstu/base/BaseFragment;", "Lcom/xh/module/taskrewardstu/modules/taskwards/TaskRewardListViewModel;", "Lcom/xh/module/taskrewardstu/modules/main/TaskListController;", "Lcom/xh/module/taskrewardstu/modules/IAdapterClick;", "Lcom/xh/module/taskrewardstu/http/response/DailyTaskDto;", "Lcom/xh/module/taskrewardstu/modules/IFragmentBack;", "()V", "bottomHeight", "", "bv_bottom", "Lcom/xh/module/taskrewardstu/widget/BottomView;", "canCheckShowGuide", "", "canShowGuide", "copy", "Landroid/view/View;", "dayChosenView", "Lcom/xh/module/taskrewardstu/modules/message/view/DayChosenView;", "diffX", "", "diffY", "dragimg", "Lcom/xh/module/taskrewardstu/widget/ScaleView;", "fl_bottom_handle", "Landroid/widget/FrameLayout;", "focusDialog", "Lcom/xh/module/taskrewardstu/modules/taskwards/FocusDialog;", "guideView", "Lcom/xh/module/taskrewardstu/guide/CommonHomeGuideView;", "headView", "Lcom/xh/module/taskrewardstu/modules/message/view/HeadView;", "isFromPlatform", "()Z", "isFromPlatform$delegate", "Lkotlin/Lazy;", "item", "ivAdd", "Lcom/xh/module/taskrewardstu/widget/PressEffectImageView;", "listAdapter", "Lcom/xh/module/taskrewardstu/modules/taskwards/TaskRewardListAdapter;", "getListAdapter", "()Lcom/xh/module/taskrewardstu/modules/taskwards/TaskRewardListAdapter;", "listAdapter$delegate", "messageView", "Lcom/xh/module/taskrewardstu/modules/message/view/HomeMessageView;", "onTaskRewardPlatformListener", "Lcom/xh/module/taskrewardstu/OnTaskRewardPlatformListener;", "rlXyzd", "Landroid/widget/RelativeLayout;", "getRlXyzd", "()Landroid/widget/RelativeLayout;", "rlXyzd$delegate", "shadow", "shadowPadding", "time", "", "tv_clock", "Lcom/xh/module/taskrewardstu/widget/FontAdjustTextView;", "tv_focus", "bindDayChosenView", "", "bindHeadView", "bindHeaderView", "canCopy", "changeData", "localDate", "Lorg/joda/time/LocalDate;", "changeDay", "checkShowGuide", "click", "action", "", "data", "position", "view", "currentLocalTime", "deleteTask", "editQualityTask", "filterRefresh", "it", "Lcom/xh/module/taskrewardstu/event/RefreshTaskListEvent;", "findParentViewById", "T", "id", "(I)Landroid/view/View;", "getCanCopyList", "", "list", "getCharSequence", "", "Lcom/xh/module/taskrewardstu/modules/taskwards/DailyEvaluationBean;", "getCurDate", "goReadPlanDetail", "goTaskDetail", "hideGuide", "initListener", "initView", "layoutId", "locationDetail", "onActivityResult", "requestCode", "resultCode", "Landroid/content/Intent;", "onBackPressed", "onCopyTasks", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onEvent", "onHiddenChanged", "hidden", "onPause", "onRefreshDailyTaskEvent", "event", "Lcom/xh/module/taskrewardstu/event/RefreshDailyTaskListEvent;", "onResume", "openAiClassroom", "openQualityApp", "typeEnum", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "openQualityTranscripts", "registerLiveData", "reload", "reloadDailyRecommend", "updateOld", "reloadRewardList", "setOnTaskRewardPlatformListener", "listener", "sharePlan", "showGuide", "updateCopyView", "updateHandle", "updateOldDayChoose", "count", "useEventBus", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskRewardListFragment extends BaseFragment<TaskRewardListViewModel> implements TaskListController, IAdapterClick<DailyTaskDto>, IFragmentBack {
    public static final String TO_GUIDE = "TO_GUIDE";
    public static final int TO_OPERATE = 0;
    public static final int TO_USERTASK = 1;
    private int bottomHeight;
    private BottomView bv_bottom;
    private boolean canCheckShowGuide;
    private boolean canShowGuide;
    private View copy;
    private DayChosenView dayChosenView;
    private float diffX;
    private float diffY;
    private ScaleView dragimg;
    private FrameLayout fl_bottom_handle;
    private FocusDialog focusDialog;
    private CommonHomeGuideView guideView;
    private HeadView headView;
    private DailyTaskDto item;
    private PressEffectImageView ivAdd;
    private HomeMessageView messageView;
    private OnTaskRewardPlatformListener onTaskRewardPlatformListener;
    private float shadow;
    private float shadowPadding;
    private long time;
    private FontAdjustTextView tv_clock;
    private FontAdjustTextView tv_focus;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy isFromPlatform = LazyKt.lazy(new Function0<Boolean>() {
        {
            super(0);
        }

        @Override
        public final Boolean invoke() {
            Bundle arguments = TaskRewardListFragment.this.getArguments();
            return Boolean.valueOf(arguments == null ? false : arguments.getBoolean("ext_platform_main"));
        }
    });

    private final Lazy listAdapter = LazyKt.lazy(new Function0<TaskRewardListAdapter>() {
        @Override
        public final TaskRewardListAdapter invoke() {
            return new TaskRewardListAdapter();
        }
    });

    private final Lazy rlXyzd = LazyKt.lazy(new Function0<RelativeLayout>() {
        {
            super(0);
        }

        @Override
        public final RelativeLayout invoke() {
            View view = this.this$0.mRootView;
            if (view == null) {
                return null;
            }
            return (RelativeLayout) view.findViewById(R.id.rlXyzd);
        }
    });

    private final void bindDayChosenView() {
        Object objM1512constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            objM1512constructorimpl = Result.m1512constructorimpl(new DayChosenView(contextRequireContext, new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    RouterManager routerManager = RouterManager.INSTANCE;
                    Context contextRequireContext2 = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext()");
                    routerManager.openDailyCommend(contextRequireContext2);
                }
            }));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = null;
        }
        DayChosenView dayChosenView = (DayChosenView) objM1512constructorimpl;
        this.dayChosenView = dayChosenView;
        if (dayChosenView == null) {
            return;
        }
        BaseQuickAdapter.addHeaderView$default(getListAdapter(), dayChosenView, 0, 0, 6, null);
    }

    private final void bindHeadView() {
        Object objM1512constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            objM1512constructorimpl = Result.m1512constructorimpl(new HeadView(contextRequireContext));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = null;
        }
        HeadView headView = (HeadView) objM1512constructorimpl;
        this.headView = headView;
        if (headView == null) {
            return;
        }
        BaseQuickAdapter.addHeaderView$default(getListAdapter(), headView, 0, 0, 6, null);
    }

    private final void bindHeaderView() {
        Object objM1512constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            objM1512constructorimpl = Result.m1512constructorimpl(new HomeMessageView(contextRequireContext));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = null;
        }
        HomeMessageView homeMessageView = (HomeMessageView) objM1512constructorimpl;
        this.messageView = homeMessageView;
        if (homeMessageView == null) {
            return;
        }
        homeMessageView.setMCallBack(new HomeMessageView.CallBack() {
            @Override
            public void onDetail(MessageListResp data, LocalDate curTime) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(curTime, "curTime");
                MessageListDialogFragment.Companion companion3 = MessageListDialogFragment.INSTANCE;
                LibBaseViewModel mViewModel = this.this$0.getMViewModel();
                List<MessageDto> messageDtoList = data.getMessageDtoList();
                final TaskRewardListFragment taskRewardListFragment = this.this$0;
                MessageListDialogFragment messageListDialogFragmentNewInstance = companion3.newInstance(mViewModel, curTime, messageDtoList, new Function1<String, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(String str) {
                        invoke2(str);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(String str) {
                        Intrinsics.checkNotNullParameter(str, "it");
                        ((TaskRewardListViewModel) taskRewardListFragment.getMViewModel()).getMsgList(taskRewardListFragment.time);
                    }
                });
                FragmentManager childFragmentManager = this.this$0.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
                messageListDialogFragmentNewInstance.show(childFragmentManager);
            }
        });
        BaseQuickAdapter.addHeaderView$default(getListAdapter(), homeMessageView, 0, 0, 6, null);
    }

    private final void canCheckShowGuide() {
        View view;
        SmartRefreshLayout smartRefreshLayout;
        this.canCheckShowGuide = true;
        if (!isVisible() || (view = this.mRootView) == null || (smartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refresh_layout)) == null) {
            return;
        }
        smartRefreshLayout.post(new Runnable() {
            @Override
            public final void run() {
                TaskRewardListFragment.m160canCheckShowGuide$lambda9(this.f$0);
            }
        });
    }

    private static final void m160canCheckShowGuide$lambda9(TaskRewardListFragment taskRewardListFragment) {
        Intrinsics.checkNotNullParameter(taskRewardListFragment, "this$0");
        taskRewardListFragment.checkShowGuide();
    }

    private final boolean canCopy() {
        return false;
    }

    private final void checkShowGuide() {
        if (this.canCheckShowGuide && this.canShowGuide) {
            if (!MMKVHelper.getBoolean$default("TO_GUIDE", true, null, 4, null)) {
                EventBusUtil.send(new TaskRewardHomeGuideEvent(false));
            } else {
                MMKVHelper.put$default("TO_GUIDE", false, null, 4, null);
                showGuide();
            }
        }
    }

    private final LocalDate currentLocalTime() {
        long j = this.time;
        if (j != 0) {
            return new LocalDate(j);
        }
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now()");
        return localDateNow;
    }

    private final boolean filterRefresh(RefreshTaskListEvent it) {
        Object objM1512constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            LocalDate localDate = null;
            LocalDate localDate2 = it.getRefreshStartTime() == null ? null : new LocalDate(it.getRefreshStartTime().longValue());
            if (it.getRefreshEndTime() != null) {
                localDate = new LocalDate(it.getRefreshEndTime().longValue());
            }
            objM1512constructorimpl = Result.m1512constructorimpl(Boolean.valueOf(localDate2 == null ? true : localDate == null ? localDate2.isEqual(getCurDate()) : CalendarHelper.isBetweenDateRanges(localDate2, localDate, getCurDate())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = false;
        }
        return ((Boolean) objM1512constructorimpl).booleanValue();
    }

    private final <T extends View> T findParentViewById(int id) {
        View view;
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null || (view = parentFragment.getView()) == null) {
            return null;
        }
        return (T) view.findViewById(id);
    }

    private final List<DailyTaskDto> getCanCopyList(List<DailyTaskDto> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            DailyTaskDto dailyTaskDto = (DailyTaskDto) obj;
            if (dailyTaskDto.isComTask() || dailyTaskDto.isQualityTask()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final CharSequence getCharSequence(DailyEvaluationBean data) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "当天完成任务事项");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) String.valueOf(data.getDoneNumber()));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#3091F2")), length, spannableStringBuilder.length(), 17);
        spannableStringBuilder.append((CharSequence) "个，获得");
        int length2 = spannableStringBuilder.length();
        CenterAlignImageSpan centerAlignImageSpan = new CenterAlignImageSpan(getActivity(), R.mipmap.taskrewardstu_ic_star_parents_middle_20);
        spannableStringBuilder.append((CharSequence) "￼");
        spannableStringBuilder.setSpan(centerAlignImageSpan, length2, spannableStringBuilder.length(), 33);
        int length3 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) Intrinsics.stringPlus("x", Integer.valueOf(data.getStar())));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#3091F2")), length3, spannableStringBuilder.length(), 17);
        spannableStringBuilder.append((CharSequence) "。");
        return spannableStringBuilder;
    }

    private final LocalDate getCurDate() {
        return new LocalDate(this.time);
    }

    private final TaskRewardListAdapter getListAdapter() {
        return (TaskRewardListAdapter) this.listAdapter.getValue();
    }

    private final RelativeLayout getRlXyzd() {
        return (RelativeLayout) this.rlXyzd.getValue();
    }

    private final void hideGuide() {
        CommonHomeGuideView commonHomeGuideView = this.guideView;
        if (commonHomeGuideView != null && commonHomeGuideView.canBack()) {
            commonHomeGuideView.dismiss();
        }
    }

    private static final boolean m161initListener$lambda10(TaskRewardListFragment taskRewardListFragment, View view, DragEvent dragEvent) {
        InputFrameLayout inputFrameLayout;
        Intrinsics.checkNotNullParameter(taskRewardListFragment, "this$0");
        if (taskRewardListFragment.time != TimeUtils.INSTANCE.getStartOfToday()) {
            return true;
        }
        int action = dragEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                float y = dragEvent.getY();
                View view2 = taskRewardListFragment.copy;
                if (view2 != null) {
                    Intrinsics.checkNotNull(view2);
                    view2.getLocationOnScreen(new int[2]);
                    float y2 = dragEvent.getY();
                    ScaleView scaleView = taskRewardListFragment.dragimg;
                    if (scaleView != null) {
                        scaleView.setX(taskRewardListFragment.getResources().getDimension(R.dimen.dp_24));
                    }
                    ScaleView scaleView2 = taskRewardListFragment.dragimg;
                    if (scaleView2 != null) {
                        Intrinsics.checkNotNull(taskRewardListFragment.copy);
                        scaleView2.setY((y2 - (r4.getHeight() * 0.5f)) - taskRewardListFragment.shadowPadding);
                    }
                    BottomView bottomView = taskRewardListFragment.bv_bottom;
                    float y3 = (bottomView == null ? 0.0f : bottomView.getY()) - y2;
                    Intrinsics.checkNotNull(taskRewardListFragment.copy);
                    float height = (y3 - (r9.getHeight() * 0.475f)) + taskRewardListFragment.shadow;
                    ScaleView scaleView3 = taskRewardListFragment.dragimg;
                    if (scaleView3 != null && scaleView3.getVisibility() == 0) {
                        ScaleView scaleView4 = taskRewardListFragment.dragimg;
                        if (scaleView4 != null) {
                            scaleView4.move(height);
                        }
                    } else {
                        ViewExtendKt.visible(taskRewardListFragment.dragimg);
                        ScaleView scaleView5 = taskRewardListFragment.dragimg;
                        if (scaleView5 != null) {
                            scaleView5.setDistance(height);
                        }
                    }
                }
                BottomView bottomView2 = taskRewardListFragment.bv_bottom;
                if (bottomView2 != null) {
                    Intrinsics.checkNotNull(taskRewardListFragment.copy);
                    float height2 = (y + (r1.getHeight() * 0.475f)) - taskRewardListFragment.shadow;
                    BottomView bottomView3 = taskRewardListFragment.bv_bottom;
                    bottomView2.setSelected(height2 > (bottomView3 != null ? bottomView3.getY() : 0.0f));
                }
            } else if (action == 4) {
                BottomView bottomView4 = taskRewardListFragment.bv_bottom;
                if (bottomView4 != null && bottomView4.isSelected()) {
                    z = true;
                }
                if (z) {
                    ViewExtendKt.invisible(taskRewardListFragment.bv_bottom);
                    ViewExtendKt.gone(taskRewardListFragment.dragimg);
                    FocusDialog focusDialog = taskRewardListFragment.focusDialog;
                    FocusDialog focusDialog2 = null;
                    if (focusDialog == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("focusDialog");
                        focusDialog = null;
                    }
                    focusDialog.show();
                    FocusDialog focusDialog3 = taskRewardListFragment.focusDialog;
                    if (focusDialog3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("focusDialog");
                    } else {
                        focusDialog2 = focusDialog3;
                    }
                    DailyTaskDto dailyTaskDto = taskRewardListFragment.item;
                    Intrinsics.checkNotNull(dailyTaskDto);
                    String name = dailyTaskDto.getName();
                    if (name == null) {
                        name = "";
                    }
                    DailyTaskDto dailyTaskDto2 = taskRewardListFragment.item;
                    Intrinsics.checkNotNull(dailyTaskDto2);
                    long continueTime = dailyTaskDto2.getContinueTime();
                    DailyTaskDto dailyTaskDto3 = taskRewardListFragment.item;
                    Intrinsics.checkNotNull(dailyTaskDto3);
                    focusDialog2.setParams(name, continueTime, dailyTaskDto3.getId());
                } else {
                    int[] iArr = new int[2];
                    View view3 = taskRewardListFragment.mRootView;
                    if (view3 != null && (inputFrameLayout = (InputFrameLayout) view3.findViewById(R.id.inputFrameLayout)) != null) {
                        inputFrameLayout.getLocationOnScreen(iArr);
                    }
                    BottomView bottomView5 = taskRewardListFragment.bv_bottom;
                    if (bottomView5 != null) {
                        bottomView5.animToDismiss(-taskRewardListFragment.bottomHeight);
                    }
                    View view4 = taskRewardListFragment.copy;
                    if (view4 != null) {
                        int[] iArr2 = new int[2];
                        Intrinsics.checkNotNull(view4);
                        view4.getLocationOnScreen(iArr2);
                        ScaleView scaleView6 = taskRewardListFragment.dragimg;
                        if (scaleView6 != null) {
                            float f = iArr2[1];
                            float y4 = scaleView6 == null ? 0.0f : scaleView6.getY();
                            Intrinsics.checkNotNull(taskRewardListFragment.copy);
                            scaleView6.reduction(0.0f, 0.0f, 0.0f, (f - y4) - (r7.getHeight() * 0.35f));
                        }
                    }
                }
            }
        } else {
            ViewExtendKt.visible(taskRewardListFragment.bv_bottom);
            View view5 = taskRewardListFragment.copy;
            if (view5 != null) {
                Intrinsics.checkNotNull(view5);
                int width = view5.getWidth();
                View view6 = taskRewardListFragment.copy;
                Intrinsics.checkNotNull(view6);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, view6.getHeight(), Bitmap.Config.ARGB_8888);
                View view7 = taskRewardListFragment.copy;
                Intrinsics.checkNotNull(view7);
                view7.draw(new Canvas(bitmapCreateBitmap));
                ScaleView scaleView7 = taskRewardListFragment.dragimg;
                if (scaleView7 != null) {
                    scaleView7.setImageBitmap(bitmapCreateBitmap);
                }
            }
        }
        return true;
    }

    private static final void m162initView$lambda0(TaskRewardListFragment taskRewardListFragment, Boolean bool) {
        Intrinsics.checkNotNullParameter(taskRewardListFragment, "this$0");
        RelativeLayout rlXyzd = taskRewardListFragment.getRlXyzd();
        if (rlXyzd == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(bool, "it");
        ViewExtendKt.show(rlXyzd, bool.booleanValue());
    }

    private static final void m163initView$lambda1(TaskRewardListFragment taskRewardListFragment, RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(taskRewardListFragment, "this$0");
        Intrinsics.checkNotNullParameter(refreshLayout, "it");
        taskRewardListFragment.reload();
    }

    private final boolean isFromPlatform() {
        return ((Boolean) this.isFromPlatform.getValue()).booleanValue();
    }

    private final void onCopyTasks() {
        final List<DailyTaskDto> canCopyList = getCanCopyList(getListAdapter().getDailyTaskDtoList());
        if (canCopyList.isEmpty()) {
            Context context = getContext();
            if (context == null) {
                return;
            }
            ToastUtil.showLong(context, "暂无任务复制");
            return;
        }
        if (getContext() == null) {
            return;
        }
        TaskCopyDetailedDialog taskCopyDetailedDialog = new TaskCopyDetailedDialog();
        taskCopyDetailedDialog.setCurDate(new LocalDate(new Date(this.time)));
        taskCopyDetailedDialog.setCallBack(new Function1<TaskCopyDetailedDialog.Result, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(TaskCopyDetailedDialog.Result result) {
                invoke2(result);
                return Unit.INSTANCE;
            }

            public final void invoke2(TaskCopyDetailedDialog.Result result) {
                Intrinsics.checkNotNullParameter(result, "it");
                ((TaskRewardListViewModel) this.this$0.getMViewModel()).copyTasks(result.getRepeat() ? 1 : 2, canCopyList, result.getDateList(), Long.valueOf(this.this$0.time));
            }
        });
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        taskCopyDetailedDialog.show(childFragmentManager);
    }

    private final void onEvent() {
        TaskRewardListFragment taskRewardListFragment = this;
        LifecycleOwnerKt.getLifecycleScope(taskRewardListFragment).launchWhenResumed(new TaskRewardListFragment$onEvent$$inlined$onSubscribeEvent$1(null, this, this));
        LifecycleOwnerKt.getLifecycleScope(taskRewardListFragment).launchWhenResumed(new TaskRewardListFragment$onEvent$$inlined$onSubscribeEvent$default$1(1000L, null, this));
    }

    private static final void m171registerLiveData$lambda15(TaskRewardListFragment taskRewardListFragment, List list) {
        RelativeLayout head;
        NestedScrollView nestedScrollView;
        RecyclerView recyclerView;
        RelativeLayout head2;
        SmartRefreshLayout smartRefreshLayout;
        Intrinsics.checkNotNullParameter(taskRewardListFragment, "this$0");
        View view = taskRewardListFragment.mRootView;
        if (view != null && (smartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refresh_layout)) != null) {
            SmartRefreshLayoutExtendKt.finish(smartRefreshLayout);
        }
        taskRewardListFragment.canShowGuide = true;
        taskRewardListFragment.checkShowGuide();
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            taskRewardListFragment.getListAdapter().notify(new ArrayList(), taskRewardListFragment.time);
            taskRewardListFragment.getListAdapter().setEmptyView(R.layout.taskrewardstu_home_empty_view);
            HeadView headView = taskRewardListFragment.headView;
            if (headView != null && (head2 = headView.getHead()) != null) {
                ViewExtendKt.gone(head2);
            }
        } else {
            View view2 = taskRewardListFragment.mRootView;
            if (view2 != null && (recyclerView = (RecyclerView) view2.findViewById(R.id.recycler_view)) != null) {
                ViewExtendKt.visible(recyclerView);
            }
            View view3 = taskRewardListFragment.mRootView;
            if (view3 != null && (nestedScrollView = (NestedScrollView) view3.findViewById(R.id.scroll)) != null) {
                nestedScrollView.fullScroll(33);
                nestedScrollView.setScrollY(0);
                nestedScrollView.scrollTo(0, 0);
            }
            taskRewardListFragment.getListAdapter().notify(list, taskRewardListFragment.time);
            if (taskRewardListFragment.time < TimeUtils.INSTANCE.getStartOfToday()) {
                ((TaskRewardListViewModel) taskRewardListFragment.getMViewModel()).getDailyEvaluationBean(taskRewardListFragment.getListAdapter().getDailyTaskDtoList());
            } else {
                HeadView headView2 = taskRewardListFragment.headView;
                if (headView2 != null && (head = headView2.getHead()) != null) {
                    ViewExtendKt.gone(head);
                }
            }
        }
        updateCopyView$default(taskRewardListFragment, null, 1, null);
    }

    private static final void m172registerLiveData$lambda17(TaskRewardListFragment taskRewardListFragment, List list) {
        Intrinsics.checkNotNullParameter(taskRewardListFragment, "this$0");
        if (list.size() != 0) {
            Intrinsics.checkNotNullExpressionValue(list, "it");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                taskRewardListFragment.getListAdapter().notifyItemChanged(((Number) it.next()).intValue() + taskRewardListFragment.getListAdapter().getHeaderLayoutCount());
            }
        }
    }

    private static final void m173registerLiveData$lambda18(TaskRewardListFragment taskRewardListFragment, String str) {
        FontAdjustTextView fontAdjustTextView;
        RelativeLayout head;
        SmartRefreshLayout smartRefreshLayout;
        Intrinsics.checkNotNullParameter(taskRewardListFragment, "this$0");
        View view = taskRewardListFragment.mRootView;
        if (view != null && (smartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refresh_layout)) != null) {
            SmartRefreshLayoutExtendKt.finish(smartRefreshLayout);
        }
        taskRewardListFragment.getListAdapter().setEmptyView(R.layout.taskrewardstu_home_empty_view);
        HeadView headView = taskRewardListFragment.headView;
        if (headView != null && (head = headView.getHead()) != null) {
            ViewExtendKt.gone(head);
        }
        View view2 = taskRewardListFragment.mRootView;
        if (view2 != null && (fontAdjustTextView = (FontAdjustTextView) view2.findViewById(R.id.tv_copy)) != null) {
            ViewExtendKt.gone(fontAdjustTextView);
        }
        taskRewardListFragment.showToast(str);
    }

    private static final void m174registerLiveData$lambda19(TaskRewardListFragment taskRewardListFragment, Integer num) {
        RelativeLayout head;
        RelativeLayout head2;
        Intrinsics.checkNotNullParameter(taskRewardListFragment, "this$0");
        taskRewardListFragment.showToast("删除成功");
        TaskRewardListAdapter listAdapter = taskRewardListFragment.getListAdapter();
        Intrinsics.checkNotNullExpressionValue(num, "it");
        listAdapter.removeAt(num.intValue());
        if (taskRewardListFragment.time < TimeUtils.INSTANCE.getStartOfToday()) {
            ((TaskRewardListViewModel) taskRewardListFragment.getMViewModel()).getDailyEvaluationBean(taskRewardListFragment.getListAdapter().getDailyTaskDtoList());
        } else {
            HeadView headView = taskRewardListFragment.headView;
            if (headView != null && (head = headView.getHead()) != null) {
                ViewExtendKt.gone(head);
            }
        }
        if (taskRewardListFragment.getListAdapter().getData().isEmpty()) {
            taskRewardListFragment.getListAdapter().notify(new ArrayList(), taskRewardListFragment.time);
            taskRewardListFragment.getListAdapter().setEmptyView(R.layout.taskrewardstu_home_empty_view);
            HeadView headView2 = taskRewardListFragment.headView;
            if (headView2 != null && (head2 = headView2.getHead()) != null) {
                ViewExtendKt.gone(head2);
            }
            updateCopyView$default(taskRewardListFragment, null, 1, null);
        }
        taskRewardListFragment.reloadRewardList();
    }

    private static final void m175registerLiveData$lambda21(TaskRewardListFragment taskRewardListFragment, List list) {
        Intrinsics.checkNotNullParameter(taskRewardListFragment, "this$0");
        Intrinsics.checkNotNullExpressionValue(list, "it");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            int headerLayoutCount = taskRewardListFragment.getListAdapter().getHeaderLayoutCount() + iIntValue;
            ((DailyTaskDto) taskRewardListFragment.getListAdapter().getItem(iIntValue)).setImportant(3 - ((DailyTaskDto) taskRewardListFragment.getListAdapter().getItem(iIntValue)).getImportant());
            taskRewardListFragment.getListAdapter().notifyItemChanged(headerLayoutCount);
        }
    }

    private static final void m176registerLiveData$lambda23(TaskRewardListFragment taskRewardListFragment, String str) {
        Intrinsics.checkNotNullParameter(taskRewardListFragment, "this$0");
        Context context = taskRewardListFragment.getContext();
        if (context != null) {
            ToastUtil.showLong(context, "复制成功");
        }
        taskRewardListFragment.reloadRewardList();
    }

    private static final void m177registerLiveData$lambda24(TaskRewardListFragment taskRewardListFragment, Integer num) {
        Intrinsics.checkNotNullParameter(taskRewardListFragment, "this$0");
        taskRewardListFragment.reload();
    }

    private static final void m178registerLiveData$lambda25(TaskRewardListFragment taskRewardListFragment, DailyEvaluationBean dailyEvaluationBean) {
        ImageView img;
        RelativeLayout head;
        RelativeLayout head2;
        Intrinsics.checkNotNullParameter(taskRewardListFragment, "this$0");
        if (dailyEvaluationBean == null) {
            HeadView headView = taskRewardListFragment.headView;
            if (headView == null || (head2 = headView.getHead()) == null) {
                return;
            }
            ViewExtendKt.gone(head2);
            return;
        }
        HeadView headView2 = taskRewardListFragment.headView;
        if (headView2 != null && (head = headView2.getHead()) != null) {
            ViewExtendKt.visible(head);
        }
        HeadView headView3 = taskRewardListFragment.headView;
        if (headView3 != null && (img = headView3.getImg()) != null) {
            img.setImageResource(dailyEvaluationBean.getImg());
        }
        HeadView headView4 = taskRewardListFragment.headView;
        FontAdjustTextView tv_evaluate_content = headView4 == null ? null : headView4.getTv_evaluate_content();
        if (tv_evaluate_content == null) {
            return;
        }
        tv_evaluate_content.setText(taskRewardListFragment.getCharSequence(dailyEvaluationBean));
    }

    private static final void m179registerLiveData$lambda26(TaskRewardListFragment taskRewardListFragment, Pair pair) {
        Intrinsics.checkNotNullParameter(taskRewardListFragment, "this$0");
        HomeMessageView homeMessageView = taskRewardListFragment.messageView;
        if (homeMessageView == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(pair, "it");
        homeMessageView.updateData(pair);
    }

    private static final void m180registerLiveData$lambda27(TaskRewardListFragment taskRewardListFragment, Pair pair) {
        Intrinsics.checkNotNullParameter(taskRewardListFragment, "this$0");
        HomeMessageView homeMessageView = taskRewardListFragment.messageView;
        if (homeMessageView == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(pair, "it");
        homeMessageView.updateRed(pair);
    }

    private static final void m181registerLiveData$lambda28(TaskRewardListFragment taskRewardListFragment, DailyRecommendRes dailyRecommendRes) {
        Intrinsics.checkNotNullParameter(taskRewardListFragment, "this$0");
        DayChosenView dayChosenView = taskRewardListFragment.dayChosenView;
        if (dayChosenView != null) {
            dayChosenView.updateData(dailyRecommendRes.getCount());
        }
        updateOldDayChoose$default(taskRewardListFragment, 0L, 1, null);
    }

    private final void reload() {
        reloadRewardList();
        ((TaskRewardListViewModel) getMViewModel()).getMsgList(this.time);
        reloadDailyRecommend$default(this, 0L, false, 3, null);
    }

    private final void reloadDailyRecommend(long time, boolean updateOld) {
        ((TaskRewardListViewModel) getMViewModel()).loadDailyRecommend(time);
        if (updateOld) {
            updateOldDayChoose$default(this, 0L, 1, null);
        }
    }

    static void reloadDailyRecommend$default(TaskRewardListFragment taskRewardListFragment, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = taskRewardListFragment.time;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        taskRewardListFragment.reloadDailyRecommend(j, z);
    }

    private final void reloadRewardList() {
        ((TaskRewardListViewModel) getMViewModel()).getRewardList(this.time);
    }

    private final void showGuide() {
        CommonHomeGuideView commonHomeGuideView = new CommonHomeGuideView(getActivity());
        this.guideView = commonHomeGuideView;
        if (commonHomeGuideView == null) {
            return;
        }
        commonHomeGuideView.showWith(getActivity(), isFromPlatform());
    }

    private final void updateCopyView(List<DailyTaskDto> list) {
        FontAdjustTextView fontAdjustTextView;
        FontAdjustTextView fontAdjustTextView2;
        if (canCopy()) {
            View view = this.mRootView;
            if (view == null || (fontAdjustTextView2 = (FontAdjustTextView) view.findViewById(R.id.tv_copy)) == null) {
                return;
            }
            ViewExtendKt.show(fontAdjustTextView2, !getCanCopyList(list).isEmpty());
            return;
        }
        View view2 = this.mRootView;
        if (view2 == null || (fontAdjustTextView = (FontAdjustTextView) view2.findViewById(R.id.tv_copy)) == null || fontAdjustTextView.getVisibility() == 8) {
            return;
        }
        ViewExtendKt.gone(fontAdjustTextView);
    }

    static void updateCopyView$default(TaskRewardListFragment taskRewardListFragment, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = taskRewardListFragment.getListAdapter().getDailyTaskDtoList();
        }
        taskRewardListFragment.updateCopyView(list);
    }

    private final void updateHandle(LocalDate localDate) {
        FrameLayout frameLayout = this.fl_bottom_handle;
        if (frameLayout == null) {
            return;
        }
        ViewExtendKt.show(frameLayout, localDate.isEqual(LocalDate.now()));
    }

    private final void updateOldDayChoose(long count) {
        FontAdjustTextView tvDayChoose;
        RelativeLayout headDayChoose;
        LocalDate localDate = new LocalDate(this.time);
        HeadView headView = this.headView;
        if (headView != null && (headDayChoose = headView.getHeadDayChoose()) != null) {
            ViewExtendKt.show(headDayChoose, LocalDateExtKt.isBeforeNow(localDate));
        }
        HeadView headView2 = this.headView;
        FontAdjustTextView tvDayChoose2 = headView2 == null ? null : headView2.getTvDayChoose();
        if (tvDayChoose2 != null) {
            tvDayChoose2.setText("已累计学习了" + count + "项。");
        }
        HeadView headView3 = this.headView;
        if (headView3 == null || (tvDayChoose = headView3.getTvDayChoose()) == null) {
            return;
        }
        TextViewExtKt.colorText$default(tvDayChoose, String.valueOf(count), "#3091F2", null, 4, null);
    }

    static void updateOldDayChoose$default(TaskRewardListFragment taskRewardListFragment, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        taskRewardListFragment.updateOldDayChoose(j);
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
    public void changeData(LocalDate localDate) {
        RelativeLayout head;
        SmartRefreshLayout smartRefreshLayout;
        FontAdjustTextView fontAdjustTextView;
        Intrinsics.checkNotNullParameter(localDate, "localDate");
        ((TaskRewardListViewModel) getMViewModel()).cancelJob();
        View view = this.mRootView;
        if (view != null && (fontAdjustTextView = (FontAdjustTextView) view.findViewById(R.id.tv_copy)) != null) {
            ViewExtendKt.gone(fontAdjustTextView);
        }
        View view2 = this.mRootView;
        if (view2 != null && (smartRefreshLayout = (SmartRefreshLayout) view2.findViewById(R.id.refresh_layout)) != null) {
            smartRefreshLayout.finishRefresh(false);
        }
        View view3 = this.mRootView;
        FontAdjustTextView fontAdjustTextView2 = view3 == null ? null : (FontAdjustTextView) view3.findViewById(R.id.tv_date);
        if (fontAdjustTextView2 != null) {
            fontAdjustTextView2.setText(CalendarHelper.INSTANCE.toMainText(localDate));
        }
        long time = localDate.toDate().getTime();
        this.time = time;
        if (time < TimeUtils.INSTANCE.getStartOfToday()) {
            PressEffectImageView pressEffectImageView = this.ivAdd;
            if (pressEffectImageView != null) {
                ViewExtendKt.gone(pressEffectImageView);
            }
        } else {
            PressEffectImageView pressEffectImageView2 = this.ivAdd;
            if (pressEffectImageView2 != null) {
                ViewExtendKt.visible(pressEffectImageView2);
            }
        }
        updateHandle(localDate);
        HomeMessageView homeMessageView = this.messageView;
        if (homeMessageView != null) {
            homeMessageView.updateCurTime(localDate);
        }
        DayChosenView dayChosenView = this.dayChosenView;
        if (dayChosenView != null) {
            dayChosenView.updateCurTime(localDate);
        }
        getListAdapter().notify(new ArrayList(), time);
        HeadView headView = this.headView;
        if (headView != null && (head = headView.getHead()) != null) {
            ViewExtendKt.gone(head);
        }
        ((TaskRewardListViewModel) getMViewModel()).getMsgList(time);
        reloadRewardList();
        reloadDailyRecommend$default(this, time, false, 2, null);
    }

    @Override
    public void changeDay(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "localDate");
        changeData(localDate);
    }

    @Override
    public void click(String action, final DailyTaskDto data, final int position, View view) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(view, "view");
        if (data.isComTask()) {
            int iHashCode = action.hashCode();
            if (iHashCode == -1479884419) {
                if (action.equals("ACTION_COMMENT_UNCOMMET") && this.time <= TimeUtils.INSTANCE.getStartOfToday() && 2 > data.getDoneStatus()) {
                    TaskRewardDonePromptDialog taskRewardDonePromptDialogShow = TaskRewardDonePromptDialog.INSTANCE.show(getMViewModel(), new Function2<Integer, List<? extends String>, Unit>() {
                        {
                            super(2);
                        }

                        @Override
                        public Unit invoke(Integer num, List<? extends String> list) {
                            invoke(num.intValue(), (List<String>) list);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(int i, List<String> list) {
                            Intrinsics.checkNotNullParameter(list, "list");
                            ((TaskRewardListViewModel) TaskRewardListFragment.this.getMViewModel()).comment(i, data.getId(), 2, list, position);
                        }
                    });
                    FragmentManager childFragmentManager = getChildFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
                    taskRewardDonePromptDialogShow.show(childFragmentManager);
                    return;
                }
                return;
            }
            if (iHashCode == -991630267) {
                if (action.equals("ACTION_TO_EDIT")) {
                    RouterManager.INSTANCE.openEditTaskRewardAct(getActivity(), this.time, (8 & 4) != 0 ? null : data, (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? null : 0);
                }
            } else if (iHashCode == -825048049 && action.equals("ACTION_SIGN_UNSIGN")) {
                if (((TaskRewardListViewModel) getMViewModel()).getImportantId() != null && !Intrinsics.areEqual(((TaskRewardListViewModel) getMViewModel()).getImportantId(), data.getId())) {
                    Dialogs.showImportantPrompt(getActivity(), new Dialogs.DialogCallback() {
                        @Override
                        public void onConfirm(Object any) {
                            ((TaskRewardListViewModel) TaskRewardListFragment.this.getMViewModel()).setImportant(data.getImportant() == 2, data.getId(), Integer.valueOf(data.getType()), position, Integer.valueOf(TaskRewardListFragment.this.getListAdapter().getImportantPosition()));
                        }
                    });
                    return;
                }
                if (data.getImportant() == 1) {
                    ((TaskRewardListViewModel) getMViewModel()).cancelImportant(data.getId(), position);
                } else {
                    TaskRewardListViewModel.setImportant$default((TaskRewardListViewModel) getMViewModel(), data.getImportant() == 2, data.getId(), Integer.valueOf(data.getType()), position, null, 16, null);
                }
            }
        }
    }

    @Override
    public void deleteTask(final DailyTaskDto item, final int position) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (DateExtendKt.hasAfterDay(Long.valueOf(this.time), item.getActualDayList())) {
            ChooseRangDialog chooseRangDialogNewInstance = ChooseRangDialog.INSTANCE.newInstance("此任务为周期任务，请选择删除范围", new Function1<ChooseRangeType, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(ChooseRangeType chooseRangeType) {
                    invoke2(chooseRangeType);
                    return Unit.INSTANCE;
                }

                public final void invoke2(ChooseRangeType chooseRangeType) {
                    Intrinsics.checkNotNullParameter(chooseRangeType, "it");
                    ((TaskRewardListViewModel) TaskRewardListFragment.this.getMViewModel()).deleteRewardBatch(item.getId(), chooseRangeType, position);
                }
            });
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
            chooseRangDialogNewInstance.show(childFragmentManager);
            return;
        }
        AppCompatActivity activity = getActivity();
        String name = item.getName();
        if (name == null) {
            name = "";
        }
        Dialogs.showDeletePrompt(activity, name, new Dialogs.DialogCallback() {
            @Override
            public void onConfirm(Object any) {
                ((TaskRewardListViewModel) TaskRewardListFragment.this.getMViewModel()).deleteRewardBatch(item.getId(), ChooseRangeType.Single, position);
            }
        });
    }

    @Override
    public void editQualityTask(DailyTaskDto item) {
        Intrinsics.checkNotNullParameter(item, "item");
        RouterManager.INSTANCE.openQualityTaskEdit(item, this.time);
    }

    @Override
    public void goReadPlanDetail(DailyTaskDto item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isWorking() && item.isExiting()) {
            ToastExtendKt.toast$default("计划已开始", false, 1, (Object) null);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RouterManager.INSTANCE.openPlanDetail(activity, 2, item.getPlanId(), item.getChildPlanId());
    }

    @Override
    public void goTaskDetail(DailyTaskDto item) {
        Intrinsics.checkNotNullParameter(item, "item");
        RouterManager.INSTANCE.openTaskDetail(getMViewModel(), Long.valueOf(this.time), item.getId());
    }

    public final void initListener() {
        FontAdjustTextView fontAdjustTextView;
        PressEffectImageView pressEffectImageView = this.ivAdd;
        if (pressEffectImageView != null) {
            ViewExtendKt.shakeClickNoMsg(pressEffectImageView, new Function1<View, Unit>() {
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
                    TaskMessageDialogFragment.Companion companion = TaskMessageDialogFragment.INSTANCE;
                    boolean zIsEqual = new LocalDate(TaskRewardListFragment.this.time).isEqual(LocalDate.now());
                    final TaskRewardListFragment taskRewardListFragment = TaskRewardListFragment.this;
                    TaskMessageDialogFragment taskMessageDialogFragmentNewInstance = companion.newInstance(zIsEqual, new Function1<Integer, Unit>() {
                        {
                            super(1);
                        }

                        @Override
                        public Unit invoke(Integer num) {
                            invoke(num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(int i) {
                            Context context;
                            if (i == 0) {
                                AddTaskDialogFragment.Companion companion2 = AddTaskDialogFragment.INSTANCE;
                                long j = taskRewardListFragment.time;
                                LibBaseViewModel mViewModel = taskRewardListFragment.getMViewModel();
                                final TaskRewardListFragment taskRewardListFragment2 = taskRewardListFragment;
                                AddTaskDialogFragment addTaskDialogFragmentNewInstance = companion2.newInstance(j, mViewModel, new Function1<Integer, Unit>() {
                                    {
                                        super(1);
                                    }

                                    @Override
                                    public Unit invoke(Integer num) {
                                        invoke(num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(int i2) {
                                        taskRewardListFragment2.reload();
                                    }
                                });
                                FragmentManager childFragmentManager = taskRewardListFragment.getChildFragmentManager();
                                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
                                addTaskDialogFragmentNewInstance.show(childFragmentManager);
                                return;
                            }
                            if (i == 1) {
                                MessageInputDialogFragment.Companion companion3 = MessageInputDialogFragment.INSTANCE;
                                LibBaseViewModel mViewModel2 = taskRewardListFragment.getMViewModel();
                                final TaskRewardListFragment taskRewardListFragment3 = taskRewardListFragment;
                                MessageInputDialogFragment messageInputDialogFragmentNewInstance = companion3.newInstance(mViewModel2, new Function1<String, Unit>() {
                                    {
                                        super(1);
                                    }

                                    @Override
                                    public Unit invoke(String str) {
                                        invoke2(str);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke2(String str) {
                                        Intrinsics.checkNotNullParameter(str, "it");
                                        ((TaskRewardListViewModel) taskRewardListFragment3.getMViewModel()).getMsgList(taskRewardListFragment3.time);
                                    }
                                });
                                FragmentManager childFragmentManager2 = taskRewardListFragment.getChildFragmentManager();
                                Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "childFragmentManager");
                                messageInputDialogFragmentNewInstance.show(childFragmentManager2);
                                return;
                            }
                            if (i == 3 && (context = taskRewardListFragment.getContext()) != null) {
                                TaskRewardListFragment taskRewardListFragment4 = taskRewardListFragment;
                                QualityTaskHelper qualityTaskHelper = QualityTaskHelper.INSTANCE;
                                ?? mViewModel3 = taskRewardListFragment4.getMViewModel();
                                FragmentManager childFragmentManager3 = taskRewardListFragment4.getChildFragmentManager();
                                Intrinsics.checkNotNullExpressionValue(childFragmentManager3, "childFragmentManager");
                                qualityTaskHelper.showTaskAdd(mViewModel3, childFragmentManager3, context, taskRewardListFragment4.currentLocalTime());
                            }
                        }
                    });
                    FragmentManager childFragmentManager = TaskRewardListFragment.this.getChildFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
                    taskMessageDialogFragmentNewInstance.show(childFragmentManager);
                }
            });
        }
        View view = this.mRootView;
        if (view != null && (fontAdjustTextView = (FontAdjustTextView) view.findViewById(R.id.tv_copy)) != null) {
            ViewExtendKt.shakeClickNoMsg(fontAdjustTextView, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view2) {
                    invoke2(view2);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view2) {
                    Intrinsics.checkNotNullParameter(view2, "it");
                    TaskRewardListFragment.this.onCopyTasks();
                }
            });
        }
        FontAdjustTextView fontAdjustTextView2 = this.tv_focus;
        if (fontAdjustTextView2 != null) {
            ViewExtendKt.shakeClickNoMsg(fontAdjustTextView2, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view2) {
                    invoke2(view2);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view2) {
                    Intrinsics.checkNotNullParameter(view2, "it");
                    Intent intent = new Intent(TaskRewardListFragment.this.getActivity(), (Class<?>) FocusActivity.class);
                    intent.putExtra("PARAMS_TIME", 0L);
                    intent.putExtra("PARAMS_TITLE", "专注");
                    TaskRewardListFragment.this.startActivity(intent);
                }
            });
        }
        FontAdjustTextView fontAdjustTextView3 = this.tv_clock;
        if (fontAdjustTextView3 != null) {
            ViewExtendKt.shakeClickNoMsg(fontAdjustTextView3, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view2) {
                    invoke2(view2);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view2) {
                    Intrinsics.checkNotNullParameter(view2, "it");
                    TaskRewardListFragment.this.startActivity(new Intent(TaskRewardListFragment.this.getActivity(), (Class<?>) StopwatchActivity.class));
                }
            });
        }
        View view2 = this.mRootView;
        InputFrameLayout inputFrameLayout = view2 == null ? null : (InputFrameLayout) view2.findViewById(R.id.inputFrameLayout);
        if (inputFrameLayout != null) {
            inputFrameLayout.setOnSizeChangedListener(new Function1<Boolean, Unit>() {
                @Override
                public Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                }
            });
        }
        FrameLayout frameLayout = (FrameLayout) findParentViewById(R.id.framLayout);
        if (frameLayout != null) {
            frameLayout.setOnDragListener(new View.OnDragListener() {
                @Override
                public final boolean onDrag(View view3, DragEvent dragEvent) {
                    return TaskRewardListFragment.m161initListener$lambda10(this.f$0, view3, dragEvent);
                }
            });
        }
        RelativeLayout rlXyzd = getRlXyzd();
        if (rlXyzd == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(rlXyzd, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view3) {
                invoke2(view3);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view3) {
                Intrinsics.checkNotNullParameter(view3, "it");
                Context context = TaskRewardListFragment.this.getContext();
                if (context == null) {
                    return;
                }
                RouterManager.INSTANCE.openAcademicGuidanceDetail(context);
            }
        });
    }

    @Override
    protected void initView() {
        SmartRefreshLayout smartRefreshLayout;
        RecyclerView recyclerView;
        SmartRefreshLayout smartRefreshLayout2;
        InputFrameLayout inputFrameLayout;
        this.shadow = getResources().getDimension(R.dimen.dp_20);
        this.shadowPadding = getResources().getDimension(R.dimen.dp_8);
        this.bottomHeight = getResources().getDimensionPixelOffset(R.dimen.dp_140);
        this.dragimg = (ScaleView) findParentViewById(R.id.iv_copy);
        this.bv_bottom = (BottomView) findParentViewById(R.id.bv_bottom);
        this.ivAdd = (PressEffectImageView) findParentViewById(R.id.ivAdd);
        this.fl_bottom_handle = (FrameLayout) findParentViewById(R.id.fl_bottom_handle);
        this.tv_focus = (FontAdjustTextView) findParentViewById(R.id.tv_focus);
        this.tv_clock = (FontAdjustTextView) findParentViewById(R.id.tv_clock);
        int[] iArr = new int[2];
        View view = this.mRootView;
        if (view != null && (inputFrameLayout = (InputFrameLayout) view.findViewById(R.id.inputFrameLayout)) != null) {
            inputFrameLayout.getLocationOnScreen(iArr);
        }
        this.focusDialog = new FocusDialog(getActivity());
        SmartRefreshLayoutHelper smartRefreshLayoutHelper = SmartRefreshLayoutHelper.INSTANCE;
        View view2 = this.mRootView;
        SmartRefreshLayoutHelper.init$default(smartRefreshLayoutHelper, view2 == null ? null : (SmartRefreshLayout) view2.findViewById(R.id.refresh_layout), false, 2, null);
        getListAdapter().setHeaderWithEmptyEnable(true);
        getListAdapter().setClick(this);
        AcademicGuidanceHelper.INSTANCE.onLoadShow(getMViewModel(), this, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                TaskRewardListFragment.m162initView$lambda0(this.f$0, (Boolean) obj);
            }
        });
        View view3 = this.mRootView;
        if (view3 != null && (smartRefreshLayout2 = (SmartRefreshLayout) view3.findViewById(R.id.refresh_layout)) != null) {
            smartRefreshLayout2.setOnRefreshListener(new OnRefreshListener() {
                @Override
                public final void onRefresh(RefreshLayout refreshLayout) {
                    TaskRewardListFragment.m163initView$lambda1(this.f$0, refreshLayout);
                }
            });
        }
        View view4 = this.mRootView;
        if (view4 != null && (recyclerView = (RecyclerView) view4.findViewById(R.id.recycler_view)) != null) {
            SmartRefreshLayoutExtKt.closeDefAnim(recyclerView);
            recyclerView.setNestedScrollingEnabled(true);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(getListAdapter());
        }
        View view5 = this.mRootView;
        if (view5 != null && (smartRefreshLayout = (SmartRefreshLayout) view5.findViewById(R.id.refresh_layout)) != null) {
            smartRefreshLayout.setEnableLoadMore(false);
        }
        initListener();
        bindHeaderView();
        bindDayChosenView();
        bindHeadView();
        onEvent();
    }

    @Override
    protected int layoutId() {
        return R.layout.taskrewardstu_fragment_taskrewardlist;
    }

    @Override
    public void locationDetail(float diffX, float diffY, View copy, DailyTaskDto item) {
        Intrinsics.checkNotNullParameter(copy, "copy");
        Intrinsics.checkNotNullParameter(item, "item");
        this.diffX = diffX;
        this.diffY = diffY;
        this.copy = copy;
        this.item = item;
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        SmartRefreshLayout smartRefreshLayout;
        View view;
        SmartRefreshLayout smartRefreshLayout2;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1) {
            return;
        }
        if (requestCode != 0) {
            if (requestCode != 1 || (view = this.mRootView) == null || (smartRefreshLayout2 = (SmartRefreshLayout) view.findViewById(R.id.refresh_layout)) == null) {
                return;
            }
            smartRefreshLayout2.autoRefresh();
            return;
        }
        View view2 = this.mRootView;
        if (view2 == null || (smartRefreshLayout = (SmartRefreshLayout) view2.findViewById(R.id.refresh_layout)) == null) {
            return;
        }
        smartRefreshLayout.autoRefresh();
    }

    @Override
    public boolean onBackPressed() {
        CommonHomeGuideView commonHomeGuideView = this.guideView;
        return commonHomeGuideView != null && commonHomeGuideView.canBack();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        PowerTextCore.INSTANCE.init(getActivity());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {
            return;
        }
        canCheckShowGuide();
    }

    @Override
    public void onPause() {
        super.onPause();
        if (isFromPlatform()) {
            this.canCheckShowGuide = false;
            hideGuide();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRefreshDailyTaskEvent(RefreshDailyTaskListEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Long startDateTime = event.getStartDateTime();
        if (startDateTime == null) {
            reload();
            return;
        }
        if (new LocalDate(this.time).isEqual(new LocalDate(startDateTime.longValue()))) {
            reload();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        canCheckShowGuide();
    }

    @Override
    public void openAiClassroom(DailyTaskDto data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Context context = getContext();
        if (context == null) {
            return;
        }
        QualityTaskHelper qualityTaskHelper = QualityTaskHelper.INSTANCE;
        String qualityId = data.getQualityId();
        if (qualityId == null) {
            qualityId = "";
        }
        qualityTaskHelper.openAiClassroom(context, qualityId, this.onTaskRewardPlatformListener);
    }

    @Override
    public void openQualityApp(QualityTaskTypeEnum typeEnum, DailyTaskDto data) {
        Intrinsics.checkNotNullParameter(typeEnum, "typeEnum");
        Intrinsics.checkNotNullParameter(data, "data");
        Context context = getContext();
        if (context == null) {
            return;
        }
        QualityTaskHelper.INSTANCE.openQualityApp(context, typeEnum, data, isFromPlatform(), this.onTaskRewardPlatformListener);
    }

    @Override
    public void openQualityTranscripts(QualityTaskTypeEnum typeEnum, DailyTaskDto data) {
        Intrinsics.checkNotNullParameter(typeEnum, "typeEnum");
        Intrinsics.checkNotNullParameter(data, "data");
        TranscriptsHelper.INSTANCE.openDetail(getMViewModel(), getActivity(), data);
    }

    @Override
    public void registerLiveData() {
        super.registerLiveData();
        TaskRewardListFragment taskRewardListFragment = this;
        ((TaskRewardListViewModel) getMViewModel()).getListState().observe(taskRewardListFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                TaskRewardListFragment.m171registerLiveData$lambda15(this.f$0, (List) obj);
            }
        });
        ((TaskRewardListViewModel) getMViewModel()).getPositions().observe(taskRewardListFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                TaskRewardListFragment.m172registerLiveData$lambda17(this.f$0, (List) obj);
            }
        });
        ((TaskRewardListViewModel) getMViewModel()).getErrorState().observe(taskRewardListFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                TaskRewardListFragment.m173registerLiveData$lambda18(this.f$0, (String) obj);
            }
        });
        ((TaskRewardListViewModel) getMViewModel()).getDeleteState().observe(taskRewardListFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                TaskRewardListFragment.m174registerLiveData$lambda19(this.f$0, (Integer) obj);
            }
        });
        ((TaskRewardListViewModel) getMViewModel()).getImportantStates().observe(taskRewardListFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                TaskRewardListFragment.m175registerLiveData$lambda21(this.f$0, (List) obj);
            }
        });
        ((TaskRewardListViewModel) getMViewModel()).getCopyState().observe(taskRewardListFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                TaskRewardListFragment.m176registerLiveData$lambda23(this.f$0, (String) obj);
            }
        });
        ((TaskRewardListViewModel) getMViewModel()).getCommentState().observe(taskRewardListFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                TaskRewardListFragment.m177registerLiveData$lambda24(this.f$0, (Integer) obj);
            }
        });
        ((TaskRewardListViewModel) getMViewModel()).getHistoryState().observe(taskRewardListFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                TaskRewardListFragment.m178registerLiveData$lambda25(this.f$0, (DailyEvaluationBean) obj);
            }
        });
        ((TaskRewardListViewModel) getMViewModel()).getMessageDtoList().observe(taskRewardListFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                TaskRewardListFragment.m179registerLiveData$lambda26(this.f$0, (Pair) obj);
            }
        });
        ((TaskRewardListViewModel) getMViewModel()).getMessageRed().observe(taskRewardListFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                TaskRewardListFragment.m180registerLiveData$lambda27(this.f$0, (Pair) obj);
            }
        });
        ((TaskRewardListViewModel) getMViewModel()).getDailyRecommend().observe(taskRewardListFragment, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                TaskRewardListFragment.m181registerLiveData$lambda28(this.f$0, (DailyRecommendRes) obj);
            }
        });
    }

    public final void setOnTaskRewardPlatformListener(OnTaskRewardPlatformListener listener) {
        this.onTaskRewardPlatformListener = listener;
    }

    @Override
    public void sharePlan(DailyTaskDto data) {
        Intrinsics.checkNotNullParameter(data, "data");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        StudyPlanDownHelper.INSTANCE.showDownDialog(activity, (BaseViewModel) getMViewModel(), data.getChildPlanId(), Long.valueOf(this.time), data.getQualityId());
    }

    @Override
    public boolean useEventBus() {
        return true;
    }
}
