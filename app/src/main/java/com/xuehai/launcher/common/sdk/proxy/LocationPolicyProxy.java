package com.xuehai.launcher.common.sdk.proxy;

import android.location.LocationManager;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.component.MdmLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/common/sdk/proxy/LocationPolicyProxy;", "", "policy", "Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "(Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;)V", "getPolicy", "()Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "startGPS", "", "start", "Companion", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LocationPolicyProxy {
    public static final String TAG = "LocationPolicyProxy";
    private final LocalMdmInterface policy;

    public LocationPolicyProxy(LocalMdmInterface localMdmInterface) {
        Intrinsics.checkNotNullParameter(localMdmInterface, "policy");
        this.policy = localMdmInterface;
    }

    public final LocalMdmInterface getPolicy() {
        return this.policy;
    }

    public final boolean startGPS(boolean start) {
        String str = start ? "启动GPS定位" : "关闭GPS定位";
        try {
            LocationManager locationManager = (LocationManager) BaseApplication.INSTANCE.getInstance().getSystemService("location");
            boolean zStartGPS = true;
            if (!(locationManager != null && start == locationManager.isProviderEnabled("gps"))) {
                zStartGPS = this.policy.startGPS(start);
            }
            MdmLog.log("LocationPolicyProxy", str, Boolean.valueOf(zStartGPS));
            return zStartGPS;
        } catch (Throwable th) {
            MdmLog.e("LocationPolicyProxy", str + " 发生异常!", th);
            return false;
        }
    }
}
