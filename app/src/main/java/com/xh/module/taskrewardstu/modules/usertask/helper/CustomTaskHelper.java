package com.xh.module.taskrewardstu.modules.usertask.helper;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.base.BaseRequestModel;
import com.xh.module.taskrewardstu.modules.usertask.bean.ConfigureResponse;
import com.xh.module.taskrewardstu.modules.usertask.bean.TaskLabelInfo;
import com.xh.module.taskrewardstu.modules.usertask.bean.UserTaskBean;
import com.xh.module.taskrewardstu.modules.usertask.dialog.AddCustomTaskDialog;
import com.xh.module.taskrewardstu.modules.usertask.dialog.OnAddCustomTaskCallBack;
import com.xh.module.taskrewardstu.modules.usertask.helper.CustomTaskHelper;
import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.xh.response.libcommon.extension.FlowExtendKt;
import com.yzy.http.ApiRequestHelper;
import com.yzy.http.HttpRequestMethod;
import com.yzy.http.callback.IHttpApiRequest;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\u000e"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/helper/CustomTaskHelper;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "showAddCustomTask", "", "context", "Landroid/content/Context;", "viewModel", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "taskBean", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/UserTaskBean;", "onAddCustomTaskCallBack", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnAddCustomTaskCallBack;", "Label", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CustomTaskHelper extends BaseRequestModel {
    public static final CustomTaskHelper INSTANCE = new CustomTaskHelper();

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00070\u000bJ\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\rR\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/helper/CustomTaskHelper$Label;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "taskLabelInfo", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/TaskLabelInfo;", "loadLabel", "", "viewModel", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "call", "Lkotlin/Function1;", "loadLabelFromNet", "Lkotlinx/coroutines/flow/Flow;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Label extends BaseRequestModel {
        public static final Label INSTANCE = new Label();
        private static List<TaskLabelInfo> taskLabelInfo;

        private Label() {
        }

        public final void loadLabel(LibBaseViewModel viewModel, final Function1<? super List<TaskLabelInfo>, Unit> call) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(call, "call");
            List<TaskLabelInfo> list = taskLabelInfo;
            if (list != null) {
                call.invoke(list);
            } else {
                ViewModelReqsKt.request$default(viewModel, loadLabelFromNet(), null, new Function1<ViewModelReqBuilder<List<? extends TaskLabelInfo>>, Unit>() {

                    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "", "Lcom/xh/module/taskrewardstu/modules/usertask/bean/TaskLabelInfo;"}, k = 3, mv = {1, 6, 0}, xi = 48)
                    @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.usertask.helper.CustomTaskHelper$Label$loadLabel$1$1", f = "CustomTaskHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends TaskLabelInfo>, Continuation<? super Unit>, Object> {
                        final Function1<List<TaskLabelInfo>, Unit> $call;
                        Object L$0;
                        int label;

                        AnonymousClass1(Function1<? super List<TaskLabelInfo>, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$call = function1;
                        }

                        @Override
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$call, continuation);
                            anonymousClass1.L$0 = obj;
                            return anonymousClass1;
                        }

                        @Override
                        public Object invoke(List<? extends TaskLabelInfo> list, Continuation<? super Unit> continuation) {
                            return invoke2((List<TaskLabelInfo>) list, continuation);
                        }

                        public final Object invoke2(List<TaskLabelInfo> list, Continuation<? super Unit> continuation) {
                            return ((AnonymousClass1) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            List<TaskLabelInfo> list = (List) this.L$0;
                            CustomTaskHelper.Label label = CustomTaskHelper.Label.INSTANCE;
                            CustomTaskHelper.Label.taskLabelInfo = list;
                            this.$call.invoke(list);
                            return Unit.INSTANCE;
                        }
                    }

                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(ViewModelReqBuilder<List<? extends TaskLabelInfo>> viewModelReqBuilder) {
                        invoke2((ViewModelReqBuilder<List<TaskLabelInfo>>) viewModelReqBuilder);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(ViewModelReqBuilder<List<TaskLabelInfo>> viewModelReqBuilder) {
                        Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                        viewModelReqBuilder.success(new AnonymousClass1(call, null));
                    }
                }, 2, null);
            }
        }

        public final Flow<List<TaskLabelInfo>> loadLabelFromNet() {
            final Flow flowCheckUserId = checkUserId(new Function1<Long, Flow<? extends ConfigureResponse>>() {
                @Override
                public Flow<? extends ConfigureResponse> invoke(Long l) {
                    return invoke(l.longValue());
                }

                public final Flow<ConfigureResponse> invoke(long j) {
                    IHttpApiRequest request = CustomTaskHelper.Label.INSTANCE.getRequest(HttpRequestMethod.GET, "/api/v1/configure/users/" + j + "/system/config");
                    ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                    Type type = new TypeToken<ConfigureResponse>() {
                    }.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                    return FlowExtendKt.catchXhNetTip(FlowKt.flow(new CustomTaskHelper$Label$loadLabelFromNet$1$invoke$$inlined$sendAsFlowWithTip$2(request, type, null)), "获取分类失败");
                }
            });
            return (Flow) new Flow<List<? extends TaskLabelInfo>>() {

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                    final FlowCollector $this_unsafeFlow;

                    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                    @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.usertask.helper.CustomTaskHelper$Label$loadLabelFromNet$$inlined$map$1$2", f = "CustomTaskHelper.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.$this_unsafeFlow = flowCollector;
                    }

                    @Override
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label -= Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = anonymousClass1.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj2);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            ArrayList taskLabelInfoList = ((ConfigureResponse) obj).getTaskLabelInfoList();
                            if (taskLabelInfoList == null) {
                                taskLabelInfoList = new ArrayList();
                            }
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(taskLabelInfoList, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override
                public Object collect(FlowCollector<? super List<? extends TaskLabelInfo>> flowCollector, Continuation continuation) {
                    Object objCollect = flowCheckUserId.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
        }
    }

    private CustomTaskHelper() {
    }

    public final void showAddCustomTask(final Context context, LibBaseViewModel viewModel, final UserTaskBean taskBean, final OnAddCustomTaskCallBack onAddCustomTaskCallBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(taskBean, "taskBean");
        Intrinsics.checkNotNullParameter(onAddCustomTaskCallBack, "onAddCustomTaskCallBack");
        Label.INSTANCE.loadLabel(viewModel, new Function1<List<? extends TaskLabelInfo>, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(List<? extends TaskLabelInfo> list) {
                invoke2((List<TaskLabelInfo>) list);
                return Unit.INSTANCE;
            }

            public final void invoke2(List<TaskLabelInfo> list) {
                Intrinsics.checkNotNullParameter(list, "it");
                Context context2 = context;
                UserTaskBean userTaskBean = taskBean;
                OnAddCustomTaskCallBack onAddCustomTaskCallBack2 = onAddCustomTaskCallBack;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    new AddCustomTaskDialog(context2, list, userTaskBean, onAddCustomTaskCallBack2).show();
                    Result.m1512constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m1512constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }
}
