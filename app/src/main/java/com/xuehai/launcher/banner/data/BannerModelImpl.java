package com.xuehai.launcher.banner.data;

import com.xuehai.launcher.common.data.entity.Banner;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.model.BannerModel;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.ext.UtilExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u000bH\u0016J\u001c\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/banner/data/BannerModelImpl;", "Lcom/xuehai/launcher/common/model/BannerModel;", "()V", "local", "Lcom/xuehai/launcher/banner/data/BannerLocalDataSource;", "remote", "Lcom/xuehai/launcher/banner/data/BannerRemoteDataSource;", "getBanners", "", "Lcom/xuehai/launcher/common/data/entity/Banner;", "observerBanners", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "refresh", "Lkotlinx/coroutines/flow/Flow;", "modeId", "", "Companion", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BannerModelImpl implements BannerModel {

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<MutableSharedFlow<List<Banner>>> _banners$delegate = LazyKt.lazy(new Function0<MutableSharedFlow<List<? extends Banner>>>() {
        @Override
        public final MutableSharedFlow<List<? extends Banner>> invoke() {
            return SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        }
    });
    private final BannerLocalDataSource local = new BannerLocalDataSource();
    private final BannerRemoteDataSource remote = new BannerRemoteDataSource();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R'\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/banner/data/BannerModelImpl$Companion;", "", "()V", "_banners", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "Lcom/xuehai/launcher/common/data/entity/Banner;", "get_banners", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "_banners$delegate", "Lkotlin/Lazy;", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final MutableSharedFlow<List<Banner>> get_banners() {
            return (MutableSharedFlow) BannerModelImpl._banners$delegate.getValue();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/xuehai/launcher/common/data/entity/Banner;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.banner.data.BannerModelImpl$refresh$2", f = "BannerModelImpl.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends Banner>>, Throwable, Continuation<? super Unit>, Object> {
        private Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override
        public Object invoke(FlowCollector<? super List<? extends Banner>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<Banner>>) flowCollector, th, continuation);
        }

        public final Object invoke2(FlowCollector<? super List<Banner>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = flowCollector;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                MyLog.w("[Lc]::App", "刷新轮播图发生异常！");
                this.label = 1;
                if (flowCollector.emit(CollectionsKt.emptyList(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override
    public List<Banner> getBanners() {
        List<Banner> banners = INSTANCE.get_banners().getReplayCache().isEmpty() ^ true ? (List) CollectionsKt.last((List) INSTANCE.get_banners().getReplayCache()) : this.local.getBanners();
        if (banners == null || !(!banners.isEmpty())) {
            return CollectionsKt.listOf(new Banner(-1L, -1, "", "", "", null, null, 96, null));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : banners) {
            if (((Banner) obj).isTypeValid()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override
    public MutableSharedFlow<List<Banner>> observerBanners() {
        return INSTANCE.get_banners();
    }

    @Override
    public Flow<List<Banner>> refresh(long modeId) {
        final Flow<LResponse> flowRefresh = this.remote.refresh(SessionData.getUserId(), modeId);
        return FlowKt.m2971catch(new Flow<List<? extends Banner>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;
                final BannerModelImpl this$0;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.banner.data.BannerModelImpl$refresh$$inlined$map$1$2", f = "BannerModelImpl.kt", i = {0}, l = {229, 225}, m = "emit", n = {"banners"}, s = {"L$1"})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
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

                public AnonymousClass2(FlowCollector flowCollector, BannerModelImpl bannerModelImpl) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = bannerModelImpl;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    FlowCollector flowCollector;
                    List listEmptyList;
                    List list;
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
                        flowCollector = this.$this_unsafeFlow;
                        LResponse lResponse = (LResponse) obj;
                        if (!lResponse.isSuccessful()) {
                            MyLog.w("[Lc]::App", "刷新轮播图失败！");
                            listEmptyList = CollectionsKt.emptyList();
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.label = 2;
                            if (flowCollector.emit(listEmptyList, anonymousClass1) == coroutine_suspended) {
                            }
                            return Unit.INSTANCE;
                        }
                        listEmptyList = UtilExtKt.parseJsonToList(lResponse.getResponseBody(), Banner.class);
                        if (listEmptyList != null) {
                            this.this$0.local.saveBanners(lResponse.getResponseBody());
                            MutableSharedFlow mutableSharedFlow = BannerModelImpl.INSTANCE.get_banners();
                            ArrayList arrayList = new ArrayList();
                            for (T t : listEmptyList) {
                                if (((Banner) t).isTypeValid()) {
                                    arrayList.add(t);
                                }
                            }
                            anonymousClass1.L$0 = flowCollector;
                            anonymousClass1.L$1 = listEmptyList;
                            anonymousClass1.label = 1;
                            if (mutableSharedFlow.emit(arrayList, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            list = listEmptyList;
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 2;
                        if (flowCollector.emit(listEmptyList, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                        return Unit.INSTANCE;
                    }
                    list = (List) anonymousClass1.L$1;
                    flowCollector = (FlowCollector) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    listEmptyList = list;
                    if (listEmptyList == null) {
                    }
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                    if (flowCollector.emit(listEmptyList, anonymousClass1) == coroutine_suspended) {
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super List<? extends Banner>> flowCollector, Continuation continuation) {
                Object objCollect = flowRefresh.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new AnonymousClass2(null));
    }
}
