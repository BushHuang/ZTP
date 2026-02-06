package com.xuehai.launcher.application.data;

import com.xuehai.launcher.common.data.entity.AppInfo;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

public interface IAppLocalDataSource extends IAppUpdateTaskDataSource, IAppConfigDataSource, IAppBlackRosterDataSource, IAppInstalledStatusDataSource, IAppUpdateStatusDataSource {
    void deleteApps(List<AppInfo> list, boolean z);

    AppInfo getAppInfo(String str);

    List<AppInfo> getAppInfoList(Set<String> set);

    List<AppInfo> getAppList();

    long getAppListLatestVersion();

    List<AppInfo> getNeedShowAppList();

    List<AppInfo> getThirdPartyAppList();

    AppInfo getUseAppInfo(String str);

    List<AppInfo> getUseAppList();

    List<AppInfo> getUserNeedInstallAppList();

    @Deprecated
    void parseAppConfig(JSONObject jSONObject);

    List<AppInfo> parseAppList(JSONObject jSONObject);

    void saveAppList(List<AppInfo> list, boolean z);
}
