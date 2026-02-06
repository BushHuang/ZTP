package com.xuehai.service.upgrade;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.xh.xhcore.common.data.XmData;
import com.xh.xhcore.common.http.XHRequestCallBack;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xh.xhcore.common.util.XHAppUtil;
import com.xuehai.provider.core.dto.CPVDUser;
import com.xuehai.service.control.ControlRealTimeManager;
import com.xuehai.service.control.TimeControl;
import com.xuehai.service.upgrade.loader.DataLoader;
import com.xuehai.service.upgrade.view.ReminderDialog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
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

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003`abB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001dH\u0007J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001a\u0010#\u001a\u00020\u00162\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010%H\u0002J\u0012\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J4\u0010*\u001a\u0004\u0018\u00010\u000f2\u0006\u0010!\u001a\u00020+2\u0006\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020\u0016H\u0003J\u0010\u00101\u001a\u0002022\u0006\u0010!\u001a\u00020\u001dH\u0002J\u001a\u00103\u001a\u00020\u00002\u0006\u0010!\u001a\u0002042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u00105\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u00106\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u00107\u001a\u00020\u0016H\u0002J \u00108\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020/H\u0002J\u001a\u00109\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u0010\u0010<\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010=\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001a\u0010>\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u0010\u0010?\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010@\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010A\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010B\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020;H\u0016J\u0010\u0010D\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010E\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001a\u0010F\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u0010\u0010G\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010H\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010I\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010J\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020;H\u0016J\u0010\u0010K\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010L\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010M\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010N\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020;H\u0016J\u0010\u0010O\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010P\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0014\u0010Q\u001a\u00020\u001f2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u0010\u0010R\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J0\u0010S\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010T\u001a\u0002022\u000e\u0010U\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010VH\u0002J\u001a\u0010W\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020+2\b\u0010X\u001a\u0004\u0018\u00010YH\u0002J\u0010\u0010Z\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001dH\u0007J\u0018\u0010[\u001a\u00020\u001f2\u0006\u0010\\\u001a\u00020'2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010]\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010^\u001a\u00020\u001fH\u0002J2\u0010_\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020\u0016H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006c"}, d2 = {"Lcom/xuehai/service/upgrade/ReleaseNoteReminder;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "()V", "TAG", "", "config", "Lcom/xuehai/service/upgrade/ReleaseNoteReminder$Config;", "currentCancelable", "Lcom/xuehai/service/upgrade/ReleaseNoteReminder$ThreadScheduler$Cancelable;", "delayModel", "Lcom/xuehai/service/control/ControlRealTimeManager$DelayModel;", "getDelayModel", "()Lcom/xuehai/service/control/ControlRealTimeManager$DelayModel;", "reminderDialogWeakReference", "Ljava/lang/ref/WeakReference;", "Lcom/xuehai/service/upgrade/view/ReminderDialog;", "skipClass", "", "Ljava/lang/Class;", "getSkipClass", "()Ljava/util/List;", "stopFlag", "", "threadScheduler", "Lcom/xuehai/service/upgrade/ReleaseNoteReminder$ThreadScheduler;", "getThreadScheduler", "()Lcom/xuehai/service/upgrade/ReleaseNoteReminder$ThreadScheduler;", "actName", "activity", "Landroid/app/Activity;", "cancel", "", "checkAndShow", "context", "checkInBackground", "checkIsStop", "block", "Lkotlin/Function0;", "computationDelayTime", "", "timeControl", "Lcom/xuehai/service/control/TimeControl;", "createReminderDialog", "Landroid/content/Context;", "userId", "packageName", "note", "Lcom/xuehai/service/upgrade/ReleaseNote;", "showHistoryTips", "getLatestReminderVersion", "", "init", "Landroid/app/Application;", "isActivityDestroyed", "isSkip", "isStop", "markReminded", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityPostCreated", "onActivityPostDestroyed", "onActivityPostPaused", "onActivityPostResumed", "onActivityPostSaveInstanceState", "outState", "onActivityPostStarted", "onActivityPostStopped", "onActivityPreCreated", "onActivityPreDestroyed", "onActivityPrePaused", "onActivityPreResumed", "onActivityPreSaveInstanceState", "onActivityPreStarted", "onActivityPreStopped", "onActivityResumed", "onActivitySaveInstanceState", "onActivityStarted", "onActivityStopped", "onPause", "onResume", "reqReleaseNote", "versionCode", "callback", "Lcom/xh/xhcore/common/http/XHRequestCallBack$HttpCallBack;", "resetDialog", "callBack", "Lcom/xuehai/service/upgrade/view/ReminderDialog$CallBack;", "showVersionHistoryList", "startDelay", "time", "startWork", "stop", "tryShowReleaseNote", "Config", "DefThreadScheduler", "ThreadScheduler", "business_release"}, k = 1, mv = {1, 1, 15})
public final class ReleaseNoteReminder implements Application.ActivityLifecycleCallbacks {
    private static final String TAG = "ReleaseNoteReminder";
    private static ThreadScheduler.Cancelable currentCancelable;
    private static WeakReference<ReminderDialog> reminderDialogWeakReference;
    public static final ReleaseNoteReminder INSTANCE = new ReleaseNoteReminder();
    private static Config config = new Config(null, null, null, 7, null);
    private static volatile boolean stopFlag = true;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/xuehai/service/upgrade/ReleaseNoteReminder$Config;", "", "skipClass", "", "Ljava/lang/Class;", "delayModel", "Lcom/xuehai/service/control/ControlRealTimeManager$DelayModel;", "threadScheduler", "Lcom/xuehai/service/upgrade/ReleaseNoteReminder$ThreadScheduler;", "(Ljava/util/List;Lcom/xuehai/service/control/ControlRealTimeManager$DelayModel;Lcom/xuehai/service/upgrade/ReleaseNoteReminder$ThreadScheduler;)V", "getDelayModel", "()Lcom/xuehai/service/control/ControlRealTimeManager$DelayModel;", "getSkipClass", "()Ljava/util/List;", "getThreadScheduler", "()Lcom/xuehai/service/upgrade/ReleaseNoteReminder$ThreadScheduler;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "business_release"}, k = 1, mv = {1, 1, 15})
    public static final class Config {
        private final ControlRealTimeManager.DelayModel delayModel;
        private final List<Class<?>> skipClass;
        private final ThreadScheduler threadScheduler;

        public Config() {
            this(null, null, null, 7, null);
        }

        public Config(List<? extends Class<?>> list, ControlRealTimeManager.DelayModel delayModel, ThreadScheduler threadScheduler) {
            Intrinsics.checkParameterIsNotNull(list, "skipClass");
            Intrinsics.checkParameterIsNotNull(delayModel, "delayModel");
            Intrinsics.checkParameterIsNotNull(threadScheduler, "threadScheduler");
            this.skipClass = list;
            this.delayModel = delayModel;
            this.threadScheduler = threadScheduler;
        }

        public Config(ArrayList arrayList, ControlRealTimeManager.DelayModel.MaxDelayModel maxDelayModel, DefThreadScheduler defThreadScheduler, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new ArrayList() : arrayList, (i & 2) != 0 ? new ControlRealTimeManager.DelayModel.MaxDelayModel(60000L, 60000L) : maxDelayModel, (i & 4) != 0 ? new DefThreadScheduler() : defThreadScheduler);
        }

        public static Config copy$default(Config config, List list, ControlRealTimeManager.DelayModel delayModel, ThreadScheduler threadScheduler, int i, Object obj) {
            if ((i & 1) != 0) {
                list = config.skipClass;
            }
            if ((i & 2) != 0) {
                delayModel = config.delayModel;
            }
            if ((i & 4) != 0) {
                threadScheduler = config.threadScheduler;
            }
            return config.copy(list, delayModel, threadScheduler);
        }

        public final List<Class<?>> component1() {
            return this.skipClass;
        }

        public final ControlRealTimeManager.DelayModel getDelayModel() {
            return this.delayModel;
        }

        public final ThreadScheduler getThreadScheduler() {
            return this.threadScheduler;
        }

        public final Config copy(List<? extends Class<?>> skipClass, ControlRealTimeManager.DelayModel delayModel, ThreadScheduler threadScheduler) {
            Intrinsics.checkParameterIsNotNull(skipClass, "skipClass");
            Intrinsics.checkParameterIsNotNull(delayModel, "delayModel");
            Intrinsics.checkParameterIsNotNull(threadScheduler, "threadScheduler");
            return new Config(skipClass, delayModel, threadScheduler);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.skipClass, config.skipClass) && Intrinsics.areEqual(this.delayModel, config.delayModel) && Intrinsics.areEqual(this.threadScheduler, config.threadScheduler);
        }

        public final ControlRealTimeManager.DelayModel getDelayModel() {
            return this.delayModel;
        }

        public final List<Class<?>> getSkipClass() {
            return this.skipClass;
        }

        public final ThreadScheduler getThreadScheduler() {
            return this.threadScheduler;
        }

        public int hashCode() {
            List<Class<?>> list = this.skipClass;
            int iHashCode = (list != null ? list.hashCode() : 0) * 31;
            ControlRealTimeManager.DelayModel delayModel = this.delayModel;
            int iHashCode2 = (iHashCode + (delayModel != null ? delayModel.hashCode() : 0)) * 31;
            ThreadScheduler threadScheduler = this.threadScheduler;
            return iHashCode2 + (threadScheduler != null ? threadScheduler.hashCode() : 0);
        }

        public String toString() {
            return "Config(skipClass=" + this.skipClass + ", delayModel=" + this.delayModel + ", threadScheduler=" + this.threadScheduler + ")";
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0016J\u0016\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0016J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/xuehai/service/upgrade/ReleaseNoteReminder$DefThreadScheduler;", "Lcom/xuehai/service/upgrade/ReleaseNoteReminder$ThreadScheduler;", "()V", "executorService", "Ljava/util/concurrent/ExecutorService;", "getExecutorService", "()Ljava/util/concurrent/ExecutorService;", "executorService$delegate", "Lkotlin/Lazy;", "mainHandler", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "mainHandler$delegate", "runIo", "", "block", "Lkotlin/Function0;", "runMain", "startDelay", "Lcom/xuehai/service/upgrade/ReleaseNoteReminder$ThreadScheduler$Cancelable;", "time", "", "business_release"}, k = 1, mv = {1, 1, 15})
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
                LogUtils.Companion.d$default(LogUtils.INSTANCE, "ReleaseNoteReminder", "DefThreadScheduler runIo 失败 ({" + thM1515exceptionOrNullimpl.getMessage() + "})", null, 4, null);
            }
        }

        @Override
        public void runMain(Function0<Unit> block) {
            Intrinsics.checkParameterIsNotNull(block, "block");
            getMainHandler().post(new ReleaseNoteReminder$sam$java_lang_Runnable$0(block));
        }

        @Override
        public ThreadScheduler.Cancelable startDelay(long time, Function0<Unit> block) {
            Intrinsics.checkParameterIsNotNull(block, "block");
            final ReleaseNoteReminder$sam$java_lang_Runnable$0 releaseNoteReminder$sam$java_lang_Runnable$0 = new ReleaseNoteReminder$sam$java_lang_Runnable$0(block);
            getMainHandler().postDelayed(releaseNoteReminder$sam$java_lang_Runnable$0, time);
            return new ThreadScheduler.Cancelable() {
                @Override
                public void cancel() {
                    this.this$0.getMainHandler().removeCallbacks(releaseNoteReminder$sam$java_lang_Runnable$0);
                }
            };
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&¨\u0006\f"}, d2 = {"Lcom/xuehai/service/upgrade/ReleaseNoteReminder$ThreadScheduler;", "", "runIo", "", "block", "Lkotlin/Function0;", "runMain", "startDelay", "Lcom/xuehai/service/upgrade/ReleaseNoteReminder$ThreadScheduler$Cancelable;", "time", "", "Cancelable", "business_release"}, k = 1, mv = {1, 1, 15})
    public interface ThreadScheduler {

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/xuehai/service/upgrade/ReleaseNoteReminder$ThreadScheduler$Cancelable;", "", "cancel", "", "business_release"}, k = 1, mv = {1, 1, 15})
        public interface Cancelable {
            void cancel();
        }

        void runIo(Function0<Unit> block);

        void runMain(Function0<Unit> block);

        Cancelable startDelay(long time, Function0<Unit> block);
    }

    private ReleaseNoteReminder() {
    }

    private final String actName(Activity activity) {
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "activity.javaClass.simpleName");
        return simpleName;
    }

    private final void cancel() {
        ThreadScheduler.Cancelable cancelable = currentCancelable;
        if (cancelable != null) {
            LogUtils.Companion.d$default(LogUtils.INSTANCE, "ReleaseNoteReminder", "取消上一次或者当前任务", null, 4, null);
            cancelable.cancel();
        }
        currentCancelable = (ThreadScheduler.Cancelable) null;
    }

    private final void checkInBackground(final Activity activity) {
        final CPVDUser user = XmData.getUser();
        if (user != null) {
            final String packageName = activity.getPackageName();
            final int versionCode = XHAppUtil.getVersionCode();
            if (getLatestReminderVersion(activity) < versionCode) {
                long userId = user.getUserId();
                Intrinsics.checkExpressionValueIsNotNull(packageName, "packageName");
                reqReleaseNote(userId, packageName, versionCode, new XHRequestCallBack.HttpCallBack<ReleaseNote>() {
                    @Override
                    public void failed(int p0, String p1) {
                        long jCoerceAtLeast = RangesKt.coerceAtLeast(ReleaseNoteReminder.INSTANCE.computationDelayTime(null), 1000L);
                        LogUtils.Companion.d$default(LogUtils.INSTANCE, "ReleaseNoteReminder", "获取到更新说明数据失败，启用 延迟" + jCoerceAtLeast + "ms 后再次检测", null, 4, null);
                        ReleaseNoteReminder.INSTANCE.startDelay(jCoerceAtLeast, activity);
                    }

                    @Override
                    public void success(ReleaseNote p0) {
                        if (p0 == null || !p0.shouldRemind() || ReleaseNoteReminder.INSTANCE.getLatestReminderVersion(activity) >= versionCode) {
                            return;
                        }
                        ReleaseNoteReminder releaseNoteReminder = ReleaseNoteReminder.INSTANCE;
                        Activity activity2 = activity;
                        long userId2 = user.getUserId();
                        String str = packageName;
                        Intrinsics.checkExpressionValueIsNotNull(str, "packageName");
                        ReleaseNoteReminder.tryShowReleaseNote$default(releaseNoteReminder, activity2, userId2, str, p0, false, 16, null);
                    }
                });
            }
        }
    }

    private final boolean checkIsStop(Function0<Unit> block) {
        if (isStop()) {
            LogUtils.Companion.d$default(LogUtils.INSTANCE, "ReleaseNoteReminder", "已经停止了，不需要继续执行", null, 4, null);
            return true;
        }
        if (block != null) {
            block.invoke();
        }
        return false;
    }

    static boolean checkIsStop$default(ReleaseNoteReminder releaseNoteReminder, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = (Function0) null;
        }
        return releaseNoteReminder.checkIsStop(function0);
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
                LogUtils.INSTANCE.d(str);
            }
        });
    }

    @JvmStatic
    private static final ReminderDialog createReminderDialog(Context context, long j, String str, ReleaseNote releaseNote) {
        return createReminderDialog$default(context, j, str, releaseNote, false, 16, null);
    }

    @JvmStatic
    private static final ReminderDialog createReminderDialog(Context context, final long userId, final String packageName, final ReleaseNote note, final boolean showHistoryTips) {
        String url;
        ReminderDialog reminderDialogResetDialog = INSTANCE.resetDialog(context, new ReminderDialog.CallBack() {
            @Override
            public final void onSure() {
                if (showHistoryTips) {
                    return;
                }
                ReleaseNoteReminder.INSTANCE.markReminded(userId, packageName, note);
            }
        });
        if (!showHistoryTips || (url = note.getHistoryUrl()) == null) {
            url = note.getUrl();
        }
        reminderDialogResetDialog.setContent(url).setIsBlur(true);
        return reminderDialogResetDialog;
    }

    static ReminderDialog createReminderDialog$default(Context context, long j, String str, ReleaseNote releaseNote, boolean z, int i, Object obj) {
        return createReminderDialog(context, j, str, releaseNote, (i & 16) != 0 ? false : z);
    }

    private final ControlRealTimeManager.DelayModel getDelayModel() {
        return config.getDelayModel();
    }

    private final int getLatestReminderVersion(Activity context) {
        return DataLoader.INSTANCE.getLastReminderVersionCode(context);
    }

    private final List<Class<?>> getSkipClass() {
        return config.getSkipClass();
    }

    private final ThreadScheduler getThreadScheduler() {
        return config.getThreadScheduler();
    }

    public static ReleaseNoteReminder init$default(ReleaseNoteReminder releaseNoteReminder, Application application, Config config2, int i, Object obj) {
        if ((i & 2) != 0) {
            config2 = new Config(null, null, null, 7, null);
        }
        return releaseNoteReminder.init(application, config2);
    }

    private final boolean isActivityDestroyed(Activity activity) {
        return Build.VERSION.SDK_INT >= 17 ? activity.isDestroyed() : activity.isFinishing();
    }

    private final boolean isSkip(Activity activity) {
        if (activity instanceof ControlRealTimeManager.SkipCheckControl) {
            LogUtils.Companion.d$default(LogUtils.INSTANCE, "ReleaseNoteReminder", "activity：" + actName(activity) + " 实现了 SkipCheckControl 直接跳过", null, 4, null);
            return true;
        }
        boolean zContains = getSkipClass().contains(activity.getClass());
        if (zContains) {
            LogUtils.Companion.d$default(LogUtils.INSTANCE, "ReleaseNoteReminder", "activity：" + INSTANCE.actName(activity) + " 属于跳过界面", null, 4, null);
        }
        return zContains;
    }

    private final boolean isStop() {
        return stopFlag;
    }

    private final void markReminded(long userId, String packageName, ReleaseNote note) {
        DataLoader.INSTANCE.updateReminded(userId, packageName, note, null);
    }

    private final void onPause(Activity activity) {
        LogUtils.Companion companion = LogUtils.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("onPause(");
        sb.append(activity == null ? "" : actName(activity));
        sb.append(") 停止实时监控");
        LogUtils.Companion.d$default(companion, "ReleaseNoteReminder", sb.toString(), null, 4, null);
        stop();
    }

    static void onPause$default(ReleaseNoteReminder releaseNoteReminder, Activity activity, int i, Object obj) {
        if ((i & 1) != 0) {
            activity = (Activity) null;
        }
        releaseNoteReminder.onPause(activity);
    }

    private final void onResume(Activity activity) {
        if (isSkip(activity)) {
            return;
        }
        LogUtils.Companion.d$default(LogUtils.INSTANCE, "ReleaseNoteReminder", actName(activity) + " 开始实时监听", null, 4, null);
        stopFlag = false;
        cancel();
        startDelay(1500L, activity);
    }

    private final void reqReleaseNote(long userId, String packageName, int versionCode, XHRequestCallBack.HttpCallBack<ReleaseNote> callback) {
        DataLoader.INSTANCE.syncRemoteData(userId, packageName, versionCode, callback);
    }

    private final ReminderDialog resetDialog(Context context, ReminderDialog.CallBack callBack) {
        WeakReference<ReminderDialog> weakReference = reminderDialogWeakReference;
        ReminderDialog reminderDialog = weakReference != null ? weakReference.get() : null;
        if (reminderDialog != null && reminderDialog.isShowing()) {
            Context context2 = reminderDialog.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context2, "reminderDialog.context");
            if ((context2 instanceof Activity) && !((Activity) context2).isFinishing()) {
                reminderDialog.dismiss();
            }
        }
        ReminderDialog reminderDialog2 = new ReminderDialog(context, callBack);
        reminderDialogWeakReference = new WeakReference<>(reminderDialog2);
        return reminderDialog2;
    }

    @JvmStatic
    public static final void showVersionHistoryList(final Activity context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        final CPVDUser user = XmData.getUser();
        if (user == null) {
            Toast.makeText(context, "请登录", 1).show();
            return;
        }
        final String packageName = context.getPackageName();
        int versionCode = XHAppUtil.getVersionCode();
        ReleaseNoteReminder releaseNoteReminder = INSTANCE;
        long userId = user.getUserId();
        Intrinsics.checkExpressionValueIsNotNull(packageName, "packageName");
        releaseNoteReminder.reqReleaseNote(userId, packageName, versionCode, new XHRequestCallBack.HttpCallBack<ReleaseNote>() {
            @Override
            public void failed(int p0, String p1) {
                Toast.makeText(context, "获取应用更新说明失败", 1).show();
            }

            @Override
            public void success(ReleaseNote p0) {
                if (p0 != null) {
                    ReleaseNoteReminder releaseNoteReminder2 = ReleaseNoteReminder.INSTANCE;
                    Activity activity = context;
                    long userId2 = user.getUserId();
                    String str = packageName;
                    Intrinsics.checkExpressionValueIsNotNull(str, "packageName");
                    releaseNoteReminder2.tryShowReleaseNote(activity, userId2, str, p0, true);
                }
            }
        });
    }

    private final void startDelay(final long time, final Activity activity) {
        LogUtils.Companion.d$default(LogUtils.INSTANCE, "ReleaseNoteReminder", "开始延迟任务  time: " + time + "ms, activity: " + actName(activity), null, 4, null);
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
                ReleaseNoteReminder releaseNoteReminder = ReleaseNoteReminder.INSTANCE;
                ReleaseNoteReminder.currentCancelable = ReleaseNoteReminder.INSTANCE.getThreadScheduler().startDelay(time, new Function0<Unit>() {
                    {
                        super(0);
                    }

                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                        ReleaseNoteReminder.INSTANCE.startWork(activity);
                    }
                });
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
                ReleaseNoteReminder.INSTANCE.checkInBackground(activity);
            }
        });
    }

    private final void stop() {
        LogUtils.Companion.d$default(LogUtils.INSTANCE, "ReleaseNoteReminder", "停止当前任务", null, 4, null);
        stopFlag = true;
        cancel();
    }

    private final void tryShowReleaseNote(final Activity activity, final long userId, final String packageName, final ReleaseNote note, final boolean showHistoryTips) {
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
                ReminderDialog reminderDialogCreateReminderDialog = ReleaseNoteReminder.createReminderDialog(activity, userId, packageName, note, showHistoryTips);
                if (ReleaseNoteReminder.INSTANCE.isActivityDestroyed(activity)) {
                    LogUtils.Companion.d$default(LogUtils.INSTANCE, "ReleaseNoteReminder", "当前activity(" + ReleaseNoteReminder.INSTANCE.actName(activity) + ")处于销毁中，不显示", null, 4, null);
                    return;
                }
                if (reminderDialogCreateReminderDialog != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        reminderDialogCreateReminderDialog.show();
                        objM1512constructorimpl = Result.m1512constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
                    if (thM1515exceptionOrNullimpl != null) {
                        LogUtils.Companion.d$default(LogUtils.INSTANCE, "ReleaseNoteReminder", "显示更新说明弹窗：失败,error：" + thM1515exceptionOrNullimpl.getMessage(), null, 4, null);
                        thM1515exceptionOrNullimpl.printStackTrace();
                    }
                    if (Result.m1519isSuccessimpl(objM1512constructorimpl)) {
                        LogUtils.Companion.d$default(LogUtils.INSTANCE, "ReleaseNoteReminder", "显示更新说明弹窗：成功", null, 4, null);
                    }
                }
            }
        });
    }

    static void tryShowReleaseNote$default(ReleaseNoteReminder releaseNoteReminder, Activity activity, long j, String str, ReleaseNote releaseNote, boolean z, int i, Object obj) {
        releaseNoteReminder.tryShowReleaseNote(activity, j, str, releaseNote, (i & 16) != 0 ? false : z);
    }

    public final void checkAndShow(final Activity context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        final CPVDUser user = XmData.getUser();
        if (user == null) {
            Toast.makeText(context, "请登录", 1).show();
            return;
        }
        final String packageName = context.getPackageName();
        int versionCode = XHAppUtil.getVersionCode();
        long userId = user.getUserId();
        Intrinsics.checkExpressionValueIsNotNull(packageName, "packageName");
        reqReleaseNote(userId, packageName, versionCode, new XHRequestCallBack.HttpCallBack<ReleaseNote>() {
            @Override
            public void failed(int p0, String p1) {
                Toast.makeText(context, "获取应用更新说明失败", 1).show();
            }

            @Override
            public void success(ReleaseNote p0) {
                if (p0 != null) {
                    ReleaseNoteReminder releaseNoteReminder = ReleaseNoteReminder.INSTANCE;
                    Activity activity = context;
                    long userId2 = user.getUserId();
                    String str = packageName;
                    Intrinsics.checkExpressionValueIsNotNull(str, "packageName");
                    ReleaseNoteReminder.tryShowReleaseNote$default(releaseNoteReminder, activity, userId2, str, p0, false, 16, null);
                }
            }
        });
    }

    public final ReleaseNoteReminder init(Application application) {
        return init$default(this, application, null, 2, null);
    }

    public final ReleaseNoteReminder init(Application context, Config config2) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(config2, "config");
        LogUtils.Companion.d$default(LogUtils.INSTANCE, "ReleaseNoteReminder", "初始化->context: " + context + " ,config：" + config2, null, 4, null);
        config = config2;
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
    public void onActivityPostCreated(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override
    public void onActivityPostDestroyed(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override
    public void onActivityPostPaused(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override
    public void onActivityPostResumed(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override
    public void onActivityPostSaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(outState, "outState");
    }

    @Override
    public void onActivityPostStarted(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override
    public void onActivityPostStopped(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override
    public void onActivityPreCreated(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override
    public void onActivityPreDestroyed(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override
    public void onActivityPrePaused(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override
    public void onActivityPreResumed(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override
    public void onActivityPreSaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(outState, "outState");
    }

    @Override
    public void onActivityPreStarted(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
    }

    @Override
    public void onActivityPreStopped(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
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
}
