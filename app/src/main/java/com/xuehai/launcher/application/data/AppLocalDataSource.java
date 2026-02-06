package com.xuehai.launcher.application.data;

import android.text.TextUtils;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xuehai.greendao.AppBlackRosterDao;
import com.xuehai.greendao.AppConfigDao;
import com.xuehai.greendao.AppInfoDao;
import com.xuehai.greendao.AppInstalledStatusDao;
import com.xuehai.greendao.AppUpdateStatusDao;
import com.xuehai.greendao.AppUpdateTaskDao;
import com.xuehai.greendao.ModulePermissionDao;
import com.xuehai.launcher.common.data.entity.AppBlackRoster;
import com.xuehai.launcher.common.data.entity.AppConfig;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.AppInstalledStatus;
import com.xuehai.launcher.common.data.entity.AppUpdateStatus;
import com.xuehai.launcher.common.data.entity.AppUpdateTask;
import com.xuehai.launcher.common.data.entity.ModulePermission;
import com.xuehai.launcher.data.db.BaseLocalDataSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.greenrobot.greendao.query.QueryBuilder;
import org.greenrobot.greendao.query.WhereCondition;
import org.json.JSONObject;

public class AppLocalDataSource extends BaseLocalDataSource implements IAppLocalDataSource {
    private AppBlackRosterDao appBlackRosterDao() {
        return getDaoSession().getAppBlackRosterDao();
    }

    private AppConfigDao appConfigDao() {
        return getDaoSession().getAppConfigDao();
    }

    private AppInfoDao appInfoDao() {
        return getDaoSession().getAppInfoDao();
    }

    private AppInstalledStatusDao appInstalledStatusDao() {
        return getDaoSession().getAppInstalledStatusDao();
    }

    private AppUpdateStatusDao appUpdateStatusDao() {
        return getDaoSession().getAppUpdateStatusDao();
    }

    private AppUpdateTaskDao appUpdateTaskDao() {
        return getDaoSession().getAppUpdateTaskDao();
    }

    private ModulePermissionDao modulePermissionDao() {
        return getDaoSession().getModulePermissionDao();
    }

    private QueryBuilder<AppInfo> queryNeedShowAppList() {
        return appInfoDao().queryBuilder().where(AppInfoDao.Properties.Type.notEq(1), AppInfoDao.Properties.Show.eq(true));
    }

    @Override
    public void deleteApps(List<AppInfo> list, boolean z) {
        if (z) {
            appInfoDao().deleteInTx(list);
            return;
        }
        Iterator<AppInfo> it = list.iterator();
        while (it.hasNext()) {
            appInfoDao().delete(it.next());
        }
    }

    @Override
    public void deleteBlackRosters(List<AppBlackRoster> list) {
        appBlackRosterDao().deleteInTx(list);
    }

    @Override
    public AppConfig getAppConfig(String str) {
        return appConfigDao().queryBuilder().where(AppConfigDao.Properties.PackageName.eq(XHStringUtil.null2Length0(str)), new WhereCondition[0]).unique();
    }

    @Override
    public List<AppConfig> getAppConfigList() {
        return appConfigDao().loadAll();
    }

    @Override
    public AppInfo getAppInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<AppInfo> list = appInfoDao().queryBuilder().where(AppInfoDao.Properties.PackageName.eq(str), new WhereCondition[0]).orderDesc(AppInfoDao.Properties.UpdatedAt).limit(1).list();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override
    public List<AppInfo> getAppInfoList(Set<String> set) {
        if (set == null || set.isEmpty()) {
            return new ArrayList();
        }
        List<AppInfo> list = appInfoDao().queryBuilder().where(AppInfoDao.Properties.PackageName.in(set), new WhereCondition[0]).orderDesc(AppInfoDao.Properties.UpdatedAt).list();
        return list == null ? new ArrayList() : list;
    }

