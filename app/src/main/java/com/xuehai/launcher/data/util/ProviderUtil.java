package com.xuehai.launcher.data.util;

import android.content.Context;
import android.content.Intent;
import com.google.gson.Gson;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.constants.anno.UpdateLevel;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.model.AccountModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.MessageCache;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.platform.PlatformManager;
import com.xuehai.platform.file.FileManager;
import com.xuehai.provider.core.CPVDProcess;
import com.xuehai.provider.core.db.CPVDApp;
import com.xuehai.provider.core.db.CPVDAppData;
import com.xuehai.provider.core.db.CPVDCacheData;
import com.xuehai.provider.core.db.CPVDControlAppManager;
import com.xuehai.provider.core.db.CPVDOrganizationData;
import com.xuehai.provider.core.db.CPVDRemoteConfig;
import com.xuehai.provider.core.db.CPVDUserData;
import com.xuehai.provider.core.dto.CPVDCache;
import com.xuehai.provider.core.dto.CPVDControlApp;
import com.xuehai.provider.core.dto.CPVDOrganization;
import com.xuehai.provider.core.dto.CPVDUser;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\b\u0010\u0007\u001a\u00020\u0006H\u0007J\u0014\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007J\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0007J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\b\u0010\u0016\u001a\u00020\u0006H\u0007J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0007J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0007J\b\u0010\u0019\u001a\u00020\u0006H\u0007J\u0018\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0007J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0015H\u0007J\u0010\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0014\u0010 \u001a\u00020\u00062\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u000e\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0013J\u0010\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020&H\u0007J\u0010\u0010'\u001a\u00020\u00062\u0006\u0010%\u001a\u00020&H\u0003R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/xuehai/launcher/data/util/ProviderUtil;", "", "()V", "TAG", "", "clearOrganization", "", "exit", "getAppInfo", "Lcom/xuehai/provider/core/db/CPVDApp;", "packageName", "getControlApp", "", "Lcom/xuehai/provider/core/dto/CPVDControlApp;", "getMessageUnReadCount", "", "context", "Landroid/content/Context;", "getOrganization", "Lcom/xuehai/provider/core/dto/CPVDOrganization;", "loadUser", "Lcom/xuehai/provider/core/dto/CPVDUser;", "markLoginOut", "notifyAppDataCleared", "onClearData", "reSetSessionSuccess", "readAllMessage", "saveUser", "user", "updateApp", "appInfo", "Lcom/xuehai/launcher/common/data/entity/AppInfo;", "updateControlApp", "controlAppList", "updateOrganization", "organization", "updateRemoteConfig", "configJson", "Lorg/json/JSONObject;", "updateRemoteMinStorageSpace", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ProviderUtil {
    public static final ProviderUtil INSTANCE = new ProviderUtil();
    private static final String TAG = "ProviderUtil";

    private ProviderUtil() {
    }

    @JvmStatic
    public static final void exit() {
        markLoginOut();
        PlatformManager.exit(BaseApplication.INSTANCE.getInstance());
        BaseApplication.INSTANCE.getInstance().sendBroadcast(new Intent("com.xuehai.third.exit"));
    }

    @JvmStatic
    public static final CPVDApp getAppInfo(String packageName) {
        String str = packageName;
        if (str == null || str.length() == 0) {
            return null;
        }
        return CPVDAppData.getAppInfo(BaseApplication.INSTANCE.getInstance(), SessionData.getUserId(), packageName);
    }

    @JvmStatic
    public static final int getMessageUnReadCount(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return MessageCache.INSTANCE.getMessage(context, packageName).getUnReadCount();
    }

    @JvmStatic
    public static final CPVDUser loadUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CPVDUserData.getUser(context);
    }

    @JvmStatic
    public static final void markLoginOut() {
        SessionData.INSTANCE.markAutoLogin(false);
        AccountModel accountModel = ModelFactory.getAccountModel();
        Account latelyAccount = accountModel.getLatelyAccount();
        if (latelyAccount != null) {
            String accessToken = latelyAccount.getAccessToken();
            if (!(accessToken == null || accessToken.length() == 0)) {
                latelyAccount.setAccessToken("");
                accountModel.saveLatelyAccount(latelyAccount);
            }
        }
        CPVDUser cPVDUserLoadUser = loadUser(BaseApplication.INSTANCE.getInstance());
        if (cPVDUserLoadUser != null && cPVDUserLoadUser.getLoginStatus() != 2) {
            cPVDUserLoadUser.setLoginStatus(2);
            saveUser(cPVDUserLoadUser);
        }
        SessionData.INSTANCE.clearCache();
    }

    @JvmStatic
    public static final void notifyAppDataCleared(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (ApplicationUtil.isAppInstalled(packageName)) {
            PlatformManager.clearAppData(BaseApplication.INSTANCE.getInstance(), packageName);
        }
    }

    @JvmStatic
    public static final void onClearData(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        BaseApplication companion = BaseApplication.INSTANCE.getInstance();
        Intent intent = new Intent("com.xuehai.cpvd.application_exit");
        intent.setPackage(packageName);
        companion.sendBroadcast(intent);
    }

    @JvmStatic
    public static final void reSetSessionSuccess() {
        CPVDProcess.reSetSessionSuccess(BaseApplication.INSTANCE.getInstance());
    }

    @JvmStatic
    public static final void readAllMessage(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        MessageCache.readAllMessage(context, packageName);
    }

    @JvmStatic
    public static final void saveUser(CPVDUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        CPVDUserData.saveUser(BaseApplication.INSTANCE.getInstance(), user);
        CPVDUser cPVDUserLoadUser = loadUser(BaseApplication.INSTANCE.getInstance());
        if (cPVDUserLoadUser == null || cPVDUserLoadUser.getSchoolId() != user.getSchoolId()) {
            CPVDCacheData.deleteCache(BaseApplication.INSTANCE.getInstance(), "config_key");
        }
    }

    @JvmStatic
    public static final void updateApp(AppInfo appInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        CPVDApp appInfo2 = getAppInfo(appInfo.getPackageName());
        if (appInfo2 == null) {
            appInfo2 = new CPVDApp();
        }
        appInfo2.setAppName(appInfo.getShowAppName());
        appInfo2.setPkgName(appInfo.getPackageName());
        appInfo2.setVersionCode(appInfo.getVersionCode());
        appInfo2.setVersionName(appInfo.getVersionName());
        appInfo2.setForced(UpdateLevel.FORCE.ordinal() == appInfo.getUpdateLevel());
        CPVDAppData.updateAppInfo(BaseApplication.INSTANCE.getInstance(), SessionData.getUserId(), appInfo2);
    }

    @JvmStatic
    public static final void updateRemoteConfig(JSONObject configJson) {
        Intrinsics.checkNotNullParameter(configJson, "configJson");
        MyLog.d("[Lc]::Http", "解析成功，存储到CPVD" + configJson);
        CPVDRemoteConfig.INSTANCE.saveConfig(configJson.toString());
        updateRemoteMinStorageSpace(configJson);
    }

    @JvmStatic
    private static final void updateRemoteMinStorageSpace(JSONObject configJson) {
        if (configJson.has("launcher_storage_space")) {
            try {
                CPVDCacheData.saveCache(BaseApplication.INSTANCE.getInstance(), new CPVDCache(FileManager.getMinStorageSpaceKey(), String.valueOf(Math.min(new JSONObject(configJson.getString("launcher_storage_space")).optLong("minStorageSpace", 1073741824L), 8388608000L))));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void clearOrganization() {
        CPVDOrganizationData.update(BaseApplication.INSTANCE.getInstance(), null);
    }

    public final List<CPVDControlApp> getControlApp() {
        return CPVDControlAppManager.get(BaseApplication.INSTANCE.getInstance());
    }

    public final CPVDOrganization getOrganization() {
        return CPVDOrganizationData.get(BaseApplication.INSTANCE.getInstance());
    }

    public final void updateControlApp(List<? extends CPVDControlApp> controlAppList) {
        Intrinsics.checkNotNullParameter(controlAppList, "controlAppList");
        String json = new Gson().toJson(controlAppList);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(controlAppList)");
        MyLog.e("ProviderUtil", json);
        CPVDControlAppManager.update(BaseApplication.INSTANCE.getInstance(), controlAppList);
    }

    public final void updateOrganization(CPVDOrganization organization) {
        Intrinsics.checkNotNullParameter(organization, "organization");
        CPVDOrganizationData.update(BaseApplication.INSTANCE.getInstance(), organization);
    }
}
