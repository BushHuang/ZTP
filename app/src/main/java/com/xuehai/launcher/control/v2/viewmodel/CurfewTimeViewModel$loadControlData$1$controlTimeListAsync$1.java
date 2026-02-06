package com.xuehai.launcher.control.v2.viewmodel;

import com.xuehai.launcher.common.data.entity.CurfewTime;
import com.xuehai.launcher.control.v2.data.ControlTimeEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001j\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "Ljava/util/ArrayList;", "Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity;", "Lkotlin/collections/ArrayList;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.control.v2.viewmodel.CurfewTimeViewModel$loadControlData$1$controlTimeListAsync$1", f = "CurfewTimeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CurfewTimeViewModel$loadControlData$1$controlTimeListAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ArrayList<ControlTimeEntity>>, Object> {
    final CurfewTime $curfewTime;
    int label;

    CurfewTimeViewModel$loadControlData$1$controlTimeListAsync$1(CurfewTime curfewTime, Continuation<? super CurfewTimeViewModel$loadControlData$1$controlTimeListAsync$1> continuation) {
        super(2, continuation);
        this.$curfewTime = curfewTime;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CurfewTimeViewModel$loadControlData$1$controlTimeListAsync$1(this.$curfewTime, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ArrayList<ControlTimeEntity>> continuation) {
        return ((CurfewTimeViewModel$loadControlData$1$controlTimeListAsync$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        List<CurfewTime.ClassCurfew> classCurfewList;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CurfewTime curfewTime = this.$curfewTime;
        if (curfewTime == null || (classCurfewList = curfewTime.getClassCurfewList()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = classCurfewList.iterator();
        while (it.hasNext()) {
            arrayList.add(ControlTimeEntity.INSTANCE.obtain((CurfewTime.ClassCurfew) it.next()));
        }
        return arrayList;
    }
}
