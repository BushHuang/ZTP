package com.xuehai.launcher.application.applock.locklist;

import com.xuehai.launcher.common.model.AppLockModel;
import com.zaze.utils.ZCallback;
import java.io.IOException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0016J\u0018\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000eH\u0016J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0019\u001a\u00020\bH\u0016J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0016\u0010\u001c\u001a\u00020\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\nH\u0016J$\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100\"2\u0006\u0010 \u001a\u00020\n2\u0006\u0010#\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/xuehai/launcher/application/applock/locklist/AppLockModelImpl;", "Lcom/xuehai/launcher/common/model/AppLockModel;", "()V", "appLockLocalDataSource", "Lcom/xuehai/launcher/application/applock/locklist/AppLockLocalDataSource;", "appLockRemoteDataSource", "Lcom/xuehai/launcher/application/applock/locklist/AppLockRemoteDataSource;", "addAlwaysVerifyAppLockList", "", "packageName", "", "addAppLockList", "clearAppLockPassword", "getAppLockedAlwaysStatus", "", "getVerifyContinuousFailNum", "", "isHadAppLock", "readAlwaysAppLockList", "", "readAppLockList", "refreshAppLockAlwaysStatus", "isNeedUnlock", "refreshAppsLockAlwaysStatus", "refreshGlobalAppLockStatus", "refreshUserApplockInfo", "removeAlwaysVerifyAppLockList", "removeAppLockList", "reqCanUseAppLockList", "callback", "Lcom/zaze/utils/ZCallback;", "settingAppLockPassword", "password", "verifyAppLockPassword", "Lkotlin/Pair;", "isRecordError", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppLockModelImpl implements AppLockModel {
    private final AppLockRemoteDataSource appLockRemoteDataSource = new AppLockRemoteDataSource();
    private final AppLockLocalDataSource appLockLocalDataSource = new AppLockLocalDataSource();

    @Override
    public void addAlwaysVerifyAppLockList(String packageName) throws Throwable {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.appLockLocalDataSource.addAlwaysVerifyAppLockList(packageName);
    }

    @Override
    public void addAppLockList(String packageName) throws Throwable {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.appLockLocalDataSource.addAppLockList(packageName);
    }

    @Override
    public void clearAppLockPassword() throws IOException {
        this.appLockLocalDataSource.clearAppLockPassword();
    }

    @Override
    public boolean getAppLockedAlwaysStatus(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.appLockLocalDataSource.getAppLockedAlwaysStatus(packageName);
    }

    @Override
    public int getVerifyContinuousFailNum() {
        return this.appLockLocalDataSource.getVerifyContinuousFailNum();
    }

    @Override
    public boolean isHadAppLock() {
        return this.appLockLocalDataSource.isHadAppLock();
    }

    @Override
    public Set<String> readAlwaysAppLockList() {
        return this.appLockLocalDataSource.readAlwaysAppLockList();
    }

    @Override
    public Set<String> readAppLockList() {
        return this.appLockLocalDataSource.readAppLockList();
    }

    @Override
    public void refreshAppLockAlwaysStatus(boolean isNeedUnlock, String packageName) throws Throwable {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.appLockLocalDataSource.refreshAppLockAlwaysStatus(isNeedUnlock, packageName);
    }

    @Override
    public void refreshAppsLockAlwaysStatus(boolean isNeedUnlock) throws Throwable {
        this.appLockLocalDataSource.refreshAppsLockAlwaysStatus(isNeedUnlock);
    }

    @Override
    public void refreshGlobalAppLockStatus(boolean isNeedUnlock) throws Throwable {
        this.appLockLocalDataSource.refreshGlobalAppLockStatus(isNeedUnlock);
    }

    @Override
    public void refreshUserApplockInfo() throws Throwable {
        this.appLockLocalDataSource.refreshUserApplockInfo();
    }

    @Override
    public void removeAlwaysVerifyAppLockList(String packageName) throws Throwable {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.appLockLocalDataSource.removeAlwaysVerifyAppLockList(packageName);
    }

    @Override
    public void removeAppLockList(String packageName) throws Throwable {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.appLockLocalDataSource.removeAppLockList(packageName);
    }

    @Override
    public void reqCanUseAppLockList(ZCallback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.appLockRemoteDataSource.reqCanUseAppLockList(callback);
    }

    @Override
    public void settingAppLockPassword(String password) throws Throwable {
        Intrinsics.checkNotNullParameter(password, "password");
        this.appLockLocalDataSource.settingAppLockPassword(password);
    }

    @Override
    public Pair<Boolean, Integer> verifyAppLockPassword(String password, boolean isRecordError) {
        Intrinsics.checkNotNullParameter(password, "password");
        return this.appLockLocalDataSource.verifyAppLockPassword(password, isRecordError);
    }
}
