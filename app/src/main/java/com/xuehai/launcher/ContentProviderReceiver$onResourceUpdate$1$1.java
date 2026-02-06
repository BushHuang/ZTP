package com.xuehai.launcher;

import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.model.AppUpdateModel;
import com.xuehai.launcher.common.model.ModelFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.ContentProviderReceiver$onResourceUpdate$1$1", f = "ContentProviderReceiver.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
final class ContentProviderReceiver$onResourceUpdate$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    ContentProviderReceiver$onResourceUpdate$1$1(Continuation<? super ContentProviderReceiver$onResourceUpdate$1$1> continuation) {
        super(2, continuation);
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContentProviderReceiver$onResourceUpdate$1$1(continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ContentProviderReceiver$onResourceUpdate$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (ModelFactory.getAppModel().requestUserAppList(0L).collect(new FlowCollector() {
                @Override
                public Object emit(Object obj2, Continuation continuation) {
                    return emit((List<? extends AppInfo>) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(final List<? extends AppInfo> list, Continuation<? super Unit> continuation) {
                    AppUpdateModel.DefaultImpls.updateSomeApps$default(ModelFactory.getAppUpdateModel(), new Function0<List<? extends AppInfo>>() {
                        {
                            super(0);
                        }

                        @Override
                        public final List<? extends AppInfo> invoke() {
                            return list;
                        }
                    }, null, null, null, 14, null);
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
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
