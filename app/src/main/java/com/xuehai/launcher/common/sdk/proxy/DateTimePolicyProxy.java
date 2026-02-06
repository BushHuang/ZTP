package com.xuehai.launcher.common.sdk.proxy;

import com.xuehai.launcher.component.MdmLog;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/common/sdk/proxy/DateTimePolicyProxy;", "", "policy", "Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "(Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;)V", "getPolicy", "()Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "getAutomaticTime", "", "setAutomaticTime", "enable", "setDateTimeChangeEnabled", "isEnable", "setSystemTime", "date", "Ljava/util/Date;", "setTimeZone", "timeZoneId", "", "Companion", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DateTimePolicyProxy {
    public static final String TAG = "DateTimePolicyProxy";
    private final LocalMdmInterface policy;

    public DateTimePolicyProxy(LocalMdmInterface localMdmInterface) {
        Intrinsics.checkNotNullParameter(localMdmInterface, "policy");
        this.policy = localMdmInterface;
    }

    public final boolean getAutomaticTime() {
        try {
            boolean automaticTime = this.policy.getAutomaticTime();
            MdmLog.log("DateTimePolicyProxy", "获取自动同步时间状态", Boolean.valueOf(automaticTime));
            return automaticTime;
        } catch (Throwable th) {
            MdmLog.e("DateTimePolicyProxy", "获取自动同步时间状态 发生异常！", th);
            return false;
        }
    }

    public final LocalMdmInterface getPolicy() {
        return this.policy;
    }

    public final boolean setAutomaticTime(boolean enable) {
        String str = enable ? "开启自动同步时间" : "关闭自动同步时间";
        try {
            boolean automaticTime = this.policy.setAutomaticTime(enable);
            MdmLog.log("DateTimePolicyProxy", str, Boolean.valueOf(automaticTime));
            return automaticTime;
        } catch (Throwable th) {
            MdmLog.e("DateTimePolicyProxy", "设置时区 发生异常！", th);
            return false;
        }
    }

    public final boolean setDateTimeChangeEnabled(boolean isEnable) {
        try {
            boolean dateTimeChangeEnabled = this.policy.setDateTimeChangeEnabled(isEnable);
            MdmLog.log$default("DateTimePolicyProxy", "设置是否允许修改时间: " + isEnable, null, 4, null);
            return dateTimeChangeEnabled;
        } catch (Throwable th) {
            MdmLog.e("DateTimePolicyProxy", "设置是否允许修改时间 发生异常！", th);
            return false;
        }
    }

    public final boolean setSystemTime(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return false;
    }

    public final boolean setTimeZone(String timeZoneId) {
        Intrinsics.checkNotNullParameter(timeZoneId, "timeZoneId");
        try {
            boolean automaticTime = this.policy.getAutomaticTime();
            if (automaticTime) {
                this.policy.setAutomaticTime(false);
            }
            boolean timeZone = this.policy.setTimeZone(timeZoneId);
            if (automaticTime) {
                this.policy.setAutomaticTime(true);
            }
            MdmLog.log("DateTimePolicyProxy", "设置时区: " + timeZoneId, Boolean.valueOf(timeZone));
            return timeZone;
        } catch (Throwable th) {
            MdmLog.e("DateTimePolicyProxy", "设置时区 发生异常！" + timeZoneId, th);
            return false;
        }
    }
}
