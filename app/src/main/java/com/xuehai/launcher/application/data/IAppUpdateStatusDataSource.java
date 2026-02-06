package com.xuehai.launcher.application.data;

import com.xuehai.launcher.common.data.entity.AppUpdateStatus;
import java.util.List;

interface IAppUpdateStatusDataSource {
    AppUpdateStatus getAppUpdateStatus(String str, int i);

    List<AppUpdateStatus> getNeedUploadUpdateStatus();

    void saveAppUpdateStatus(AppUpdateStatus appUpdateStatus);

    void updateAppUpdateStatus(List<AppUpdateStatus> list, int i);
}
