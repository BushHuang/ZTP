package com.xuehai.launcher.user.data;

import android.os.Build;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.xuehai.launcher.data.entity.AccountBindRequest;
import com.xuehai.launcher.data.entity.ActivationCodeReq;
import com.xuehai.launcher.data.entity.LoginRequest;
import com.xuehai.launcher.data.entity.WeChatBindRequest;
import com.xuehai.launcher.data.util.PasswordEncryptor;
import com.xuehai.launcher.db.room.entities.UserInfo;
import com.xuehai.launcher.user.data.AccountDataSource;
import com.zaze.utils.DeviceUtil;
import com.zaze.utils.EncryptionUtil;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZStringUtil;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import org.json.JSONException;
import org.json.JSONObject;

public class AccountRemoteDataSource extends BaseRemoteDataSource implements AccountDataSource.Remote {
    static Unit lambda$userLogout$0(LRequest.Builder builder) {
        builder.timeout(5000L);
        return null;
    }

    @Override
    public Observable<LResponse> activeDevice(ActivationCodeReq.Verify verify) {
        MyLog.i("[Lc]::Http", "激活设备");
        return requestWithRestfulByRx(new LRequest.Builder().url(url() + "/api/v1/pub/platform/activation/verify").post(LRequestBody.create(JsonUtil.objToJson(verify))).build());
    }

    @Override
    public Observable<LResponse> bindAccount(AccountBindRequest accountBindRequest) {
        return requestWithRestfulByRx(new LRequest.Builder().url(url() + "/api/v1/pub/platform/accounts/binding").post(LRequestBody.create(JsonUtil.objToJson(accountBindRequest))).build());
    }

    @Override
    public Observable<LResponse> checkActivationCodeStatus(ActivationCodeReq.Status status) {
        MyLog.i("[Lc]::Http", "检测激活码状态");
        return requestWithRestfulByRx(new LRequest.Builder().url(url() + "/api/v1/pub/platform/activation/status").post(LRequestBody.create(JsonUtil.objToJson(status))).build());
    }

    @Override
    public Observable<LResponse> getAccountLockInfo() {
        String str = ZStringUtil.format("/api/v1/pub/users/%s/deviceLocks", Long.valueOf(SessionData.getUserId()));
        return requestWithRestfulByRx(new LRequest.Builder().url(url() + str).build());
    }

    @Override
    public Observable<LResponse> getPhoneBindCode(String str) throws JSONException {
        String str2 = url() + "/api/v1/users/password/verify";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("password", EncryptionUtil.getMD5(str).toUpperCase());
            jSONObject.put("userId", SessionData.getUserId());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return requestWithRestfulByRx(new LRequest.Builder().url(str2).post(LRequestBody.create(jSONObject)).build());
    }

    @Override
    public Observable<LResponse> lockAccount() throws JSONException {
        String str = ZStringUtil.format("/api/v1/pub/users/%s/deviceLocks", Long.valueOf(SessionData.getUserId()));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("deviceId", BaseApplication.INSTANCE.getInstance().getDeviceId());
            jSONObject.put("operator", String.valueOf(SessionData.getUserId()));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return requestWithRestfulByRx(new LRequest.Builder().url(url() + str).post(LRequestBody.create(jSONObject)).build());
    }

    @Override
    public Observable<LResponse> refreshToken(String str) throws JSONException {
        MyLog.i("[Lc]::Http", "刷新token");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("refreshToken", str);
            jSONObject.put("deviceId", BaseApplication.INSTANCE.getInstance().getDeviceId());
            jSONObject.put("osDisplay", Build.DISPLAY);
            jSONObject.put("imei", ZStringUtil.parseString(DeviceUtil.getDeviceId(BaseApplication.INSTANCE.getInstance())));
            jSONObject.put("mac", XhApplication.getInstance().getMacAddress());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return postSync(ZStringUtil.format("/api/v1/platform/users/%s/refresh", Long.valueOf(SessionData.getUserId())), jSONObject);
    }

    @Override
    public LResponse reqPasswordTipSwitch() throws JSONException {
        MyLog.i("[Lc]::Http", "请求密码提示状态");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pwd", PasswordEncryptor.encrypt(EncryptionUtil.getMD5(SessionData.getPassword())));
            jSONObject.put("schoolId", SessionData.getSchoolId());
            jSONObject.put("userId", SessionData.getUserId());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return requestWithRestfulSync(new LRequest.Builder().url(url() + "/api/v1/pub/platform/switches/passwordTips").post(LRequestBody.create(jSONObject)).build());
    }

