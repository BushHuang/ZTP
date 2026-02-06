package com.xuehai.launcher.control.data;

import com.xuehai.launcher.common.http.LResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/xuehai/launcher/common/http/LResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.control.data.ControlRepository$reqForbiddenDetailV2$response$1", f = "ControlRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ControlRepository$reqForbiddenDetailV2$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LResponse>, Object> {
    final long $modeId;
    final long $userId;
    int label;
    final ControlRepository this$0;

    ControlRepository$reqForbiddenDetailV2$response$1(ControlRepository controlRepository, long j, long j2, Continuation<? super ControlRepository$reqForbiddenDetailV2$response$1> continuation) {
        super(2, continuation);
        this.this$0 = controlRepository;
        this.$modeId = j;
        this.$userId = j2;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ControlRepository$reqForbiddenDetailV2$response$1(this.this$0, this.$modeId, this.$userId, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LResponse> continuation) {
        return ((ControlRepository$reqForbiddenDetailV2$response$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.remoteDataSource.reqForbiddenDetailV2(this.$modeId, this.$userId);
    }
}
