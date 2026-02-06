package com.xh.module.taskrewardstu.modules.quality.helper;

import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.base.BaseRequestModel;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.modules.quality.QualityTaskTypeEnum;
import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskTipHelper;
import com.xh.module.taskrewardstu.modules.quality.net.QualityTaskInfoRes;
import com.xh.module.taskrewardstu.modules.quality.net.QualityTaskTip;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.xh.response.libcommon.extension.FlowExtendKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.yzy.http.ApiRequestHelper;
import com.yzy.http.HttpRequestMethod;
import com.yzy.http.callback.IHttpApiRequest;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J*\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\rJ\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0002J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000eJ\u0006\u0010\u0014\u001a\u00020\u0006R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskTipHelper;", "", "()V", "curInfoRes", "Lcom/xh/module/taskrewardstu/modules/quality/net/QualityTaskInfoRes;", "clear", "", "getTip", "vm", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "type", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "success", "Lkotlin/Function1;", "Lcom/xh/module/taskrewardstu/modules/quality/net/QualityTaskTip;", "initTip", "loadTip", "Lkotlinx/coroutines/flow/Flow;", "preloadTip", "tip", "startPreload", "Model", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityTaskTipHelper {
    public static final QualityTaskTipHelper INSTANCE = new QualityTaskTipHelper();
    private static QualityTaskInfoRes curInfoRes;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u0006"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskTipHelper$Model;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "getTip", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xh/module/taskrewardstu/modules/quality/net/QualityTaskInfoRes;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Model extends BaseRequestModel {
        public static final Model INSTANCE = new Model();

        private Model() {
        }

        public final Flow<QualityTaskInfoRes> getTip() {
            return checkUserId(new Function1<Long, Flow<? extends QualityTaskInfoRes>>() {
                @Override
                public Flow<? extends QualityTaskInfoRes> invoke(Long l) {
                    return invoke(l.longValue());
                }

                public final Flow<QualityTaskInfoRes> invoke(long j) {
                    IHttpApiRequest request = QualityTaskTipHelper.Model.INSTANCE.getRequest(HttpRequestMethod.GET, "/api/v1/quality/task/info");
                    ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                    Type type = new TypeToken<QualityTaskInfoRes>() {
                    }.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                    return FlowExtendKt.catchXhNetTip(FlowKt.flow(new QualityTaskTipHelper$Model$getTip$1$invoke$$inlined$sendAsFlowWithTip$2(request, type, null)), "获取基础素养描述失败");
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u008a@"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xh/module/taskrewardstu/modules/quality/net/QualityTaskInfoRes;", "it"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskTipHelper$loadTip$1", f = "QualityTaskTipHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<QualityTaskInfoRes, Continuation<? super Flow<? extends QualityTaskInfoRes>>, Object> {
        Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/modules/quality/net/QualityTaskInfoRes;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskTipHelper$loadTip$1$1", f = "QualityTaskTipHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00661 extends SuspendLambda implements Function2<QualityTaskInfoRes, Continuation<? super Unit>, Object> {
            Object L$0;
            int label;

            C00661(Continuation<? super C00661> continuation) {
                super(2, continuation);
            }

            @Override
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00661 c00661 = new C00661(continuation);
                c00661.L$0 = obj;
                return c00661;
            }

            @Override
            public final Object invoke(QualityTaskInfoRes qualityTaskInfoRes, Continuation<? super Unit> continuation) {
                return ((C00661) create(qualityTaskInfoRes, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                QualityTaskInfoRes qualityTaskInfoRes = (QualityTaskInfoRes) this.L$0;
                QualityTaskTipHelper qualityTaskTipHelper = QualityTaskTipHelper.INSTANCE;
                QualityTaskTipHelper.curInfoRes = qualityTaskInfoRes;
                return Unit.INSTANCE;
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke2(QualityTaskInfoRes qualityTaskInfoRes, Continuation<? super Flow<QualityTaskInfoRes>> continuation) {
            return ((AnonymousClass1) create(qualityTaskInfoRes, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public Object invoke(QualityTaskInfoRes qualityTaskInfoRes, Continuation<? super Flow<? extends QualityTaskInfoRes>> continuation) {
            return invoke2(qualityTaskInfoRes, (Continuation<? super Flow<QualityTaskInfoRes>>) continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            QualityTaskInfoRes qualityTaskInfoRes = (QualityTaskInfoRes) this.L$0;
            return qualityTaskInfoRes != null ? FlowKt.flowOf(qualityTaskInfoRes) : FlowKt.onEach(Model.INSTANCE.getTip(), new C00661(null));
        }
    }

    private QualityTaskTipHelper() {
    }

    private final Flow<QualityTaskInfoRes> loadTip() {
        return FlowKt.flatMapConcat(FlowKt.flowOf(curInfoRes), new AnonymousClass1(null));
    }

    public final void clear() {
        curInfoRes = null;
    }

    public final void getTip(BaseViewModel vm, final QualityTaskTypeEnum type, final Function1<? super QualityTaskTip, Unit> success) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(success, "success");
        ViewModelReqsKt.request$default(vm, loadTip(), null, new Function1<ViewModelReqBuilder<QualityTaskInfoRes>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/modules/quality/net/QualityTaskInfoRes;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskTipHelper$getTip$1$1", f = "QualityTaskTipHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00641 extends SuspendLambda implements Function2<QualityTaskInfoRes, Continuation<? super Unit>, Object> {
                final Function1<QualityTaskTip, Unit> $success;
                final QualityTaskTypeEnum $type;
                Object L$0;
                int label;

                C00641(Function1<? super QualityTaskTip, Unit> function1, QualityTaskTypeEnum qualityTaskTypeEnum, Continuation<? super C00641> continuation) {
                    super(2, continuation);
                    this.$success = function1;
                    this.$type = qualityTaskTypeEnum;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00641 c00641 = new C00641(this.$success, this.$type, continuation);
                    c00641.L$0 = obj;
                    return c00641;
                }

                @Override
                public final Object invoke(QualityTaskInfoRes qualityTaskInfoRes, Continuation<? super Unit> continuation) {
                    return ((C00641) create(qualityTaskInfoRes, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    Object next;
                    QualityTaskTip qualityTaskTip;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    List<QualityTaskTip> data = ((QualityTaskInfoRes) this.L$0).getData();
                    if (data == null) {
                        qualityTaskTip = null;
                    } else {
                        QualityTaskTypeEnum qualityTaskTypeEnum = this.$type;
                        Iterator<T> it = data.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            int value = qualityTaskTypeEnum.getValue();
                            Integer type = ((QualityTaskTip) next).getType();
                            if (type != null && value == type.intValue()) {
                                break;
                            }
                        }
                        qualityTaskTip = (QualityTaskTip) next;
                    }
                    if (qualityTaskTip != null) {
                        this.$success.invoke(qualityTaskTip);
                    } else {
                        QualityTaskTipHelper.INSTANCE.clear();
                        ToastExtendKt.toast$default("获取提示信息失败", false, 1, (Object) null);
                    }
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<QualityTaskInfoRes> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<QualityTaskInfoRes> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00641(success, type, null));
            }
        }, 2, null);
    }

    public final void initTip(BaseViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        ViewModelReqsKt.requestNoLoading(vm, loadTip(), new Function1<ViewModelReqBuilder<QualityTaskInfoRes>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/modules/quality/net/QualityTaskInfoRes;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskTipHelper$initTip$1$1", f = "QualityTaskTipHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00651 extends SuspendLambda implements Function2<QualityTaskInfoRes, Continuation<? super Unit>, Object> {
                int label;

                C00651(Continuation<? super C00651> continuation) {
                    super(2, continuation);
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00651(continuation);
                }

                @Override
                public final Object invoke(QualityTaskInfoRes qualityTaskInfoRes, Continuation<? super Unit> continuation) {
                    return ((C00651) create(qualityTaskInfoRes, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    QualityTaskTipHelper.INSTANCE.startPreload();
                    return Unit.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xh/module/taskrewardstu/modules/quality/net/QualityTaskInfoRes;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskTipHelper$initTip$1$2", f = "QualityTaskTipHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super QualityTaskInfoRes>, Throwable, Continuation<? super Unit>, Object> {
                int label;

                AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                    super(3, continuation);
                }

                @Override
                public final Object invoke(FlowCollector<? super QualityTaskInfoRes> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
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

            @Override
            public Unit invoke(ViewModelReqBuilder<QualityTaskInfoRes> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<QualityTaskInfoRes> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$requestNoLoading");
                viewModelReqBuilder.success(new C00651(null));
                viewModelReqBuilder.m282catch(new AnonymousClass2(null));
            }
        });
    }

    public final void preloadTip(QualityTaskTip tip) {
        Intrinsics.checkNotNullParameter(tip, "tip");
        String pictureUrl = tip.getPictureUrl();
        if (pictureUrl == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Result.m1512constructorimpl(Glide.with(XhBaseApplication.mContext).load(pictureUrl).priority(Priority.HIGH).diskCacheStrategy(DiskCacheStrategy.SOURCE).preload());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void startPreload() {
        List<QualityTaskTip> data;
        try {
            Result.Companion companion = Result.INSTANCE;
            QualityTaskInfoRes qualityTaskInfoRes = curInfoRes;
            Unit unit = null;
            if (qualityTaskInfoRes != null && (data = qualityTaskInfoRes.getData()) != null) {
                Iterator<T> it = data.iterator();
                while (it.hasNext()) {
                    INSTANCE.preloadTip((QualityTaskTip) it.next());
                }
                unit = Unit.INSTANCE;
            }
            Result.m1512constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }
}
