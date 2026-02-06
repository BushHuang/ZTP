package com.xuehai.launcher.application.data;

import com.xuehai.launcher.common.data.entity.AppInstalledStatus;
import java.util.List;

interface IAppInstalledStatusDataSource {
    AppInstalledStatus getAppInstalledStatus(String str);

    List<AppInstalledStatus> getNeedUploadInstalledStatus();

    void saveAppInstalledStatus(AppInstalledStatus appInstalledStatus);

    void updateAppInstalledStatus(List<AppInstalledStatus> list, int i);
}
