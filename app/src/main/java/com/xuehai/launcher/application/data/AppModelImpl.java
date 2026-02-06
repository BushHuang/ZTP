package com.xuehai.launcher.application.data;

import com.xuehai.launcher.common.data.entity.AppBlackRoster;
import com.xuehai.launcher.common.data.entity.AppConfig;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.AppInstalledStatus;
import com.xuehai.launcher.common.data.entity.AppUpdateStatus;
import com.xuehai.launcher.common.data.entity.HotfixLocalInfos;
import com.xuehai.launcher.common.data.entity.ModulePermission;
import com.xuehai.launcher.common.model.AppModel;
import com.xuehai.launcher.common.util.AppSignatureInfo;
import com.xuehai.launcher.db.room.entities.ThemeApp;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0014\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0016J\u001a\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0014\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00110\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u000eH\u0016J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0011H\u0016J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0016J\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0016J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0016J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011H\u0016J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0016J\u0014\u0010#\u001a\u0004\u0018\u00010\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0016J\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0016J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0016J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010(\u001a\u00020)H\u0016J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010(\u001a\u00020)H\u0016J\u0014\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00110-H\u0016J\"\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00110-2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u0011H\u0016J\u0018\u00101\u001a\b\u0012\u0004\u0012\u00020'0-2\b\u00102\u001a\u0004\u0018\u000103H\u0016J(\u00104\u001a\u00020'2\u0006\u00105\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00172\u000e\u00106\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u000107H\u0016J\u001c\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0011092\u0006\u0010:\u001a\u00020\u000eH\u0016J\u0010\u0010;\u001a\u00020'2\u0006\u0010<\u001a\u00020\u0006H\u0016J\u0010\u0010=\u001a\u00020'2\u0006\u0010>\u001a\u00020\fH\u0016J\u0016\u0010?\u001a\u00020'2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0016J\u0010\u0010A\u001a\u00020'2\u0006\u0010B\u001a\u00020\u0015H\u0016J\u000e\u0010C\u001a\b\u0012\u0004\u0012\u00020'0-H\u0016J \u0010D\u001a\u00020'2\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00112\u0006\u0010:\u001a\u00020\u000eH\u0016J!\u0010E\u001a\u00020'2\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020G\u0018\u00010\u0011H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010HJ\u001e\u0010I\u001a\u00020'2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010J\u001a\u00020\u0017H\u0016J\u001e\u0010K\u001a\u00020'2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00150\u00112\u0006\u0010J\u001a\u00020\u0017H\u0016J,\u0010L\u001a\u00020'2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\b0N2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\b0N2\u0006\u0010:\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006P"}, d2 = {"Lcom/xuehai/launcher/application/data/AppModelImpl;", "Lcom/xuehai/launcher/common/model/AppModel;", "()V", "appRepository", "Lcom/xuehai/launcher/application/data/AppRepository;", "getAppConfig", "Lcom/xuehai/launcher/common/data/entity/AppConfig;", "packageName", "", "getAppInfo", "Lcom/xuehai/launcher/common/data/entity/AppInfo;", "getAppInstalledStatus", "Lcom/xuehai/launcher/common/data/entity/AppInstalledStatus;", "getAppLatelyVersionCode", "", "getAppLatestVersion", "getAppList", "", "getAppModulePermissions", "Lcom/xuehai/launcher/common/data/entity/ModulePermission;", "getAppUpdateStatus", "Lcom/xuehai/launcher/common/data/entity/AppUpdateStatus;", "versionCode", "", "getApps", "Lkotlinx/coroutines/flow/StateFlow;", "getBlackRosterLatestVersion", "getBlackRosterList", "Lcom/xuehai/launcher/common/data/entity/AppBlackRoster;", "getNeedShowAppList", "getNeedUpdateList", "packageNames", "getNeedUploadInstalledStatus", "getNeedUploadUpdateStatus", "getThirdPartyAppList", "getUseAppInfo", "getUseAppList", "getUserNeedInstallAppList", "parseAppConfig", "", "jsonObject", "Lorg/json/JSONObject;", "parseAppList", "parseModulePermissions", "reqAppModulePermission", "Lio/reactivex/Observable;", "reqCheckAppSignAndUninstallAppList", "infoList", "Lcom/xuehai/launcher/common/util/AppSignatureInfo;", "reqPatchInfos", "localInfos", "Lcom/xuehai/launcher/common/data/entity/HotfixLocalInfos;", "reqUpdateInfo", "appId", "callback", "Lcom/zaze/utils/ZCallback;", "requestUserAppList", "Lkotlinx/coroutines/flow/Flow;", "version", "saveAppConfig", "appConfig", "saveAppInstalledStatus", "appInstalledStatus", "saveAppList", "list", "saveAppUpdateStatus", "appUpdateStatus", "unShelveAppList", "updateAppConfigList", "updateAppInfoByThemeApp", "themeApps", "Lcom/xuehai/launcher/db/room/entities/ThemeApp;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAppInstalledStatus", "uploadStatus", "updateAppUpdateStatus", "updateBlackRosterList", "newBlackSet", "", "removeSet", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppModelImpl implements AppModel {
    private final AppRepository appRepository = new AppRepository();

    @Override
    public AppConfig getAppConfig(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.appRepository.getAppConfig(packageName);
    }

    @Override
    public AppInfo getAppInfo(String packageName) {
        return this.appRepository.getAppInfo(packageName);
    }

    @Override
    public AppInstalledStatus getAppInstalledStatus(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.appRepository.getAppInstalledStatus(packageName);
    }

    @Override
    public long getAppLatelyVersionCode(String packageName) {
        return this.appRepository.getAppLatelyVersionCode(packageName);
    }

    @Override
    public long getAppLatestVersion() {
        return this.appRepository.getAppLatestVersion();
    }

    @Override
    public List<AppInfo> getAppList() {
        return this.appRepository.getAppList();
    }

    @Override
    public List<ModulePermission> getAppModulePermissions(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.appRepository.getAppModulePermissions(packageName);
    }

    @Override
    public AppUpdateStatus getAppUpdateStatus(String packageName, int versionCode) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.appRepository.getAppUpdateStatus(packageName, versionCode);
    }

    @Override
    public StateFlow<List<AppInfo>> getApps() {
        return this.appRepository.getApps();
    }

    @Override
    public long getBlackRosterLatestVersion() {
        return this.appRepository.getBlackRosterLatestVersion();
    }

    @Override
    public List<AppBlackRoster> getBlackRosterList() {
        return this.appRepository.getBlackRosterList();
    }

    @Override
    public List<AppInfo> getNeedShowAppList() {
        return this.appRepository.getNeedShowAppList();
    }

    @Override
    public List<AppInfo> getNeedUpdateList(List<String> packageNames) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        return this.appRepository.getNeedUpdateList(packageNames);
    }

    @Override
    public List<AppInstalledStatus> getNeedUploadInstalledStatus() {
        return this.appRepository.getNeedUploadInstalledStatus();
    }

    @Override
    public List<AppUpdateStatus> getNeedUploadUpdateStatus() {
        return this.appRepository.getNeedUploadUpdateStatus();
    }

    @Override
    public List<AppInfo> getThirdPartyAppList() {
        return this.appRepository.getThirdPartyAppList();
    }

    @Override
    public AppInfo getUseAppInfo(String packageName) {
        return this.appRepository.getUseAppInfo(packageName);
    }

    @Override
    public List<AppInfo> getUseAppList() {
        return this.appRepository.getUseAppList();
    }

    @Override
    public List<AppInfo> getUserNeedInstallAppList() {
        return this.appRepository.getUserNeedInstallAppList();
    }

    @Override
    public void parseAppConfig(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.appRepository.parseAppConfig(jsonObject);
    }

    @Override
    public List<AppInfo> parseAppList(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return this.appRepository.parseAppList(jsonObject);
    }

    @Override
    public List<ModulePermission> parseModulePermissions(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return this.appRepository.parseModulePermissions(jsonObject);
    }

    @Override
    public Observable<List<ModulePermission>> reqAppModulePermission() {
        return this.appRepository.reqAppModulePermission();
    }

    @Override
    public Observable<List<String>> reqCheckAppSignAndUninstallAppList(List<AppSignatureInfo> infoList) {
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        return this.appRepository.reqCheckAppSignAndUninstallAppList(infoList);
    }

    @Override
    public Observable<Unit> reqPatchInfos(HotfixLocalInfos localInfos) {
        return this.appRepository.reqPatchInfos(localInfos);
    }

    @Override
    public void reqUpdateInfo(String appId, int versionCode, ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.appRepository.reqUpdateInfo(appId, versionCode, callback);
    }

    @Override
    public Flow<List<AppInfo>> requestUserAppList(long version) {
        return this.appRepository.requestUserAppList(version);
    }

    @Override
    public void saveAppConfig(AppConfig appConfig) {
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        this.appRepository.saveAppConfig(appConfig);
    }

    @Override
    public void saveAppInstalledStatus(AppInstalledStatus appInstalledStatus) {
        Intrinsics.checkNotNullParameter(appInstalledStatus, "appInstalledStatus");
        this.appRepository.saveAppInstalledStatus(appInstalledStatus);
    }

    @Override
    public void saveAppList(List<? extends AppInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        AppRepository.saveAppList$default(this.appRepository, list, false, 2, null);
    }

    @Override
    public void saveAppUpdateStatus(AppUpdateStatus appUpdateStatus) {
        Intrinsics.checkNotNullParameter(appUpdateStatus, "appUpdateStatus");
        this.appRepository.saveAppUpdateStatus(appUpdateStatus);
    }

    @Override
    public Observable<Unit> unShelveAppList() {
        return this.appRepository.unShelveAppList();
    }

    @Override
    public void updateAppConfigList(List<? extends AppConfig> list, long version) {
        this.appRepository.updateAppConfigList(list, version);
    }

    @Override
    public Object updateAppInfoByThemeApp(List<ThemeApp> list, Continuation<? super Unit> continuation) {
        Object objUpdateAppInfoByThemeApp = this.appRepository.updateAppInfoByThemeApp(list, continuation);
        return objUpdateAppInfoByThemeApp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateAppInfoByThemeApp : Unit.INSTANCE;
    }

    @Override
    public void updateAppInstalledStatus(List<? extends AppInstalledStatus> list, int uploadStatus) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.appRepository.updateAppInstalledStatus(list, uploadStatus);
    }

    @Override
    public void updateAppUpdateStatus(List<? extends AppUpdateStatus> list, int uploadStatus) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.appRepository.updateAppUpdateStatus(list, uploadStatus);
    }

    @Override
    public void updateBlackRosterList(Set<String> newBlackSet, Set<String> removeSet, long version) {
        Intrinsics.checkNotNullParameter(newBlackSet, "newBlackSet");
        Intrinsics.checkNotNullParameter(removeSet, "removeSet");
        this.appRepository.updateBlackRosterList(newBlackSet, removeSet, version);
    }
}
