package com.xuehai.launcher.user.data;

import android.text.TextUtils;
import com.xh.xhcore.common.config.XHAppConfigProxy;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.UserEntity;
import com.xuehai.launcher.common.http.LRequest;
import com.xuehai.launcher.common.http.LRequestBody;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.db.BaseRemoteDataSource;
import com.xuehai.launcher.data.entity.MobileCodeRequest;
import com.xuehai.launcher.data.util.PasswordEncryptor;
import com.xuehai.launcher.db.room.entities.AppEdition;
import com.xuehai.launcher.user.data.UserDataSource;
import com.xuehai.launcher.user.data.entity.MobileCodeVerify;
import com.xuehai.launcher.user.data.entity.ResetAccount;
import com.xuehai.launcher.user.data.entity.ResetPassword;
import com.zaze.utils.HttpUtil;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZStringUtil;
import io.reactivex.Observable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.flow.Flow;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J6\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011H\u0016J*\u0010\u0012\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0016J \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\tH\u0016J:\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\r2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H\u0016J(\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0016J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\rH\u0016J\u0018\u0010#\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010$\u001a\u00020%H\u0016J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H\u0016J \u0010'\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0016J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050)H\u0016J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050)H\u0016J \u0010+\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0016J\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\u0006\u0010\f\u001a\u00020.H\u0016J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H\u0016J\u000e\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H\u0016J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\u0006\u0010\b\u001a\u00020\tH\u0016J \u00102\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0016J\u0010\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u00020\u0005H\u0016J*\u00107\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0016J\u000e\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H\u0016J\u000e\u00109\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H\u0016J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\u0006\u0010;\u001a\u00020<H\u0016J\u001e\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00050)2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010>\u001a\u00020\rH\u0016J\u001e\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050)2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010@\u001a\u00020\rH\u0016J\u0010\u0010A\u001a\u00020\u00052\u0006\u0010A\u001a\u00020BH\u0016J\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00050)2\u0006\u0010C\u001a\u00020DH\u0016JF\u0010E\u001a\u00020\u000b2\b\u0010F\u001a\u0004\u0018\u00010\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010G\u001a\u0004\u0018\u00010\r2\u0006\u0010@\u001a\u0002052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0016J.\u0010H\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010I\u001a\u00020\r2\u0006\u0010J\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0016J\u0016\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00050)2\u0006\u0010L\u001a\u00020\rH\u0016J\u0016\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00050)2\u0006\u0010N\u001a\u00020OH\u0016J6\u0010P\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010\r2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\r0\u001b2\u0006\u0010R\u001a\u00020%2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0016¨\u0006S"}, d2 = {"Lcom/xuehai/launcher/user/data/UserRemoteDataSource;", "Lcom/xuehai/launcher/data/db/BaseRemoteDataSource;", "Lcom/xuehai/launcher/user/data/UserDataSource$Remote;", "()V", "activeAppEdition", "Lcom/xuehai/launcher/common/http/LResponse;", "appEdition", "Lcom/xuehai/launcher/db/room/entities/AppEdition;", "userId", "", "changeBindPhoneInfo", "", "account", "", "captcha", "authCode", "callback", "Lcom/zaze/utils/ZCallback;", "checkPhone", "mobile", "checkWeChatBindingStatus", "Lio/reactivex/Observable;", "sceneId", "modifyPassword", "loginPassword", "newPassword", "tenants", "", "reLoadUserInfoData", "replenishMessage", "userEntity", "Lcom/xuehai/launcher/common/data/entity/UserEntity;", "verifyCode", "reportUseInfo", "json", "reqAppEditions", "needFamilyManager", "", "reqAvatarChoiceList", "reqCompletedCode", "reqNationSchoolCoursesList", "Lkotlinx/coroutines/flow/Flow;", "reqNationSchoolTodoList", "reqSecurityQuestions", "accountName", "reqStudentGraduatedInfo", "Lcom/xuehai/launcher/common/data/entity/Account;", "reqTenants", "reqUserAgreementUrls", "reqUserDetail", "reqUserInfo", "reqUserResourceBooks", "gradeId", "", "reqUserResourceGrades", "reqVerifyCode", "reqWeChatAppSignature", "reqWeChatBindingQrCode", "requestMobileCode", "mobileCodeRequest", "Lcom/xuehai/launcher/data/entity/MobileCodeRequest;", "requestUserAssociations", "tenantCode", "requestUserQrCode", "type", "resetAccount", "Lcom/xuehai/launcher/user/data/entity/ResetAccount;", "resetPassword", "Lcom/xuehai/launcher/user/data/entity/ResetPassword;", "setNewPassword", "loginName", "token", "setUserAvatar", "avatarPath", "avatarMd5", "signProtocols", "bmpUrl", "verifyMobileCode", "verify", "Lcom/xuehai/launcher/user/data/entity/MobileCodeVerify;", "verifySecurityQuestions", "answerList", "isLimit", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserRemoteDataSource extends BaseRemoteDataSource implements UserDataSource.Remote {
    @Override
    public LResponse activeAppEdition(AppEdition appEdition, long userId) throws JSONException {
        Intrinsics.checkNotNullParameter(appEdition, "appEdition");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("versionCode", appEdition.getId());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/pub/users/" + userId + "/product/versions/select", null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(json)");
        return requestWithRestfulSync(builderUrl$default.post(lRequestBodyCreate).build());
    }

    @Override
    public void changeBindPhoneInfo(String account, String captcha, String authCode, ZCallback<String> callback) throws JSONException {
        MyLog.i("[Lc]::Http", "更换账号信息");
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(account)) {
                jSONObject.put("account", account);
            }
            jSONObject.put("authCode", authCode);
            jSONObject.put("smsCode", captcha);
            jSONObject.put("userId", SessionData.getUserId());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        String str = ZStringUtil.format("/api/v1/pri/users/accounts/mobile", Long.valueOf(SessionData.getUserId()));
        Intrinsics.checkNotNullExpressionValue(str, "path");
        requestPatchFul(str, null, jSONObject.toString(), callback);
    }

    @Override
    public void checkPhone(String account, String mobile, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MyLog.i("[Lc]::Http", "验证账号和手机的绑定关系");
        String str = ZStringUtil.format("/api/v1/users/%s/%s/verify", account, mobile);
        Intrinsics.checkNotNullExpressionValue(str, "path");
        requestGetFul(str, null, callback);
    }

    @Override
    public Observable<LResponse> checkWeChatBindingStatus(String sceneId, long userId) throws JSONException {
        MyLog.i("[Lc]::Http", "绑定用户的关注微信公众号账号状态");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sceneId", sceneId);
            jSONObject.put("userId", userId);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/pub/platform/accounts/binding", null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(jsonObject)");
        return requestWithRestfulByRx(builderUrl$default.post(lRequestBodyCreate).saveError(false).build());
    }

    @Override
    public void modifyPassword(String loginPassword, String newPassword, List<String> tenants, ZCallback<String> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MyLog.i("[Lc]::Http", "修改用户密码");
        Account accountReloadAccountInfo = SessionData.reloadAccountInfo();
        boolean z = true;
        String str = ZStringUtil.format("/api/v1/users/%s/password", Long.valueOf(accountReloadAccountInfo.getUserId()));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("logonPassword", PasswordEncryptor.encrypt(loginPassword));
            jSONObject.put("newLogonPassword", PasswordEncryptor.encrypt(newPassword));
            List<String> list = tenants;
            if (list != null && !list.isEmpty()) {
                z = false;
            }
            if (!z) {
                jSONObject.put("associatedTenantCodes", JsonUtil.toJsonArray(tenants));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        LRequest.Builder builder = new LRequest.Builder();
        builder.header("Authorization", "Bearer " + accountReloadAccountInfo.getAccessToken());
        builder.header("UserId", String.valueOf(accountReloadAccountInfo.getUserId()));
        builder.header("SchoolId", String.valueOf(accountReloadAccountInfo.getSchoolId()));
        LRequest.Builder builderUrl = builder.url(url() + str, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject.toString());
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(jsonObject.toString())");
        requestWithRestful(builderUrl.patch(lRequestBodyCreate).build(), callback);
    }

    @Override
    public Observable<LResponse> reLoadUserInfoData() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("/api/v1/pub/platform/users/%s/profile", Arrays.copyOf(new Object[]{SessionData.getUserId() + ""}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return getSync(str, null);
    }

    @Override
    public void replenishMessage(UserEntity userEntity, String verifyCode, ZCallback<String> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(userEntity, "userEntity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MyLog.i("[Lc]::Http", "补全用户信息");
        String mobile = userEntity.getMobile();
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(mobile)) {
                jSONObject.put("mobile", mobile);
            }
            List<UserEntity.SecurityQuestionsBean> securityQuestions = userEntity.getSecurityQuestions();
            List<UserEntity.SecurityQuestionsBean> list = securityQuestions;
            if (!(list == null || list.isEmpty())) {
                jSONObject.put("securityQuestions", JsonUtil.toJsonArray(securityQuestions));
            }
            jSONObject.put("verifyCode", verifyCode);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        String str = ZStringUtil.format("/api/v1/users/%s/completed", Long.valueOf(SessionData.getUserId()));
        Intrinsics.checkNotNullExpressionValue(str, "path");
        requestPatchFul(str, null, jSONObject.toString(), callback);
    }

    @Override
    public LResponse reportUseInfo(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder().saveError(false), url() + "/api/v1/pub/control/duration/useds", null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(json);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(json)");
        return requestWithRestfulSync(builderUrl$default.post(lRequestBodyCreate).build());
    }

    @Override
    public LResponse reqAppEditions(long userId, boolean needFamilyManager) {
        HashMap map = new HashMap();
        map.put("needFamilyManager", needFamilyManager + "");
        LRequest.Builder builder = new LRequest.Builder();
        String str = ZStringUtil.format("%s/api/v1/pub/users/%d/product/versions", url(), Long.valueOf(userId));
        Intrinsics.checkNotNullExpressionValue(str, "format(\"%s/api/v1/pub/us…versions\", url(), userId)");
        return requestWithRestfulSync(builder.url(str, map).build());
    }

    @Override
    public Observable<LResponse> reqAvatarChoiceList() {
        MyLog.i("[Lc]::Http", "请求头像列表");
        HashMap map = new HashMap();
        map.put("roles", SessionData.isStudent() ? "student" : "teacher");
        return getSync("/api/v1/users/avatars", map);
    }

    @Override
    public void reqCompletedCode(String mobile, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MyLog.i("[Lc]::Http", "请求补全资料手机验证码");
        String str = ZStringUtil.format("/api/v1/users/%s/completed/code", Long.valueOf(SessionData.getUserId()));
        HashMap map = new HashMap();
        if (mobile != null) {
            map.put("mobile", mobile);
        }
        Intrinsics.checkNotNullExpressionValue(str, "path");
        requestGetFul(str, map, callback);
    }

    @Override
    public Flow<LResponse> reqNationSchoolCoursesList() {
        return requestByFlow(LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/pub/platform/courses/user/" + SessionData.getUserId(), null, 2, null).build());
    }

    @Override
    public Flow<LResponse> reqNationSchoolTodoList() {
        return requestByFlow(LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/pub/platform/todoList/user/" + SessionData.getUserId(), null, 2, null).build());
    }

    @Override
    public void reqSecurityQuestions(String accountName, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MyLog.i("[Lc]::Http", "请求找回密码问题内容");
        HashMap map = new HashMap(2);
        if (accountName != null) {
            map.put("logonName", accountName);
        }
        String macAddress = XhApplication.getInstance().getMacAddress();
        Intrinsics.checkNotNullExpressionValue(macAddress, "getInstance().getMacAddress()");
        map.put("mac", macAddress);
        requestGetFul("/api/v1/users/questions", map, callback);
    }

    @Override
    public Observable<LResponse> reqStudentGraduatedInfo(Account account) {
        Intrinsics.checkNotNullParameter(account, "account");
        MyLog.i("[Lc]::Http", "验证学生毕业信息");
        LRequest.Builder builder = new LRequest.Builder();
        builder.header("Authorization", "Bearer " + account.getAccessToken());
        builder.header("UserId", account.getUserId() + "");
        builder.header("SchoolId", account.getSchoolId() + "");
        HashMap map = new HashMap();
        map.put("userId", String.valueOf(account.getUserId()));
        String deviceId = XhApplication.getInstance().getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId()");
        map.put("deviceId", deviceId);
        return requestWithRestfulByRx(builder.url(url() + "/api/v1/pub/platform/check/disable", map).get().build());
    }

    @Override
    public Observable<LResponse> reqTenants() {
        MyLog.i("[Lc]::Http", "获取用户关联租户列表");
        return getSync("/api/v1/pri/tenants/users/" + SessionData.getUserId() + "/binding", null);
    }

    @Override
    public Observable<LResponse> reqUserAgreementUrls() {
        MyLog.i("[Lc]::Http", "请求用户协议地址");
        HashMap map = new HashMap();
        if (ClientConfig.is2C()) {
            map.put("type", "2");
            map.put("version", "1");
        } else {
            map.put("type", "1");
            map.put("version", "2");
        }
        return getSync("/api/v1/pub/platform/agreement", map);
    }

    @Override
    public Observable<LResponse> reqUserDetail(long userId) {
        String str = ZStringUtil.format("请求用户详情%s", Long.valueOf(userId));
        Intrinsics.checkNotNullExpressionValue(str, "format(\"请求用户详情%s\", userId)");
        MyLog.i("[Lc]::Http", str);
        String str2 = ZStringUtil.format("/api/v1/users/%s", Long.valueOf(userId));
        Intrinsics.checkNotNullExpressionValue(str2, "path");
        return getSync(str2, null);
    }

    @Override
    public void reqUserInfo(String account, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = ZStringUtil.format("请求用户信息%s", account);
        Intrinsics.checkNotNullExpressionValue(str, "format(\"请求用户信息%s\", account)");
        MyLog.i("[Lc]::Http", str);
        HashMap map = new HashMap();
        map.put("logonName", account);
        String strBuildGetRequest = HttpUtil.buildGetRequest("/api/v1/users/match", map);
        Intrinsics.checkNotNullExpressionValue(strBuildGetRequest, "buildGetRequest(\"/api/v1/users/match\", map)");
        requestGetFul(strBuildGetRequest, null, callback);
    }

    @Override
    public LResponse reqUserResourceBooks(int gradeId) {
        HashMap map = new HashMap();
        map.put("gradeId", String.valueOf(gradeId));
        return requestWithRestfulSync(new LRequest.Builder().url(url() + "/api/v1/pub/platform/collapse/resources/users/" + SessionData.getUserId(), map).build());
    }

    @Override
    public LResponse reqUserResourceGrades() {
        return requestWithRestfulSync(LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/pub/platform/collapse/resources/grades/users/" + SessionData.getUserId(), null, 2, null).build());
    }

    @Override
    public void reqVerifyCode(String account, String mobile, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MyLog.i("[Lc]::Http", "请求找回密码手机验证码");
        String str = ZStringUtil.format("/api/v1/users/password/code", Long.valueOf(SessionData.getUserId()));
        HashMap map = new HashMap();
        if (account != null) {
            map.put("logonName", account);
        }
        if (mobile != null) {
            map.put("mobile", mobile);
        }
        Intrinsics.checkNotNullExpressionValue(str, "path");
        requestGetFul(str, map, callback);
    }

    @Override
    public Observable<LResponse> reqWeChatAppSignature() {
        return requestWithRestfulByRx(LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/pub/platform/app/weChat/signature", null, 2, null).build());
    }

    @Override
    public Observable<LResponse> reqWeChatBindingQrCode() {
        MyLog.i("[Lc]::Http", "微信公众号二维码生成");
        return getSync("/api/v1/pub/platform/wechatMp/qrCode", null);
    }

    @Override
    public Observable<LResponse> requestMobileCode(MobileCodeRequest mobileCodeRequest) {
        Intrinsics.checkNotNullParameter(mobileCodeRequest, "mobileCodeRequest");
        MyLog.i("[Lc]::Http", "获取手机验证码");
        HashMap map = new HashMap();
        map.put("mobile", mobileCodeRequest.getMobile());
        map.put("tenantCode", mobileCodeRequest.getTenantCode());
        map.put("usage", String.valueOf(mobileCodeRequest.getUsage()));
        String captchaCode = mobileCodeRequest.getCaptchaCode();
        if (captchaCode != null) {
            map.put("captchaCode", captchaCode);
        }
        map.put("verifyUserAgent", "true");
        String strValueOf = String.valueOf(mobileCodeRequest.getExplosionProof());
        Intrinsics.checkNotNullExpressionValue(strValueOf, "valueOf(mobileCodeRequest.explosionProof)");
        map.put("explosionProof", strValueOf);
        if (mobileCodeRequest.isParent()) {
            String appId = XHAppConfigProxy.getInstance().getAppId();
            Intrinsics.checkNotNullExpressionValue(appId, "getInstance().appId");
            map.put("appCode", appId);
            map.put("templateCode", "platform_c_sms_template_v_code");
        }
        return requestWithRestfulByRx(new LRequest.Builder().url(url() + "/api/v1/pub/users/messages/mobile/code", map).get().build());
    }

    @Override
    public Flow<LResponse> requestUserAssociations(String account, String tenantCode) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(tenantCode, "tenantCode");
        HashMap map = new HashMap();
        map.put("logonName", account);
        map.put("tenantCode", tenantCode);
        return requestByFlow(new LRequest.Builder().url(url() + "/api/v1/pub/users/associations", map).build());
    }

    @Override
    public Flow<LResponse> requestUserQrCode(long userId, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        map.put("userId", userId + "");
        LRequest.Builder builder = new LRequest.Builder();
        String str = ZStringUtil.format("%s/api/v1/pub/platform/customer/%s/qrcode", url(), type);
        Intrinsics.checkNotNullExpressionValue(str, "format(\"%s/api/v1/pub/pl…/%s/qrcode\", url(), type)");
        return requestByFlow(builder.url(str, map).build());
    }

    @Override
    public LResponse resetAccount(ResetAccount resetAccount) throws JSONException {
        Intrinsics.checkNotNullParameter(resetAccount, "resetAccount");
        MyLog.i("[Lc]::Http", "修改账号");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("userId", resetAccount.getUserId());
            jSONObject.put("account", resetAccount.getAccount());
            jSONObject.put("credential", resetAccount.getCredential());
            jSONObject.put("nativeAccountType", resetAccount.getNativeAccountType());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/pub/users/accounts/native/bind", null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(json)");
        return requestWithRestfulSync(builderUrl$default.patch(lRequestBodyCreate).build());
    }

    @Override
    public Flow<LResponse> resetPassword(ResetPassword resetPassword) throws JSONException {
        Intrinsics.checkNotNullParameter(resetPassword, "resetPassword");
        MyLog.i("[Lc]::Http", "设置新密码");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("logonName", resetPassword.getLogonName());
            jSONObject.put("mobile", resetPassword.getMobile());
            jSONObject.put("newPassword", PasswordEncryptor.encrypt(resetPassword.getNewPassword()));
            jSONObject.put("nonSupportConfuse", false);
            jSONObject.put("tenantCode", resetPassword.getTenantCode());
            jSONObject.put("token", resetPassword.getToken());
            jSONObject.put("type", resetPassword.getType());
            jSONObject.put("verifyUserAgent", false);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v2/pub/users/password", null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(json)");
        return requestByFlow(builderUrl$default.put(lRequestBodyCreate).build());
    }

    @Override
    public void setNewPassword(String loginName, String newPassword, String mobile, String token, int type, ZCallback<String> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MyLog.i("[Lc]::Http", "设置新密码");
        HashMap map = new HashMap(2);
        if (loginName != null) {
            map.put("logonName", loginName);
        }
        if (mobile != null) {
            map.put("mobile", mobile);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("newPassword", PasswordEncryptor.encrypt(newPassword));
            jSONObject.put("token", token);
            jSONObject.put("type", type);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        LRequest.Builder builderUrl = new LRequest.Builder().url(url() + "/api/v1/users/password", map);
        LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(json)");
        requestWithRestful(builderUrl.put(lRequestBodyCreate).build(), callback);
    }

    @Override
    public void setUserAvatar(long userId, String avatarPath, String avatarMd5, ZCallback<String> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(avatarPath, "avatarPath");
        Intrinsics.checkNotNullParameter(avatarMd5, "avatarMd5");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MyLog.i("[Lc]::Http", "设置用户头像");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("avatarMd5", avatarMd5);
            jSONObject.put("avatarPath", avatarPath);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        String str = ZStringUtil.format("/api/v1/users/%s/avatars", Long.valueOf(userId));
        Intrinsics.checkNotNullExpressionValue(str, "format(\"/api/v1/users/%s/avatars\", userId)");
        requestPostFul(str, jSONObject.toString(), callback);
    }

    @Override
    public Flow<LResponse> signProtocols(String bmpUrl) throws JSONException {
        Intrinsics.checkNotNullParameter(bmpUrl, "bmpUrl");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 2);
            jSONObject.put("userId", SessionData.getUserId());
            jSONObject.put("signatureContent", bmpUrl);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/pub/platform/agreement/sign", null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(jsonObject)");
        return requestByFlow(builderUrl$default.post(lRequestBodyCreate).build());
    }

    @Override
    public Flow<LResponse> verifyMobileCode(MobileCodeVerify verify) throws JSONException {
        Intrinsics.checkNotNullParameter(verify, "verify");
        MyLog.i("[Lc]::Http", "验证手机验证码: ");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("codeUsage", verify.getCodeUsage());
            jSONObject.put("mobile", verify.getMobile());
            jSONObject.put("smsCode", verify.getSmsCode());
            jSONObject.put("tenantCode", verify.getTenantCode());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        LRequest.Builder builderUrl$default = LRequest.Builder.url$default(new LRequest.Builder(), url() + "/api/v1/pub/users/messages/mobile/code/verify", null, 2, null);
        LRequestBody lRequestBodyCreate = LRequestBody.create(jSONObject);
        Intrinsics.checkNotNullExpressionValue(lRequestBodyCreate, "create(jsonObject)");
        return requestByFlow(builderUrl$default.post(lRequestBodyCreate).build());
    }

    @Override
    public void verifySecurityQuestions(String accountName, List<String> answerList, boolean isLimit, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(answerList, "answerList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MyLog.i("[Lc]::Http", "验证找回密码问题答案");
        HashMap map = new HashMap(2);
        map.put("logonName", accountName);
        map.put("mac", XhApplication.getInstance().getMacAddress());
        map.put("isLimit", isLimit ? "true" : "false");
        String strBuildGetRequest = HttpUtil.buildGetRequest("/api/v1/users/questions/verify", map);
        Intrinsics.checkNotNullExpressionValue(strBuildGetRequest, "buildGetRequest(\"/api/v1…s/questions/verify\", map)");
        requestPostFul(strBuildGetRequest, JsonUtil.objToJson(answerList), callback);
    }
}
