package com.xuehai.launcher.application.data;

import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import java.util.List;

interface IAppUpdateTaskDataSource {
    AppUpdateTask getAppUpdateTask(String str);

    AppUpdateTask getAppUpdateTaskByType(String str, int i);

    List<AppUpdateTask> getInstallPauseAppUpdateTask();

    List<AppUpdateTask> getUnFinishAppUpdateTask();

    void saveAppUpdateTask(AppUpdateTask appUpdateTask);

    void saveAppUpdateTasks(List<AppUpdateTask> list);
}
