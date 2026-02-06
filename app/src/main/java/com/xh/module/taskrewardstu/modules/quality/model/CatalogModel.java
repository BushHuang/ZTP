package com.xh.module.taskrewardstu.modules.quality.model;

import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.base.BaseRequestModel;
import com.xh.module.taskrewardstu.modules.quality.net.QualityBook;
import com.xh.response.libcommon.extension.FlowExtendKt;
import com.yzy.http.ApiRequestHelper;
import com.yzy.http.HttpRequestMethod;
import com.yzy.http.callback.IHttpApiRequest;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J<\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/model/CatalogModel;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "getQualityCatalog", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xh/module/taskrewardstu/modules/quality/net/QualityBook;", "params", "", "", "", "select", "", "supAll", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CatalogModel extends BaseRequestModel {
    public static Flow getQualityCatalog$default(CatalogModel catalogModel, Map map, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return catalogModel.getQualityCatalog(map, list, z);
    }

    public final Flow<QualityBook> getQualityCatalog(Map<String, Object> params, final List<String> select, final boolean supAll) {
        Intrinsics.checkNotNullParameter(params, "params");
        IHttpApiRequest iHttpApiRequestAddParams = getRequest(HttpRequestMethod.GET, "/api/v2/quality/catalog/list").addParams(params);
        ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
        Type type = new TypeToken<QualityBook>() {
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
        final Flow flowCatchXhNetTip = FlowExtendKt.catchXhNetTip(FlowKt.flow(new CatalogModel$getQualityCatalog$$inlined$sendAsFlowWithTip$2(iHttpApiRequestAddParams, type, null)), "获取目录失败");
        return FlowKt.flowOn(new Flow<QualityBook>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final List $select$inlined;
                final boolean $supAll$inlined;
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.model.CatalogModel$getQualityCatalog$$inlined$map$1$2", f = "CatalogModel.kt", i = {}, l = {225}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector, List list, boolean z) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$select$inlined = list;
                    this.$supAll$inlined = z;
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
                        QualityBook qualityBook = (QualityBook) obj;
                        qualityBook.handleWarp(this.$select$inlined, this.$supAll$inlined);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(qualityBook, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super QualityBook> flowCollector, Continuation continuation) {
                Object objCollect = flowCatchXhNetTip.collect(new AnonymousClass2(flowCollector, select, supAll), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, Dispatchers.getIO());
    }
}
