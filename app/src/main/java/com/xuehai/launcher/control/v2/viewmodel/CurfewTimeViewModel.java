package com.xuehai.launcher.control.v2.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.data.entity.CurfewTime;
import com.xuehai.launcher.control.data.ControlRepository;
import com.xuehai.launcher.control.v2.data.ControlTimeEntity;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u001d\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/control/v2/viewmodel/CurfewTimeViewModel;", "Lcom/xuehai/launcher/common/base/AbsViewModel;", "()V", "actualCurfewData", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity;", "getActualCurfewData", "()Landroidx/lifecycle/MutableLiveData;", "classCurfewData", "getClassCurfewData", "controlRepository", "Lcom/xuehai/launcher/control/data/ControlRepository;", "loadControlData", "", "studentId", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CurfewTimeViewModel extends AbsViewModel {
    private final ControlRepository controlRepository = new ControlRepository();
    private final MutableLiveData<List<ControlTimeEntity>> actualCurfewData = new MutableLiveData<>();
    private final MutableLiveData<List<ControlTimeEntity>> classCurfewData = new MutableLiveData<>();

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.v2.viewmodel.CurfewTimeViewModel$loadControlData$1", f = "CurfewTimeViewModel.kt", i = {0, 1}, l = {35, 56, 59}, m = "invokeSuspend", n = {"$this$launch", "controlTimeListAsync"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final long $studentId;
        private Object L$0;
        int label;

        AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$studentId = j;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = CurfewTimeViewModel.this.new AnonymousClass1(this.$studentId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineScope coroutineScope;
            Deferred deferredAsync$default;
            ControlTimeEntity controlTimeEntity;
            ArrayList arrayList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                CurfewTimeViewModel.this.showProgress("");
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = BuildersKt.withContext(ThreadPlugins.INSTANCE.getRequestDispatcher(), new CurfewTimeViewModel$loadControlData$1$curfewTime$1(CurfewTimeViewModel.this, this.$studentId, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        arrayList = (ArrayList) obj;
                        if (arrayList != null) {
                            CurfewTimeViewModel.this.getClassCurfewData().setValue(arrayList);
                        }
                        AbsViewModel.hideProgress$default(CurfewTimeViewModel.this, 0L, 1, null);
                        return Unit.INSTANCE;
                    }
                    deferredAsync$default = (Deferred) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    controlTimeEntity = (ControlTimeEntity) obj;
                    if (controlTimeEntity != null) {
                        CurfewTimeViewModel.this.getActualCurfewData().setValue(Collections.singletonList(controlTimeEntity));
                    }
                    this.L$0 = null;
                    this.label = 3;
                    obj = deferredAsync$default.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    arrayList = (ArrayList) obj;
                    if (arrayList != null) {
                    }
                    AbsViewModel.hideProgress$default(CurfewTimeViewModel.this, 0L, 1, null);
                    return Unit.INSTANCE;
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            CurfewTime curfewTime = (CurfewTime) obj;
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new CurfewTimeViewModel$loadControlData$1$actualCurfewAsync$1(curfewTime, null), 3, null);
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new CurfewTimeViewModel$loadControlData$1$controlTimeListAsync$1(curfewTime, null), 3, null);
            this.L$0 = deferredAsync$default;
            this.label = 2;
            obj = deferredAsync$default2.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            controlTimeEntity = (ControlTimeEntity) obj;
            if (controlTimeEntity != null) {
            }
            this.L$0 = null;
            this.label = 3;
            obj = deferredAsync$default.await(this);
            if (obj == coroutine_suspended) {
            }
            arrayList = (ArrayList) obj;
            if (arrayList != null) {
            }
            AbsViewModel.hideProgress$default(CurfewTimeViewModel.this, 0L, 1, null);
            return Unit.INSTANCE;
        }
    }

    public final MutableLiveData<List<ControlTimeEntity>> getActualCurfewData() {
        return this.actualCurfewData;
    }

    public final MutableLiveData<List<ControlTimeEntity>> getClassCurfewData() {
        return this.classCurfewData;
    }

    public final void loadControlData(long studentId) {
        if (studentId > 0) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(studentId, null), 3, null);
            return;
        }
        toastMessage("学生信息异常 id: " + studentId);
    }
}
