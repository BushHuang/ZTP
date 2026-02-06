package com.xuehai.launcher.component.box.interceptor;

import android.location.Location;
import android.net.wifi.WifiInfo;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.interceptor.Interceptor;
import com.xuehai.launcher.component.location.LocationHelper;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.BuryUtil;
import com.xuehai.launcher.data.util.NetworkUtil;
import com.xuehai.service.ServiceStatus;
import com.xuehai.service.file.FileService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/component/box/interceptor/BoxBuryInterceptor;", "Lcom/xuehai/launcher/common/interceptor/Interceptor;", "Lcom/xuehai/service/file/FileService;", "Lcom/xuehai/service/ServiceStatus;", "()V", "intercept", "chain", "Lcom/xuehai/launcher/common/interceptor/Interceptor$Chain;", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BoxBuryInterceptor implements Interceptor<FileService, ServiceStatus> {
    @Override
    public ServiceStatus intercept(Interceptor.Chain<FileService, ServiceStatus> chain) throws JSONException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        ServiceStatus serviceStatusProcess = chain.process(chain.input());
        WifiInfo connectionInfo = NetworkUtil.INSTANCE.getConnectionInfo(BaseApplication.INSTANCE.getInstance());
        if (connectionInfo != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("SSID", connectionInfo.getSSID());
            jSONObject.put("BSSID", connectionInfo.getBSSID());
            jSONObject.put("schoolId", String.valueOf(SessionData.getSchoolId()));
            jSONObject.put("userId", String.valueOf(SessionData.getUserId()));
            Location currentLocation = LocationHelper.getCurrentLocation();
            jSONObject.put("X", String.valueOf(currentLocation != null ? Double.valueOf(currentLocation.getLongitude()) : 0));
            jSONObject.put("Y", String.valueOf(currentLocation != null ? Double.valueOf(currentLocation.getLatitude()) : 0));
            jSONObject.put("status", serviceStatusProcess.isEnable() ? 1 : 0);
            BuryUtil.saveBury("10244", jSONObject.toString());
        }
        return serviceStatusProcess;
    }
}
