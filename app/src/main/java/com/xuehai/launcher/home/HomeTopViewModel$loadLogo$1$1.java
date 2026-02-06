package com.xuehai.launcher.home;

import android.graphics.Bitmap;
import com.xuehai.launcher.data.util.ZOptional;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.home.HomeTopViewModel$loadLogo$1$1", f = "HomeTopViewModel.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {})
final class HomeTopViewModel$loadLogo$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final ZOptional<Bitmap> $it;
    int label;
    final HomeTopViewModel this$0;

    HomeTopViewModel$loadLogo$1$1(HomeTopViewModel homeTopViewModel, ZOptional<Bitmap> zOptional, Continuation<? super HomeTopViewModel$loadLogo$1$1> continuation) {
        super(2, continuation);
        this.this$0 = homeTopViewModel;
        this.$it = zOptional;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeTopViewModel$loadLogo$1$1(this.this$0, this.$it, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeTopViewModel$loadLogo$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.this$0.getLogo().emit(this.$it.orElse(null), this) == coroutine_suspended) {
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
