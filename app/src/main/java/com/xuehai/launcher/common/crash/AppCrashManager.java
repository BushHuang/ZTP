package com.xuehai.launcher.common.crash;

import android.content.Context;
import android.content.SharedPreferences;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\rJ\u0010\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/common/crash/AppCrashManager;", "", "()V", "KEY_CRASH_APP_VERSION_CODE", "", "KEY_CRASH_FLAG", "KEY_CRASH_TIME", "SERIOUS_CRASH_FLAG", "", "flag", "sharedPreferences", "Landroid/content/SharedPreferences;", "clear", "", "initLevel", "context", "Landroid/content/Context;", "isSeriousCrash", "", "levelUp", "postClear", "delay", "", "updateFlag", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppCrashManager {
    public static final AppCrashManager INSTANCE = new AppCrashManager();
    private static final String KEY_CRASH_APP_VERSION_CODE = "crash_app_version_code";
    private static final String KEY_CRASH_FLAG = "crash_flag";
    private static final String KEY_CRASH_TIME = "crash_time";
    private static final int SERIOUS_CRASH_FLAG = 3;
    private static int flag;
    private static SharedPreferences sharedPreferences;

    private AppCrashManager() {
    }

    public static void postClear$default(AppCrashManager appCrashManager, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 60000;
        }
        appCrashManager.postClear(j);
    }

    private static final void m511postClear$lambda1() {
        INSTANCE.clear();
    }

    private final void updateFlag() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences2 = sharedPreferences;
        if (sharedPreferences2 == null || (editorEdit = sharedPreferences2.edit()) == null) {
            return;
        }
        editorEdit.putInt("crash_app_version_code", ClientConfig.INSTANCE.getAppVersionCode());
        editorEdit.putLong("crash_time", System.currentTimeMillis());
        editorEdit.putInt("crash_flag", flag);
        editorEdit.commit();
        MyLog.e("[Lc]::Crash", "崩溃管理: time " + System.currentTimeMillis() + ", flag >> " + flag);
    }

    public final void clear() {
        flag = 0;
        updateFlag();
    }

    public final void initLevel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("app_crash_flag", 0);
        flag = sharedPreferences2.getInt("crash_app_version_code", 0) == ClientConfig.INSTANCE.getAppVersionCode() ? sharedPreferences2.getInt("crash_flag", 0) : 0;
        sharedPreferences = sharedPreferences2;
    }

    public final boolean isSeriousCrash() {
        return flag >= 3;
    }

    public final void levelUp() {
        flag++;
        updateFlag();
    }

    public final void postClear(long delay) {
        ThreadPlugins.runInWorkThread(new Runnable() {
            @Override
            public final void run() {
                AppCrashManager.m511postClear$lambda1();
            }
        }, delay);
    }
}
