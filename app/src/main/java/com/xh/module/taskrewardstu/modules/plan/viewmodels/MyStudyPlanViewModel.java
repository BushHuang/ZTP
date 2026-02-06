package com.xh.module.taskrewardstu.modules.plan.viewmodels;

import androidx.lifecycle.MutableLiveData;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.modules.plan.http.res.StudyPlanBean;
import com.xh.module.taskrewardstu.modules.plan.model.MyStudyPlanModel;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/plan/viewmodels/MyStudyPlanViewModel;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "listDataLV", "Landroidx/lifecycle/MutableLiveData;", "Lcom/xh/module/taskrewardstu/modules/plan/viewmodels/MyStudyPlanViewModel$ListResult;", "getListDataLV", "()Landroidx/lifecycle/MutableLiveData;", "model", "Lcom/xh/module/taskrewardstu/modules/plan/model/MyStudyPlanModel;", "onRefresh", "", "ListResult", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MyStudyPlanViewModel extends BaseViewModel {
    private final MyStudyPlanModel model = new MyStudyPlanModel();
    private final MutableLiveData<ListResult> listDataLV = new MutableLiveData<>();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/plan/viewmodels/MyStudyPlanViewModel$ListResult;", "", "success", "", "listData", "", "Lcom/xh/module/taskrewardstu/modules/plan/http/res/StudyPlanBean;", "(ZLjava/util/List;)V", "getListData", "()Ljava/util/List;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ListResult {
        private final List<StudyPlanBean> listData;
        private final boolean success;

        public ListResult(boolean z, List<StudyPlanBean> list) {
            this.success = z;
            this.listData = list;
        }

        public ListResult(boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? null : list);
        }

        public static ListResult copy$default(ListResult listResult, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = listResult.success;
            }
            if ((i & 2) != 0) {
                list = listResult.listData;
            }
            return listResult.copy(z, list);
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public final List<StudyPlanBean> component2() {
            return this.listData;
        }

        public final ListResult copy(boolean success, List<StudyPlanBean> listData) {
            return new ListResult(success, listData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListResult)) {
                return false;
            }
            ListResult listResult = (ListResult) other;
            return this.success == listResult.success && Intrinsics.areEqual(this.listData, listResult.listData);
        }

        public final List<StudyPlanBean> getListData() {
            return this.listData;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public int hashCode() {
            boolean z = this.success;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            List<StudyPlanBean> list = this.listData;
            return i + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            return "ListResult(success=" + this.success + ", listData=" + this.listData + ')';
        }
    }

    public final MutableLiveData<ListResult> getListDataLV() {
        return this.listDataLV;
    }

    public final void onRefresh() {
        ViewModelReqsKt.requestNoLoading(this, this.model.getData(), new Function1<ViewModelReqBuilder<List<? extends StudyPlanBean>>, Unit>() {

            @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "", "Lcom/xh/module/taskrewardstu/modules/plan/http/res/StudyPlanBean;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.plan.viewmodels.MyStudyPlanViewModel$onRefresh$1$1", f = "MyStudyPlanViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00541 extends SuspendLambda implements Function2<List<? extends StudyPlanBean>, Continuation<? super Unit>, Object> {
                Object L$0;
                int label;
                final MyStudyPlanViewModel this$0;

                C00541(MyStudyPlanViewModel myStudyPlanViewModel, Continuation<? super C00541> continuation) {
                    super(2, continuation);
                    this.this$0 = myStudyPlanViewModel;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00541 c00541 = new C00541(this.this$0, continuation);
                    c00541.L$0 = obj;
                    return c00541;
                }

                @Override
                public Object invoke(List<? extends StudyPlanBean> list, Continuation<? super Unit> continuation) {
                    return invoke2((List<StudyPlanBean>) list, continuation);
                }

                public final Object invoke2(List<StudyPlanBean> list, Continuation<? super Unit> continuation) {
                    return ((C00541) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getListDataLV().setValue(new ListResult(true, (List) this.L$0));
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<List<? extends StudyPlanBean>> viewModelReqBuilder) {
                invoke2((ViewModelReqBuilder<List<StudyPlanBean>>) viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<List<StudyPlanBean>> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$requestNoLoading");
                viewModelReqBuilder.success(new C00541(MyStudyPlanViewModel.this, null));
                final MyStudyPlanViewModel myStudyPlanViewModel = MyStudyPlanViewModel.this;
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
                        myStudyPlanViewModel.getListDataLV().setValue(new ListResult(false, null, 2, 0 == true ? 1 : 0));
                    }
                });
            }
        });
    }
}
