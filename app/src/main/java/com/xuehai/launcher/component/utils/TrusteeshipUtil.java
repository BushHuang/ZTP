package com.xuehai.launcher.component.utils;

import androidx.activity.result.ActivityResult;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.ProviderUtil;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.user.utils.QrUtil;
import com.xuehai.provider.core.dto.CPVDOrganization;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J#\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/component/utils/TrusteeshipUtil;", "", "()V", "dealTrusteeshipResult", "", "activityResult", "Landroidx/activity/result/ActivityResult;", "(Landroidx/activity/result/ActivityResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "qrResultStr", "", "isShowErrToast", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TrusteeshipUtil {
    public static final TrusteeshipUtil INSTANCE = new TrusteeshipUtil();

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.utils.TrusteeshipUtil", f = "TrusteeshipUtil.kt", i = {0, 0}, l = {32}, m = "dealTrusteeshipResult", n = {"schoolId", "isShowErrToast"}, s = {"L$0", "Z$0"})
    static final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TrusteeshipUtil.this.dealTrusteeshipResult(null, false, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.utils.TrusteeshipUtil$dealTrusteeshipResult$3", f = "TrusteeshipUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final Ref.IntRef $schoolId;
        int label;

        AnonymousClass3(Ref.IntRef intRef, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$schoolId = intRef;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$schoolId, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ProviderUtil providerUtil = ProviderUtil.INSTANCE;
            CPVDOrganization cPVDOrganization = new CPVDOrganization();
            cPVDOrganization.setOrganizationId(this.$schoolId.element);
            providerUtil.updateOrganization(cPVDOrganization);
            return Unit.INSTANCE;
        }
    }

    private TrusteeshipUtil() {
    }

    public static Object dealTrusteeshipResult$default(TrusteeshipUtil trusteeshipUtil, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return trusteeshipUtil.dealTrusteeshipResult(str, z, continuation);
    }

    public final Object dealTrusteeshipResult(ActivityResult activityResult, Continuation<? super Integer> continuation) {
        String activityResult2 = QrUtil.parseActivityResult(activityResult);
        Intrinsics.checkNotNullExpressionValue(activityResult2, "parseActivityResult(activityResult)");
        return dealTrusteeshipResult$default(this, activityResult2, false, continuation, 2, null);
    }

    public final Object dealTrusteeshipResult(String str, boolean z, Continuation<? super Integer> continuation) {
        AnonymousClass2 anonymousClass2;
        Ref.IntRef intRef;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        }
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MyLog.i("[Lc]::", "dealTrusteeshipResult: " + str);
            Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = -1;
            try {
                intRef2.element = new JSONObject(str).optInt("schoolId", -1);
                ExecutorCoroutineDispatcher ioDispatcher = ThreadPlugins.INSTANCE.getIoDispatcher();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(intRef2, null);
                anonymousClass2.L$0 = intRef2;
                anonymousClass2.Z$0 = z;
                anonymousClass2.label = 1;
                if (BuildersKt.withContext(ioDispatcher, anonymousClass3, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                intRef = intRef2;
            } catch (Exception unused) {
                intRef = intRef2;
                if (z) {
                }
                return Boxing.boxInt(intRef.element);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = anonymousClass2.Z$0;
            intRef = (Ref.IntRef) anonymousClass2.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception unused2) {
                if (z) {
                    CustomToast.showToast("获取信息失败，请扫描机构专用二维码!");
                }
                return Boxing.boxInt(intRef.element);
            }
        }
        return Boxing.boxInt(intRef.element);
    }
}
