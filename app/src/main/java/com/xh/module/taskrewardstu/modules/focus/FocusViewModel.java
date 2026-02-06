package com.xh.module.taskrewardstu.modules.focus;

import androidx.lifecycle.MutableLiveData;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.utils.UuidUtil;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.yzy.http.exception.XhNetException;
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

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J<\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0005R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/focus/FocusViewModel;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "errorStatus", "Landroidx/lifecycle/MutableLiveData;", "", "getErrorStatus", "()Landroidx/lifecycle/MutableLiveData;", "localId", "getLocalId", "()Ljava/lang/String;", "model", "Lcom/xh/module/taskrewardstu/modules/focus/FocusModel;", "stopStatus", "getStopStatus", "stopFocus", "", "duration", "", "endTime", "startDateTime", "startTime", "userTaskId", "taskName", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FocusViewModel extends BaseViewModel {
    private final FocusModel model = new FocusModel();
    private final MutableLiveData<String> stopStatus = new MutableLiveData<>();
    private final MutableLiveData<String> errorStatus = new MutableLiveData<>();
    private final String localId = UuidUtil.createLocalId();

    public final MutableLiveData<String> getErrorStatus() {
        return this.errorStatus;
    }

    public final String getLocalId() {
        return this.localId;
    }

    public final MutableLiveData<String> getStopStatus() {
        return this.stopStatus;
    }

    public final void stopFocus(final long duration, long endTime, long startDateTime, long startTime, String userTaskId, String taskName) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        ViewModelReqsKt.request$default(this, this.model.stopFocus(duration, endTime, startDateTime, startTime, userTaskId, taskName, this.localId), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.focus.FocusViewModel$stopFocus$1$1", f = "FocusViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00381 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final FocusViewModel this$0;

                C00381(FocusViewModel focusViewModel, Continuation<? super C00381> continuation) {
                    super(2, continuation);
                    this.this$0 = focusViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00381 c00381 = new C00381(this.this$0, continuation);
                    c00381.L$0 = obj;
                    return c00381;
                }

                @Override
                public final Object invoke(String str, Continuation<? super Unit> continuation) {
                    return ((C00381) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getStopStatus().setValue((String) this.L$0);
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
                if (0 == duration) {
                    return;
                }
                viewModelReqBuilder.success(new C00381(this, null));
                final FocusViewModel focusViewModel = this;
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
                        if (th instanceof XhNetException) {
                            focusViewModel.getErrorStatus().setValue(((XhNetException) th).getFailBean().getTip());
                            return;
                        }
                        MutableLiveData<String> errorStatus = focusViewModel.getErrorStatus();
                        String message = th.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        errorStatus.setValue(message);
                    }
                });
            }
        }, 2, null);
    }
}
