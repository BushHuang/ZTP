package com.xh.module.taskrewardstu.modules.taskwards;

import androidx.lifecycle.MutableLiveData;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.http.response.QualityDetailResponse;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011R\u001d\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/TranscriptsViewModel;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "datas", "Landroidx/lifecycle/MutableLiveData;", "", "", "getDatas", "()Landroidx/lifecycle/MutableLiveData;", "errorState", "getErrorState", "model", "Lcom/xh/module/taskrewardstu/modules/taskwards/TranscriptsModel;", "getQualityDetailInfo", "", "studentTaskId", "qualityType", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TranscriptsViewModel extends BaseViewModel {
    private TranscriptsModel model = new TranscriptsModel();
    private final MutableLiveData<String> errorState = new MutableLiveData<>();
    private final MutableLiveData<List<String>> datas = new MutableLiveData<>();

    public final MutableLiveData<List<String>> getDatas() {
        return this.datas;
    }

    public final MutableLiveData<String> getErrorState() {
        return this.errorState;
    }

    public final void getQualityDetailInfo(String studentTaskId, int qualityType) {
        Intrinsics.checkNotNullParameter(studentTaskId, "studentTaskId");
        ViewModelReqsKt.request$default(this, this.model.getQualityDetailInfo(studentTaskId, qualityType), null, new Function1<ViewModelReqBuilder<QualityDetailResponse>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/http/response/QualityDetailResponse;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TranscriptsViewModel$getQualityDetailInfo$1$1", f = "TranscriptsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00881 extends SuspendLambda implements Function2<QualityDetailResponse, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final TranscriptsViewModel this$0;

                C00881(TranscriptsViewModel transcriptsViewModel, Continuation<? super C00881> continuation) {
                    super(2, continuation);
                    this.this$0 = transcriptsViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00881 c00881 = new C00881(this.this$0, continuation);
                    c00881.L$0 = obj;
                    return c00881;
                }

                @Override
                public final Object invoke(QualityDetailResponse qualityDetailResponse, Continuation<? super Unit> continuation) {
                    return ((C00881) create(qualityDetailResponse, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    List<String> content;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    QualityDetailResponse qualityDetailResponse = (QualityDetailResponse) this.L$0;
                    List<String> mutableList = null;
                    if (qualityDetailResponse != null && (content = qualityDetailResponse.getContent()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : content) {
                            String str = (String) obj2;
                            if ((Intrinsics.areEqual(str, "") || Intrinsics.areEqual(str, "string")) ? false : true) {
                                arrayList.add(obj2);
                            }
                        }
                        mutableList = CollectionsKt.toMutableList((Collection) arrayList);
                    }
                    this.this$0.getDatas().setValue(mutableList);
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<QualityDetailResponse> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<QualityDetailResponse> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00881(TranscriptsViewModel.this, null));
                final TranscriptsViewModel transcriptsViewModel = TranscriptsViewModel.this;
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
                        transcriptsViewModel.getErrorState().setValue(th.getMessage());
                    }
                });
            }
        }, 2, null);
    }
}
