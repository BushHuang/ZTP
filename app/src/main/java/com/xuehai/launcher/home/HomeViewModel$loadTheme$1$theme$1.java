package com.xuehai.launcher.home;

import com.xuehai.launcher.common.data.entity.LongTimeAndNightForbid;
import com.xuehai.launcher.common.data.entity.PageTheme;
import com.xuehai.launcher.common.model.ControlModel;
import com.xuehai.launcher.common.model.ModelFactory;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$loadTheme$1$theme$1", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class HomeViewModel$loadTheme$1$theme$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    final PageTheme $pageTheme;
    int label;

    HomeViewModel$loadTheme$1$theme$1(PageTheme pageTheme, Continuation<? super HomeViewModel$loadTheme$1$theme$1> continuation) {
        super(2, continuation);
        this.$pageTheme = pageTheme;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeViewModel$loadTheme$1$theme$1(this.$pageTheme, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((HomeViewModel$loadTheme$1$theme$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean z = false;
        LongTimeAndNightForbid.NightForbid nightForbid$default = ControlModel.DefaultImpls.getNightForbid$default(ModelFactory.getControlModel(), false, 1, null);
        if (nightForbid$default != null && nightForbid$default.isInCurfew(System.currentTimeMillis())) {
            z = true;
        }
        return Boxing.boxInt(z ? this.$pageTheme.getNight() : this.$pageTheme.getMain());
    }
}
