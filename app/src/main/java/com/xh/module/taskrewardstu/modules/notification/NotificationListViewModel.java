package com.xh.module.taskrewardstu.modules.notification;

import androidx.lifecycle.MutableLiveData;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0012R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/notification/NotificationListViewModel;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "errorLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "getErrorLiveData", "()Landroidx/lifecycle/MutableLiveData;", "model", "Lcom/xh/module/taskrewardstu/modules/notification/NotificationModel;", "getModel", "()Lcom/xh/module/taskrewardstu/modules/notification/NotificationModel;", "model$delegate", "Lkotlin/Lazy;", "notificationList", "Lcom/xh/module/taskrewardstu/modules/notification/NotificationResp;", "getNotificationList", "getList", "", "pageIndex", "", "read", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NotificationListViewModel extends BaseViewModel {

    private final Lazy model = LazyKt.lazy(new Function0<NotificationModel>() {
        @Override
        public final NotificationModel invoke() {
            return new NotificationModel();
        }
    });
    private final MutableLiveData<NotificationResp> notificationList = new MutableLiveData<>();
    private final MutableLiveData<Throwable> errorLiveData = new MutableLiveData<>();

    private final NotificationModel getModel() {
        return (NotificationModel) this.model.getValue();
    }

    public final MutableLiveData<Throwable> getErrorLiveData() {
        return this.errorLiveData;
    }

    public final void getList(int pageIndex) {
        ViewModelReqsKt.requestNoLoading(this, getModel().getList(pageIndex), new Function1<ViewModelReqBuilder<NotificationResp>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/modules/notification/NotificationResp;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.notification.NotificationListViewModel$getList$1$1", f = "NotificationListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00431 extends SuspendLambda implements Function2<NotificationResp, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final NotificationListViewModel this$0;

                C00431(NotificationListViewModel notificationListViewModel, Continuation<? super C00431> continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00431 c00431 = new C00431(this.this$0, continuation);
                    c00431.L$0 = obj;
                    return c00431;
                }

                @Override
                public final Object invoke(NotificationResp notificationResp, Continuation<? super Unit> continuation) {
                    return ((C00431) create(notificationResp, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getNotificationList().setValue((NotificationResp) this.L$0);
                    this.this$0.read();
                    return Unit.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xh/module/taskrewardstu/modules/notification/NotificationResp;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.notification.NotificationListViewModel$getList$1$2", f = "NotificationListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super NotificationResp>, Throwable, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final NotificationListViewModel this$0;

                AnonymousClass2(NotificationListViewModel notificationListViewModel, Continuation<? super AnonymousClass2> continuation) {
                    super(3, continuation);
                    this.this$0 = notificationListViewModel;
                }

                @Override
                public final Object invoke(FlowCollector<? super NotificationResp> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                    anonymousClass2.L$0 = th;
                    return anonymousClass2.invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getErrorLiveData().setValue((Throwable) this.L$0);
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<NotificationResp> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<NotificationResp> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$requestNoLoading");
                viewModelReqBuilder.success(new C00431(NotificationListViewModel.this, null));
                viewModelReqBuilder.m282catch(new AnonymousClass2(NotificationListViewModel.this, null));
            }
        });
    }

    public final MutableLiveData<NotificationResp> getNotificationList() {
        return this.notificationList;
    }

    public final void read() {
        ViewModelReqsKt.requestNoLoading(this, getModel().read(), new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.notification.NotificationListViewModel$read$1$1", f = "NotificationListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00441 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                int label;

                C00441(Continuation<? super C00441> continuation) {
                    super(2, continuation);
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00441(continuation);
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00441) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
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

            @Override
            public Unit invoke(ViewModelReqBuilder<String> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<String> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$requestNoLoading");
                viewModelReqBuilder.success(new C00441(null));
            }
        });
    }
}
