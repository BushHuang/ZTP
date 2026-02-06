package com.xuehai.launcher;

import com.xuehai.launcher.common.config.KeepConfig;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/AppConfiguration;", "", "()V", "latelyUpdateExplainVersion", "", "saveUpdateExplainVersion", "", "version", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppConfiguration {
    public static final AppConfiguration INSTANCE = new AppConfiguration();

    private AppConfiguration() {
    }

    @JvmStatic
    public static final String latelyUpdateExplainVersion() {
        String property = KeepConfig.getInstance().getProperty("launcher_update_explain");
        return property == null ? "" : property;
    }

    @JvmStatic
    public static final void saveUpdateExplainVersion(String version) throws Throwable {
        Intrinsics.checkNotNullParameter(version, "version");
        KeepConfig.getInstance().setProperty("launcher_update_explain", version);
    }
}
