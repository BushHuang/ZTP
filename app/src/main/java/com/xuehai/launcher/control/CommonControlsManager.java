package com.xuehai.launcher.control;

import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.model.ControlModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.db.room.entities.ControlMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0004J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0004J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u0013J\u0006\u0010\u0016\u001a\u00020\u0013J\b\u0010\u0017\u001a\u00020\u0013H\u0007J\b\u0010\u0018\u001a\u00020\u0013H\u0007J\b\u0010\u0019\u001a\u00020\u0013H\u0007J\u0010\u0010\u0019\u001a\u00020\u00132\b\b\u0002\u0010\u000f\u001a\u00020\u0004J\b\u0010\u001a\u001a\u00020\u0013H\u0007J\u0010\u0010\u001a\u001a\u00020\u00132\b\b\u0002\u0010\u000f\u001a\u00020\u0004J\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/control/CommonControlsManager;", "", "()V", "CONTROL_TYPE_NONE", "", "CONTROL_TYPE_TOB", "CONTROL_TYPE_TOC", "controlTypeFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getControlTypeFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "ctf", "Lkotlinx/coroutines/flow/MutableStateFlow;", "curControlType", "lastControlType", "controlType", "controlTypeDesc", "", "hasPermission", "", "isCurNationSchoolMode", "isCurQWMode", "isCurSchoolMode", "isLastToBControlType", "isLastToCControlType", "isToBControlType", "isToCControlType", "reset", "", "updateControlType", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CommonControlsManager {
    public static final int CONTROL_TYPE_NONE = -1;
    public static final int CONTROL_TYPE_TOB = 0;
    public static final int CONTROL_TYPE_TOC = 1;
    private static final StateFlow<Integer> controlTypeFlow;
    private static final MutableStateFlow<Integer> ctf;
    private static int lastControlType;
    public static final CommonControlsManager INSTANCE = new CommonControlsManager();
    private static volatile int curControlType = -1;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.CommonControlsManager$updateControlType$1", f = "CommonControlsManager.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CommonControlsManager.ctf.emit(Boxing.boxInt(CommonControlsManager.curControlType), this) == coroutine_suspended) {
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

    static {
        MutableStateFlow<Integer> MutableStateFlow = StateFlowKt.MutableStateFlow(Integer.valueOf(curControlType));
        ctf = MutableStateFlow;
        controlTypeFlow = MutableStateFlow;
        lastControlType = SessionData.INSTANCE.getControlType();
    }

    private CommonControlsManager() {
    }

    @JvmStatic
    public static final boolean isLastToBControlType() {
        return INSTANCE.isToBControlType(lastControlType);
    }

    @JvmStatic
    public static final boolean isLastToCControlType() {
        return INSTANCE.isToCControlType(lastControlType);
    }

    @JvmStatic
    public static final boolean isToBControlType() {
        return INSTANCE.isToBControlType(curControlType) || (curControlType == -1 && isLastToBControlType());
    }

    public static boolean isToBControlType$default(CommonControlsManager commonControlsManager, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = curControlType;
        }
        return commonControlsManager.isToBControlType(i);
    }

    @JvmStatic
    public static final boolean isToCControlType() {
        return INSTANCE.isToCControlType(curControlType) || (curControlType == -1 && isLastToCControlType());
    }

    public static boolean isToCControlType$default(CommonControlsManager commonControlsManager, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = curControlType;
        }
        return commonControlsManager.isToCControlType(i);
    }

    public final int controlType() {
        return curControlType;
    }

    public final String controlTypeDesc(int controlType) {
        return isToCControlType(controlType) ? "toc管控类型" : isToBControlType(controlType) ? "tob管控类型" : "未知管控类型";
    }

    public final StateFlow<Integer> getControlTypeFlow() {
        return controlTypeFlow;
    }

    public final boolean hasPermission() {
        return Permission.checkPermission(4096L) && SessionData.isStudentLauncher() && SessionData.isStudent() && SessionData.getUserId() > 0;
    }

    public final boolean isCurNationSchoolMode() {
        return isCurSchoolMode() && SessionData.isNationServiceVersion();
    }

    public final boolean isCurQWMode() {
        ControlMode studentSelectedControlMode$default = ControlModel.DefaultImpls.getStudentSelectedControlMode$default(ModelFactory.getControlModel(), false, 1, null);
        return studentSelectedControlMode$default != null && studentSelectedControlMode$default.isQWMode();
    }

    public final boolean isCurSchoolMode() {
        ControlMode studentSelectedControlMode$default = ControlModel.DefaultImpls.getStudentSelectedControlMode$default(ModelFactory.getControlModel(), false, 1, null);
        return studentSelectedControlMode$default != null && studentSelectedControlMode$default.isSchoolMode();
    }

    public final boolean isToBControlType(int controlType) {
        return controlType == 0 || ClientConfig.is2B();
    }

    public final boolean isToCControlType(int controlType) {
        return controlType == 1 && ClientConfig.is2C();
    }

    public final synchronized void reset() {
        MyLog.w("[Lc]::Control", "执行reset方法，curControlType = CONTROL_TYPE_NONE");
        curControlType = -1;
    }

    public final synchronized boolean updateControlType(int controlType) {
        MyLog.w("[Lc]::Control", "执行updateControlType方法，controlType = " + controlType);
        if (controlType == 0 || controlType == 1) {
            curControlType = controlType;
            lastControlType = curControlType;
            SessionData.INSTANCE.saveControlType(controlType);
            BuildersKt__Builders_commonKt.launch$default(ThreadPlugins.INSTANCE.getMyScope(), null, null, new AnonymousClass1(null), 3, null);
            return true;
        }
        MyLog.e("[Lc]::Control", "未知的管控类型: " + controlType);
        return false;
    }
}
