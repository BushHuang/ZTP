package com.xuehai.launcher.common.model;

import com.xuehai.launcher.common.data.entity.AppBlackRoster;
import com.xuehai.launcher.common.data.entity.AppConfig;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.AppInstalledStatus;
import com.xuehai.launcher.common.data.entity.AppUpdateStatus;
import com.xuehai.launcher.common.data.entity.HotfixLocalInfos;
import com.xuehai.launcher.common.data.entity.ModulePermission;
import com.xuehai.launcher.common.util.AppSignatureInfo;
import com.xuehai.launcher.db.room.entities.ThemeApp;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\f\u001a\u00020\u000bH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH&J\u001a\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0014\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e0\u0016H&J\b\u0010\u0017\u001a\u00020\u000bH&J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000eH&J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH&J\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH&J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH&J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eH&J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH&J\u0014\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH&J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH&J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H&J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010%\u001a\u00020&H&J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010%\u001a\u00020&H&J\u0014\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000e0*H&J\"\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000e0*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u000eH&J\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020$0*2\n\b\u0002\u0010/\u001a\u0004\u0018\u000100H&J(\u00101\u001a\u00020$2\u0006\u00102\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u000104H&J\u001c\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e062\u0006\u00107\u001a\u00020\u000bH&J\u0010\u00108\u001a\u00020$2\u0006\u00109\u001a\u00020\u0003H&J\u0010\u0010:\u001a\u00020$2\u0006\u0010;\u001a\u00020\tH&J\u0016\u0010<\u001a\u00020$2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH&J\u0010\u0010>\u001a\u00020$2\u0006\u0010?\u001a\u00020\u0012H&J\u000e\u0010@\u001a\b\u0012\u0004\u0012\u00020$0*H&J \u0010A\u001a\u00020$2\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0006\u00107\u001a\u00020\u000bH&J!\u0010B\u001a\u00020$2\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010\u000eH¦@ø\u0001\u0000¢\u0006\u0002\u0010EJ\u001e\u0010F\u001a\u00020$2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u0006\u0010G\u001a\u00020\u0014H&J\u001e\u0010H\u001a\u00020$2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e2\u0006\u0010G\u001a\u00020\u0014H&J,\u0010I\u001a\u00020$2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00050K2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00050K2\u0006\u00107\u001a\u00020\u000bH&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006M"}, d2 = {"Lcom/xuehai/launcher/common/model/AppModel;", "", "getAppConfig", "Lcom/xuehai/launcher/common/data/entity/AppConfig;", "packageName", "", "getAppInfo", "Lcom/xuehai/launcher/common/data/entity/AppInfo;", "getAppInstalledStatus", "Lcom/xuehai/launcher/common/data/entity/AppInstalledStatus;", "getAppLatelyVersionCode", "", "getAppLatestVersion", "getAppList", "", "getAppModulePermissions", "Lcom/xuehai/launcher/common/data/entity/ModulePermission;", "getAppUpdateStatus", "Lcom/xuehai/launcher/common/data/entity/AppUpdateStatus;", "versionCode", "", "getApps", "Lkotlinx/coroutines/flow/StateFlow;", "getBlackRosterLatestVersion", "getBlackRosterList", "Lcom/xuehai/launcher/common/data/entity/AppBlackRoster;", "getNeedShowAppList", "getNeedUpdateList", "packageNames", "getNeedUploadInstalledStatus", "getNeedUploadUpdateStatus", "getThirdPartyAppList", "getUseAppInfo", "getUseAppList", "getUserNeedInstallAppList", "parseAppConfig", "", "jsonObject", "Lorg/json/JSONObject;", "parseAppList", "parseModulePermissions", "reqAppModulePermission", "Lio/reactivex/Observable;", "reqCheckAppSignAndUninstallAppList", "infoList", "Lcom/xuehai/launcher/common/util/AppSignatureInfo;", "reqPatchInfos", "localInfos", "Lcom/xuehai/launcher/common/data/entity/HotfixLocalInfos;", "reqUpdateInfo", "appId", "callback", "Lcom/zaze/utils/ZCallback;", "requestUserAppList", "Lkotlinx/coroutines/flow/Flow;", "version", "saveAppConfig", "appConfig", "saveAppInstalledStatus", "appInstalledStatus", "saveAppList", "list", "saveAppUpdateStatus", "appUpdateStatus", "unShelveAppList", "updateAppConfigList", "updateAppInfoByThemeApp", "themeApps", "Lcom/xuehai/launcher/db/room/entities/ThemeApp;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAppInstalledStatus", "uploadStatus", "updateAppUpdateStatus", "updateBlackRosterList", "newBlackSet", "", "removeSet", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AppModel {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Observable reqPatchInfos$default(AppModel appModel, HotfixLocalInfos hotfixLocalInfos, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqPatchInfos");
            }
            if ((i & 1) != 0) {
                hotfixLocalInfos = null;
            }
            return appModel.reqPatchInfos(hotfixLocalInfos);
        }
    }

    AppConfig getAppConfig(String packageName);

    AppInfo getAppInfo(String packageName);

    AppInstalledStatus getAppInstalledStatus(String packageName);

    long getAppLatelyVersionCode(String packageName);

    long getAppLatestVersion();

    List<AppInfo> getAppList();

    List<ModulePermission> getAppModulePermissions(String packageName);

    AppUpdateStatus getAppUpdateStatus(String packageName, int versionCode);

    StateFlow<List<AppInfo>> getApps();

    long getBlackRosterLatestVersion();

    List<AppBlackRoster> getBlackRosterList();

    List<AppInfo> getNeedShowAppList();

    List<AppInfo> getNeedUpdateList(List<String> packageNames);

    List<AppInstalledStatus> getNeedUploadInstalledStatus();

    List<AppUpdateStatus> getNeedUploadUpdateStatus();

    List<AppInfo> getThirdPartyAppList();

    AppInfo getUseAppInfo(String packageName);

    List<AppInfo> getUseAppList();

    List<AppInfo> getUserNeedInstallAppList();

    void parseAppConfig(JSONObject jsonObject);

    List<AppInfo> parseAppList(JSONObject jsonObject);

    List<ModulePermission> parseModulePermissions(JSONObject jsonObject);

    Observable<List<ModulePermission>> reqAppModulePermission();

    Observable<List<String>> reqCheckAppSignAndUninstallAppList(List<AppSignatureInfo> infoList);

    Observable<Unit> reqPatchInfos(HotfixLocalInfos localInfos);

    void reqUpdateInfo(String appId, int versionCode, ZCallback<String> callback);

    Flow<List<AppInfo>> requestUserAppList(long version);

    void saveAppConfig(AppConfig appConfig);

    void saveAppInstalledStatus(AppInstalledStatus appInstalledStatus);

    void saveAppList(List<? extends AppInfo> list);

    void saveAppUpdateStatus(AppUpdateStatus appUpdateStatus);

    Observable<Unit> unShelveAppList();

    void updateAppConfigList(List<? extends AppConfig> list, long version);

    Object updateAppInfoByThemeApp(List<ThemeApp> list, Continuation<? super Unit> continuation);

    void updateAppInstalledStatus(List<? extends AppInstalledStatus> list, int uploadStatus);

    void updateAppUpdateStatus(List<? extends AppUpdateStatus> list, int uploadStatus);

    void updateBlackRosterList(Set<String> newBlackSet, Set<String> removeSet, long version);
}
