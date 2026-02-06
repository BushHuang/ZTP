package com.xuehai.launcher.user.signature;

import android.graphics.Bitmap;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.user.signature.SignatureSignViewModel$submit$2$bmpFile$1", f = "SignatureSignViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SignatureSignViewModel$submit$2$bmpFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final List<Bitmap> $bitmapList;
    int label;
    final SignatureSignViewModel this$0;

    SignatureSignViewModel$submit$2$bmpFile$1(SignatureSignViewModel signatureSignViewModel, List<Bitmap> list, Continuation<? super SignatureSignViewModel$submit$2$bmpFile$1> continuation) {
        super(2, continuation);
        this.this$0 = signatureSignViewModel;
        this.$bitmapList = list;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SignatureSignViewModel$submit$2$bmpFile$1(this.this$0, this.$bitmapList, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((SignatureSignViewModel$submit$2$bmpFile$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.compoundBitmaps(this.$bitmapList);
    }
}
