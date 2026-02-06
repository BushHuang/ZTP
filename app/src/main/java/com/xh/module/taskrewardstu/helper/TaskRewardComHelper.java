package com.xh.module.taskrewardstu.helper;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.base.BaseRequestModel;
import com.xh.module.taskrewardstu.helper.TaskRewardComHelper;
import com.xh.module.taskrewardstu.http.response.TakeH5UrlResponse;
import com.xh.module.taskrewardstu.modules.RouterManager;
import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.xh.response.libcommon.exception.CustomException;
import com.xh.response.libcommon.exception.CustomExceptionKt;
import com.xh.response.libcommon.extension.FlowExtendKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.yzy.http.ApiRequestHelper;
import com.yzy.http.HttpRequestMethod;
import com.yzy.http.callback.IHttpApiRequest;
import java.lang.reflect.Type;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/helper/TaskRewardComHelper;", "", "()V", "openTreasure", "", "context", "Landroid/content/Context;", "viewModel", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "Treasure", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskRewardComHelper {
    public static final TaskRewardComHelper INSTANCE = new TaskRewardComHelper();

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\nJ2\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\fJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/xh/module/taskrewardstu/helper/TaskRewardComHelper$Treasure;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "treasureUrl", "", "loadUrl", "", "viewModel", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "call", "Lkotlin/Function1;", "errorCall", "Lkotlin/Function0;", "loadUrlFromNet", "Lkotlinx/coroutines/flow/Flow;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Treasure extends BaseRequestModel {
        public static final Treasure INSTANCE = new Treasure();
        private static String treasureUrl;

        private Treasure() {
        }

        public static void loadUrl$default(Treasure treasure, LibBaseViewModel libBaseViewModel, Function1 function1, Function0 function0, int i, Object obj) {
            if ((i & 4) != 0) {
                function0 = new Function0<Unit>() {
                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                    }
                };
            }
            treasure.loadUrl(libBaseViewModel, function1, function0);
        }

        public final void loadUrl(LibBaseViewModel viewModel, final Function1<? super String, Unit> call) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(call, "call");
            String str = treasureUrl;
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                ViewModelReqsKt.request$default(viewModel, loadUrlFromNet(), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
                    @DebugMetadata(c = "com.xh.module.taskrewardstu.helper.TaskRewardComHelper$Treasure$loadUrl$1$1", f = "TaskRewardComHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                        final Function1<String, Unit> $call;
                        Object L$0;
                        int label;

                        AnonymousClass1(Function1<? super String, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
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
                            String str = (String) this.L$0;
                            TaskRewardComHelper.Treasure treasure = TaskRewardComHelper.Treasure.INSTANCE;
                            TaskRewardComHelper.Treasure.treasureUrl = str;
                            this.$call.invoke(str);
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
                        viewModelReqBuilder.success(new AnonymousClass1(call, null));
                    }
                }, 2, null);
            } else {
                call.invoke(str);
            }
        }

        public final void loadUrl(LibBaseViewModel viewModel, final Function1<? super String, Unit> call, final Function0<Unit> errorCall) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(errorCall, "errorCall");
            String str = treasureUrl;
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                ViewModelReqsKt.request$default(viewModel, loadUrlFromNet(), null, new Function1<ViewModelReqBuilder<String>, Unit>() {

                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
                    @DebugMetadata(c = "com.xh.module.taskrewardstu.helper.TaskRewardComHelper$Treasure$loadUrl$3$1", f = "TaskRewardComHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                        final Function1<String, Unit> $call;
                        Object L$0;
                        int label;

                        AnonymousClass1(Function1<? super String, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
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
                            String str = (String) this.L$0;
                            TaskRewardComHelper.Treasure treasure = TaskRewardComHelper.Treasure.INSTANCE;
                            TaskRewardComHelper.Treasure.treasureUrl = str;
                            this.$call.invoke(str);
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
                        viewModelReqBuilder.success(new AnonymousClass1(call, null));
                        final Function0<Unit> function0 = errorCall;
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
                                function0.invoke();
                            }
                        });
                    }
                }, 2, null);
            } else {
                call.invoke(str);
            }
        }

        public final Flow<String> loadUrlFromNet() {
            final Flow flowCheckUserId = checkUserId(new Function1<Long, Flow<? extends TakeH5UrlResponse>>() {
                @Override
                public Flow<? extends TakeH5UrlResponse> invoke(Long l) {
                    return invoke(l.longValue());
                }

                public final Flow<TakeH5UrlResponse> invoke(long j) {
                    IHttpApiRequest request = TaskRewardComHelper.Treasure.INSTANCE.getRequest(HttpRequestMethod.GET, "/api/v1/configure/users/" + j + "/h5/url");
                    ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                    Type type = new TypeToken<TakeH5UrlResponse>() {
                    }.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                    return FlowExtendKt.catchXhNetTip(FlowKt.flow(new TaskRewardComHelper$Treasure$loadUrlFromNet$1$invoke$$inlined$sendAsFlowWithTip$2(request, type, null)), "获取宝库地址失败");
                }
            });
            return new Flow<String>() {

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                    final FlowCollector $this_unsafeFlow;

                    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                    @DebugMetadata(c = "com.xh.module.taskrewardstu.helper.TaskRewardComHelper$Treasure$loadUrlFromNet$$inlined$map$1$2", f = "TaskRewardComHelper.kt", i = {}, l = {228}, m = "emit", n = {}, s = {})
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
                    public final Object emit(Object obj, Continuation continuation) throws CustomException {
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
                            String url$default = TakeH5UrlResponse.getUrl$default((TakeH5UrlResponse) obj, 0, 1, null);
                            String str = url$default;
                            if (str == null || str.length() == 0) {
                                CustomExceptionKt.customError("获取宝库地址失败");
                                throw new KotlinNothingValueException();
                            }
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(url$default, anonymousClass1) == coroutine_suspended) {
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
                public Object collect(FlowCollector<? super String> flowCollector, Continuation continuation) {
                    Object objCollect = flowCheckUserId.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
        }
    }

    private TaskRewardComHelper() {
    }

    public final void openTreasure(Context context, LibBaseViewModel viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Treasure.INSTANCE.loadUrl(viewModel, new Function1<String, Unit>() {
            @Override
            public Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            public final void invoke2(String str) {
                Intrinsics.checkNotNullParameter(str, "it");
                if (str.length() == 0) {
                    ToastExtendKt.toast$default("宝物地址获取失败", false, 1, (Object) null);
                } else {
                    RouterManager.INSTANCE.openTreasure(str);
                }
            }
        });
    }
}
