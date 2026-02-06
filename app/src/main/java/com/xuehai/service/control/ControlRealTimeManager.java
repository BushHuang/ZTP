package com.xuehai.service.control;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xuehai.service.control.ControlDialog;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u0000 Q2\u00020\u0001:\u0007QRSTUVWB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010%\u001a\u00020&H\u0002J\"\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020)2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010+J\u001a\u0010,\u001a\u00020\u00042\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010.H\u0002J\u0012\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102H\u0002J\u0018\u00103\u001a\u00020+2\u0006\u00104\u001a\u0002052\u0006\u00101\u001a\u000202H\u0002J\u0012\u00106\u001a\u0004\u0018\u0001022\u0006\u00104\u001a\u000205H\u0002J\u0010\u00107\u001a\u00020&2\u0006\u00104\u001a\u000205H\u0002J\u001a\u00108\u001a\u00020\u00002\u0006\u00109\u001a\u00020:2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010;\u001a\u00020\u00042\u0006\u00104\u001a\u000205H\u0002J\u0010\u0010<\u001a\u00020\u00042\u0006\u00104\u001a\u000205H\u0002J\b\u0010=\u001a\u00020\u0004H\u0002J\u001a\u0010>\u001a\u00020&2\u0006\u00104\u001a\u0002052\b\u0010?\u001a\u0004\u0018\u00010@H\u0016J\u0010\u0010A\u001a\u00020&2\u0006\u00104\u001a\u000205H\u0016J\u0010\u0010B\u001a\u00020&2\u0006\u00104\u001a\u000205H\u0016J\u0010\u0010C\u001a\u00020&2\u0006\u00104\u001a\u000205H\u0016J\u0018\u0010D\u001a\u00020&2\u0006\u00104\u001a\u0002052\u0006\u0010E\u001a\u00020@H\u0016J\u0010\u0010F\u001a\u00020&2\u0006\u00104\u001a\u000205H\u0016J\u0010\u0010G\u001a\u00020&2\u0006\u00104\u001a\u000205H\u0016J\u0012\u0010H\u001a\u00020&2\n\b\u0002\u00104\u001a\u0004\u0018\u000105J\u000e\u0010I\u001a\u00020&2\u0006\u00104\u001a\u000205J\u000e\u0010J\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ*\u0010K\u001a\u00020&2\u0006\u0010L\u001a\u00020\u00042\u0006\u00101\u001a\u0002022\u0006\u00104\u001a\u0002052\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010M\u001a\u00020&2\u0006\u0010N\u001a\u0002002\u0006\u00104\u001a\u000205H\u0002J\u0010\u0010O\u001a\u00020&2\u0006\u00104\u001a\u000205H\u0002J\b\u0010P\u001a\u00020&H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006X"}, d2 = {"Lcom/xuehai/service/control/ControlRealTimeManager;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "()V", "advancedFlag", "", "getAdvancedFlag", "()Z", "setAdvancedFlag", "(Z)V", "config", "Lcom/xuehai/service/control/ControlRealTimeManager$Config;", "controlRealTimeCallBack", "Lcom/xuehai/service/control/ControlRealTimeManager$ControlRealTimeCallBack;", "currentCancelable", "Lcom/xuehai/service/control/ControlRealTimeManager$ThreadScheduler$Cancelable;", "getCurrentCancelable", "()Lcom/xuehai/service/control/ControlRealTimeManager$ThreadScheduler$Cancelable;", "setCurrentCancelable", "(Lcom/xuehai/service/control/ControlRealTimeManager$ThreadScheduler$Cancelable;)V", "delayModel", "Lcom/xuehai/service/control/ControlRealTimeManager$DelayModel;", "getDelayModel", "()Lcom/xuehai/service/control/ControlRealTimeManager$DelayModel;", "forwardTipMinute", "", "getForwardTipMinute", "()I", "skipClass", "", "Ljava/lang/Class;", "getSkipClass", "()Ljava/util/List;", "stopFlag", "threadScheduler", "Lcom/xuehai/service/control/ControlRealTimeManager$ThreadScheduler;", "getThreadScheduler", "()Lcom/xuehai/service/control/ControlRealTimeManager$ThreadScheduler;", "cancel", "", "checkControl", "req", "Lcom/xuehai/service/control/ControlReq;", "controlCallBack", "Lcom/xuehai/service/control/ControlDialog$ControlCallBack;", "checkIsStop", "block", "Lkotlin/Function0;", "computationDelayTime", "", "timeControl", "Lcom/xuehai/service/control/TimeControl;", "createControlCall", "activity", "Landroid/app/Activity;", "getControlData", "handleControl", "init", "context", "Landroid/app/Application;", "isActivityDestroyed", "isSkip", "isStop", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "onPause", "onResume", "setControlCallBack", "showControl", "isControl", "startDelay", "time", "startWork", "stop", "Companion", "Config", "ControlRealTimeCallBack", "DefThreadScheduler", "DelayModel", "SkipCheckControl", "ThreadScheduler", "business_release"}, k = 1, mv = {1, 1, 15})
public final class ControlRealTimeManager implements Application.ActivityLifecycleCallbacks {
    private static final long DELAY_TIME_ERROR = 60000;
    private static final long DELAY_TIME_MAX = 60000;
    private static final int FORWARD_TIP_MINUTE = 2;
    private static final String TAG = "ControlRealTimeManager";
    private boolean advancedFlag;
    private ControlRealTimeCallBack controlRealTimeCallBack;
    private ThreadScheduler.Cancelable currentCancelable;

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy instance$delegate = LazyKt.lazy(new Function0<ControlRealTimeManager>() {
        @Override
        public final ControlRealTimeManager invoke() {
            return new ControlRealTimeManager();
        }
    });
    private Config config = new Config(null, 0, null, null, 15, null);
    private volatile boolean stopFlag = true;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0004H\u0003J\b\u0010\u0015\u001a\u00020\u000bH\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\tH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/xuehai/service/control/ControlRealTimeManager$Companion;", "", "()V", "DELAY_TIME_ERROR", "", "DELAY_TIME_MAX", "FORWARD_TIP_MINUTE", "", "TAG", "", "instance", "Lcom/xuehai/service/control/ControlRealTimeManager;", "getInstance", "()Lcom/xuehai/service/control/ControlRealTimeManager;", "instance$delegate", "Lkotlin/Lazy;", "actName", "activity", "Landroid/app/Activity;", "formatDateFull", "date", "get", "log", "", "msg", "business_release"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        static final KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "instance", "getInstance()Lcom/xuehai/service/control/ControlRealTimeManager;"))};

        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String actName(Activity activity) {
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.checkExpressionValueIsNotNull(simpleName, "activity.javaClass.simpleName");
            return simpleName;
        }

        private final String formatDateFull(long date) {
            try {
                Result.Companion companion = Result.INSTANCE;
                String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(date));
                Intrinsics.checkExpressionValueIsNotNull(str, "SimpleDateFormat(\"yyyy-M…m:ss\").format(Date(date))");
                return str;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Object objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
                    objM1512constructorimpl = "";
                }
                return (String) objM1512constructorimpl;
            }
        }

        private final ControlRealTimeManager getInstance() {
            Lazy lazy = ControlRealTimeManager.instance$delegate;
            Companion companion = ControlRealTimeManager.INSTANCE;
            KProperty kProperty = $$delegatedProperties[0];
            return (ControlRealTimeManager) lazy.getValue();
        }

        private final void log(String msg) {
            LogUtils.Companion.d$default(LogUtils.INSTANCE, "ControlRealTimeManager", msg, null, 4, null);
        }

        @JvmStatic
        public final ControlRealTimeManager get() {
            return getInstance();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\nHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/xuehai/service/control/ControlRealTimeManager$Config;", "", "skipClass", "", "Ljava/lang/Class;", "forwardTipMinute", "", "delayModel", "Lcom/xuehai/service/control/ControlRealTimeManager$DelayModel;", "threadScheduler", "Lcom/xuehai/service/control/ControlRealTimeManager$ThreadScheduler;", "(Ljava/util/List;ILcom/xuehai/service/control/ControlRealTimeManager$DelayModel;Lcom/xuehai/service/control/ControlRealTimeManager$ThreadScheduler;)V", "getDelayModel", "()Lcom/xuehai/service/control/ControlRealTimeManager$DelayModel;", "getForwardTipMinute", "()I", "getSkipClass", "()Ljava/util/List;", "getThreadScheduler", "()Lcom/xuehai/service/control/ControlRealTimeManager$ThreadScheduler;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "business_release"}, k = 1, mv = {1, 1, 15})
    public static final class Config {
        private final DelayModel delayModel;
        private final int forwardTipMinute;
        private final List<Class<?>> skipClass;
        private final ThreadScheduler threadScheduler;

        public Config() {
            this(null, 0, null, null, 15, null);
        }

        public Config(List<? extends Class<?>> list, int i, DelayModel delayModel, ThreadScheduler threadScheduler) {
            Intrinsics.checkParameterIsNotNull(list, "skipClass");
            Intrinsics.checkParameterIsNotNull(delayModel, "delayModel");
            Intrinsics.checkParameterIsNotNull(threadScheduler, "threadScheduler");
            this.skipClass = list;
            this.forwardTipMinute = i;
            this.delayModel = delayModel;
            this.threadScheduler = threadScheduler;
        }

        public Config(ArrayList arrayList, int i, DelayModel.MaxDelayModel maxDelayModel, DefThreadScheduler defThreadScheduler, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? new ArrayList() : arrayList, (i2 & 2) != 0 ? 2 : i, (i2 & 4) != 0 ? new DelayModel.MaxDelayModel(60000L, 60000L) : maxDelayModel, (i2 & 8) != 0 ? new DefThreadScheduler() : defThreadScheduler);
        }

        public static Config copy$default(Config config, List list, int i, DelayModel delayModel, ThreadScheduler threadScheduler, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = config.skipClass;
            }
            if ((i2 & 2) != 0) {
                i = config.forwardTipMinute;
            }
            if ((i2 & 4) != 0) {
                delayModel = config.delayModel;
            }
            if ((i2 & 8) != 0) {
                threadScheduler = config.threadScheduler;
            }
            return config.copy(list, i, delayModel, threadScheduler);
        }

        public final List<Class<?>> component1() {
            return this.skipClass;
        }

        public final int getForwardTipMinute() {
            return this.forwardTipMinute;
        }

        public final DelayModel getDelayModel() {
            return this.delayModel;
        }

        public final ThreadScheduler getThreadScheduler() {
            return this.threadScheduler;
        }

        public final Config copy(List<? extends Class<?>> skipClass, int forwardTipMinute, DelayModel delayModel, ThreadScheduler threadScheduler) {
            Intrinsics.checkParameterIsNotNull(skipClass, "skipClass");
            Intrinsics.checkParameterIsNotNull(delayModel, "delayModel");
            Intrinsics.checkParameterIsNotNull(threadScheduler, "threadScheduler");
            return new Config(skipClass, forwardTipMinute, delayModel, threadScheduler);
        }

        public boolean equals(Object other) {
            if (this != other) {
                if (other instanceof Config) {
                    Config config = (Config) other;
                    if (Intrinsics.areEqual(this.skipClass, config.skipClass)) {
                        if (!(this.forwardTipMinute == config.forwardTipMinute) || !Intrinsics.areEqual(this.delayModel, config.delayModel) || !Intrinsics.areEqual(this.threadScheduler, config.threadScheduler)) {
                        }
                    }
                }
                return false;
            }
            return true;
        }

        public final DelayModel getDelayModel() {
            return this.delayModel;
        }

        public final int getForwardTipMinute() {
            return this.forwardTipMinute;
        }

        public final List<Class<?>> getSkipClass() {
            return this.skipClass;
        }

        public final ThreadScheduler getThreadScheduler() {
            return this.threadScheduler;
        }

        public int hashCode() {
            List<Class<?>> list = this.skipClass;
            int iHashCode = (((list != null ? list.hashCode() : 0) * 31) + this.forwardTipMinute) * 31;
            DelayModel delayModel = this.delayModel;
            int iHashCode2 = (iHashCode + (delayModel != null ? delayModel.hashCode() : 0)) * 31;
            ThreadScheduler threadScheduler = this.threadScheduler;
            return iHashCode2 + (threadScheduler != null ? threadScheduler.hashCode() : 0);
        }

        public String toString() {
            return "Config(skipClass=" + this.skipClass + ", forwardTipMinute=" + this.forwardTipMinute + ", delayModel=" + this.delayModel + ", threadScheduler=" + this.threadScheduler + ")";
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"Lcom/xuehai/service/control/ControlRealTimeManager$ControlRealTimeCallBack;", "", "()V", "onExit", "", "activity", "Landroid/app/Activity;", "timeControl", "Lcom/xuehai/service/control/TimeControl;", "onSure", "business_release"}, k = 1, mv = {1, 1, 15})
    public static abstract class ControlRealTimeCallBack {
        public abstract void onExit(Activity activity, TimeControl timeControl);

        public void onSure(Activity activity, TimeControl timeControl) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            Intrinsics.checkParameterIsNotNull(timeControl, "timeControl");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0016J\u0016\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0016J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/xuehai/service/control/ControlRealTimeManager$DefThreadScheduler;", "Lcom/xuehai/service/control/ControlRealTimeManager$ThreadScheduler;", "()V", "executorService", "Ljava/util/concurrent/ExecutorService;", "getExecutorService", "()Ljava/util/concurrent/ExecutorService;", "executorService$delegate", "Lkotlin/Lazy;", "mainHandler", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "mainHandler$delegate", "runIo", "", "block", "Lkotlin/Function0;", "runMain", "startDelay", "Lcom/xuehai/service/control/ControlRealTimeManager$ThreadScheduler$Cancelable;", "time", "", "business_release"}, k = 1, mv = {1, 1, 15})
    public static final class DefThreadScheduler implements ThreadScheduler {
        static final KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DefThreadScheduler.class), "mainHandler", "getMainHandler()Landroid/os/Handler;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DefThreadScheduler.class), "executorService", "getExecutorService()Ljava/util/concurrent/ExecutorService;"))};

        private final Lazy mainHandler = LazyKt.lazy(new Function0<Handler>() {
            @Override
            public final Handler invoke() {
                return new Handler(Looper.getMainLooper());
            }
        });

        private final Lazy executorService = LazyKt.lazy(new Function0<ExecutorService>() {
            @Override
            public final ExecutorService invoke() {
                return Executors.newCachedThreadPool();
            }
        });

        private final ExecutorService getExecutorService() {
            Lazy lazy = this.executorService;
            KProperty kProperty = $$delegatedProperties[1];
            return (ExecutorService) lazy.getValue();
        }

        private final Handler getMainHandler() {
            Lazy lazy = this.mainHandler;
            KProperty kProperty = $$delegatedProperties[0];
            return (Handler) lazy.getValue();
        }

        @Override
        public void runIo(final Function0<Unit> block) {
            Object objM1512constructorimpl;
            Intrinsics.checkParameterIsNotNull(block, "block");
            try {
                Result.Companion companion = Result.INSTANCE;
                objM1512constructorimpl = Result.m1512constructorimpl(getExecutorService().submit(new Runnable() {
                    @Override
                    public final void run() {
                        Intrinsics.checkExpressionValueIsNotNull(block.invoke(), "invoke(...)");
                    }
                }));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
            if (thM1515exceptionOrNullimpl != null) {
                ControlRealTimeManager.INSTANCE.log("DefThreadScheduler runIo 失败 ({" + thM1515exceptionOrNullimpl.getMessage() + "})");
            }
        }

        @Override
        public void runMain(Function0<Unit> block) {
            Intrinsics.checkParameterIsNotNull(block, "block");
            getMainHandler().post(new ControlRealTimeManager$sam$java_lang_Runnable$0(block));
        }

        @Override
        public ThreadScheduler.Cancelable startDelay(long time, Function0<Unit> block) {
            Intrinsics.checkParameterIsNotNull(block, "block");
            final ControlRealTimeManager$sam$java_lang_Runnable$0 controlRealTimeManager$sam$java_lang_Runnable$0 = new ControlRealTimeManager$sam$java_lang_Runnable$0(block);
            getMainHandler().postDelayed(controlRealTimeManager$sam$java_lang_Runnable$0, time);
            return new ThreadScheduler.Cancelable() {
                @Override
                public void cancel() {
                    this.this$0.getMainHandler().removeCallbacks(controlRealTimeManager$sam$java_lang_Runnable$0);
                }
            };
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\nJ&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H&¨\u0006\u000b"}, d2 = {"Lcom/xuehai/service/control/ControlRealTimeManager$DelayModel;", "", "computationTime", "", "timeControl", "Lcom/xuehai/service/control/TimeControl;", "log", "Lkotlin/Function1;", "", "", "MaxDelayModel", "business_release"}, k = 1, mv = {1, 1, 15})
    public interface DelayModel {

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J&\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0016J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u001a"}, d2 = {"Lcom/xuehai/service/control/ControlRealTimeManager$DelayModel$MaxDelayModel;", "Lcom/xuehai/service/control/ControlRealTimeManager$DelayModel;", "maxDelayTime", "", "errorDelayTime", "(JJ)V", "getErrorDelayTime", "()J", "getMaxDelayTime", "component1", "component2", "computationTime", "timeControl", "Lcom/xuehai/service/control/TimeControl;", "log", "Lkotlin/Function1;", "", "", "copy", "equals", "", "other", "", "hashCode", "", "toString", "business_release"}, k = 1, mv = {1, 1, 15})
        public static final class MaxDelayModel implements DelayModel {
            private final long errorDelayTime;
            private final long maxDelayTime;

            public MaxDelayModel(long j, long j2) {
                this.maxDelayTime = j;
                this.errorDelayTime = j2;
            }

            public static MaxDelayModel copy$default(MaxDelayModel maxDelayModel, long j, long j2, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = maxDelayModel.maxDelayTime;
                }
                if ((i & 2) != 0) {
                    j2 = maxDelayModel.errorDelayTime;
                }
                return maxDelayModel.copy(j, j2);
            }

            public final long getMaxDelayTime() {
                return this.maxDelayTime;
            }

            public final long getErrorDelayTime() {
                return this.errorDelayTime;
            }

            @Override
            public long computationTime(TimeControl timeControl, Function1<? super String, Unit> log) {
                Intrinsics.checkParameterIsNotNull(log, "log");
                if (timeControl == null) {
                    return this.errorDelayTime;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                long beginTime = timeControl.getBeginTime();
                log.invoke("currentTime：" + jCurrentTimeMillis + " (" + ControlRealTimeManager.INSTANCE.formatDateFull(jCurrentTimeMillis) + ')');
                log.invoke("beginTime：" + beginTime + "  (" + ControlRealTimeManager.INSTANCE.formatDateFull(beginTime) + ')');
                return RangesKt.coerceAtMost(beginTime - jCurrentTimeMillis, this.maxDelayTime);
            }

            public final MaxDelayModel copy(long maxDelayTime, long errorDelayTime) {
                return new MaxDelayModel(maxDelayTime, errorDelayTime);
            }

            public boolean equals(Object other) {
                if (this != other) {
                    if (other instanceof MaxDelayModel) {
                        MaxDelayModel maxDelayModel = (MaxDelayModel) other;
                        if (this.maxDelayTime == maxDelayModel.maxDelayTime) {
                            if (this.errorDelayTime == maxDelayModel.errorDelayTime) {
                            }
                        }
                    }
                    return false;
                }
                return true;
            }

            public final long getErrorDelayTime() {
                return this.errorDelayTime;
            }

            public final long getMaxDelayTime() {
                return this.maxDelayTime;
            }

            public int hashCode() {
                long j = this.maxDelayTime;
                int i = ((int) (j ^ (j >>> 32))) * 31;
                long j2 = this.errorDelayTime;
                return i + ((int) (j2 ^ (j2 >>> 32)));
            }

            public String toString() {
                return "MaxDelayModel(maxDelayTime=" + this.maxDelayTime + ", errorDelayTime=" + this.errorDelayTime + ")";
            }
        }

        long computationTime(TimeControl timeControl, Function1<? super String, Unit> log);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/xuehai/service/control/ControlRealTimeManager$SkipCheckControl;", "", "business_release"}, k = 1, mv = {1, 1, 15})
    public interface SkipCheckControl {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&¨\u0006\f"}, d2 = {"Lcom/xuehai/service/control/ControlRealTimeManager$ThreadScheduler;", "", "runIo", "", "block", "Lkotlin/Function0;", "runMain", "startDelay", "Lcom/xuehai/service/control/ControlRealTimeManager$ThreadScheduler$Cancelable;", "time", "", "Cancelable", "business_release"}, k = 1, mv = {1, 1, 15})
    public interface ThreadScheduler {

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/xuehai/service/control/ControlRealTimeManager$ThreadScheduler$Cancelable;", "", "cancel", "", "business_release"}, k = 1, mv = {1, 1, 15})
        public interface Cancelable {
            void cancel();
        }

        void runIo(Function0<Unit> block);

        void runMain(Function0<Unit> block);

        Cancelable startDelay(long time, Function0<Unit> block);
    }

    private final void cancel() {
        ThreadScheduler.Cancelable cancelable = this.currentCancelable;
        if (cancelable != null) {
            INSTANCE.log("取消上一次或者当前任务");
            cancelable.cancel();
        }
        this.currentCancelable = (ThreadScheduler.Cancelable) null;
    }

    public static boolean checkControl$default(ControlRealTimeManager controlRealTimeManager, ControlReq controlReq, int i, ControlDialog.ControlCallBack controlCallBack, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 5;
        }
        return controlRealTimeManager.checkControl(controlReq, i, controlCallBack);
    }

    private final boolean checkIsStop(Function0<Unit> block) {
        if (getStopFlag()) {
            INSTANCE.log("已经停止了，不需要继续执行");
            return true;
        }
        if (block != null) {
            block.invoke();
        }
        return false;
    }

    static boolean checkIsStop$default(ControlRealTimeManager controlRealTimeManager, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = (Function0) null;
        }
        return controlRealTimeManager.checkIsStop(function0);
    }

    private final long computationDelayTime(TimeControl timeControl) {
        return getDelayModel().computationTime(timeControl, new Function1<String, Unit>() {
            @Override
            public Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            public final void invoke2(String str) {
                Intrinsics.checkParameterIsNotNull(str, "it");
                ControlRealTimeManager.INSTANCE.log(str);
            }
        });
    }

    private final ControlDialog.ControlCallBack createControlCall(final Activity activity, final TimeControl timeControl) {
        return new ControlDialog.ControlCallBack() {
            @Override
            public void onExit() {
                ControlRealTimeManager.INSTANCE.log("用户点击（" + ControlRealTimeManager.INSTANCE.actName(activity) + "） onExit");
                if (activity instanceof ControlRealTimeCallBack) {
                    ControlRealTimeManager.INSTANCE.log(ControlRealTimeManager.INSTANCE.actName(activity) + " 实现ControlRealTimeCallBack 回调 onExit");
                    Activity activity2 = activity;
                    ((ControlRealTimeCallBack) activity2).onExit(activity2, timeControl);
                }
                ControlRealTimeCallBack controlRealTimeCallBack = ControlRealTimeManager.this.controlRealTimeCallBack;
                if (controlRealTimeCallBack != null) {
                    ControlRealTimeManager.INSTANCE.log("回调全局（controlRealTimeCallBack）onExit");
                    controlRealTimeCallBack.onExit(activity, timeControl);
                }
            }

            @Override
            public void onSure() {
                ControlRealTimeManager.INSTANCE.log("用户点击（" + ControlRealTimeManager.INSTANCE.actName(activity) + "） onSure");
                if (activity instanceof ControlRealTimeCallBack) {
                    ControlRealTimeManager.INSTANCE.log(ControlRealTimeManager.INSTANCE.actName(activity) + " 实现ControlRealTimeCallBack 回调 onSure");
                    Activity activity2 = activity;
                    ((ControlRealTimeCallBack) activity2).onSure(activity2, timeControl);
                }
                ControlRealTimeCallBack controlRealTimeCallBack = ControlRealTimeManager.this.controlRealTimeCallBack;
                if (controlRealTimeCallBack != null) {
                    ControlRealTimeManager.INSTANCE.log("回调全局（controlRealTimeCallBack）onSure");
                    controlRealTimeCallBack.onSure(activity, timeControl);
                }
            }
        };
    }

    @JvmStatic
    public static final ControlRealTimeManager get() {
        return INSTANCE.get();
    }

    private final TimeControl getControlData(Activity activity) {
        Activity activity2 = activity;
        String packageName = activity.getPackageName();
        Intrinsics.checkExpressionValueIsNotNull(packageName, "activity.packageName");
        return ControlManager.getControlData(new ControlReq(activity2, packageName), getForwardTipMinute());
    }

    private final DelayModel getDelayModel() {
        return this.config.getDelayModel();
    }

    private final int getForwardTipMinute() {
        return this.config.getForwardTipMinute();
    }

    private final List<Class<?>> getSkipClass() {
        return this.config.getSkipClass();
    }

    private final ThreadScheduler getThreadScheduler() {
        return this.config.getThreadScheduler();
    }

    private final void handleControl(Activity activity) {
        Object objM1512constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            INSTANCE.log("开始获取下一次管控数据 activity：" + INSTANCE.actName(activity));
            TimeControl controlData = getControlData(activity);
            INSTANCE.log("获取成功 timeControl：" + controlData);
            if (!checkIsStop$default(this, null, 1, null)) {
                if (controlData == null) {
                    INSTANCE.log("没有获取到管控数据，开始计算延迟时间");
                    long jCoerceAtLeast = RangesKt.coerceAtLeast(computationDelayTime(null), 1000L);
                    INSTANCE.log("没有获取到管控数据，启用 延迟" + jCoerceAtLeast + "ms 后再次检测");
                    startDelay(jCoerceAtLeast, activity);
                } else if (ControlDataKt.isEnable$default(controlData, 0L, 1, null)) {
                    INSTANCE.log("处于管控中，直接结束");
                    showControl$default(this, true, controlData, activity, 0, 8, null);
                } else {
                    if (!this.advancedFlag) {
                        INSTANCE.log("检查是否需要提前 " + getForwardTipMinute() + "分钟 提醒");
                        if (TimeControl.isInForward$default(controlData, 0L, getForwardTipMinute(), 1, null)) {
                            INSTANCE.log("处于 " + getForwardTipMinute() + "分钟 弹出提醒框");
                            this.advancedFlag = true;
                            showControl$default(this, false, controlData, activity, 0, 8, null);
                        }
                    }
                    INSTANCE.log("开始计算延迟时间");
                    long jComputationDelayTime = computationDelayTime(controlData);
                    INSTANCE.log("延迟时间 time = " + jComputationDelayTime);
                    if (jComputationDelayTime <= 0) {
                        INSTANCE.log("延迟时间小于0 直接弹出管控弹窗，并且退出");
                        showControl$default(this, true, controlData, activity, 0, 8, null);
                    } else {
                        startDelay(jComputationDelayTime, activity);
                    }
                }
            }
            objM1512constructorimpl = Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
        if (thM1515exceptionOrNullimpl != null) {
            INSTANCE.log("检查管控调用：失败 (activity=" + INSTANCE.actName(activity) + "),error：" + thM1515exceptionOrNullimpl.getMessage());
            thM1515exceptionOrNullimpl.printStackTrace();
            long jCoerceAtLeast2 = RangesKt.coerceAtLeast(computationDelayTime(null), 1000L);
            INSTANCE.log("启用 延迟" + jCoerceAtLeast2 + "ms 后再次检测");
            startDelay(jCoerceAtLeast2, activity);
        }
    }

    public static ControlRealTimeManager init$default(ControlRealTimeManager controlRealTimeManager, Application application, Config config, int i, Object obj) {
        if ((i & 2) != 0) {
            config = new Config(null, 0, null, null, 15, null);
        }
        return controlRealTimeManager.init(application, config);
    }

    private final boolean isActivityDestroyed(Activity activity) {
        return Build.VERSION.SDK_INT >= 17 ? activity.isDestroyed() : activity.isFinishing();
    }

    private final boolean isSkip(Activity activity) {
        if (activity instanceof SkipCheckControl) {
            INSTANCE.log("activity：" + INSTANCE.actName(activity) + " 实现了 SkipCheckControl 直接跳过");
            return true;
        }
        boolean zContains = getSkipClass().contains(activity.getClass());
        if (zContains) {
            INSTANCE.log("activity：" + INSTANCE.actName(activity) + " 属于跳过界面");
        }
        return zContains;
    }

    private final boolean getStopFlag() {
        return this.stopFlag;
    }

    public static void onPause$default(ControlRealTimeManager controlRealTimeManager, Activity activity, int i, Object obj) {
        if ((i & 1) != 0) {
            activity = (Activity) null;
        }
        controlRealTimeManager.onPause(activity);
    }

    private final void showControl(boolean isControl, final TimeControl timeControl, final Activity activity, final int forwardTipMinute) {
        INSTANCE.log("显示管控弹框->是否处于管控中:" + isControl + " timeControl = " + timeControl + ", activity = " + INSTANCE.actName(activity) + ", forwardTipMinute = " + forwardTipMinute);
        if (isControl) {
            INSTANCE.log("处于管控中，停止检测任务");
            stop();
        }
        getThreadScheduler().runMain(new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                Object objM1512constructorimpl;
                Activity activity2 = activity;
                Activity activity3 = activity2;
                String packageName = activity2.getPackageName();
                Intrinsics.checkExpressionValueIsNotNull(packageName, "activity.packageName");
                int i = forwardTipMinute;
                TimeControl timeControl2 = timeControl;
                ControlDialog controlDialogCreateControlDialog = ControlManager.createControlDialog(activity3, packageName, i, timeControl2, ControlRealTimeManager.this.createControlCall(activity, timeControl2));
                if (controlDialogCreateControlDialog == null) {
                    ControlRealTimeManager.INSTANCE.log("构建dialog为null，不显示");
                    return;
                }
                if (ControlRealTimeManager.this.isActivityDestroyed(activity)) {
                    ControlRealTimeManager.INSTANCE.log("当前activity(" + ControlRealTimeManager.INSTANCE.actName(activity) + ")处于销毁中，不显示");
                    return;
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    controlDialogCreateControlDialog.show();
                    objM1512constructorimpl = Result.m1512constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
                if (thM1515exceptionOrNullimpl != null) {
                    ControlRealTimeManager.INSTANCE.log("显示管控弹窗：失败 (timeControl=" + timeControl + "),error：" + thM1515exceptionOrNullimpl.getMessage());
                    thM1515exceptionOrNullimpl.printStackTrace();
                }
                if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
                    ControlRealTimeManager.INSTANCE.log("显示管控弹框：成功 (timeControl=" + timeControl + ')');
                }
            }
        });
    }

    static void showControl$default(ControlRealTimeManager controlRealTimeManager, boolean z, TimeControl timeControl, Activity activity, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = controlRealTimeManager.getForwardTipMinute();
        }
        controlRealTimeManager.showControl(z, timeControl, activity, i);
    }

    private final void startDelay(final long time, final Activity activity) {
        INSTANCE.log("开始延迟任务  time: " + time + "ms, activity: " + INSTANCE.actName(activity));
        checkIsStop(new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                ControlRealTimeManager controlRealTimeManager = ControlRealTimeManager.this;
                controlRealTimeManager.setCurrentCancelable(controlRealTimeManager.getThreadScheduler().startDelay(time, new Function0<Unit>() {
                    {
                        super(0);
                    }

                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                        ControlRealTimeManager.this.startWork(activity);
                    }
                }));
            }
        });
    }

    private final void startWork(final Activity activity) {
        if (checkIsStop$default(this, null, 1, null)) {
            return;
        }
        getThreadScheduler().runIo(new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                ControlRealTimeManager.this.handleControl(activity);
            }
        });
    }

    private final void stop() {
        INSTANCE.log("停止当前任务");
        this.stopFlag = true;
        cancel();
    }

    public final boolean checkControl(ControlReq req, int forwardTipMinute, ControlDialog.ControlCallBack controlCallBack) {
        ControlDialog controlDialogCreateControlDialog;
        Intrinsics.checkParameterIsNotNull(req, "req");
        TimeControl controlData = ControlManager.getControlData(req, forwardTipMinute);
        if (controlData == null || (controlDialogCreateControlDialog = ControlManager.createControlDialog(req.getContext(), req.getPackageName(), forwardTipMinute, controlData, controlCallBack)) == null) {
            return false;
        }
        if (TimeControl.isInForward$default(controlData, 0L, getForwardTipMinute(), 1, null)) {
            INSTANCE.log("checkControl 处于 " + getForwardTipMinute() + "分钟 弹出提醒框");
            this.advancedFlag = true;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            controlDialogCreateControlDialog.show();
            Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        return true;
    }

    public final boolean getAdvancedFlag() {
        return this.advancedFlag;
    }

    public final ThreadScheduler.Cancelable getCurrentCancelable() {
        return this.currentCancelable;
    }

    public final ControlRealTimeManager init(Application application) {
        return init$default(this, application, null, 2, null);
    }

    public final ControlRealTimeManager init(Application context, Config config) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(config, "config");
        INSTANCE.log("初始化->context: " + context + " ,config：" + config);
        this.config = config;
        context.registerActivityLifecycleCallbacks(this);
        return this;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        onPause(activity);
    }

    @Override
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        onResume(activity);
    }

    @Override
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(outState, "outState");
    }

    @Override
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    public final void onPause(Activity activity) {
        Companion companion = INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("onPause(");
        sb.append(activity == null ? "" : INSTANCE.actName(activity));
        sb.append(") 停止实时监控管控");
        companion.log(sb.toString());
        stop();
    }

    public final void onResume(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        INSTANCE.log("onResume(" + INSTANCE.actName(activity) + ')');
        if (isSkip(activity)) {
            return;
        }
        INSTANCE.log(INSTANCE.actName(activity) + " 开始实时监听管控");
        this.stopFlag = false;
        cancel();
        startWork(activity);
    }

    public final void setAdvancedFlag(boolean z) {
        this.advancedFlag = z;
    }

    public final ControlRealTimeManager setControlCallBack(ControlRealTimeCallBack controlRealTimeCallBack) {
        Intrinsics.checkParameterIsNotNull(controlRealTimeCallBack, "controlRealTimeCallBack");
        INSTANCE.log("设置全局控制回调");
        this.controlRealTimeCallBack = controlRealTimeCallBack;
        return this;
    }

    public final void setCurrentCancelable(ThreadScheduler.Cancelable cancelable) {
        this.currentCancelable = cancelable;
    }
}
