package com.xh.module.taskrewardstu.modules;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.alibaba.android.arouter.launcher.ARouter;
import com.xh.module.taskrewardstu.flutter.TaskRewardFlutterManager;
import com.xh.module.taskrewardstu.http.response.DailyTaskDto;
import com.xh.module.taskrewardstu.modules.main.TaskRewardModel;
import com.xh.module.taskrewardstu.modules.operate.EditTaskRewardAct;
import com.xh.module.taskrewardstu.modules.operate.OperateTaskRewardActivity;
import com.xh.module.taskrewardstu.modules.plan.ui.MyStudyPlanAct;
import com.xh.module.taskrewardstu.modules.taskwards.bean.TaskDetailResponse;
import com.xh.module.taskrewardstu.modules.test.TestPlanAct;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.modules.usertask.ui.StandardTaskLibActivity;
import com.xh.module.taskrewardstu.modules.usertask.ui.UserTaskActivity;
import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\nJ?\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\u001e\u0010\u0017\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0015J\u000e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J?\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J1\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\n2\b\u0010 \u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u000fJ\u001f\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020'2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010(J\u000e\u0010)\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ'\u0010*\u001a\u00020\u00042\u0006\u0010+\u001a\u00020,2\b\u0010$\u001a\u0004\u0018\u00010\u000f2\b\u0010-\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010.J\u000e\u0010/\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u00100\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u001f\u00101\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u00102¨\u00063"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/RouterManager;", "", "()V", "openAcademicGuidanceDetail", "", "context", "Landroid/content/Context;", "openDailyCommend", "openDailyRecommendDetail", "path", "", "openDailyRecommendLinkDetail", "id", "openEditTaskRewardAct", "dailyDate", "", "dailyTask", "Lcom/xh/module/taskrewardstu/http/response/DailyTaskDto;", "taskBean", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "requestCode", "", "(Landroid/content/Context;JLcom/xh/module/taskrewardstu/http/response/DailyTaskDto;Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;Ljava/lang/Integer;)V", "openImagePreview", "imageList", "", "curIndex", "openMyStudyPlan", "openOperateTaskRewardActivity", "openPlanDetail", "planType", "planId", "childPlanId", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "openQualityTaskEdit", "qualityTaskBean", "startDateTime", "openStandardTaskLibActivity", "act", "Landroid/app/Activity;", "(Landroid/app/Activity;Ljava/lang/Integer;)V", "openStudyPlanWeb", "openTaskDetail", "mViewModel", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "studentTaskId", "(Lcom/xh/response/libcommon/base/LibBaseViewModel;Ljava/lang/Long;Ljava/lang/String;)V", "openTestShare", "openTreasure", "openUserTaskActivity", "(Landroid/content/Context;Ljava/lang/Integer;)V", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RouterManager {
    public static final RouterManager INSTANCE = new RouterManager();

    private RouterManager() {
    }

    public static void openImagePreview$default(RouterManager routerManager, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        routerManager.openImagePreview(list, i);
    }

    public static void openStandardTaskLibActivity$default(RouterManager routerManager, Activity activity, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        routerManager.openStandardTaskLibActivity(activity, num);
    }

    public static void openUserTaskActivity$default(RouterManager routerManager, Context context, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        routerManager.openUserTaskActivity(context, num);
    }

    public final void openAcademicGuidanceDetail(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TaskRewardFlutterManager.INSTANCE.get().openAcademicGuidanceDetail(context);
    }

    public final void openDailyCommend(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TaskRewardFlutterManager.INSTANCE.get().openDailyCommend(context);
    }

    public final void openDailyRecommendDetail(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        ARouter.getInstance().build("/taskRewardStu/app/dailyRecommend").withString("pageUrl", path).navigation();
    }

    public final void openDailyRecommendLinkDetail(String path, String id) {
        Intrinsics.checkNotNullParameter(path, "path");
        ARouter.getInstance().build("/taskRewardStu/app/dailyRecommendLink").withString("pageUrl", path).withString("linkId", id).navigation();
    }

    public final void openEditTaskRewardAct(Context context, long dailyDate, DailyTaskDto dailyTask, UserTaskBean taskBean, Integer requestCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) EditTaskRewardAct.class);
        intent.putExtra("PARAMS_DATE", dailyDate);
        intent.putExtra("PARAMS_BEAN", dailyTask);
        intent.putExtra("PARAMS_USER_TASK_BEAN", taskBean);
        if (requestCode == null) {
            context.startActivity(intent);
            return;
        }
        int iIntValue = requestCode.intValue();
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, iIntValue);
        } else {
            context.startActivity(intent);
        }
    }

    public final void openImagePreview(List<String> imageList, int curIndex) {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        ARouter.getInstance().build("/taskRewardStu/image/imagePreview").withObject("imageList", imageList).withInt("imageCurIndex", curIndex).navigation();
    }

    public final void openMyStudyPlan(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.startActivity(new Intent(context, (Class<?>) MyStudyPlanAct.class));
    }

    public final void openOperateTaskRewardActivity(Context context, long dailyDate, DailyTaskDto dailyTask, UserTaskBean taskBean, Integer requestCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) OperateTaskRewardActivity.class);
        intent.putExtra("PARAMS_DATE", dailyDate);
        intent.putExtra("PARAMS_BEAN", dailyTask);
        intent.putExtra("PARAMS_USER_TASK_BEAN", taskBean);
        if (requestCode == null) {
            context.startActivity(intent);
            return;
        }
        int iIntValue = requestCode.intValue();
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, iIntValue);
        } else {
            context.startActivity(intent);
        }
    }

    public final void openPlanDetail(Context context, Integer planType, String planId, String childPlanId) {
        Intrinsics.checkNotNullParameter(context, "context");
        TaskRewardFlutterManager.INSTANCE.get().openPlanDetail(context, planType, planId, childPlanId);
    }

    public final void openQualityTaskEdit(DailyTaskDto qualityTaskBean, long startDateTime) {
        Intrinsics.checkNotNullParameter(qualityTaskBean, "qualityTaskBean");
        ARouter.getInstance().build("/taskRewardStu/quality/edit/task").withLong("startDateTime", startDateTime).withSerializable("qualityTaskBean", qualityTaskBean).navigation();
    }

    public final void openStandardTaskLibActivity(Activity act, Integer requestCode) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intent intent = new Intent(act, (Class<?>) StandardTaskLibActivity.class);
        if (requestCode != null) {
            act.startActivityForResult(intent, requestCode.intValue());
        } else {
            act.startActivity(intent);
        }
    }

    public final void openStudyPlanWeb(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        ARouter.getInstance().build("/taskRewardStu/app/web/studyPlan").withString("pageUrl", path).navigation();
    }

    public final void openTaskDetail(LibBaseViewModel mViewModel, Long startDateTime, String studentTaskId) {
        Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
        if (startDateTime == null) {
            return;
        }
        startDateTime.longValue();
        if (studentTaskId == null) {
            return;
        }
        ViewModelReqsKt.request$default(mViewModel, new TaskRewardModel().getTaskDetail(startDateTime.longValue(), studentTaskId), null, new Function1<ViewModelReqBuilder<TaskDetailResponse>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/modules/taskwards/bean/TaskDetailResponse;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.RouterManager$openTaskDetail$1$1", f = "RouterManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00371 extends SuspendLambda implements Function2<TaskDetailResponse, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;

                C00371(Continuation<? super C00371> continuation) {
                    super(2, continuation);
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00371 c00371 = new C00371(continuation);
                    c00371.L$0 = obj;
                    return c00371;
                }

                @Override
                public final Object invoke(TaskDetailResponse taskDetailResponse, Continuation<? super Unit> continuation) {
                    return ((C00371) create(taskDetailResponse, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ARouter.getInstance().build("/taskRewardStu/task/detail").withObject("taskDetailResponse", (TaskDetailResponse) this.L$0).navigation();
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<TaskDetailResponse> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<TaskDetailResponse> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00371(null));
            }
        }, 2, null);
    }

    public final void openTestShare(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.startActivity(new Intent(context, (Class<?>) TestPlanAct.class));
    }

    public final void openTreasure(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        ARouter.getInstance().build("/taskRewardStu/app/treasure").withString("pageUrl", path).navigation();
    }

    public final void openUserTaskActivity(Context context, Integer requestCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) UserTaskActivity.class);
        if (requestCode == null) {
            context.startActivity(intent);
            return;
        }
        int iIntValue = requestCode.intValue();
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, iIntValue);
        } else {
            context.startActivity(intent);
        }
    }
}
