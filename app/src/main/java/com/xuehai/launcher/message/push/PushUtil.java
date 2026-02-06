package com.xuehai.launcher.message.push;

import android.content.SharedPreferences;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.cache.UrlCache;
import com.xuehai.launcher.data.util.ProviderUtil;
import com.xuehai.launcher.data.util.regular.IpRegular;
import com.xuehai.launcher.data.util.regular.RegularProcessor;
import com.xuehai.message.sdk.PushApi;
import com.xuehai.message.sdk.PushConfig;
import com.xuehai.provider.core.dto.CPVDUser;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\bJ\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0004¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/message/push/PushUtil;", "", "()V", "getClientId", "", "getSharedPreferences", "Landroid/content/SharedPreferences;", "initialize", "", "force", "", "release", "saveClientId", "mClientId", "sendMessageRequest", "message", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PushUtil {
    public static final PushUtil INSTANCE = new PushUtil();

    private PushUtil() {
    }

    private final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = XhBaseApplication.mContext.getSharedPreferences("push_data", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "mContext.getSharedPrefer…a\", Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    public final String getClientId() {
        return getSharedPreferences().getString("push_client_id", "");
    }

    public final void initialize(boolean force) {
        String str;
        if (!SessionData.getSysAuthority().isPushMessageEnable()) {
            MyLog.i("[Lc]::PushMsg", "当前版本消息推送不可用。");
            return;
        }
        if (!Permission.checkPermission(16L)) {
            MyLog.i("[Lc]::PushMsg", "消息推送权限被关闭");
            return;
        }
        if (force || !PushApi.INSTANCE.isConnected()) {
            String pushUrl = UrlCache.INSTANCE.getPushUrl();
            if (pushUrl == null) {
                pushUrl = "";
            }
            IpRegular ipRegularMatchIp = RegularProcessor.matchIp(pushUrl);
            if (!ipRegularMatchIp.isMatched()) {
                MyLog.e("[Lc]::PushMsg", "未消息推送，地址未正确配置");
                return;
            }
            String deviceId = XhApplication.getInstance().getDeviceId();
            Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
            if (deviceId.length() == 0) {
                CPVDUser cPVDUserLoadUser = ProviderUtil.loadUser(BaseApplication.INSTANCE.getInstance());
                String deviceNum = cPVDUserLoadUser != null ? cPVDUserLoadUser.getDeviceNum() : null;
                str = deviceNum != null ? deviceNum : "";
            } else {
                str = deviceId;
            }
            PushApi.INSTANCE.initialize(new PushConfig(BaseApplication.INSTANCE.getInstance(), ipRegularMatchIp.getIpWithoutPort(), ipRegularMatchIp.getPort(), str, "3f025ad519274a6795aaf5161efd7726", "M2YwMjVhZDUxOTI3NGE2Nzk1YWFmNTE2MWVmZDc3MjY=", 0L, SessionData.getUserId(), (int) SessionData.getSchoolId(), 64, null));
        }
    }

    public final void release() {
        PushApi.INSTANCE.closeSocket();
    }

    public final void saveClientId(String mClientId) {
        Intrinsics.checkNotNullParameter(mClientId, "mClientId");
        getSharedPreferences().edit().putString("push_client_id", mClientId).apply();
    }

    public final void sendMessageRequest(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
