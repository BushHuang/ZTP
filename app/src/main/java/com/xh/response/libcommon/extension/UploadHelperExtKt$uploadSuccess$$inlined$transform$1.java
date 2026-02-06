package com.xh.response.libcommon.extension;

import com.xh.response.libcommon.exception.CustomException;
import com.xh.response.libcommon.exception.CustomExceptionKt;
import com.xh.response.libcommon.http.upload.UploadHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0004H\u008a@¨\u0006\u0005"}, d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xh.response.libcommon.extension.UploadHelperExtKt$uploadSuccess$$inlined$transform$1", f = "UploadHelperExt.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
public final class UploadHelperExtKt$uploadSuccess$$inlined$transform$1<R> extends SuspendLambda implements Function2<FlowCollector<? super List<? extends R>>, Continuation<? super Unit>, Object> {
    final Function3 $block$inlined;
    final List $localPaths$inlined;
    final Flow $this_transform;
    private Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1$1"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class AnonymousClass1<T> implements FlowCollector, SuspendFunction {
        final FlowCollector<List<? extends R>> $$this$flow;
        final Function3 $block$inlined;
        final List $localPaths$inlined;

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xh.response.libcommon.extension.UploadHelperExtKt$uploadSuccess$$inlined$transform$1$1", f = "UploadHelperExt.kt", i = {}, l = {227}, m = "emit", n = {}, s = {})
        public static final class C01091 extends ContinuationImpl {
            int label;
            Object result;

            public C01091(Continuation continuation) {
                super(continuation);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        public AnonymousClass1(FlowCollector flowCollector, List list, Function3 function3) {
            this.$localPaths$inlined = list;
            this.$block$inlined = function3;
            this.$$this$flow = flowCollector;
        }

        @Override
        public final Object emit(T t, Continuation<? super Unit> continuation) throws CustomException {
            C01091 c01091;
            if (continuation instanceof C01091) {
                c01091 = (C01091) continuation;
                if ((c01091.label & Integer.MIN_VALUE) != 0) {
                    c01091.label -= Integer.MIN_VALUE;
                } else {
                    c01091 = new C01091(continuation);
                }
            }
            Object obj = c01091.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = c01091.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector<List<? extends R>> flowCollector = this.$$this$flow;
                List<UploadHelper.UploadResult.SuccessFile> files = ((UploadHelper.UploadResult.Success) t).getFiles();
                if (files.size() != this.$localPaths$inlined.size()) {
                    CustomExceptionKt.customError("文件上传数量不匹配");
                    throw new KotlinNothingValueException();
                }
                List list = this.$localPaths$inlined;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                int i2 = 0;
                for (T t2 : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(this.$block$inlined.invoke(Boxing.boxInt(i2), (String) t2, files.get(i2)));
                    i2 = i3;
                }
                c01091.label = 1;
                if (flowCollector.emit(arrayList, c01091) == coroutine_suspended) {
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

    public UploadHelperExtKt$uploadSuccess$$inlined$transform$1(Flow flow, Continuation continuation, List list, Function3 function3) {
        super(2, continuation);
        this.$this_transform = flow;
        this.$localPaths$inlined = list;
        this.$block$inlined = function3;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UploadHelperExtKt$uploadSuccess$$inlined$transform$1 uploadHelperExtKt$uploadSuccess$$inlined$transform$1 = new UploadHelperExtKt$uploadSuccess$$inlined$transform$1(this.$this_transform, continuation, this.$localPaths$inlined, this.$block$inlined);
        uploadHelperExtKt$uploadSuccess$$inlined$transform$1.L$0 = obj;
        return uploadHelperExtKt$uploadSuccess$$inlined$transform$1;
    }

    @Override
    public final Object invoke(FlowCollector<? super List<? extends R>> flowCollector, Continuation<? super Unit> continuation) {
        return ((UploadHelperExtKt$uploadSuccess$$inlined$transform$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            this.label = 1;
            if (this.$this_transform.collect(new AnonymousClass1(flowCollector, this.$localPaths$inlined, this.$block$inlined), this) == coroutine_suspended) {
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
