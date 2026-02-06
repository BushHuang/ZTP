package com.xuehai.launcher.application.applock.locklist;

import android.text.TextUtils;
import com.xh.xhcore.common.http.archi.MD5Util;
import com.xuehai.launcher.application.applock.locklist.AppLockDataSource;
import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.provider.core.db.CPVDAppData;
import com.zaze.utils.FileUtil;
import com.zaze.utils.date.DateUtil;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\tH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\rH\u0016J$\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0018j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u0019H\u0002J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bH\u0016J$\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00150\u0018j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0015`\u0019H\u0002J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bH\u0016J\u0018\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0004H\u0016J\u0010\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\rH\u0016J\u0010\u0010!\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\rH\u0016J\b\u0010\"\u001a\u00020\tH\u0016J\u0010\u0010#\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0016J\u0010\u0010$\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0016J\u0010\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u0004H\u0016J$\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00150(2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\rH\u0016J\u0016\u0010*\u001a\u00020\t2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040,H\u0002J,\u0010-\u001a\u00020\t2\"\u0010.\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0018j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u0019H\u0002J\u0010\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\u0015H\u0002J\u0016\u00101\u001a\u00020\t2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040,H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/xuehai/launcher/application/applock/locklist/AppLockLocalDataSource;", "Lcom/xuehai/launcher/application/applock/locklist/AppLockDataSource$Local;", "()V", "appLocksAlwaysDir", "", "appLocksDir", "appLocksFailPath", "appLocksPasswordPath", "addAlwaysVerifyAppLockList", "", "packageName", "addAppLockList", "clearAlwaysAppLockList", "", "clearAppLockList", "clearAppLockPassword", "getAppLockedAlwaysStatus", "getUserKey", "getUserLongKey", "", "getVerifyContinuousFailNum", "", "isHadAppLock", "readAllUsersAppLockPassword", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "readAlwaysAppLockList", "", "readAppLockFail", "readAppLockList", "refreshAppLockAlwaysStatus", "isNeedUnlock", "refreshAppsLockAlwaysStatus", "refreshGlobalAppLockStatus", "refreshUserApplockInfo", "removeAlwaysVerifyAppLockList", "removeAppLockList", "settingAppLockPassword", "password", "verifyAppLockPassword", "Lkotlin/Pair;", "isRecordError", "writeAlwaysAppLockList", "packageNames", "", "writeAppLockConfig", "usersAppLockPassword", "writeAppLockFail", "failNum", "writeAppLockList", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppLockLocalDataSource implements AppLockDataSource.Local {
    private final String appLocksAlwaysDir;
    private final String appLocksDir = FilePath.KEEP_DIR + '/' + Configuration.getEnvironmentMode() + "/appLocks";
    private final String appLocksFailPath;
    private final String appLocksPasswordPath;

    public AppLockLocalDataSource() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.appLocksDir);
        sb.append("/password");
        this.appLocksPasswordPath = sb.toString();
        this.appLocksFailPath = this.appLocksDir + "/fail";
        this.appLocksAlwaysDir = this.appLocksDir + "/always";
    }

    private final boolean clearAlwaysAppLockList() {
        File file = new File(this.appLocksAlwaysDir, getUserKey());
        if (!file.exists()) {
            return true;
        }
        CPVDAppData.clearAllAppLockedAlwaysStatus(getUserLongKey());
        return file.delete();
    }

    private final boolean clearAppLockList() {
        File file = new File(this.appLocksDir + getUserKey());
        if (!file.exists()) {
            return true;
        }
        CPVDAppData.clearAllAppLockedStatus(getUserLongKey());
        return file.delete();
    }

    private final String getUserKey() {
        return String.valueOf(getUserLongKey());
    }

    private final long getUserLongKey() {
        return SessionData.getUserId();
    }

    private final HashMap<String, String> readAllUsersAppLockPassword() {
        File file;
        HashMap<String, String> map = new HashMap<>();
        try {
            file = new File(this.appLocksPasswordPath);
        } catch (Exception e) {
            MyLog.w("[Lc]::App", "读取应用锁密码出错" + e.getStackTrace());
        }
        if (!file.exists()) {
            return map;
        }
        for (String str : FilesKt.readLines$default(file, null, 1, null)) {
            if (!TextUtils.isEmpty(str)) {
                List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"&&"}, false, 0, 6, (Object) null);
                String str2 = (String) listSplit$default.get(0);
                String str3 = (String) listSplit$default.get(1);
                if (listSplit$default.size() == 2 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    map.put(str2, str3);
                }
            }
        }
        return map;
    }

    private final HashMap<String, Integer> readAppLockFail() {
        File file;
        HashMap<String, Integer> map = new HashMap<>();
        try {
            file = new File(this.appLocksFailPath);
        } catch (Exception e) {
            MyLog.w("[Lc]::App", "读取应用锁连续验证失败错误信息时出错！" + e.getStackTrace());
        }
        if (!file.exists()) {
            return map;
        }
        for (String str : FilesKt.readLines$default(file, null, 1, null)) {
            if (!TextUtils.isEmpty(str)) {
                List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"&&"}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 3) {
                    if (((CharSequence) listSplit$default.get(0)).length() > 0) {
                        if (((CharSequence) listSplit$default.get(1)).length() > 0) {
                            if (((CharSequence) listSplit$default.get(2)).length() > 0) {
                                map.put((String) listSplit$default.get(0), Integer.valueOf(Intrinsics.areEqual(String.valueOf(DateUtil.getDayStart(System.currentTimeMillis())), (String) listSplit$default.get(1)) ? Integer.parseInt((String) listSplit$default.get(2)) : 0));
                            }
                        }
                    }
                }
            }
        }
        return map;
    }

    private final void writeAlwaysAppLockList(Set<String> packageNames) throws IOException {
        try {
            File file = new File(this.appLocksAlwaysDir, getUserKey());
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
            FileUtil.createFileNotExists(absolutePath);
            FileWriter fileWriter = new FileWriter(file);
            Iterator<T> it = packageNames.iterator();
            while (it.hasNext()) {
                fileWriter.append((CharSequence) it.next()).append((CharSequence) "\n");
            }
            fileWriter.close();
            MyLog.i("[Lc]::App", "写“独立加密”应用锁列表成功" + packageNames);
        } catch (Exception e) {
            MyLog.w("[Lc]::App", "写“独立加密”应用锁列表异常" + e.getStackTrace());
        }
    }

    private final void writeAppLockConfig(HashMap<String, String> usersAppLockPassword) throws IOException {
        try {
            File file = new File(this.appLocksPasswordPath);
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
            FileUtil.createFileNotExists(absolutePath);
            FileWriter fileWriter = new FileWriter(file, false);
            Set<Map.Entry<String, String>> setEntrySet = usersAppLockPassword.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "usersAppLockPassword.entries");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                fileWriter.append((CharSequence) entry.getKey()).append((CharSequence) "&&").append((CharSequence) entry.getValue()).append((CharSequence) "\n");
            }
            fileWriter.close();
        } catch (Exception e) {
            MyLog.w("[Lc]::App", "写应用锁密码出错" + e.getStackTrace());
        }
    }

    private final void writeAppLockFail(int failNum) throws IOException {
        try {
            File file = new File(this.appLocksFailPath);
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
            FileUtil.createFileNotExists(absolutePath);
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.append((CharSequence) getUserKey()).append((CharSequence) "&&").append((CharSequence) String.valueOf(DateUtil.getDayStart(System.currentTimeMillis()))).append((CharSequence) "&&").append((CharSequence) String.valueOf(failNum)).append((CharSequence) "\n");
            fileWriter.close();
        } catch (Exception e) {
            MyLog.w("[Lc]::App", "写应用锁连续验证失败错误信息时出错！" + e.getStackTrace());
        }
    }

    private final void writeAppLockList(Set<String> packageNames) throws IOException {
        try {
            File file = new File(this.appLocksDir + getUserKey());
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
            FileUtil.createFileNotExists(absolutePath);
            FileWriter fileWriter = new FileWriter(file);
            Iterator<T> it = packageNames.iterator();
            while (it.hasNext()) {
                fileWriter.append((CharSequence) it.next()).append((CharSequence) "\n");
            }
            fileWriter.close();
            MyLog.i("[Lc]::App", "写应用锁列表成功" + packageNames);
        } catch (Exception e) {
            MyLog.w("[Lc]::App", "写应用锁列表异常" + e.getStackTrace());
        }
    }

    @Override
    public void addAlwaysVerifyAppLockList(String packageName) throws Throwable {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Set<String> alwaysAppLockList = readAlwaysAppLockList();
        alwaysAppLockList.add(packageName);
        writeAlwaysAppLockList(alwaysAppLockList);
        CPVDAppData.updateAppLockAlwaysStatus(getUserLongKey(), packageName, true);
        MyLog.i("[Lc]::App", "添加“独立加密”应用锁：packageName = " + packageName);
    }

    @Override
    public void addAppLockList(String packageName) throws Throwable {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Set<String> appLockList = readAppLockList();
        appLockList.add(packageName);
        writeAppLockList(appLockList);
        CPVDAppData.updateAppLockStatus(getUserLongKey(), packageName, true);
        MyLog.i("[Lc]::App", "添加应用锁：packageName = " + packageName);
    }

    @Override
    public void clearAppLockPassword() throws IOException {
        HashMap<String, String> allUsersAppLockPassword = readAllUsersAppLockPassword();
        allUsersAppLockPassword.remove(getUserKey());
        clearAppLockList();
        clearAlwaysAppLockList();
        writeAppLockConfig(allUsersAppLockPassword);
        MyLog.i("[Lc]::App", "关闭应用锁");
    }

    @Override
    public boolean getAppLockedAlwaysStatus(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return CPVDAppData.getAppLockedAlwaysStatus(getUserLongKey(), packageName);
    }

    @Override
    public int getVerifyContinuousFailNum() {
        Integer num = readAppLockFail().get(getUserKey());
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override
    public boolean isHadAppLock() {
        return readAllUsersAppLockPassword().keySet().contains(getUserKey());
    }

    @Override
    public Set<String> readAlwaysAppLockList() {
        File file;
        HashSet hashSet = new HashSet();
        try {
            file = new File(this.appLocksAlwaysDir, getUserKey());
        } catch (Exception e) {
            MyLog.w("[Lc]::App", "读取“独立加密”应用锁异常" + e.getStackTrace());
        }
        if (!file.exists()) {
            return hashSet;
        }
        for (String str : FilesKt.readLines$default(file, null, 1, null)) {
            if (!TextUtils.isEmpty(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    @Override
    public Set<String> readAppLockList() {
        File file;
        HashSet hashSet = new HashSet();
        try {
            file = new File(this.appLocksDir + getUserKey());
        } catch (Exception e) {
            MyLog.w("[Lc]::App", "读取应用锁异常" + e.getStackTrace());
        }
        if (!file.exists()) {
            return hashSet;
        }
        for (String str : FilesKt.readLines$default(file, null, 1, null)) {
            if (!TextUtils.isEmpty(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    @Override
    public void refreshAppLockAlwaysStatus(boolean isNeedUnlock, String packageName) throws Throwable {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        CPVDAppData.updateAppLockAlwaysStatus(getUserLongKey(), packageName, isNeedUnlock);
        MyLog.i("[Lc]::App", "更新" + packageName + " 独立密码锁状态 : " + isNeedUnlock);
    }

    @Override
    public void refreshAppsLockAlwaysStatus(boolean isNeedUnlock) throws Throwable {
        Set<String> alwaysAppLockList = readAlwaysAppLockList();
        long userLongKey = getUserLongKey();
        Set<String> set = alwaysAppLockList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
        for (Object obj : set) {
            linkedHashMap.put(obj, String.valueOf(isNeedUnlock));
        }
        CPVDAppData.updateAppsLockAlwaysStatus(userLongKey, linkedHashMap);
    }

    @Override
    public void refreshGlobalAppLockStatus(boolean isNeedUnlock) throws Throwable {
        CPVDAppData.updateGlobalAppLockedStatus(getUserLongKey(), isNeedUnlock);
        MyLog.i("[Lc]::App", "更新应用锁全局状态 : " + isNeedUnlock);
    }

    @Override
    public void refreshUserApplockInfo() throws Throwable {
        if (Permission.isDebugMode()) {
            boolean globalAppLockedStatus = CPVDAppData.getGlobalAppLockedStatus(getUserLongKey());
            CPVDAppData.clearAllAppLockedStatus(getUserLongKey());
            HashMap map = new HashMap();
            Iterator<T> it = readAppLockList().iterator();
            while (it.hasNext()) {
                map.put((String) it.next(), "true");
            }
            CPVDAppData.updateAppsLockStatus(getUserLongKey(), map);
            CPVDAppData.updateGlobalAppLockedStatus(getUserLongKey(), globalAppLockedStatus);
            MyLog.i("[Lc]::App", "刷新CPVD应用锁信息");
        }
    }

    @Override
    public void removeAlwaysVerifyAppLockList(String packageName) throws Throwable {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Set<String> alwaysAppLockList = readAlwaysAppLockList();
        alwaysAppLockList.remove(packageName);
        writeAlwaysAppLockList(alwaysAppLockList);
        CPVDAppData.updateAppLockAlwaysStatus(getUserLongKey(), packageName, false);
        MyLog.i("[Lc]::App", "移除“独立加密”应用锁：packageName = " + packageName);
    }

    @Override
    public void removeAppLockList(String packageName) throws Throwable {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Set<String> appLockList = readAppLockList();
        appLockList.remove(packageName);
        writeAppLockList(appLockList);
        CPVDAppData.updateAppLockStatus(getUserLongKey(), packageName, false);
        MyLog.i("[Lc]::App", "移除应用锁：packageName = " + packageName);
    }

    @Override
    public void settingAppLockPassword(String password) throws Throwable {
        Intrinsics.checkNotNullParameter(password, "password");
        HashMap<String, String> allUsersAppLockPassword = readAllUsersAppLockPassword();
        String userKey = getUserKey();
        String strEncode = MD5Util.encode(password);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(password)");
        allUsersAppLockPassword.put(userKey, strEncode);
        writeAppLockConfig(allUsersAppLockPassword);
        refreshGlobalAppLockStatus(true);
        MyLog.i("[Lc]::App", "设置应用锁密码");
    }

    @Override
    public Pair<Boolean, Integer> verifyAppLockPassword(String password, boolean isRecordError) throws IOException {
        Pair<Boolean, Integer> pair;
        Pair<Boolean, Integer> pair2;
        Intrinsics.checkNotNullParameter(password, "password");
        boolean zAreEqual = Intrinsics.areEqual(readAllUsersAppLockPassword().get(getUserKey()), MD5Util.encode(password));
        if (!isRecordError) {
            pair = new Pair<>(Boolean.valueOf(zAreEqual), 0);
        } else {
            if (zAreEqual) {
                writeAppLockFail(0);
                pair2 = new Pair<>(true, 0);
                MyLog.i("[Lc]::App", "校验应用锁密码,result = " + pair2);
                return pair2;
            }
            int verifyContinuousFailNum = getVerifyContinuousFailNum() + 1;
            writeAppLockFail(verifyContinuousFailNum);
            pair = new Pair<>(false, Integer.valueOf(verifyContinuousFailNum));
        }
        pair2 = pair;
        MyLog.i("[Lc]::App", "校验应用锁密码,result = " + pair2);
        return pair2;
    }
}
