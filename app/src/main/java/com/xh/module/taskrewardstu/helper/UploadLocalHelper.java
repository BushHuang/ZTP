package com.xh.module.taskrewardstu.helper;

import com.xh.response.libcommon.extension.DateExtendKt;
import com.xh.response.libcommon.extension.UploadHelperExtKt;
import com.xh.response.libcommon.http.upload.UploadHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J8\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004J8\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¨\u0006\u000f"}, d2 = {"Lcom/xh/module/taskrewardstu/helper/UploadLocalHelper;", "", "()V", "getAliYunExtraPath", "", "", "upload", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult;", "localPaths", "", "jsonParams", "aliYunExtraPath", "uploadWithSuccess", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult$Success;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UploadLocalHelper {
    public static final UploadLocalHelper INSTANCE = new UploadLocalHelper();

    private UploadLocalHelper() {
    }

    private final List<String> getAliYunExtraPath() {
        return CollectionsKt.arrayListOf("task-reward", DateExtendKt.formatToNowDateStr("yyyyMMdd"));
    }

    public static Flow upload$default(UploadLocalHelper uploadLocalHelper, List list, String str, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "{\"timeout\":30000}";
        }
        if ((i & 4) != 0) {
            list2 = uploadLocalHelper.getAliYunExtraPath();
        }
        return uploadLocalHelper.upload(list, str, list2);
    }

    public static Flow uploadWithSuccess$default(UploadLocalHelper uploadLocalHelper, List list, String str, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "{\"timeout\":30000}";
        }
        if ((i & 4) != 0) {
            list2 = uploadLocalHelper.getAliYunExtraPath();
        }
        return uploadLocalHelper.uploadWithSuccess(list, str, list2);
    }

    public final Flow<UploadHelper.UploadResult> upload(List<String> localPaths, String jsonParams, List<String> aliYunExtraPath) {
        Intrinsics.checkNotNullParameter(localPaths, "localPaths");
        return UploadHelper.INSTANCE.upload(localPaths, jsonParams, aliYunExtraPath);
    }

    public final Flow<UploadHelper.UploadResult.Success> uploadWithSuccess(List<String> localPaths, String jsonParams, List<String> aliYunExtraPath) {
        Intrinsics.checkNotNullParameter(localPaths, "localPaths");
        final Flow<UploadHelper.UploadResult> flowUploadThrowFailed = UploadHelperExtKt.uploadThrowFailed(UploadHelper.INSTANCE.upload(localPaths, jsonParams, aliYunExtraPath));
        return (Flow) new Flow<Object>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2", "kotlinx/coroutines/flow/FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xh.module.taskrewardstu.helper.UploadLocalHelper$uploadWithSuccess$$inlined$filterIsInstance$1$2", f = "UploadLocalHelper.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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
                        if (obj instanceof UploadHelper.UploadResult.Success) {
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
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
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = flowUploadThrowFailed.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }
}
