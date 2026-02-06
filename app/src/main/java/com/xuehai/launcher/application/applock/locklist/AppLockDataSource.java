package com.xuehai.launcher.application.applock.locklist;

import com.zaze.utils.ZCallback;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/application/applock/locklist/AppLockDataSource;", "", "Local", "Remote", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AppLockDataSource {

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\tH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH&J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\tH&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\tH&J\b\u0010\u0014\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0005H&J$\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u001a2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\tH&¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/application/applock/locklist/AppLockDataSource$Local;", "", "addAlwaysVerifyAppLockList", "", "packageName", "", "addAppLockList", "clearAppLockPassword", "getAppLockedAlwaysStatus", "", "getVerifyContinuousFailNum", "", "isHadAppLock", "readAlwaysAppLockList", "", "readAppLockList", "refreshAppLockAlwaysStatus", "isNeedUnlock", "refreshAppsLockAlwaysStatus", "refreshGlobalAppLockStatus", "refreshUserApplockInfo", "removeAlwaysVerifyAppLockList", "removeAppLockList", "settingAppLockPassword", "password", "verifyAppLockPassword", "Lkotlin/Pair;", "isRecordError", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
        void addAlwaysVerifyAppLockList(String packageName);

        void addAppLockList(String packageName);

        void clearAppLockPassword();

        boolean getAppLockedAlwaysStatus(String packageName);

        int getVerifyContinuousFailNum();

        boolean isHadAppLock();

        Set<String> readAlwaysAppLockList();

        Set<String> readAppLockList();

        void refreshAppLockAlwaysStatus(boolean isNeedUnlock, String packageName);

        void refreshAppsLockAlwaysStatus(boolean isNeedUnlock);

        void refreshGlobalAppLockStatus(boolean isNeedUnlock);

        void refreshUserApplockInfo();

        void removeAlwaysVerifyAppLockList(String packageName);

        void removeAppLockList(String packageName);

        void settingAppLockPassword(String password);

        Pair<Boolean, Integer> verifyAppLockPassword(String password, boolean isRecordError);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/application/applock/locklist/AppLockDataSource$Remote;", "", "reqCanUseAppLockList", "", "callback", "Lcom/zaze/utils/ZCallback;", "", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Remote {
        void reqCanUseAppLockList(ZCallback<String> callback);
    }
}
