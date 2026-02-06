package com.xh.response.libcommon;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.xh.response.libcommon.manager.ViewTaskManager;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\u0006J\u0006\u0010\u0005\u001a\u00020\u0006J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/xh/response/libcommon/AppActivityLifecycleManager;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "()V", "actForegroundCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "isInMainAct", "", "mainActName", "", "isAppOnForeground", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "setMainActName", "Companion", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class AppActivityLifecycleManager implements Application.ActivityLifecycleCallbacks {

    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<AppActivityLifecycleManager> instance$delegate = LazyKt.lazy(new Function0<AppActivityLifecycleManager>() {
        @Override
        public final AppActivityLifecycleManager invoke() {
            return new AppActivityLifecycleManager();
        }
    });
    private AtomicInteger actForegroundCount = new AtomicInteger(0);
    private boolean isInMainAct;
    private String mainActName;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/xh/response/libcommon/AppActivityLifecycleManager$Companion;", "", "()V", "instance", "Lcom/xh/response/libcommon/AppActivityLifecycleManager;", "getInstance", "()Lcom/xh/response/libcommon/AppActivityLifecycleManager;", "instance$delegate", "Lkotlin/Lazy;", "libcommon_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AppActivityLifecycleManager getInstance() {
            return (AppActivityLifecycleManager) AppActivityLifecycleManager.instance$delegate.getValue();
        }
    }

    public final boolean isAppOnForeground() {
        return this.actForegroundCount.get() > 0;
    }

    public final boolean getIsInMainAct() {
        return this.isInMainAct;
    }

    @Override
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewTaskManager.INSTANCE.getInstance().push(activity);
    }

    @Override
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String str = this.mainActName;
        if (str != null && TextUtils.equals(str, activity.getClass().getName())) {
            this.isInMainAct = false;
        }
        ViewTaskManager.INSTANCE.getInstance().popWithoutFinish(activity);
    }

    @Override
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String str = this.mainActName;
        if (str != null && TextUtils.equals(str, activity.getClass().getName())) {
            this.isInMainAct = true;
        }
    }

    @Override
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.actForegroundCount.getAndIncrement();
    }

    @Override
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.actForegroundCount.getAndDecrement();
    }

    public final void setMainActName(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mainActName = activity.getClass().getName();
    }
}
