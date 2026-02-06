package com.xuehai.launcher.common.base;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xuehai.launcher.common.config.AppClientArgs;
import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.common.constants.Constants;
import com.xuehai.launcher.common.download.DownloadManager;
import com.xuehai.launcher.common.download.DownloadService;
import com.xuehai.launcher.common.network.NetworkType;
import com.xuehai.launcher.common.util.KeepRunningManager;
import com.xuehai.launcher.common.util.SystemUtil;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.NetworkUtil;
import com.xuehai.service.upgrade.ReleaseNoteReminder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f*\u0001%\b&\u0018\u0000 W2\u00020\u00012\u00020\u0002:\u0001WB\u0005¢\u0006\u0002\u0010\u0003J\u0012\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000108H\u0014J\b\u00109\u001a\u00020\u000fH&J\u000e\u0010:\u001a\u0002062\u0006\u0010;\u001a\u00020\u000bJ\u0016\u0010<\u001a\u0002062\u000e\u0010=\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0>J\n\u0010?\u001a\u0004\u0018\u00010!H\u0016J\b\u0010@\u001a\u00020!H&J\b\u0010A\u001a\u00020BH&J\n\u0010C\u001a\u0004\u0018\u00010!H\u0016J\b\u0010D\u001a\u00020!H&J\n\u0010E\u001a\u0004\u0018\u00010!H\u0016J\b\u0010F\u001a\u000206H\u0016J\b\u0010G\u001a\u000206H\u0016J\b\u0010H\u001a\u00020\u0006H\u0016J\u001a\u0010I\u001a\u0002062\u0006\u0010J\u001a\u00020\u000b2\b\u0010K\u001a\u0004\u0018\u00010LH\u0016J\u0010\u0010M\u001a\u0002062\u0006\u0010J\u001a\u00020\u000bH\u0016J\u0010\u0010N\u001a\u0002062\u0006\u0010J\u001a\u00020\u000bH\u0016J\u0010\u0010O\u001a\u0002062\u0006\u0010J\u001a\u00020\u000bH\u0016J\u0018\u0010P\u001a\u0002062\u0006\u0010J\u001a\u00020\u000b2\u0006\u0010Q\u001a\u00020LH\u0016J\u0010\u0010R\u001a\u0002062\u0006\u0010J\u001a\u00020\u000bH\u0016J\u0010\u0010S\u001a\u0002062\u0006\u0010J\u001a\u00020\u000bH\u0016J\b\u0010T\u001a\u000206H\u0016J\b\u0010U\u001a\u000206H\u0014J\b\u0010V\u001a\u000206H\u0014R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0019\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u001b\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0 ¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0010\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0004\n\u0002\u0010&R\"\u0010(\u001a\u0004\u0018\u00010\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060,¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010/\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u00102\u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b3\u00104¨\u0006X"}, d2 = {"Lcom/xuehai/launcher/common/base/BaseApplication;", "Lcom/xh/xhcore/common/base/XhBaseApplication;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "()V", "_topState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "activityCount", "", "activityList", "", "Landroid/app/Activity;", "getActivityList", "()Ljava/util/List;", "appClientArgs", "Lcom/xuehai/launcher/common/config/AppClientArgs;", "getAppClientArgs", "()Lcom/xuehai/launcher/common/config/AppClientArgs;", "appClientArgs$delegate", "Lkotlin/Lazy;", "downloadService", "Lcom/xuehai/launcher/common/download/DownloadService;", "isMainProcess", "()Z", "isMainProcess$delegate", "isOnTop", "isOnline", "networkType", "Lcom/xuehai/launcher/common/network/NetworkType;", "getNetworkType", "()Lcom/xuehai/launcher/common/network/NetworkType;", "serverTypeMap", "", "", "getServerTypeMap", "()Ljava/util/Map;", "serviceConnection", "com/xuehai/launcher/common/base/BaseApplication$serviceConnection$1", "Lcom/xuehai/launcher/common/base/BaseApplication$serviceConnection$1;", "<set-?>", "topActivity", "getTopActivity", "()Landroid/app/Activity;", "topState", "Lkotlinx/coroutines/flow/StateFlow;", "getTopState", "()Lkotlinx/coroutines/flow/StateFlow;", "versionCode", "getVersionCode", "()I", "versionName", "getVersionName", "()Ljava/lang/String;", "attachBaseContext", "", "base", "Landroid/content/Context;", "createAppClientArgs", "finishActivityWithoutSelf", "self", "finishTargetActivity", "targetActClass", "Ljava/lang/Class;", "getC", "getDeviceId", "getDeviceSupportCompat", "Lcom/xuehai/launcher/common/base/IDeviceSupportCompat;", "getM", "getMacAddress", "getS", "initMemoryKilled", "initRootUrlMap", "isAppKilled", "onActivityCreated", "activity", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "onCreate", "whenOnBackground", "whenOnTop", "Companion", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseApplication extends XhBaseApplication implements Application.ActivityLifecycleCallbacks {

    public static final Companion INSTANCE = new Companion(null);
    private static Object created;
    private final MutableStateFlow<Boolean> _topState;
    private int activityCount;
    private DownloadService downloadService;
    private final BaseApplication$serviceConnection$1 serviceConnection;
    private Activity topActivity;
    private final StateFlow<Boolean> topState;
    private final int versionCode;
    private final String versionName;
    private final Map<String, String> serverTypeMap = new HashMap();

    private final Lazy appClientArgs = LazyKt.lazy(new Function0<AppClientArgs>() {
        {
            super(0);
        }

        @Override
        public final AppClientArgs invoke() {
            AppClientArgs appClientArgsCreateAppClientArgs = this.this$0.createAppClientArgs();
            MyLog.i("[Lc]::", "init appClientArgs: " + appClientArgsCreateAppClientArgs);
            return appClientArgsCreateAppClientArgs;
        }
    });

    private final Lazy isMainProcess = LazyKt.lazy(new Function0<Boolean>() {
        {
            super(0);
        }

        @Override
        public final Boolean invoke() {
            return Boolean.valueOf(Intrinsics.areEqual(BaseApplication.this.getPackageName(), SystemUtil.INSTANCE.getCurProcessName(BaseApplication.this)));
        }
    });
    private final List<Activity> activityList = new ArrayList();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/common/base/BaseApplication$Companion;", "", "()V", "created", "getInstance", "Lcom/xuehai/launcher/common/base/BaseApplication;", "isCreated", "", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BaseApplication getInstance() {
            Context context = XhBaseApplication.mContext;
            if (context != null) {
                return (BaseApplication) context;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.base.BaseApplication");
        }

        public final boolean isCreated() {
            return BaseApplication.created != null;
        }
    }

    public BaseApplication() {
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this._topState = MutableStateFlow;
        this.topState = MutableStateFlow;
        this.serviceConnection = new ServiceConnection() {
            @Override
            public void onServiceConnected(ComponentName name, IBinder service) {
                DownloadService.LocalBinder localBinder = service instanceof DownloadService.LocalBinder ? (DownloadService.LocalBinder) service : null;
                if (localBinder != null) {
                    BaseApplication baseApplication = this.this$0;
                    DownloadService this$0 = localBinder.getThis$0();
                    DownloadManager.INSTANCE.setDownloadService(this$0);
                    baseApplication.downloadService = this$0;
                }
            }

            @Override
            public void onServiceDisconnected(ComponentName name) {
                this.this$0.downloadService = null;
            }
        };
        this.versionName = getAppClientArgs().getVersionName();
        this.versionCode = (int) getAppClientArgs().getVersionCode();
    }

    @Override
    protected void attachBaseContext(Context base) {
        created = new Object();
        super.attachBaseContext(base);
    }

    public abstract AppClientArgs createAppClientArgs();

    public final void finishActivityWithoutSelf(Activity self) {
        Intrinsics.checkNotNullParameter(self, "self");
        for (Activity activity : new ArrayList(this.activityList)) {
            if (activity != self) {
                activity.finish();
            }
        }
    }

    public final void finishTargetActivity(Class<? extends Activity> targetActClass) {
        Object next;
        Intrinsics.checkNotNullParameter(targetActClass, "targetActClass");
        Iterator<T> it = this.activityList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (targetActClass.isInstance((Activity) next)) {
                    break;
                }
            }
        }
        Activity activity = (Activity) next;
        if (activity != null) {
            activity.finish();
        }
    }

    public final List<Activity> getActivityList() {
        return this.activityList;
    }

    public final AppClientArgs getAppClientArgs() {
        return (AppClientArgs) this.appClientArgs.getValue();
    }

    @Override
    public String getC() {
        return null;
    }

    @Override
    public abstract String getDeviceId();

    public abstract IDeviceSupportCompat getDeviceSupportCompat();

    @Override
    public String getM() {
        return null;
    }

    public abstract String getMacAddress();

    public final NetworkType getNetworkType() {
        return NetworkUtil.getNetworkType(this);
    }

    @Override
    public String getS() {
        return null;
    }

    public final Map<String, String> getServerTypeMap() {
        return this.serverTypeMap;
    }

    public final Activity getTopActivity() {
        return this.topActivity;
    }

    public final StateFlow<Boolean> getTopState() {
        return this.topState;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    @Override
    public void initMemoryKilled() {
    }

    @Override
    public void initRootUrlMap() {
        this.mUrlRootMap.putAll(this.serverTypeMap);
    }

    @Override
    public boolean isAppKilled() {
        return false;
    }

    public final boolean isMainProcess() {
        return ((Boolean) this.isMainProcess.getValue()).booleanValue();
    }

    public final boolean isOnTop() {
        return this._topState.getValue().booleanValue();
    }

    public final boolean isOnline() {
        return getNetworkType().getIsAvailable();
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.topActivity = activity;
        this.activityList.add(activity);
    }

    @Override
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activityList.remove(activity);
    }

    @Override
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.topActivity = null;
    }

    @Override
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.topActivity = activity;
    }

    @Override
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.activityCount == 0) {
            whenOnTop();
        }
        this.activityCount++;
    }

    @Override
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i = this.activityCount - 1;
        this.activityCount = i;
        if (i == 0) {
            whenOnBackground();
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();
        KeepRunningManager.INSTANCE.setLauncherKeepRunningTime();
        Configuration.loadEnvironment();
        registerActivityLifecycleCallbacks(this);
        Map<String, String> map = this.serverTypeMap;
        String str = Constants.ServerType.FILE_BOX;
        Intrinsics.checkNotNullExpressionValue(str, "FILE_BOX");
        map.put(str, "");
        this.serverTypeMap.put("DA301005", "");
        Map<String, String> map2 = this.serverTypeMap;
        String str2 = Constants.ServerType.CONTROL;
        Intrinsics.checkNotNullExpressionValue(str2, "CONTROL");
        map2.put(str2, "https://control.yunzuoye.net");
        this.serverTypeMap.put("SB107001", "");
        this.serverTypeMap.put("DA010001", Configuration.getBigDataUrl());
        this.serverTypeMap.put("SA101021", "https://task-reward.yunzuoye.net");
        this.serverTypeMap.put("SB010005", "https://ms.yunzuoye.net");
        Map<String, String> map3 = this.serverTypeMap;
        String str3 = Constants.ServerType.PLATFORM_SERVICE_TYPE;
        Intrinsics.checkNotNullExpressionValue(str3, "PLATFORM_SERVICE_TYPE");
        String[] httpUrlArray = Configuration.getHttpUrlArray();
        Intrinsics.checkNotNullExpressionValue(httpUrlArray, "httpUrlArray");
        String str4 = (String) ArraysKt.firstOrNull(httpUrlArray);
        map3.put(str3, str4 != null ? str4 : "");
        ReleaseNoteReminder.init$default(ReleaseNoteReminder.INSTANCE, this, null, 2, null);
        Intent intent = new Intent(this, (Class<?>) DownloadService.class);
        bindService(intent, this.serviceConnection, 1);
        try {
            try {
                startService(intent);
            } catch (Throwable th) {
                Result.Companion companion = Result.INSTANCE;
                Result.m1512constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable unused) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(Build.VERSION.SDK_INT >= 26 ? startForegroundService(intent) : startService(intent));
        }
    }

    protected void whenOnBackground() {
        MyLog.i("[Lc]::Debug", "whenOnBackground");
        this._topState.setValue(false);
    }

    protected void whenOnTop() {
        MyLog.i("[Lc]::Debug", "whenOnTop");
        this._topState.setValue(true);
    }
}
