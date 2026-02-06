package com.xuehai.launcher.home;

import android.content.Context;
import com.xuehai.launcher.common.model.ControlModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.home.HomeItem;
import com.xuehai.service.control.ControlDialog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.xuehai.launcher.home.HomeViewModel$startAppSuccess$needControl$1", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class HomeViewModel$startAppSuccess$needControl$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final HomeItem.AppCard $appCard;
    final Context $context;
    int label;

    HomeViewModel$startAppSuccess$needControl$1(Context context, HomeItem.AppCard appCard, Continuation<? super HomeViewModel$startAppSuccess$needControl$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$appCard = appCard;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeViewModel$startAppSuccess$needControl$1(this.$context, this.$appCard, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((HomeViewModel$startAppSuccess$needControl$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ControlModel controlModel = ModelFactory.getControlModel();
        Context context = this.$context;
        String packageName = this.$appCard.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "appCard.packageName");
        ControlDialog controlDialog = controlModel.getControlDialog(context, packageName);
        if (controlDialog != null) {
            MyLog.d("[Lc]::Control", "管控窗口弹出");
            controlDialog.show();
            z = true;
        } else {
            z = false;
        }
        return Boxing.boxBoolean(z);
    }
}