    @Override
    public Flow<LResponse> reqRegisterUrl(String str, String str2) {
        HashMap map = new HashMap();
        try {
            map.put("deviceId", str);
            map.put("imei", str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return requestByFlow(new LRequest.Builder().get().url(url() + "/api/v1/pub/platform/routing-urls/register", map).needVerifyResponseSign().build());
    }

    @Override
    public Observable<LResponse> reqWeChatAppBindLogin(WeChatBindRequest weChatBindRequest) throws JSONException {
        String str = url() + "/api/v1/pub/platform/bindAndLogin";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("userName", weChatBindRequest.getAccount());
            jSONObject.put("loginType", weChatBindRequest.getLoginType());
            jSONObject.put("deviceId", weChatBindRequest.getModel());
            jSONObject.put("osDisplay", weChatBindRequest.getOsDisplay());
            jSONObject.put("imei", weChatBindRequest.getImei());
            jSONObject.put("ap", weChatBindRequest.getAp());
            jSONObject.put("mac", weChatBindRequest.getMac());
            jSONObject.put("isNew", weChatBindRequest.getIsNew());
            jSONObject.put("activationCode", weChatBindRequest.getActivationCode());
            jSONObject.put("installTime", weChatBindRequest.getInstallTime());
            jSONObject.put("mdmVersionCode", weChatBindRequest.getMdmVersionCode());
            jSONObject.put("mdmVersionName", weChatBindRequest.getMdmVersionName());
            jSONObject.put("bindAccount", weChatBindRequest.getBindAccount());
            jSONObject.put("bindType", weChatBindRequest.getBindType());
            if (weChatBindRequest.isPhoneSmsLogin()) {
                jSONObject.put("smsCode", weChatBindRequest.getSmsCode());
            }
            if (weChatBindRequest.isPasswordLogin()) {
                jSONObject.put("password", ZStringUtil.parseString(EncryptionUtil.getMD5(weChatBindRequest.getPassword())).toUpperCase());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return requestWithRestfulByRx(new LRequest.Builder().url(str).post(LRequestBody.create(jSONObject)).build());
    }

    @Override
    public LResponse requestAfterLogin(UserInfo userInfo, long j, long j2) {
        HashMap map = new HashMap();
        try {
            map.put("userId", String.valueOf(userInfo.getUserId()));
            map.put("userType", String.valueOf(userInfo.getUserType()));
            map.put("schoolId", String.valueOf(userInfo.getSchoolId()));
            map.put("deviceType", Build.MODEL);
            map.put("deviceId", XhApplication.getInstance().getDeviceId());
            map.put("configVersion", String.valueOf(j2));
            map.put("appVersion", "0");
            map.put("sdkNeedStatus", "true");
            map.put("sdkTypes", "0");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return requestWithRestfulSync(new LRequest.Builder().get().url(url() + "/api/v2/pub/platform/users/" + SessionData.getUserId() + "/check", map).needVerifyResponseSign().build());
    }

    @Override
    public Observable<LResponse> unBindAccountInfo(String str, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("bindType", i);
            jSONObject.put("userId", SessionData.getUserId());
            jSONObject.put("password", EncryptionUtil.getMD5(str).toUpperCase());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return requestWithRestfulByRx(new LRequest.Builder().url(url() + "/api/v1/pub/platform/accounts/unbind").post(LRequestBody.create(jSONObject)).build());
    }

    @Override
    public Observable<LResponse> unlockAccount() throws JSONException {
        String str = ZStringUtil.format("/api/v1/pub/users/%s/deviceLocks", Long.valueOf(SessionData.getUserId()));
        str.replaceAll("", "");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("deviceId", BaseApplication.INSTANCE.getInstance().getDeviceId());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return requestWithRestfulByRx(new LRequest.Builder().url(url() + str).delete(LRequestBody.create(jSONObject)).build());
    }

    @Override
    public Observable<LResponse> userLogin(LoginRequest loginRequest) throws JSONException {
        MyLog.i("[Lc]::Http", "登录");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("userName", loginRequest.getAccountName());
            jSONObject.put("password", EncryptionUtil.getMD5(loginRequest.getPassword()).toUpperCase());
            jSONObject.put("loginType", loginRequest.getLoginType());
            jSONObject.put("deviceId", loginRequest.getDeviceId());
            jSONObject.put("osDisplay", loginRequest.getOsDisplay());
            jSONObject.put("imei", loginRequest.getImei());
            jSONObject.put("ap", loginRequest.getAp());
            if (DeviceSupportCompat.INSTANCE.isDeviceSupport()) {
                jSONObject.put("mac", loginRequest.getMac());
            } else {
                jSONObject.put("mac", "");
            }
            jSONObject.put("isNew", loginRequest.getIsNew());
            jSONObject.put("activationCode", loginRequest.getActivationCode());
            jSONObject.put("installTime", loginRequest.getInstallTime());
            jSONObject.put("mdmVersionCode", loginRequest.getMdmVersionCode());
            jSONObject.put("mdmVersionName", loginRequest.getMdmVersionName());
            jSONObject.put("forceActivateBenefit", loginRequest.getForceActivateBenefit());
            jSONObject.put("state", loginRequest.getState());
            if (loginRequest.getSmsCode() != null) {
                jSONObject.put("smsCode", loginRequest.getSmsCode());
            }
            if (loginRequest.getCode() != null) {
                jSONObject.put("code", loginRequest.getCode());
            }
            if (loginRequest.getOperatorId() != null) {
                jSONObject.put("operatorId", loginRequest.getOperatorId());
            }
            if (loginRequest.getBoundTenantAppCode() != null) {
                jSONObject.put("boundTenantAppCode", loginRequest.getBoundTenantAppCode());
            }
            if (loginRequest.getBoundTenantCode() != null) {
                jSONObject.put("boundTenantCode", loginRequest.getBoundTenantCode());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        LRequest lRequestBuild = new LRequest.Builder().url(url() + "/api/v2/platform/login").post(LRequestBody.create(jSONObject)).build();
        lRequestBuild.getHeader().headers.put("UserId", Integer.valueOf(loginRequest.getUserId()));
        lRequestBuild.getHeader().headers.put("SchoolId", Integer.valueOf(loginRequest.getSchoolId()));
        lRequestBuild.getHeader().headers.put("Tenant", loginRequest.getTenantCode());
        lRequestBuild.getHeader().headers.put("TenantCode", loginRequest.getTenantCode());
        return requestWithRestfulByRx(lRequestBuild);
    }

    @Override
    public Observable<LResponse> userLogout(long j) throws JSONException {
        MyLog.i("[Lc]::Http", "登出");
        String str = ZStringUtil.format("/api/v2/pub/platform/users/%s/logout", Long.valueOf(j), null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("userId", j);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return postSync(str, jSONObject, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return AccountRemoteDataSource.lambda$userLogout$0((LRequest.Builder) obj);
            }
        });
    }
}
