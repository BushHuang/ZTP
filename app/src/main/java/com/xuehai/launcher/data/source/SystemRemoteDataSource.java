package com.xuehai.launcher.data.source;

import android.os.Build;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.data.entity.CheckDeviceRequest;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.data.source.SystemDataSource;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.zaze.utils.DeviceUtil;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZCommand;
import com.zaze.utils.ZStringUtil;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016J\u0018\u0010\u0013\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0016J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0016J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0016J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\u0006\u0010\u001c\u001a\u00020\u0007H\u0016J\u0016\u0010\u001e\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0016¨\u0006 "}, d2 = {"Lcom/xuehai/launcher/data/source/SystemRemoteDataSource;", "Lcom/xuehai/launcher/data/db/BaseRemoteDataSource;", "Lcom/xuehai/launcher/component/data/source/SystemDataSource$Remote;", "()V", "activeLicense", "", "allocationId", "", "callback", "Lcom/zaze/utils/ZCallback;", "", "checkDevice", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/common/http/LResponse;", "request", "Lcom/xuehai/launcher/common/data/entity/CheckDeviceRequest;", "deviceIdentify", "Lio/reactivex/Observable;", "authCode", "registerDevice", "reqFontConfig", "reqPilotSwitch", "function", "", "reqScanAbility", "reqShareConfig", "userId", "reqUserCenterConfig", "schoolId", "reqUserNotice", "requestCheckSurvey", "requestServerTimestamp", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SystemRemoteDataSource extends BaseRemoteDataSource implements SystemDataSource.Remote {
    @Override
    public void activeLicense(long allocationId, ZCallback<String> callback) {
        MyLog.i("[Lc]::Http", "上报激活");
        HashMap map = new HashMap();
        map.put("allocationId", String.valueOf(allocationId));
        requestPatchFul("/api/v1/pri/devices/license/activate", map, null, callback);
    }

    @Override
    public Flow<LResponse> checkDevice(CheckDeviceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        HashMap map = new HashMap();
        map.put("deviceId", request.getDeviceId());
        map.put("imei", request.getImei());
        map.put("tocPlatform", String.valueOf(request.getTocPlatform()));
        Boolean verifyRegistrationAble = request.getVerifyRegistrationAble();
        if (verifyRegistrationAble != null) {
            map.put("verifyRegistrationAble", String.valueOf(verifyRegistrationAble.booleanValue()));
        }
        Boolean additionalAuthorization = request.getAdditionalAuthorization();
        if (additionalAuthorization != null) {
            map.put("additionalAuthorization", String.valueOf(additionalAuthorization.booleanValue()));
        }
        return requestByFlow(new LRequest.Builder().url(url() + "/api/v1/pub/platform/check/device", map).get().build());
    }

    @Override
    public Observable<LResponse> deviceIdentify(String authCode) throws JSONException {
        Intrinsics.checkNotNullParameter(authCode, "authCode");
        MyLog.i("[Lc]::Http", "上报演示机");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("authCode", authCode);
            jSONObject.put("devNumber", XhApplication.getInstance().getDeviceId());
            jSONObject.put("devType", Build.MODEL);
            jSONObject.put("mac", "");
            XhApplication xhApplication = XhApplication.getInstance();
            Intrinsics.checkNotNullExpressionValue(xhApplication, "getInstance()");
            jSONObject.put("imei", ZStringUtil.parseString(DeviceUtil.getDeviceId(xhApplication)));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return postSync("/api/v1/admin/platform/user/identifyDemo", jSONObject);
    }

    @Override
    public void registerDevice(ZCallback<String> callback) throws JSONException {
        MyLog.i("[Lc]::Http", "注册设备");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("deviceId", XhApplication.getInstance().getDeviceId());
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("os", Build.VERSION.RELEASE);
            jSONObject.put("mac", "");
            XhApplication xhApplication = XhApplication.getInstance();
            Intrinsics.checkNotNullExpressionValue(xhApplication, "getInstance()");
            jSONObject.put("imei", ZStringUtil.parseString(DeviceUtil.getDeviceId(xhApplication)));
            jSONObject.put("root", ZCommand.isRoot());
        } catch (Exception e) {
            e.printStackTrace();
        }
        requestPostFul("/api/v1/users/" + SessionData.getUserId() + "/devices", jSONObject.toString(), callback);
    }

    @Override
    public Observable<LResponse> reqFontConfig() {
        MyLog.i("[Lc]::Http", "请求字体配置");
        return getSync("/api/v1/pub/platform/fonts/app", null);
    }

    @Override
    public Flow<LResponse> reqPilotSwitch(int function) {
        MyLog.i("[Lc]::Http", "获取功能试点开关");
        HashMap map = new HashMap();
        map.put("function", String.valueOf(function));
        map.put("schoolId", String.valueOf(SessionData.getSchoolId()));
        return requestByFlow(new LRequest.Builder().url(url() + "/api/v1/pub/pilot/switches", map).get().build());
    }

    @Override
    public Observable<LResponse> reqScanAbility() {
        MyLog.i("[Lc]::Http", "请求职能 - 扫码");
        return getSync("/api/v1/platform/" + XhApplication.getInstance().getDeviceId() + "/scan/ability", null);
    }

    @Override
    public Observable<LResponse> reqShareConfig(long userId) {
        MyLog.i("[Lc]::Http", "请求分享配置");
        HashMap map = new HashMap();
        map.put("userId", String.valueOf(userId));
        return getSync("/api/v1/pub/platform/share/permissions", map);
    }

    @Override
    public Observable<LResponse> reqUserCenterConfig(long userId, long schoolId) {
        MyLog.i("[Lc]::Http", "请求用户中心配置");
        HashMap map = new HashMap();
        map.put("schoolId", String.valueOf(schoolId));
        map.put("userId", String.valueOf(userId));
        return getSync("/api/v1/pub/platform/user/center", map);
    }

    @Override
    public Observable<LResponse> reqUserNotice(long schoolId) {
        MyLog.i("[Lc]::Http", "请求用户须知");
        HashMap map = new HashMap();
        map.put("schoolId", String.valueOf(schoolId));
        return getSync("/api/v1/pub/platform/user/note/", map);
    }

    @Override
    public void requestCheckSurvey(ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MyLog.i("[Lc]::Http", "问卷调查");
        HashMap map = new HashMap();
        map.put("userId", String.valueOf(SessionData.getUserId()));
        map.put("schoolId", String.valueOf(SessionData.getSchoolId()));
        map.put("userType", String.valueOf(SessionData.getUserType()));
        String accessToken = SessionData.getAccessToken();
        if (accessToken != null) {
            map.put("accessToken", accessToken);
        }
        requestGetFul("/api/v1/admin/platform/checkSurvey", map, callback);
    }

    @Override
    public Observable<LResponse> requestServerTimestamp() {
        return getSync("/api/v1/platform/dateTime", null);
    }
}
