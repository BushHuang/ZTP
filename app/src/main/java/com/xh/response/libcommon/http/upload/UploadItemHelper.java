package com.xh.response.libcommon.http.upload;

import com.xh.response.libcommon.extension.UploadHelperExtKt;
import com.xh.response.libcommon.http.upload.UploadHelper;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JM\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2'\b\u0002\u0010\u000b\u001a!\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0004\u0018\u00010\f¢\u0006\u0002\b\u000eJS\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2'\b\u0002\u0010\u000b\u001a!\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0004\u0018\u00010\f¢\u0006\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/xh/response/libcommon/http/upload/UploadItemHelper;", "", "()V", "upload", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult$Success;", "itemList", "", "Lcom/xh/response/libcommon/http/upload/IUploadItem;", "withError", "", "block", "Lkotlin/Function1;", "Lcom/xh/response/libcommon/http/upload/UploadHelper$UploadResult;", "Lkotlin/ExtensionFunctionType;", "uploadWithList", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UploadItemHelper {
    public static final UploadItemHelper INSTANCE = new UploadItemHelper();

    private UploadItemHelper() {
    }

    public static Flow upload$default(UploadItemHelper uploadItemHelper, List list, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        return uploadItemHelper.upload(list, z, function1);
    }

    public static Flow uploadWithList$default(UploadItemHelper uploadItemHelper, List list, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        return uploadItemHelper.uploadWithList(list, z, function1);
    }

    public final Flow<UploadHelper.UploadResult.Success> upload(List<? extends IUploadItem> itemList, boolean withError, Function1<? super Flow<? extends UploadHelper.UploadResult>, ? extends Flow<? extends UploadHelper.UploadResult>> block) {
        Flow<UploadHelper.UploadResult> flow;
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        UploadHelper.UploadResult.Success success = new UploadHelper.UploadResult.Success(-1, new ArrayList(), false);
        if (itemList.isEmpty()) {
            return FlowKt.flowOf(success);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : itemList) {
            if (((IUploadItem) obj).isICanUpload()) {
                arrayList.add(obj);
            }
        }
        final ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return FlowKt.flowOf(success);
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(((IUploadItem) it.next()).getILocalPath());
        }
        ArrayList arrayList5 = arrayList4;
        Flow<UploadHelper.UploadResult> flowUpload$default = UploadHelper.upload$default(UploadHelper.INSTANCE, arrayList5, null, null, 6, null);
        if (withError) {
            flowUpload$default = UploadHelperExtKt.uploadThrowFailed(flowUpload$default);
        }
        if (block != null && (flow = (Flow) block.invoke(flowUpload$default)) != null) {
            flowUpload$default = flow;
        }
        return UploadHelperExtKt.uploadSuccessEach(flowUpload$default, arrayList5, new Function3<Integer, String, UploadHelper.UploadResult.SuccessFile, Unit>() {
            {
                super(3);
            }

            @Override
            public Unit invoke(Integer num, String str, UploadHelper.UploadResult.SuccessFile successFile) {
                invoke(num.intValue(), str, successFile);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, String str, UploadHelper.UploadResult.SuccessFile successFile) {
                Intrinsics.checkNotNullParameter(str, "$noName_1");
                Intrinsics.checkNotNullParameter(successFile, "uploadSuccess");
                IUploadItem iUploadItem = (IUploadItem) CollectionsKt.getOrNull(arrayList2, i);
                if (iUploadItem == null) {
                    return;
                }
                iUploadItem.setIServerPath(successFile.getUrl());
            }
        });
    }

    public final Flow<List<IUploadItem>> uploadWithList(final List<? extends IUploadItem> itemList, boolean withError, Function1<? super Flow<? extends UploadHelper.UploadResult>, ? extends Flow<? extends UploadHelper.UploadResult>> block) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        final Flow<UploadHelper.UploadResult.Success> flowUpload = upload(itemList, withError, block);
        return (Flow) new Flow<List<? extends IUploadItem>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final List $itemList$inlined;
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xh.response.libcommon.http.upload.UploadItemHelper$uploadWithList$$inlined$map$1$2", f = "UploadItemHelper.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector, List list) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$itemList$inlined = list;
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
                        List list = this.$itemList$inlined;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(list, anonymousClass1) == coroutine_suspended) {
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
            public Object collect(FlowCollector<? super List<? extends IUploadItem>> flowCollector, Continuation continuation) {
                Object objCollect = flowUpload.collect(new AnonymousClass2(flowCollector, itemList), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }
}
