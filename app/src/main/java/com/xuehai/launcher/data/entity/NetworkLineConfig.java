package com.xuehai.launcher.data.entity;

import android.content.Context;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xuehai.launcher.common.config.Configuration;
import com.zaze.utils.SharedPrefUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0004J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0004¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/data/entity/NetworkLineConfig;", "", "()V", "getCustomLauncherUrl", "", "getCustomMicroUrl", "getSharePreferences", "Lcom/zaze/utils/SharedPrefUtil;", "isRemoteUrlEnable", "", "setRemoteUrlEnable", "", "enable", "updateCustomLauncherUrl", "url", "updateCustomMicroUrl", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NetworkLineConfig {
    public static final NetworkLineConfig INSTANCE = new NetworkLineConfig();

    private NetworkLineConfig() {
    }

    private final SharedPrefUtil getSharePreferences() {
        SharedPrefUtil.Companion companion = SharedPrefUtil.INSTANCE;
        Context context = XhBaseApplication.mContext;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        return companion.newInstance(context, "network_line");
    }

    public final String getCustomLauncherUrl() {
        return (String) getSharePreferences().get("launcherUrl_" + Configuration.getEnvironmentDesc$default(0, 1, null), "");
    }

    public final String getCustomMicroUrl() {
        return (String) getSharePreferences().get("microUrl_" + Configuration.getEnvironmentDesc$default(0, 1, null), "");
    }

    public final boolean isRemoteUrlEnable() {
        return StringsKt.equals("true", (String) getSharePreferences().get("remote_url_enable_" + Configuration.getEnvironmentDesc$default(0, 1, null), "true"), true);
    }

    public final void setRemoteUrlEnable(boolean enable) {
        getSharePreferences().apply("remote_url_enable_" + Configuration.getEnvironmentDesc$default(0, 1, null), String.valueOf(enable));
    }

    public final void updateCustomLauncherUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        getSharePreferences().apply("launcherUrl_" + Configuration.getEnvironmentDesc$default(0, 1, null), url);
    }

    public final void updateCustomMicroUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        getSharePreferences().apply("microUrl_" + Configuration.getEnvironmentDesc$default(0, 1, null), url);
    }
}
