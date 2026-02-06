package com.xuehai.launcher.control;

import android.os.Handler;
import android.os.HandlerThread;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.event.LogoutEvent;
import com.xuehai.launcher.common.event.PrepareLogoutEvent;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.sdk.proxy.PolicyManager;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.app.SpecialApp;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001!B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0002J(\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002J\u0006\u0010\u0017\u001a\u00020\u0011J\u0006\u0010\u0018\u001a\u00020\u0011J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001dH\u0007J\u0006\u0010\u001e\u001a\u00020\u0011J\u0016\u0010\u001f\u001a\u00020\u00112\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u0013H\u0002R\u0018\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u0018\u0010\u0006\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0002R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/xuehai/launcher/control/ControlAppManager;", "", "()V", "controlAppHandler", "Landroid/os/Handler;", "getControlAppHandler$annotations", "controlAppThread", "Landroid/os/HandlerThread;", "getControlAppThread$annotations", "historyOperatedApps", "Ljava/util/HashMap;", "", "Lcom/xuehai/launcher/control/ControlAppManager$ControlAppState;", "Lkotlin/collections/HashMap;", "allApps", "", "controlAppsSuspend", "", "disableList", "", "enable", "", "force", "disableApps", "enableApps", "onUserLogout", "event", "Lcom/xuehai/launcher/common/event/LogoutEvent;", "onUserPrepareLogout", "Lcom/xuehai/launcher/common/event/PrepareLogoutEvent;", "reset", "updateAppState", "expectAppStates", "ControlAppState", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlAppManager {
    public static final ControlAppManager INSTANCE = new ControlAppManager();
    private static volatile Handler controlAppHandler;
    private static volatile HandlerThread controlAppThread;
    private static final HashMap<String, ControlAppState> historyOperatedApps;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/control/ControlAppManager$ControlAppState;", "", "packageName", "", "enable", "", "force", "(Ljava/lang/String;ZZ)V", "getEnable", "()Z", "getForce", "getPackageName", "()Ljava/lang/String;", "setPackageName", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private static final class ControlAppState {
        private final boolean enable;
        private final boolean force;
        private String packageName;

        public ControlAppState(String str, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(str, "packageName");
            this.packageName = str;
            this.enable = z;
            this.force = z2;
        }

        public ControlAppState(String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, (i & 4) != 0 ? false : z2);
        }

        public static ControlAppState copy$default(ControlAppState controlAppState, String str, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = controlAppState.packageName;
            }
            if ((i & 2) != 0) {
                z = controlAppState.enable;
            }
            if ((i & 4) != 0) {
                z2 = controlAppState.force;
            }
            return controlAppState.copy(str, z, z2);
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final boolean getForce() {
            return this.force;
        }

        public final ControlAppState copy(String packageName, boolean enable, boolean force) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return new ControlAppState(packageName, enable, force);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ControlAppState)) {
                return false;
            }
            ControlAppState controlAppState = (ControlAppState) other;
            return Intrinsics.areEqual(this.packageName, controlAppState.packageName) && this.enable == controlAppState.enable && this.force == controlAppState.force;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final boolean getForce() {
            return this.force;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public int hashCode() {
            int iHashCode = this.packageName.hashCode() * 31;
            boolean z = this.enable;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            int i2 = (iHashCode + i) * 31;
            boolean z2 = this.force;
            return i2 + (z2 ? 1 : z2 ? 1 : 0);
        }

        public final void setPackageName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.packageName = str;
        }

        public String toString() {
            return "ControlAppState(packageName=" + this.packageName + ", enable=" + this.enable + ", force=" + this.force + ')';
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.ControlAppManager$disableApps$1", f = "ControlAppManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MyLog.i("[Lc]::Control_app_state", "禁用所有应用");
            ControlAppManager.controlAppsSuspend$default(ControlAppManager.INSTANCE, ControlAppManager.INSTANCE.allApps(), false, false, 4, null);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.control.ControlAppManager$enableApps$1", f = "ControlAppManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MyLog.i("[Lc]::Control_app_state", "启用所有应用");
            ControlAppManager.controlAppsSuspend$default(ControlAppManager.INSTANCE, ControlAppManager.INSTANCE.allApps(), true, false, 4, null);
            return Unit.INSTANCE;
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("control_app_thread");
        handlerThread.start();
        controlAppThread = handlerThread;
        controlAppHandler = new Handler(controlAppThread.getLooper());
        historyOperatedApps = new HashMap<>();
        EventBus.getDefault().register(INSTANCE);
    }

    private ControlAppManager() {
    }

    private final Set<String> allApps() {
        HashSet<String> fixAppWhiteList = ModelFactory.getMdmModel().getFixAppWhiteList();
        List<AppInfo> appList = ModelFactory.getAppModel().getAppList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : appList) {
            AppInfo appInfo = (AppInfo) obj;
            if ((fixAppWhiteList.contains(appInfo.getPackageName()) || ClientConfig.INSTANCE.getPlatformLevelApps().contains(appInfo.getPackageName()) || "com.xh.ime".equals(appInfo.getPackageName())) ? false : true) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((AppInfo) it.next()).getPackageName());
        }
        return CollectionsKt.toSet(arrayList3);
    }

    private final void controlAppsSuspend(Collection<String> disableList, boolean enable, boolean force) {
        if (disableList.isEmpty()) {
            return;
        }
        Collection<String> collection = disableList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new ControlAppState((String) it.next(), enable, force));
        }
        final ArrayList arrayList2 = arrayList;
        controlAppHandler.post(new Runnable() {
            @Override
            public final void run() {
                ControlAppManager.m626controlAppsSuspend$lambda5$lambda4(arrayList2);
            }
        });
    }

    static void controlAppsSuspend$default(ControlAppManager controlAppManager, Collection collection, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = true;
        }
        controlAppManager.controlAppsSuspend(collection, z, z2);
    }

    private static final void m626controlAppsSuspend$lambda5$lambda4(List list) {
        Intrinsics.checkNotNullParameter(list, "$this_apply");
        INSTANCE.updateAppState(list);
    }

    @JvmStatic
    private static void getControlAppHandler$annotations() {
    }

    @JvmStatic
    private static void getControlAppThread$annotations() {
    }

    private final void updateAppState(Collection<ControlAppState> expectAppStates) {
        for (ControlAppState controlAppState : expectAppStates) {
            String strMapSystemPackageName = SpecialApp.mapSystemPackageName(controlAppState.getPackageName());
            if (strMapSystemPackageName != null) {
                controlAppState.setPackageName(strMapSystemPackageName);
            }
            String packageName = controlAppState.getPackageName();
            ControlAppState controlAppState2 = historyOperatedApps.get(packageName);
            boolean enableApplication = false;
            boolean z = true;
            if (controlAppState2 != null && controlAppState2.getEnable() == controlAppState.getEnable()) {
                z = false;
            }
            if (controlAppState.getForce() || z) {
                if (ApplicationManager.getAppShortcut(packageName).isInstalled()) {
                    enableApplication = controlAppState.getEnable() ? PolicyManager.getApplicationPolicyProxy().setEnableApplication(packageName) : PolicyManager.getApplicationPolicyProxy().setDisableApplication(packageName);
                } else {
                    historyOperatedApps.remove(packageName);
                }
                if (enableApplication) {
                    historyOperatedApps.put(packageName, controlAppState);
                }
            }
        }
    }

    public final void disableApps() {
        ThreadPlugins.INSTANCE.getMyScope().launchInMulti(new AnonymousClass1(null));
    }

    public final void enableApps() {
        ThreadPlugins.INSTANCE.getMyScope().launchInMulti(new AnonymousClass1(null));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserLogout(LogoutEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MyLog.d("[Lc]::Http", "用户登出-完成");
        disableApps();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserPrepareLogout(PrepareLogoutEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MyLog.d("[Lc]::Http", "用户登出-准备");
    }

    public final void reset() {
        historyOperatedApps.clear();
    }
}
