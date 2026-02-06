package com.xh.module.taskrewardstu.modules.main;

import androidx.lifecycle.MutableLiveData;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.http.response.UserStarResponse;
import com.xh.module.taskrewardstu.modules.notification.NotificationModel;
import com.xh.module.taskrewardstu.modules.notification.UnReadResp;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000e\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/main/TaskRewardViewModel;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "model", "Lcom/xh/module/taskrewardstu/modules/main/TaskRewardModel;", "notificationModel", "Lcom/xh/module/taskrewardstu/modules/notification/NotificationModel;", "testState", "Landroidx/lifecycle/MutableLiveData;", "", "getTestState", "()Landroidx/lifecycle/MutableLiveData;", "unReadCount", "", "getUnReadCount", "userStarNum", "getUserStarNum", "", "getUserStar", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskRewardViewModel extends BaseViewModel {
    private final TaskRewardModel model = new TaskRewardModel();
    private final NotificationModel notificationModel = new NotificationModel();
    private final MutableLiveData<String> testState = new MutableLiveData<>();
    private final MutableLiveData<String> userStarNum = new MutableLiveData<>();
    private final MutableLiveData<Integer> unReadCount = new MutableLiveData<>();

    public final MutableLiveData<String> getTestState() {
        return this.testState;
    }

    public final MutableLiveData<Integer> getUnReadCount() {
        return this.unReadCount;
    }

    public final void m88getUnReadCount() {
        ViewModelReqsKt.requestNoLoading(this, this.notificationModel.getUnReadCount(), new Function1<ViewModelReqBuilder<UnReadResp>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/modules/notification/UnReadResp;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.main.TaskRewardViewModel$getUnReadCount$1$1", f = "TaskRewardViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00391 extends SuspendLambda implements Function2<UnReadResp, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final TaskRewardViewModel this$0;

                C00391(TaskRewardViewModel taskRewardViewModel, Continuation<? super C00391> continuation) {
                    super(2, continuation);
                    this.this$0 = taskRewardViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00391 c00391 = new C00391(this.this$0, continuation);
                    c00391.L$0 = obj;
                    return c00391;
                }

                @Override
                public final Object invoke(UnReadResp unReadResp, Continuation<? super Unit> continuation) {
                    return ((C00391) create(unReadResp, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    UnReadResp unReadResp = (UnReadResp) this.L$0;
                    MutableLiveData<Integer> unReadCount = this.this$0.getUnReadCount();
                    Integer total = unReadResp.getTotal();
                    if (total == null) {
                        total = Boxing.boxInt(0);
                    }
                    unReadCount.setValue(total);
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<UnReadResp> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<UnReadResp> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$requestNoLoading");
                viewModelReqBuilder.success(new C00391(TaskRewardViewModel.this, null));
            }
        });
    }

    public final void getUserStar() {
        ViewModelReqsKt.requestNoLoading(this, this.model.getUserStar(), new Function1<ViewModelReqBuilder<UserStarResponse>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/http/response/UserStarResponse;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.main.TaskRewardViewModel$getUserStar$1$1", f = "TaskRewardViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00401 extends SuspendLambda implements Function2<UserStarResponse, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final TaskRewardViewModel this$0;

                C00401(TaskRewardViewModel taskRewardViewModel, Continuation<? super C00401> continuation) {
                    super(2, continuation);
                    this.this$0 = taskRewardViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00401 c00401 = new C00401(this.this$0, continuation);
                    c00401.L$0 = obj;
                    return c00401;
                }

                @Override
                public final Object invoke(UserStarResponse userStarResponse, Continuation<? super Unit> continuation) {
                    return ((C00401) create(userStarResponse, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getUserStarNum().setValue(((UserStarResponse) this.L$0).getAvailableStars());
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<UserStarResponse> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<UserStarResponse> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$requestNoLoading");
                viewModelReqBuilder.success(new C00401(TaskRewardViewModel.this, null));
            }
        });
    }

    public final MutableLiveData<String> getUserStarNum() {
        return this.userStarNum;
    }
}