    @Override
    public AppInstalledStatus getAppInstalledStatus(String str) {
        List<AppInstalledStatus> list = appInstalledStatusDao().queryBuilder().where(AppInstalledStatusDao.Properties.PackageName.eq(XHStringUtil.null2Length0(str)), new WhereCondition[0]).list();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override
    public List<AppInfo> getAppList() {
        return appInfoDao().loadAll();
    }

    @Override
    public long getAppListLatestVersion() {
        List<AppInfo> list = appInfoDao().queryBuilder().orderDesc(AppInfoDao.Properties.UpdatedAt).limit(1).list();
        if (list.isEmpty()) {
            return 0L;
        }
        return list.get(0).getUpdatedAt();
    }

    @Override
    public List<ModulePermission> getAppModulePermissions(String str) {
        return modulePermissionDao().queryBuilder().where(ModulePermissionDao.Properties.PackageName.eq(str), new WhereCondition[0]).list();
    }

    @Override
    public AppUpdateStatus getAppUpdateStatus(String str, int i) {
        List<AppUpdateStatus> list = appUpdateStatusDao().queryBuilder().where(AppUpdateStatusDao.Properties.PackageName.eq(str), AppUpdateStatusDao.Properties.VersionCode.eq(Integer.valueOf(i))).list();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override
    public AppUpdateTask getAppUpdateTask(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return appUpdateTaskDao().queryBuilder().where(AppUpdateTaskDao.Properties.PackageName.eq(str), new WhereCondition[0]).unique();
    }

    @Override
    public AppUpdateTask getAppUpdateTaskByType(String str, int i) {
        List<AppUpdateTask> list = appUpdateTaskDao().queryBuilder().where(AppUpdateTaskDao.Properties.PackageName.eq(XHStringUtil.null2Length0(str)), AppUpdateTaskDao.Properties.Type.eq(Integer.valueOf(i))).limit(1).list();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override
    public long getBlackRosterLatestVersion() {
        return 0L;
    }

    @Override
    public List<AppBlackRoster> getBlackRosterList() {
        return appBlackRosterDao().loadAll();
    }

    @Override
    public List<AppBlackRoster> getBlackRosterList(Set<String> set) {
        return appBlackRosterDao().queryBuilder().where(AppBlackRosterDao.Properties.PackageName.in(set), new WhereCondition[0]).list();
    }

    @Override
    public List<AppUpdateTask> getInstallPauseAppUpdateTask() {
        return appUpdateTaskDao().queryBuilder().where(AppUpdateTaskDao.Properties.Status.eq(25), new WhereCondition[0]).list();
    }

    @Override
    public List<AppInfo> getNeedShowAppList() {
        return queryNeedShowAppList().list();
    }

    @Override
    public List<AppInstalledStatus> getNeedUploadInstalledStatus() {
        return appInstalledStatusDao().queryBuilder().where(AppInstalledStatusDao.Properties.UploadStatus.notEq(3), AppInstalledStatusDao.Properties.Type.gt(0), AppInstalledStatusDao.Properties.PackageName.isNotNull()).list();
    }

    @Override
    public List<AppUpdateStatus> getNeedUploadUpdateStatus() {
        return appUpdateStatusDao().queryBuilder().where(AppUpdateStatusDao.Properties.UploadStatus.eq(1), AppUpdateStatusDao.Properties.TaskId.isNotNull()).list();
    }

    @Override
    public List<AppInfo> getThirdPartyAppList() {
        return appInfoDao().queryBuilder().where(AppInfoDao.Properties.Type.notEq(1), AppInfoDao.Properties.ProgramType.eq(2)).list();
    }

    @Override
    public List<AppUpdateTask> getUnFinishAppUpdateTask() {
        return appUpdateTaskDao().queryBuilder().where(AppUpdateTaskDao.Properties.Status.notEq(101), new WhereCondition[0]).list();
    }

    @Override
    public AppInfo getUseAppInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<AppInfo> list = appInfoDao().queryBuilder().where(AppInfoDao.Properties.PackageName.eq(str), AppInfoDao.Properties.Type.notEq(1)).orderDesc(AppInfoDao.Properties.UpdatedAt).limit(1).list();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override
    public List<AppInfo> getUseAppList() {
        return appInfoDao().queryBuilder().where(AppInfoDao.Properties.Type.notIn(1), new WhereCondition[0]).list();
    }

    @Override
    public List<AppInfo> getUserNeedInstallAppList() {
        return appInfoDao().queryBuilder().where(AppInfoDao.Properties.Type.eq(0), new WhereCondition[0]).orderDesc(AppInfoDao.Properties.Order).list();
    }

    @Override
    public void parseAppConfig(JSONObject jSONObject) {
    }

    @Override
    public List<AppInfo> parseAppList(JSONObject jSONObject) {
        return null;
    }

    public void runAppInfoOpsInTx(Runnable runnable) {
        appInfoDao().getSession().runInTx(runnable);
    }

    @Override
    public void saveAppConfig(AppConfig appConfig) {
        if (appConfig != null) {
            appConfigDao().insertOrReplace(appConfig);
        }
    }

    @Override
    public void saveAppInstalledStatus(AppInstalledStatus appInstalledStatus) {
        if (appInstalledStatus != null) {
            appInstalledStatusDao().insertOrReplace(appInstalledStatus);
        }
    }

    @Override
    public void saveAppList(List<AppInfo> list, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (z) {
            appInfoDao().insertOrReplaceInTx(list);
            return;
        }
        Iterator<AppInfo> it = list.iterator();
        while (it.hasNext()) {
            appInfoDao().insertOrReplace(it.next());
        }
    }

    @Override
    public void saveAppUpdateStatus(AppUpdateStatus appUpdateStatus) {
        if (appUpdateStatus == null || XHStringUtil.isEmpty(appUpdateStatus.getTaskId())) {
            return;
        }
        appUpdateStatusDao().insertOrReplace(appUpdateStatus);
    }

    @Override
    public void saveAppUpdateTask(AppUpdateTask appUpdateTask) {
        if (appUpdateTask != null) {
            appUpdateTaskDao().insertOrReplace(appUpdateTask);
        }
    }

    @Override
    public void saveAppUpdateTasks(List<AppUpdateTask> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        appUpdateTaskDao().insertOrReplaceInTx(list);
    }

    @Override
    public void saveBlackRosterList(List<AppBlackRoster> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        appBlackRosterDao().insertOrReplaceInTx(list);
    }

    @Override
    public void updateAppConfigList(List<AppConfig> list) {
        appConfigDao().insertOrReplaceInTx(list);
    }

    @Override
    public void updateAppInstalledStatus(List<AppInstalledStatus> list, int i) {
        if (list == null || list.isEmpty()) {
            return;
        }
        appInstalledStatusDao().insertOrReplaceInTx(list);
    }

    @Override
    public void updateAppUpdateStatus(List<AppUpdateStatus> list, int i) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<AppUpdateStatus> it = list.iterator();
        while (it.hasNext()) {
            it.next().setUploadStatus(i);
        }
        appUpdateStatusDao().insertOrReplaceInTx(list);
    }

    @Override
    public void updateModulePermissions(List<ModulePermission> list, long j) {
        modulePermissionDao().deleteAll();
        if (list == null || list.isEmpty()) {
            return;
        }
        modulePermissionDao().insertOrReplaceInTx(list);
    }
}
