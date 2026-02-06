package com.xuehai.launcher.component.box;

import android.os.Environment;
import com.zaze.utils.config.ConfigHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/component/box/BoxConnectStatus;", "", "ssid", "", "(Ljava/lang/String;)V", "configHelper", "Lcom/zaze/utils/config/ConfigHelper;", "kotlin.jvm.PlatformType", "getSsid", "()Ljava/lang/String;", "getErrorCount", "", "getSuccessCount", "getUpdateTime", "updateStatus", "", "isSuccess", "", "Companion", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BoxConnectStatus {
    public static final String KEY_ERROR = "error_count";
    public static final String KEY_SUCCESS = "success_count";
    public static final String KEY_TIME = "update_time";
    public static final long MAX_COUNT = 24;
    private final ConfigHelper configHelper;
    private final String ssid;

    public BoxConnectStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "ssid");
        this.ssid = str;
        this.configHelper = ConfigHelper.newInstance(Environment.getExternalStorageDirectory().getAbsolutePath() + "/xuehai/config/ssids/box_" + StringsKt.replace$default(this.ssid, "\"", "", false, 4, (Object) null) + ".ini");
    }

    public final long getErrorCount() {
        try {
            String property = this.configHelper.getProperty("error_count");
            Intrinsics.checkNotNullExpressionValue(property, "configHelper.getProperty(KEY_ERROR)");
            return Long.parseLong(property);
        } catch (Exception unused) {
            return 0L;
        }
    }

    public final String getSsid() {
        return this.ssid;
    }

    public final long getSuccessCount() {
        try {
            String property = this.configHelper.getProperty("success_count");
            Intrinsics.checkNotNullExpressionValue(property, "configHelper.getProperty(KEY_SUCCESS)");
            return Long.parseLong(property);
        } catch (Exception unused) {
            return 0L;
        }
    }

    public final long getUpdateTime() {
        try {
            String property = this.configHelper.getProperty("update_time");
            Intrinsics.checkNotNullExpressionValue(property, "configHelper.getProperty(KEY_TIME)");
            return Long.parseLong(property);
        } catch (Exception unused) {
            return 0L;
        }
    }

    public final void updateStatus(boolean isSuccess) throws Throwable {
        long successCount = getSuccessCount();
        long errorCount = getErrorCount();
        long j = 24;
        if (isSuccess) {
            successCount++;
            if (successCount > 24) {
                successCount = 24;
            }
            j = 0;
        } else {
            long j2 = errorCount + 1;
            if (j2 <= 24) {
                j = j2;
            }
        }
        this.configHelper.setProperty("success_count", String.valueOf(successCount));
        this.configHelper.setProperty("error_count", String.valueOf(j));
        this.configHelper.setProperty("update_time", String.valueOf(System.currentTimeMillis()));
    }
}
