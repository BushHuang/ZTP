package com.xuehai.launcher.application.data;

import android.os.Build;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.data.entity.AppInstalledStatus;
import com.xuehai.launcher.common.data.entity.AppUpdateStatus;
import com.xuehai.launcher.common.data.entity.HotfixLocalInfos;
import com.xuehai.launcher.common.data.entity.SignatureCheckReqEntity;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.util.AppSignatureInfo;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.xuehai.launcher.db.room.entities.ThemeDetail;
import com.xuehai.launcher.db.room.entities.UserInfo;
import com.zaze.utils.HttpUtil;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZStringUtil;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;

public class AppRemoteDataSource extends BaseRemoteDataSource implements IAppRemoteDataSource {
    @Override
    public Observable<LResponse> reqAppModulePermission(long j) {
        return getSync(ZStringUtil.format("/api/v1/pub/user/%s/app/modules", Long.valueOf(j)), null);
    }

    @Override
    public Observable<LResponse> reqCheckAppSign(long j, List<AppSignatureInfo> list) {
        SignatureCheckReqEntity signatureCheckReqEntity = new SignatureCheckReqEntity(list);
        return requestWithRestfulByRx(new LRequest.Builder().url(url() + "/api/v1/pub/distribution/apps/legality/check").post(LRequestBody.create(JsonUtil.objToJson(signatureCheckReqEntity))).description("检测APP签名信息").build());
    }

    @Override
    public Observable<LResponse> reqPatchInfos(HotfixLocalInfos hotfixLocalInfos) {
        return requestWithRestfulByRx(new LRequest.Builder().url(url() + "/api/v1/pub/application/patch/distribution").post(LRequestBody.create(JsonUtil.objToJson(hotfixLocalInfos))).description("获取热修复补丁信息").build());
    }

    @Override
    public Observable<LResponse> reqUnshelveAppList() {
        MyLog.i("[Lc]::Http", "获取永久下架应用列表");
        return getSync("/api/v1/pub/applications/offshelf/simple", null);
    }

    @Override
    public void reqUpdateInfo(String str, int i, ZCallback<String> zCallback) {
        MyLog.i("[Lc]::Http", "获取应用版本信息");
        String str2 = ZStringUtil.format("/api/v1/applications/%s/versions/%s/info", str, Integer.valueOf(i));
        requestWithRestful(new LRequest.Builder().url(url() + str2, null).saveError(false).build(), zCallback);
    }

    @Override
    public LResponse requestUserAppList(UserInfo userInfo, long j, long j2) {
        MyLog.i("[Lc]::Http", "获取用户已配置应用列表");
        HashMap map = new HashMap();
        map.put("version", String.valueOf(j2));
        map.put("userType", String.valueOf(userInfo.getUserType()));
        if (j > 0) {
            map.put("classId", String.valueOf(j));
        }
        if (ClientConfig.is2C()) {
            map.put("customer", "true");
            ThemeDetail themeDetailUsingThemeDetail = ModelFactory.getThemeModel().usingThemeDetail();
            if (themeDetailUsingThemeDetail != null) {
                map.put("themeId", String.valueOf(themeDetailUsingThemeDetail.getId()));
            }
        }
        return requestWithRestfulSync(new LRequest.Builder().url(ZStringUtil.format("%s/api/v1/pub/platform/users/%d/apps/", url(), Long.valueOf(userInfo.getUserId())), map).needVerifyResponseSign().build());
    }

    @Override
    public void uploadAppInstallResult(List<AppInstalledStatus> list, ZCallback<String> zCallback) {
        String str = ZStringUtil.format("/api/v1/users/%s/devices/%s/apps/changes", Long.valueOf(SessionData.getUserId()), BaseApplication.INSTANCE.getInstance().getDeviceId());
        requestWithRestful(new LRequest.Builder().url(url() + str).header("osDisplay", Build.DISPLAY).post(LRequestBody.create(JsonUtil.objToJson(list))).description("上传应用安装信息").build(), zCallback);
    }

    @Override
    public void uploadAppUpdateResult(List<AppUpdateStatus> list, ZCallback<String> zCallback) {
        String str = ZStringUtil.format("/api/v1/users/%s/devices/%s/tasks/result", Long.valueOf(SessionData.getUserId()), BaseApplication.INSTANCE.getInstance().getDeviceId());
        HashMap map = new HashMap();
        map.put("schoolId", String.valueOf(SessionData.getSchoolId()));
        requestWithRestful(new LRequest.Builder().url(url() + HttpUtil.buildGetRequest(str, map)).header("osDisplay", Build.DISPLAY).post(LRequestBody.create(JsonUtil.objToJson(list))).description("上报更新结果").build(), zCallback);
    }
}
