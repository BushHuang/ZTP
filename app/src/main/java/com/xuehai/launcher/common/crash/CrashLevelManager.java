package com.xuehai.launcher.common.crash;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u000eJ\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0002J\u0006\u0010\u0013\u001a\u00020\u0004J\u0010\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u0016¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/common/crash/CrashLevelManager;", "", "()V", "clear", "", "initLevel", "context", "Landroid/app/Application;", "isSeriousCrash", "", "isStartError", "levelUp", "markStartupNormally", "notifyError", "Landroid/content/Context;", "notifyMdm", "action", "", "notifyNormally", "onAppStart", "postClear", "delay", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CrashLevelManager {
    public static final CrashLevelManager INSTANCE = new CrashLevelManager();

    private CrashLevelManager() {
    }

    private final void notifyMdm(Context context, String action) {
        Intent intent = new Intent(action);
        intent.setPackage(ClientConfig.INSTANCE.getMdmPackageName());
        context.sendBroadcast(intent);
    }

    private final void notifyNormally() {
        MyLog.i("[Lc]::Crash", "通知mdm恢复正常");
        notifyMdm(BaseApplication.INSTANCE.getInstance(), "com.xuehai.launcher.mark_zty_normally");
    }

    public static void postClear$default(CrashLevelManager crashLevelManager, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 60000;
        }
        crashLevelManager.postClear(j);
    }

    private static final void m512postClear$lambda0() {
        INSTANCE.clear();
    }

    public final void clear() {
        AppCrashManager.INSTANCE.clear();
        markStartupNormally();
    }

    public final void initLevel(Application context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppCrashManager.INSTANCE.initLevel(context);
        AppStartupManager.INSTANCE.init(context);
    }

    public final boolean isSeriousCrash() {
        return AppCrashManager.INSTANCE.isSeriousCrash();
    }

    public final boolean isStartError() {
        return AppStartupManager.INSTANCE.isStartError();
    }

    public final void levelUp() {
        AppCrashManager.INSTANCE.levelUp();
    }

    public final void markStartupNormally() {
        if (AppStartupManager.INSTANCE.isStartError()) {
            notifyNormally();
        }
        AppStartupManager.INSTANCE.clear();
    }

    public final void notifyError(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MyLog.i("[Lc]::Crash", "通知mdm发生异常");
        notifyMdm(context, "com.xuehai.launcher.mark_zty_error");
    }

    public final void onAppStart() {
        AppStartupManager.INSTANCE.markStart();
    }

    public final void postClear(long delay) {
        ThreadPlugins.runInWorkThread(new Runnable() {
            @Override
            public final void run() {
                CrashLevelManager.m512postClear$lambda0();
            }
        }, delay);
    }
}
