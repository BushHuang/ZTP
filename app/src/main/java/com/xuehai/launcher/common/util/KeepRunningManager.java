package com.xuehai.launcher.common.util;

import com.xh.xhcore.common.util.JsonUtil;
import com.xuehai.launcher.common.ext.DateExtKt;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.provider.core.db.CPVDCustomConfig;
import java.util.LinkedHashMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/common/util/KeepRunningManager;", "", "()V", "LAUNCHER_KEEP_RUNNING_TIME", "", "TAG", "setLauncherKeepRunningTime", "", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class KeepRunningManager {
    public static final KeepRunningManager INSTANCE = new KeepRunningManager();
    private static final String LAUNCHER_KEEP_RUNNING_TIME = "launcherKeepRunningTime";
    private static final String TAG = "KeepRunningManager";

    private KeepRunningManager() {
    }

    public final void setLauncherKeepRunningTime() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        MyLog.i("KeepRunningManager", "更新平台保持运行的最新时间，time = " + DateExtKt.formatToDateStr(jCurrentTimeMillis, "yyyy-MM-dd HH:mm:ss:SSS"));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("launcherKeepRunningTime", Long.valueOf(jCurrentTimeMillis));
        CPVDCustomConfig.INSTANCE.saveConfig(JsonUtil.toJsonString(linkedHashMap));
    }
}
