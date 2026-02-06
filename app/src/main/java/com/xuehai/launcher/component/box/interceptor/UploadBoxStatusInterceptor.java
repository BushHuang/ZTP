package com.xuehai.launcher.component.box.interceptor;

import android.location.Location;
import android.net.wifi.WifiInfo;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.http.RequestHelper;
import com.xuehai.launcher.common.interceptor.Interceptor;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.location.LocationHelper;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.cache.UrlCache;
import com.xuehai.launcher.data.util.DayUtils;
import com.xuehai.launcher.data.util.LauncherSPUtil;
import com.xuehai.launcher.data.util.NetworkUtil;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.service.ServiceStatus;
import com.xuehai.service.file.FileService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/component/box/interceptor/UploadBoxStatusInterceptor;", "Lcom/xuehai/launcher/common/interceptor/Interceptor;", "Lcom/xuehai/service/file/FileService;", "Lcom/xuehai/service/ServiceStatus;", "()V", "intercept", "chain", "Lcom/xuehai/launcher/common/interceptor/Interceptor$Chain;", "Companion", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UploadBoxStatusInterceptor implements Interceptor<FileService, ServiceStatus> {
    private static final String nextUploadTimeKey = "box_status_next_upload_time";

    @Override
    public ServiceStatus intercept(Interceptor.Chain<FileService, ServiceStatus> chain) throws JSONException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        ServiceStatus serviceStatusProcess = chain.process(chain.input());
        WifiInfo connectionInfo = NetworkUtil.INSTANCE.getConnectionInfo(BaseApplication.INSTANCE.getInstance());
        if (!serviceStatusProcess.isEnable()) {
            MyLog.w("[Lc]::Box", "盒子不可用，不上传盒子信息!!!");
        } else if (!SessionData.isOnline()) {
            MyLog.w("[Lc]::Box", "当前离线，不上传盒子信息!!!");
        } else if (connectionInfo == null) {
            MyLog.w("[Lc]::Box", "没有可用网络，不上传盒子信息!!!");
        } else {
            Object obj = LauncherSPUtil.get("box_status_next_upload_time", 0L);
            Intrinsics.checkNotNullExpressionValue(obj, "get(nextUploadTimeKey, 0L)");
            if (((Number) obj).longValue() > System.currentTimeMillis()) {
                MyLog.d("[Lc]::Box", "未到上传时间, 暂不上传盒子信息！");
            } else {
                MyLog.i("[Lc]::Box", "上报盒子信息！");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("SSID", connectionInfo.getSSID());
                jSONObject.put("BSSID", connectionInfo.getBSSID());
                jSONObject.put("schoolId", String.valueOf(SessionData.getSchoolId()));
                jSONObject.put("userId", String.valueOf(SessionData.getUserId()));
                Location currentLocation = LocationHelper.getCurrentLocation();
                jSONObject.put("X", String.valueOf(currentLocation != null ? Double.valueOf(currentLocation.getLongitude()) : 0));
                jSONObject.put("Y", String.valueOf(currentLocation != null ? Double.valueOf(currentLocation.getLatitude()) : 0));
                LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), UrlCache.INSTANCE.getFullLinkUrl() + "/full_link/api/record_box", null, 2, null);
                LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject);
                Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(\n                …                        )");
                RequestHelper.requestWithRestfulByRx(builderUrl$default.post(lRequestBodyCreate).build()).subscribe(new MyObserver<LResponse>() {
                    @Override
                    public void onNext(LResponse result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        super.onNext((AnonymousClass1) result);
                        LauncherSPUtil.put("box_status_next_upload_time", Long.valueOf(DayUtils.floorToDayStart(System.currentTimeMillis() + 86400000)));
                        MyLog.i("[Lc]::Box", "上报盒子信息成功！");
                    }
                });
            }
        }
        return serviceStatusProcess;
    }
}
