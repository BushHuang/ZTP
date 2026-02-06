package com.xh.module.taskrewardstu.modules.taskwards;

import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.http.request.DailyTaskCopyRequest;
import com.xh.module.taskrewardstu.http.request.DailyTaskCreateRequest;
import com.xh.module.taskrewardstu.http.request.DailyTaskSelfCommentRequest;
import com.xh.module.taskrewardstu.http.response.DailyTaskDto;
import com.xh.module.taskrewardstu.http.response.DailyTaskResponse;
import com.xh.module.taskrewardstu.http.response.QuickMultipleEntity;
import com.xh.module.taskrewardstu.manager.UserManager;
import com.xh.module.taskrewardstu.modules.message.model.MessageListResp;
import com.xh.module.taskrewardstu.modules.message.model.MessageModel;
import com.xh.module.taskrewardstu.modules.message.model.RedDotResp;
import com.xh.module.taskrewardstu.modules.models.BatchReqModel;
import com.xh.module.taskrewardstu.modules.operate.dialog.ChooseRangeType;
import com.xh.module.taskrewardstu.modules.webview.DailyRecommendHelper;
import com.xh.module.taskrewardstu.modules.webview.DailyRecommendRes;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.module.taskrewardstu.utils.UuidUtil;
import com.xh.response.ext.LocalDateExtKt;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.xhcore.common.base.XhBaseApplication;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010:\u001a\u00020;H\u0002J\u0016\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u0007J\u0006\u0010?\u001a\u00020;J\b\u0010@\u001a\u00020;H\u0002J4\u0010A\u001a\u00020;2\u0006\u0010A\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020\u00072\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000b0D2\u0006\u0010>\u001a\u00020\u0007J9\u0010E\u001a\u00020;2\u0006\u0010F\u001a\u00020\u00072\f\u0010G\u001a\b\u0012\u0004\u0012\u00020H0D2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020'0D2\b\u00107\u001a\u0004\u0018\u000108¢\u0006\u0002\u0010JJ\u001e\u0010K\u001a\u00020;2\u0006\u0010L\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020N2\u0006\u0010>\u001a\u00020\u0007J\u0016\u0010O\u001a\u00020;2\u000e\u0010P\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010DJ\u000e\u0010Q\u001a\u00020;2\u0006\u00107\u001a\u000208J\u0010\u0010R\u001a\u00020;2\u0006\u0010S\u001a\u00020'H\u0002J\u000e\u0010T\u001a\u00020;2\u0006\u00107\u001a\u000208J\u0016\u0010U\u001a\b\u0012\u0004\u0012\u00020W0V2\u0006\u00107\u001a\u000208H\u0002J\u000e\u0010X\u001a\u00020;2\u0006\u00107\u001a\u000208J\b\u00103\u001a\u00020;H\u0002J9\u0010Y\u001a\u00020;2\u0006\u0010Z\u001a\u00020[2\u0006\u0010=\u001a\u00020\u000b2\b\u0010B\u001a\u0004\u0018\u00010\u00072\u0006\u0010>\u001a\u00020\u00072\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010]R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0019\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u001f0\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\tR\u0010\u0010!\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001f\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020#\u0018\u00010\u001f0\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\tR#\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&0\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\tR\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020-0&0\u0006¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\tR\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u001f0\u0006¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\tR\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0004\n\u0002\u00109¨\u0006^"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/TaskRewardListViewModel;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "batModel", "Lcom/xh/module/taskrewardstu/modules/models/BatchReqModel;", "commentState", "Landroidx/lifecycle/MutableLiveData;", "", "getCommentState", "()Landroidx/lifecycle/MutableLiveData;", "copyState", "", "getCopyState", "dailyRecommend", "Lcom/xh/module/taskrewardstu/modules/webview/DailyRecommendRes;", "getDailyRecommend", "dailyRecommendJob", "Lkotlinx/coroutines/Job;", "deleteState", "getDeleteState", "errorState", "getErrorState", "historyState", "Lcom/xh/module/taskrewardstu/modules/taskwards/DailyEvaluationBean;", "getHistoryState", "importantId", "getImportantId", "()Ljava/lang/String;", "setImportantId", "(Ljava/lang/String;)V", "importantStates", "", "getImportantStates", "job", "listState", "Lcom/xh/module/taskrewardstu/http/response/QuickMultipleEntity;", "getListState", "messageDtoList", "Lkotlin/Pair;", "Lorg/joda/time/LocalDate;", "Lcom/xh/module/taskrewardstu/modules/message/model/MessageListResp;", "getMessageDtoList", "messageModel", "Lcom/xh/module/taskrewardstu/modules/message/model/MessageModel;", "messageRed", "Lcom/xh/module/taskrewardstu/modules/message/model/RedDotResp;", "getMessageRed", "model", "Lcom/xh/module/taskrewardstu/modules/taskwards/TaskRewardListModel;", "positions", "getPositions", "run", "Ljava/lang/Runnable;", "selfCommentRequest", "Lcom/xh/module/taskrewardstu/http/request/DailyTaskSelfCommentRequest;", "time", "", "Ljava/lang/Long;", "cancel", "", "cancelImportant", "studentTaskId", "position", "cancelJob", "checkAll", "comment", "type", "pictureUrlList", "", "copyTasks", "repeatSwitch", "copyList", "Lcom/xh/module/taskrewardstu/http/response/DailyTaskDto;", "dates", "(ILjava/util/List;Ljava/util/List;Ljava/lang/Long;)V", "deleteRewardBatch", "taskId", "deleteType", "Lcom/xh/module/taskrewardstu/modules/operate/dialog/ChooseRangeType;", "getDailyEvaluationBean", "list", "getMsgList", "getRedDot", "date", "getRewardList", "getRewardListModel", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xh/module/taskrewardstu/http/response/DailyTaskResponse;", "loadDailyRecommend", "setImportant", "important", "", "other", "(ZLjava/lang/String;Ljava/lang/Integer;ILjava/lang/Integer;)V", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskRewardListViewModel extends BaseViewModel {
    private Job dailyRecommendJob;
    private String importantId;
    private Job job;
    private Long time;
    private final TaskRewardListModel model = new TaskRewardListModel();
    private final BatchReqModel batModel = new BatchReqModel();
    private final MessageModel messageModel = new MessageModel();
    private final MutableLiveData<List<QuickMultipleEntity>> listState = new MutableLiveData<>();
    private final MutableLiveData<List<Integer>> positions = new MutableLiveData<>();
    private final MutableLiveData<String> errorState = new MutableLiveData<>();
    private final MutableLiveData<Integer> deleteState = new MutableLiveData<>();
    private final MutableLiveData<List<Integer>> importantStates = new MutableLiveData<>();
    private final MutableLiveData<String> copyState = new MutableLiveData<>();
    private final MutableLiveData<Pair<LocalDate, MessageListResp>> messageDtoList = new MutableLiveData<>();
    private final MutableLiveData<Integer> commentState = new MutableLiveData<>();
    private final MutableLiveData<Pair<LocalDate, RedDotResp>> messageRed = new MutableLiveData<>();
    private final MutableLiveData<DailyEvaluationBean> historyState = new MutableLiveData<>();
    private final DailyTaskSelfCommentRequest selfCommentRequest = new DailyTaskSelfCommentRequest(1, UuidUtil.createLocalId(), 0, "", 1, new ArrayList());
    private final MutableLiveData<DailyRecommendRes> dailyRecommend = new MutableLiveData<>();
    private final Runnable run = new Runnable() {
        @Override
        public final void run() {
            TaskRewardListViewModel.m182run$lambda0(this.f$0);
        }
    };

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/http/response/DailyTaskResponse;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListViewModel$getRewardListModel$1", f = "TaskRewardListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<DailyTaskResponse, Continuation<? super Unit>, Object> {
        final long $time;
        Object L$0;
        int label;

        AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$time = j;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$time, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(DailyTaskResponse dailyTaskResponse, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(dailyTaskResponse, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<DailyTaskDto> dailyTaskDtoList = ((DailyTaskResponse) this.L$0).getDailyTaskDtoList();
            if (dailyTaskDtoList != null) {
                long j = this.$time;
                Iterator<T> it = dailyTaskDtoList.iterator();
                while (it.hasNext()) {
                    ((DailyTaskDto) it.next()).setStartDateTime(j);
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final void cancel() {
        try {
            Handler handler = XhBaseApplication.mMainHandler;
            if (handler == null) {
                return;
            }
            handler.removeCallbacks(this.run);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void checkAll() {
        List<QuickMultipleEntity> value = this.listState.getValue();
        List<QuickMultipleEntity> list = value;
        int i = 0;
        if (list == null || list.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - TimeUtils.INSTANCE.getStartOfToday();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            QuickMultipleEntity quickMultipleEntity = (QuickMultipleEntity) obj;
            if (quickMultipleEntity instanceof DailyTaskDto) {
                DailyTaskDto dailyTaskDto = (DailyTaskDto) quickMultipleEntity;
                Long startTaskTime = dailyTaskDto.getStartTaskTime();
                if (!dailyTaskDto.isComTask() && startTaskTime != null) {
                    long continueTime = dailyTaskDto.getContinueTime();
                    long j = 50000;
                    if (startTaskTime.longValue() <= jCurrentTimeMillis + j && startTaskTime.longValue() + continueTime >= jCurrentTimeMillis - j) {
                        arrayList.add(Integer.valueOf(i));
                    }
                }
            }
            i = i2;
        }
        this.positions.setValue(arrayList);
        run();
    }

    private final void getRedDot(LocalDate date) {
        ViewModelReqsKt.requestNoLoading(this, this.messageModel.getRedDot(date), new Function1<ViewModelReqBuilder<Pair<? extends LocalDate, ? extends RedDotResp>>, Unit>() {

            @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", "Lorg/joda/time/LocalDate;", "Lcom/xh/module/taskrewardstu/modules/message/model/RedDotResp;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListViewModel$getRedDot$1$1", f = "TaskRewardListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00831 extends SuspendLambda implements Function2<Pair<? extends LocalDate, ? extends RedDotResp>, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final TaskRewardListViewModel this$0;

                C00831(TaskRewardListViewModel taskRewardListViewModel, Continuation<? super C00831> continuation) {
                    super(2, continuation);
                    this.this$0 = taskRewardListViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00831 c00831 = new C00831(this.this$0, continuation);
                    c00831.L$0 = obj;
                    return c00831;
                }

                @Override
                public Object invoke(Pair<? extends LocalDate, ? extends RedDotResp> pair, Continuation<? super Unit> continuation) {
                    return invoke2((Pair<LocalDate, RedDotResp>) pair, continuation);
                }

                public final Object invoke2(Pair<LocalDate, RedDotResp> pair, Continuation<? super Unit> continuation) {
                    return ((C00831) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getMessageRed().postValue((Pair) this.L$0);
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<Pair<? extends LocalDate, ? extends RedDotResp>> viewModelReqBuilder) {
                invoke2((ViewModelReqBuilder<Pair<LocalDate, RedDotResp>>) viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<Pair<LocalDate, RedDotResp>> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$requestNoLoading");
                viewModelReqBuilder.success(new C00831(TaskRewardListViewModel.this, null));
            }
        });
    }

    private final Flow<DailyTaskResponse> getRewardListModel(long time) {
        return FlowKt.onEach(this.model.getRewardList(time), new AnonymousClass1(time, null));
    }

    private final void run() {
        long day = TimeUtils.INSTANCE.getDAY();
        List<QuickMultipleEntity> value = this.listState.getValue();
        long jCurrentTimeMillis = System.currentTimeMillis() - TimeUtils.INSTANCE.getStartOfToday();
        if (value != null) {
            for (QuickMultipleEntity quickMultipleEntity : value) {
                if (quickMultipleEntity instanceof DailyTaskDto) {
                    DailyTaskDto dailyTaskDto = (DailyTaskDto) quickMultipleEntity;
                    if (dailyTaskDto.getStartTaskTime() != null) {
                        Long startTaskTime = dailyTaskDto.getStartTaskTime();
                        Intrinsics.checkNotNull(startTaskTime);
                        long jLongValue = startTaskTime.longValue() - jCurrentTimeMillis;
                        if (1 <= jLongValue && jLongValue < day) {
                            day = jLongValue;
                        }
                        Long startTaskTime2 = dailyTaskDto.getStartTaskTime();
                        Intrinsics.checkNotNull(startTaskTime2);
                        long jLongValue2 = (startTaskTime2.longValue() + dailyTaskDto.getContinueTime()) - jCurrentTimeMillis;
                        if (1 <= jLongValue2 && jLongValue2 < day) {
                            day = jLongValue2;
                        }
                    }
                }
            }
        }
        if (day == TimeUtils.INSTANCE.getDAY()) {
            return;
        }
        try {
            XhBaseApplication.mMainHandler.postDelayed(this.run, day);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static final void m182run$lambda0(TaskRewardListViewModel taskRewardListViewModel) {
        Intrinsics.checkNotNullParameter(taskRewardListViewModel, "this$0");
        taskRewardListViewModel.checkAll();
    }

    public static void setImportant$default(TaskRewardListViewModel taskRewardListViewModel, boolean z, String str, Integer num, int i, Integer num2, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            num2 = null;
        }
        taskRewardListViewModel.setImportant(z, str, num, i, num2);
    }

    public final void cancelImportant(String studentTaskId, final int position) {
        Intrinsics.checkNotNullParameter(studentTaskId, "studentTaskId");
        Long l = this.time;
        if (l == null) {
            return;
        }
        TaskRewardListViewModel taskRewardListViewModel = this;
        ViewModelReqsKt.request$default(taskRewardListViewModel, this.model.cancelImportant(studentTaskId, l.longValue()), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListViewModel$cancelImportant$1$1", f = "TaskRewardListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00791 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                final int $position;
                int label;
                final TaskRewardListViewModel this$0;

                C00791(TaskRewardListViewModel taskRewardListViewModel, int i, Continuation<? super C00791> continuation) {
                    super(2, continuation);
                    this.this$0 = taskRewardListViewModel;
                    this.$position = i;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00791(this.this$0, this.$position, continuation);
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00791) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.setImportantId(null);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Boxing.boxInt(this.$position));
                    this.this$0.getImportantStates().setValue(arrayList);
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<String> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<String> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00791(TaskRewardListViewModel.this, position, null));
            }
        }, 2, null);
    }

    public final void cancelJob() {
        cancel();
        Job job = this.job;
        if (job == null || job == null) {
            return;
        }
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
    }

    public final void comment(int comment, String studentTaskId, int type, List<String> pictureUrlList, final int position) {
        Intrinsics.checkNotNullParameter(studentTaskId, "studentTaskId");
        Intrinsics.checkNotNullParameter(pictureUrlList, "pictureUrlList");
        Long l = this.time;
        if (l == null) {
            return;
        }
        long jLongValue = l.longValue();
        this.selfCommentRequest.setComment(comment);
        this.selfCommentRequest.setStartDateTime(jLongValue);
        this.selfCommentRequest.setStudentTaskId(studentTaskId);
        this.selfCommentRequest.setType(type);
        this.selfCommentRequest.setPictureUrlList(pictureUrlList);
        ViewModelReqsKt.request$default(this, this.model.comment(this.selfCommentRequest), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListViewModel$comment$1$1", f = "TaskRewardListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00801 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                final int $position;
                int label;
                final TaskRewardListViewModel this$0;

                C00801(TaskRewardListViewModel taskRewardListViewModel, int i, Continuation<? super C00801> continuation) {
                    super(2, continuation);
                    this.this$0 = taskRewardListViewModel;
                    this.$position = i;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00801(this.this$0, this.$position, continuation);
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00801) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getCommentState().setValue(Boxing.boxInt(this.$position));
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<String> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<String> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00801(TaskRewardListViewModel.this, position, null));
            }
        }, 2, null);
    }

    public final void copyTasks(int repeatSwitch, List<DailyTaskDto> copyList, List<LocalDate> dates, Long time) {
        Intrinsics.checkNotNullParameter(copyList, "copyList");
        Intrinsics.checkNotNullParameter(dates, "dates");
        List<LocalDate> list = dates;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((LocalDate) it.next()).toDate().getTime()));
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        mutableList.remove(time);
        Integer num = null;
        int i = 1;
        if (mutableList.isEmpty()) {
            ToastExtendKt.toast$default("请选择要复制的日期", false, 1, (Object) null);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        DailyTaskCopyRequest dailyTaskCopyRequest = new DailyTaskCopyRequest(repeatSwitch, arrayList2);
        Iterator it2 = copyList.iterator();
        while (it2.hasNext()) {
            DailyTaskDto dailyTaskDto = (DailyTaskDto) it2.next();
            long continueTime = dailyTaskDto.getContinueTime();
            String label = dailyTaskDto.getLabel();
            String str = label == null ? "" : label;
            int labelId = dailyTaskDto.getLabelId();
            String strCreateLocalId = UuidUtil.createLocalId();
            String name = dailyTaskDto.getName();
            String remark = dailyTaskDto.getRemark();
            arrayList2.add(new DailyTaskCreateRequest(mutableList, continueTime, str, labelId, strCreateLocalId, name, remark == null ? "" : remark, dailyTaskDto.getRewardStar(), Long.valueOf(dailyTaskDto.getStartDateTime()), dailyTaskDto.getStartTaskTime(), UserManager.getInstance().getLongUserId(), dailyTaskDto.getId(), dailyTaskDto.getType(), dailyTaskDto.getQualityId(), dailyTaskDto.getQualityType(), dailyTaskDto.getStudyTarget(), dailyTaskDto.getTaskStatus(), dailyTaskDto.getCatalogList(), dailyTaskDto.getCatalogJson(), dailyTaskDto.getType() == i ? Integer.valueOf(i) : num, dailyTaskDto.getGradeId(), dailyTaskDto.getGradeName(), dailyTaskDto.getUnit(), dailyTaskDto.getEndTaskTime(), repeatSwitch, dailyTaskDto.getGroupId()));
            it2 = it2;
            dailyTaskCopyRequest = dailyTaskCopyRequest;
            num = num;
            i = 1;
            mutableList = mutableList;
        }
        ViewModelReqsKt.request$default(this, this.model.copyTasks(dailyTaskCopyRequest), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListViewModel$copyTasks$2$1", f = "TaskRewardListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final TaskRewardListViewModel this$0;

                AnonymousClass1(TaskRewardListViewModel taskRewardListViewModel, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = taskRewardListViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getCopyState().setValue((String) this.L$0);
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<String> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<String> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new AnonymousClass1(TaskRewardListViewModel.this, null));
            }
        }, 2, null);
    }

    public final void deleteRewardBatch(final String taskId, ChooseRangeType deleteType, final int position) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(deleteType, "deleteType");
        Long l = this.time;
        if (l == null) {
            return;
        }
        TaskRewardListViewModel taskRewardListViewModel = this;
        ViewModelReqsKt.request$default(taskRewardListViewModel, this.batModel.deleteTask(taskId, l.longValue(), deleteType.name()), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListViewModel$deleteRewardBatch$1$1", f = "TaskRewardListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00811 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                final int $position;
                final String $taskId;
                int label;
                final TaskRewardListViewModel this$0;

                C00811(String str, TaskRewardListViewModel taskRewardListViewModel, int i, Continuation<? super C00811> continuation) {
                    super(2, continuation);
                    this.$taskId = str;
                    this.this$0 = taskRewardListViewModel;
                    this.$position = i;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00811(this.$taskId, this.this$0, this.$position, continuation);
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00811) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (Intrinsics.areEqual(this.$taskId, this.this$0.getImportantId())) {
                        this.this$0.setImportantId(null);
                    }
                    this.this$0.getDeleteState().setValue(Boxing.boxInt(this.$position));
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<String> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<String> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00811(taskId, this, position, null));
            }
        }, 2, null);
    }

    public final MutableLiveData<Integer> getCommentState() {
        return this.commentState;
    }

    public final MutableLiveData<String> getCopyState() {
        return this.copyState;
    }

    public final void getDailyEvaluationBean(List<DailyTaskDto> list) {
        List<DailyTaskDto> list2 = list;
        int actualRewardStar = 0;
        if (list2 == null || list2.isEmpty()) {
            this.historyState.setValue(null);
            return;
        }
        List<DailyTaskDto> list3 = list;
        Iterator<T> it = list3.iterator();
        int rewardStar = 0;
        while (it.hasNext()) {
            rewardStar += ((DailyTaskDto) it.next()).getRewardStar();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list3) {
            DailyTaskDto dailyTaskDto = (DailyTaskDto) obj;
            if (!dailyTaskDto.isComTask() ? dailyTaskDto.getTaskStatus() != 2 : dailyTaskDto.getDoneStatus() != 3) {
                arrayList.add(obj);
            }
        }
        ArrayList<DailyTaskDto> arrayList2 = arrayList;
        int size = arrayList2.size();
        int i = 0;
        for (DailyTaskDto dailyTaskDto2 : arrayList2) {
            if (dailyTaskDto2.getEvaluationSelf() == 1) {
                i++;
            }
            actualRewardStar += dailyTaskDto2.isComTask() ? dailyTaskDto2.getActualRewardStar() : dailyTaskDto2.getRewardStar();
        }
        float f = (actualRewardStar * 1.0f) / rewardStar;
        this.historyState.setValue(new DailyEvaluationBean(f > 0.8f ? R.mipmap.taskrewardstu_ic_home_task_great : f > 0.6f ? R.mipmap.taskrewardstu_ic_home_task_good : R.mipmap.taskrewardstu_ic_home_task_bad, size, actualRewardStar, i));
    }

    public final MutableLiveData<DailyRecommendRes> getDailyRecommend() {
        return this.dailyRecommend;
    }

    public final MutableLiveData<Integer> getDeleteState() {
        return this.deleteState;
    }

    public final MutableLiveData<String> getErrorState() {
        return this.errorState;
    }

    public final MutableLiveData<DailyEvaluationBean> getHistoryState() {
        return this.historyState;
    }

    public final String getImportantId() {
        return this.importantId;
    }

    public final MutableLiveData<List<Integer>> getImportantStates() {
        return this.importantStates;
    }

    public final MutableLiveData<List<QuickMultipleEntity>> getListState() {
        return this.listState;
    }

    public final MutableLiveData<Pair<LocalDate, MessageListResp>> getMessageDtoList() {
        return this.messageDtoList;
    }

    public final MutableLiveData<Pair<LocalDate, RedDotResp>> getMessageRed() {
        return this.messageRed;
    }

    public final void getMsgList(long time) {
        final LocalDate localDate = new LocalDate(time);
        ViewModelReqsKt.requestNoLoading(this, this.messageModel.getMsgList(localDate), new Function1<ViewModelReqBuilder<Pair<? extends LocalDate, ? extends MessageListResp>>, Unit>() {

            @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", "Lorg/joda/time/LocalDate;", "Lcom/xh/module/taskrewardstu/modules/message/model/MessageListResp;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListViewModel$getMsgList$1$1", f = "TaskRewardListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00821 extends SuspendLambda implements Function2<Pair<? extends LocalDate, ? extends MessageListResp>, Continuation<? super Unit>, Object> {
                final LocalDate $date;
                Object L$0;
                int label;
                final TaskRewardListViewModel this$0;

                C00821(TaskRewardListViewModel taskRewardListViewModel, LocalDate localDate, Continuation<? super C00821> continuation) {
                    super(2, continuation);
                    this.this$0 = taskRewardListViewModel;
                    this.$date = localDate;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00821 c00821 = new C00821(this.this$0, this.$date, continuation);
                    c00821.L$0 = obj;
                    return c00821;
                }

                @Override
                public Object invoke(Pair<? extends LocalDate, ? extends MessageListResp> pair, Continuation<? super Unit> continuation) {
                    return invoke2((Pair<LocalDate, MessageListResp>) pair, continuation);
                }

                public final Object invoke2(Pair<LocalDate, MessageListResp> pair, Continuation<? super Unit> continuation) {
                    return ((C00821) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getMessageDtoList().postValue((Pair) this.L$0);
                    this.this$0.getRedDot(this.$date);
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<Pair<? extends LocalDate, ? extends MessageListResp>> viewModelReqBuilder) {
                invoke2((ViewModelReqBuilder<Pair<LocalDate, MessageListResp>>) viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<Pair<LocalDate, MessageListResp>> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$requestNoLoading");
                viewModelReqBuilder.success(new C00821(TaskRewardListViewModel.this, localDate, null));
            }
        });
    }

    public final MutableLiveData<List<Integer>> getPositions() {
        return this.positions;
    }

    public final void getRewardList(long time) {
        this.time = Long.valueOf(time);
        cancel();
        this.importantId = null;
        this.job = ViewModelReqsKt.requestNoLoading(this, getRewardListModel(time), new Function1<ViewModelReqBuilder<DailyTaskResponse>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/http/response/DailyTaskResponse;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListViewModel$getRewardList$1$1", f = "TaskRewardListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00841 extends SuspendLambda implements Function2<DailyTaskResponse, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final TaskRewardListViewModel this$0;

                C00841(TaskRewardListViewModel taskRewardListViewModel, Continuation<? super C00841> continuation) {
                    super(2, continuation);
                    this.this$0 = taskRewardListViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00841 c00841 = new C00841(this.this$0, continuation);
                    c00841.L$0 = obj;
                    return c00841;
                }

                @Override
                public final Object invoke(DailyTaskResponse dailyTaskResponse, Continuation<? super Unit> continuation) {
                    return ((C00841) create(dailyTaskResponse, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    DailyTaskResponse dailyTaskResponse = (DailyTaskResponse) this.L$0;
                    this.this$0.job = null;
                    this.this$0.getListState().setValue(dailyTaskResponse.getList());
                    List<DailyTaskDto> dailyTaskDtoList = dailyTaskResponse.getDailyTaskDtoList();
                    if (dailyTaskDtoList != null) {
                        TaskRewardListViewModel taskRewardListViewModel = this.this$0;
                        for (DailyTaskDto dailyTaskDto : dailyTaskDtoList) {
                            if (dailyTaskDto.getImportant() == 1) {
                                taskRewardListViewModel.setImportantId(dailyTaskDto.getId());
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<DailyTaskResponse> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<DailyTaskResponse> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$requestNoLoading");
                viewModelReqBuilder.success(new C00841(TaskRewardListViewModel.this, null));
                final TaskRewardListViewModel taskRewardListViewModel = TaskRewardListViewModel.this;
                viewModelReqBuilder.error(new Function1<Throwable, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(Throwable th) {
                        invoke2(th);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(Throwable th) {
                        Intrinsics.checkNotNullParameter(th, "it");
                        taskRewardListViewModel.getErrorState().setValue(th.getMessage());
                    }
                });
            }
        });
    }

    public final void loadDailyRecommend(long time) {
        if (LocalDateExtKt.isAfterNow(new LocalDate(time))) {
            return;
        }
        Job job = this.dailyRecommendJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.dailyRecommendJob = ViewModelReqsKt.requestNoLoading(this, DailyRecommendHelper.INSTANCE.getCount(time), new Function1<ViewModelReqBuilder<DailyRecommendRes>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/modules/webview/DailyRecommendRes;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListViewModel$loadDailyRecommend$1$1", f = "TaskRewardListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00851 extends SuspendLambda implements Function2<DailyRecommendRes, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final TaskRewardListViewModel this$0;

                C00851(TaskRewardListViewModel taskRewardListViewModel, Continuation<? super C00851> continuation) {
                    super(2, continuation);
                    this.this$0 = taskRewardListViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00851 c00851 = new C00851(this.this$0, continuation);
                    c00851.L$0 = obj;
                    return c00851;
                }

                @Override
                public final Object invoke(DailyRecommendRes dailyRecommendRes, Continuation<? super Unit> continuation) {
                    return ((C00851) create(dailyRecommendRes, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getDailyRecommend().setValue((DailyRecommendRes) this.L$0);
                    return Unit.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xh/module/taskrewardstu/modules/webview/DailyRecommendRes;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListViewModel$loadDailyRecommend$1$2", f = "TaskRewardListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super DailyRecommendRes>, Throwable, Continuation<? super Unit>, Object> {
                int label;

                AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                    super(3, continuation);
                }

                @Override
                public final Object invoke(FlowCollector<? super DailyRecommendRes> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                    return new AnonymousClass2(continuation).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<DailyRecommendRes> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<DailyRecommendRes> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$requestNoLoading");
                viewModelReqBuilder.success(new C00851(TaskRewardListViewModel.this, null));
                viewModelReqBuilder.m282catch(new AnonymousClass2(null));
            }
        });
    }

    public final void setImportant(final boolean important, final String studentTaskId, Integer type, final int position, final Integer other) {
        Intrinsics.checkNotNullParameter(studentTaskId, "studentTaskId");
        Long l = this.time;
        if (l == null) {
            return;
        }
        TaskRewardListViewModel taskRewardListViewModel = this;
        ViewModelReqsKt.request$default(taskRewardListViewModel, this.model.setImportant(important, studentTaskId, l.longValue(), type), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TaskRewardListViewModel$setImportant$1$1", f = "TaskRewardListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00861 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                final boolean $important;
                final Integer $other;
                final int $position;
                final String $studentTaskId;
                int label;
                final TaskRewardListViewModel this$0;

                C00861(boolean z, TaskRewardListViewModel taskRewardListViewModel, String str, int i, Integer num, Continuation<? super C00861> continuation) {
                    super(2, continuation);
                    this.$important = z;
                    this.this$0 = taskRewardListViewModel;
                    this.$studentTaskId = str;
                    this.$position = i;
                    this.$other = num;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00861(this.$important, this.this$0, this.$studentTaskId, this.$position, this.$other, continuation);
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00861) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (this.$important) {
                        this.this$0.setImportantId(this.$studentTaskId);
                    } else {
                        this.this$0.setImportantId(null);
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Boxing.boxInt(this.$position));
                    Integer num = this.$other;
                    if (num != null && (num == null || -1 != num.intValue())) {
                        arrayList.add(this.$other);
                    }
                    this.this$0.getImportantStates().setValue(arrayList);
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<String> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<String> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00861(important, this, studentTaskId, position, other, null));
            }
        }, 2, null);
    }

    public final void setImportantId(String str) {
        this.importantId = str;
    }
}
