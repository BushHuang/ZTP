package com.xuehai.launcher.user.protocol;

import com.xuehai.launcher.common.data.entity.UserAgreementUrls;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.user.protocol.ProtocolViewModel$loadProtocols$2$onNext$1", f = "ProtocolViewModel.kt", i = {}, l = {51, 65}, m = "invokeSuspend", n = {}, s = {})
final class ProtocolViewModel$loadProtocols$2$onNext$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final UserAgreementUrls $result;
    int label;
    final ProtocolViewModel this$0;

    ProtocolViewModel$loadProtocols$2$onNext$1(ProtocolViewModel protocolViewModel, UserAgreementUrls userAgreementUrls, Continuation<? super ProtocolViewModel$loadProtocols$2$onNext$1> continuation) {
        super(2, continuation);
        this.this$0 = protocolViewModel;
        this.$result = userAgreementUrls;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProtocolViewModel$loadProtocols$2$onNext$1(this.this$0, this.$result, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProtocolViewModel$loadProtocols$2$onNext$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow<List<Pair<String, String>>> protocols = this.this$0.getProtocols();
            ArrayList arrayList = new ArrayList();
            UserAgreementUrls userAgreementUrls = this.$result;
            String userAgreementUrl = userAgreementUrls.getUserAgreementUrl();
            String userPrivacyAgreementUrl = userAgreementUrls.getUserPrivacyAgreementUrl();
            String childPrivacyAgreementUrl = userAgreementUrls.getChildPrivacyAgreementUrl();
            String str = userAgreementUrl;
            if (!(str == null || str.length() == 0)) {
                arrayList.add(new Pair("用户协议", userAgreementUrl));
            }
            String str2 = userPrivacyAgreementUrl;
            if (!(str2 == null || str2.length() == 0)) {
                arrayList.add(new Pair("用户隐私协议", userPrivacyAgreementUrl));
            }
            String str3 = childPrivacyAgreementUrl;
            if (!(str3 == null || str3.length() == 0)) {
                arrayList.add(new Pair("儿童隐私保护政策", childPrivacyAgreementUrl));
            }
            this.label = 1;
            if (protocols.emit(arrayList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.label = 2;
        if (this.this$0.getHasReadProtocols().emit(SetsKt.emptySet(), this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
