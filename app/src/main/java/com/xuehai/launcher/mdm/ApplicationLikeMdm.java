package com.xuehai.launcher.mdm;

import android.content.Context;
import android.content.IntentFilter;
import android.view.View;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.LicenseReceiver;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.compat.crack.DeviceChecker;
import com.xuehai.launcher.component.MdmLog;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.mdm.status.DeviceControlManager;
import com.xuehai.launcher.router.ApplicationLike;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J(\u0010\u0007\u001a\"\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000b0\t\u0018\u00010\bH\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/mdm/ApplicationLikeMdm;", "Lcom/xuehai/launcher/router/ApplicationLike;", "()V", "attachBaseContext", "", "context", "Landroid/content/Context;", "getDebug", "", "Lkotlin/Pair;", "", "Lkotlin/Function1;", "Landroid/view/View;", "onCreateOnMainProcess", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ApplicationLikeMdm extends ApplicationLike {

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.mdm.ApplicationLikeMdm$onCreateOnMainProcess$2", f = "ApplicationLikeMdm.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (SessionData.INSTANCE.m908getControlType().collect(new FlowCollector() {
                    public final Object emit(int i2, Continuation<? super Unit> continuation) {
                        MyLog.d("[Lc]::MDM", "智通云锁定状态切换，重新执行MDM用户特权规则");
                        ModelFactory.getMdmModel().runUserMdmRules();
                        return Unit.INSTANCE;
                    }

                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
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
            throw new KotlinNothingValueException();
        }
    }

    @Override
    public void attachBaseContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.attachBaseContext(context);
        LogUtils.Companion companion = LogUtils.INSTANCE;
        String name = MdmLog.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "MdmLog::class.java.name");
        companion.registerLogClass(name);
        PolicyManager.INSTANCE.registerMdm();
    }

    @Override
    public List<Pair<String, Function1<View, Unit>>> getDebug() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("检测设备管控状态", new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                DeviceControlManager.INSTANCE.checkDeviceControlStatus(this.this$0.getContext());
            }
        }));
        return arrayList;
    }

    @Override
    public void onCreateOnMainProcess() {
        MyLog.i("[Lc]::Debug", "初始化 MDM 模块");
        Context context = getContext();
        LicenseReceiver licenseReceiver = new LicenseReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(LicenseReceiver.KNOX_LICENSE_ACTION);
        Unit unit = Unit.INSTANCE;
        context.registerReceiver(licenseReceiver, intentFilter);
        if (ClientConfig.INSTANCE.isStudentClient()) {
            DeviceChecker.INSTANCE.detectSafely(getContext());
        }
        if (ClientConfig.INSTANCE.isStudentClient() && ClientConfig.is2C()) {
            BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass2(null), 3, null);
        }
    }
}
