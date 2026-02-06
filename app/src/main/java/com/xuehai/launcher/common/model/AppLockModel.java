package com.xuehai.launcher.common.model;

import com.zaze.utils.ZCallback;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\tH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH&J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\tH&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\tH&J\b\u0010\u0014\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0017\u001a\u00020\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0005H&J&\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u001d2\u0006\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\tH&¨\u0006\u001f"}, d2 = {"Lcom/xuehai/launcher/common/model/AppLockModel;", "", "addAlwaysVerifyAppLockList", "", "packageName", "", "addAppLockList", "clearAppLockPassword", "getAppLockedAlwaysStatus", "", "getVerifyContinuousFailNum", "", "isHadAppLock", "readAlwaysAppLockList", "", "readAppLockList", "refreshAppLockAlwaysStatus", "isNeedUnlock", "refreshAppsLockAlwaysStatus", "refreshGlobalAppLockStatus", "refreshUserApplockInfo", "removeAlwaysVerifyAppLockList", "removeAppLockList", "reqCanUseAppLockList", "callback", "Lcom/zaze/utils/ZCallback;", "settingAppLockPassword", "password", "verifyAppLockPassword", "Lkotlin/Pair;", "isRecordError", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AppLockModel {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Pair verifyAppLockPassword$default(AppLockModel appLockModel, String str, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: verifyAppLockPassword");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            return appLockModel.verifyAppLockPassword(str, z);
        }
    }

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

    void reqCanUseAppLockList(ZCallback<String> callback);

    void settingAppLockPassword(String password);

    Pair<Boolean, Integer> verifyAppLockPassword(String password, boolean isRecordError);
}
