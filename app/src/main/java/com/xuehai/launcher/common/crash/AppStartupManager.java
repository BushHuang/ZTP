package com.xuehai.launcher.common.crash;

import android.app.Application;
import android.content.SharedPreferences;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.util.SystemUtil;
import com.xuehai.launcher.component.MyLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\u0004H\u0002J\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\rJ\b\u0010\u0013\u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/common/crash/AppStartupManager;", "", "()V", "KEY_APP_VERSION_CODE", "", "SERIOUS_FLAG", "", "context", "Landroid/app/Application;", "flag", "sharedPreferences", "Landroid/content/SharedPreferences;", "clear", "", "getStartFlagKey", "init", "isStartError", "", "markStart", "updateFlag", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppStartupManager {
    public static final AppStartupManager INSTANCE = new AppStartupManager();
    private static final String KEY_APP_VERSION_CODE = "start_app_version_code";
    private static final int SERIOUS_FLAG = 5;
    private static Application context;
    private static int flag;
    private static SharedPreferences sharedPreferences;

    private AppStartupManager() {
    }

    private final String getStartFlagKey() {
        return "start_flag_" + SystemUtil.INSTANCE.getCurProcessName(context);
    }

    private final void updateFlag() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences2 = sharedPreferences;
        if (sharedPreferences2 == null || (editorEdit = sharedPreferences2.edit()) == null) {
            return;
        }
        editorEdit.putInt("start_app_version_code", BaseApplication.INSTANCE.getInstance().getVersionCode());
        editorEdit.putInt(INSTANCE.getStartFlagKey(), flag);
        editorEdit.commit();
        MyLog.v("[Lc]::Crash", "更新启动标识:startFlag >> " + flag);
    }

    public final void clear() {
        flag = 0;
        updateFlag();
    }

    public final void init(Application context2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        context = context2;
        SharedPreferences sharedPreferences2 = context2.getSharedPreferences("app_start_flag", 0);
        flag = sharedPreferences2.getInt("start_app_version_code", 0) == ClientConfig.INSTANCE.getAppVersionCode() ? sharedPreferences2.getInt(INSTANCE.getStartFlagKey(), 0) : 0;
        sharedPreferences = sharedPreferences2;
    }

    public final boolean isStartError() {
        MyLog.i("[Lc]::Crash", "isStartError: " + flag);
        return flag >= 5;
    }

    public final void markStart() {
        flag++;
        updateFlag();
    }
}
