package com.xh.response.libcommon.extension;

import androidx.lifecycle.MutableLiveData;
import com.xh.response.libcommon.exception.CustomException;
import com.xh.response.libcommon.exception.CustomExceptionKt;
import com.xh.response.libcommon.exception.XHUploadException;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a$\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u001a\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001*\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a}\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u00070\u0001\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072K\u0010\u000b\u001aG\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u0002H\b0\f\u001aq\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072K\u0010\u000b\u001aG\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00140\f\u001a\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0016"}, d2 = {"uploadLoading", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult;", "result", "Landroidx/lifecycle/MutableLiveData;", "uploadSuccess", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult$Success;", "", "R", "localPaths", "", "block", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "index", "localPath", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult$SuccessFile;", "uploadSuccessEach", "", "uploadThrowFailed", "libcommon_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class UploadHelperExtKt {

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.extension.UploadHelperExtKt$uploadLoading$1", f = "UploadHelperExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<UploadHelper.UploadResult, Continuation<? super Unit>, Object> {
        final MutableLiveData<UploadHelper.UploadResult> $result;
        Object L$0;
        int label;

        AnonymousClass1(MutableLiveData<UploadHelper.UploadResult> mutableLiveData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$result = mutableLiveData;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$result, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(UploadHelper.UploadResult uploadResult, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(uploadResult, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$result.setValue((UploadHelper.UploadResult) this.L$0);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult$Success;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.extension.UploadHelperExtKt$uploadSuccessEach$1", f = "UploadHelperExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<UploadHelper.UploadResult.Success, Continuation<? super Unit>, Object> {
        final Function3<Integer, String, UploadHelper.UploadResult.SuccessFile, Unit> $block;
        final List<String> $localPaths;
        Object L$0;
        int label;

        AnonymousClass1(List<String> list, Function3<? super Integer, ? super String, ? super UploadHelper.UploadResult.SuccessFile, Unit> function3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$localPaths = list;
            this.$block = function3;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$localPaths, this.$block, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(UploadHelper.UploadResult.Success success, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(success, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws CustomException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<UploadHelper.UploadResult.SuccessFile> files = ((UploadHelper.UploadResult.Success) this.L$0).getFiles();
            if (files.size() != this.$localPaths.size()) {
                CustomExceptionKt.customError("文件上传数量不匹配");
                throw new KotlinNothingValueException();
            }
            List<String> list = this.$localPaths;
            Function3<Integer, String, UploadHelper.UploadResult.SuccessFile, Unit> function3 = this.$block;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object obj2 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                UploadHelper.UploadResult.SuccessFile successFile = files.get(i);
                function3.invoke(Boxing.boxInt(i), (String) obj2, successFile);
                arrayList.add(Unit.INSTANCE);
                i = i2;
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.response.libcommon.extension.UploadHelperExtKt$uploadThrowFailed$1", f = "UploadHelperExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<UploadHelper.UploadResult, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(UploadHelper.UploadResult uploadResult, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(uploadResult, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws XHUploadException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UploadHelper.UploadResult uploadResult = (UploadHelper.UploadResult) this.L$0;
            if (!(uploadResult instanceof UploadHelper.UploadResult.Failed)) {
                return Unit.INSTANCE;
            }
            UploadHelper.UploadResult.Failed failed = (UploadHelper.UploadResult.Failed) uploadResult;
            throw new XHUploadException(failed.getCode(), failed.getMsg(), failed.isMultiFile());
        }
    }

    public static final Flow<UploadHelper.UploadResult> uploadLoading(Flow<? extends UploadHelper.UploadResult> flow, MutableLiveData<UploadHelper.UploadResult> mutableLiveData) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(mutableLiveData, "result");
        return FlowKt.onEach(flow, new AnonymousClass1(mutableLiveData, null));
    }

    public static final Flow<UploadHelper.UploadResult.Success> uploadSuccess(final Flow<? extends UploadHelper.UploadResult> flow) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        return (Flow) new Flow<Object>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2", "kotlinx/coroutines/flow/FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xh.response.libcommon.extension.UploadHelperExtKt$uploadSuccess$$inlined$filterIsInstance$1$2", f = "UploadHelperExt.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public static final <R> Flow<List<R>> uploadSuccess(Flow<? extends UploadHelper.UploadResult> flow, List<String> list, Function3<? super Integer, ? super String, ? super UploadHelper.UploadResult.SuccessFile, ? extends R> function3) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(list, "localPaths");
        Intrinsics.checkNotNullParameter(function3, "block");
        return FlowKt.flow(new UploadHelperExtKt$uploadSuccess$$inlined$transform$1(uploadSuccess(flow), null, list, function3));
    }

    public static final Flow<UploadHelper.UploadResult.Success> uploadSuccessEach(Flow<? extends UploadHelper.UploadResult> flow, List<String> list, Function3<? super Integer, ? super String, ? super UploadHelper.UploadResult.SuccessFile, Unit> function3) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(list, "localPaths");
        Intrinsics.checkNotNullParameter(function3, "block");
        return FlowKt.onEach(uploadSuccess(flow), new AnonymousClass1(list, function3, null));
    }

    public static final Flow<UploadHelper.UploadResult> uploadThrowFailed(Flow<? extends UploadHelper.UploadResult> flow) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        return FlowKt.onEach(flow, new AnonymousClass1(null));
    }
}
