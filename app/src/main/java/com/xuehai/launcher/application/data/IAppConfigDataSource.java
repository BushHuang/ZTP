package com.xuehai.launcher.application.data;

import com.xuehai.launcher.common.data.entity.AppConfig;
import com.xuehai.launcher.common.data.entity.ModulePermission;
import java.util.List;

interface IAppConfigDataSource {
    AppConfig getAppConfig(String str);

    List<AppConfig> getAppConfigList();

    List<ModulePermission> getAppModulePermissions(String str);

    void saveAppConfig(AppConfig appConfig);

    void updateAppConfigList(List<AppConfig> list);

    void updateModulePermissions(List<ModulePermission> list, long j);
}
