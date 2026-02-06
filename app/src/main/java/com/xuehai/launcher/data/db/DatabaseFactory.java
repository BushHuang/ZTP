package com.xuehai.launcher.data.db;

import android.content.ContextWrapper;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.db.room.AppUsagesDatabase;
import com.xuehai.launcher.db.room.KeepRoomDatabase;
import com.xuehai.launcher.db.room.LauncherDatabase;
import com.xuehai.launcher.db.room.ThemeDatabase;
import com.xuehai.launcher.db.room.UserRoomDatabase;
import com.zaze.utils.FileUtil;
import java.io.File;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0004J\u0006\u0010\u0010\u001a\u00020\u0006J\u0006\u0010\u0011\u001a\u00020\bJ\u0006\u0010\u0012\u001a\u00020\nJ\u0006\u0010\u0013\u001a\u00020\fR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/data/db/DatabaseFactory;", "", "()V", "appUsagesDatabase", "Lcom/xuehai/launcher/db/room/AppUsagesDatabase;", "keepDatabase", "Lcom/xuehai/launcher/db/room/KeepRoomDatabase;", "launcherDatabase", "Lcom/xuehai/launcher/db/room/LauncherDatabase;", "themeDatabase", "Lcom/xuehai/launcher/db/room/ThemeDatabase;", "userDatabase", "Lcom/xuehai/launcher/db/room/UserRoomDatabase;", "clearDbSession", "", "getAppUsagesDatabase", "getKeepDatabase", "getLauncherDatabase", "getThemeDatabase", "getUserDatabase", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DatabaseFactory {
    public static final DatabaseFactory INSTANCE = new DatabaseFactory();
    private static volatile AppUsagesDatabase appUsagesDatabase;
    private static volatile KeepRoomDatabase keepDatabase;
    private static volatile LauncherDatabase launcherDatabase;
    private static volatile ThemeDatabase themeDatabase;
    private static volatile UserRoomDatabase userDatabase;

    private DatabaseFactory() {
    }

    public final synchronized void clearDbSession() {
        launcherDatabase = null;
        appUsagesDatabase = null;
        userDatabase = null;
        keepDatabase = null;
        themeDatabase = null;
    }

    public final synchronized AppUsagesDatabase getAppUsagesDatabase() {
        AppUsagesDatabase appUsagesDatabaseCreateDatabase;
        appUsagesDatabaseCreateDatabase = appUsagesDatabase;
        if (appUsagesDatabaseCreateDatabase == null) {
            appUsagesDatabaseCreateDatabase = AppUsagesDatabase.INSTANCE.createDatabase(new ContextWrapper(BaseApplication.INSTANCE.getInstance()) {
                {
                    super(baseApplication);
                }

                @Override
                public File getDatabasePath(String name) {
                    File file = new File(FilePath.APP_STATS_DIR + '/' + name);
                    FileUtil.createParentDir(file);
                    return file;
                }
            });
            appUsagesDatabase = appUsagesDatabaseCreateDatabase;
        }
        return appUsagesDatabaseCreateDatabase;
    }

    public final synchronized KeepRoomDatabase getKeepDatabase() {
        KeepRoomDatabase keepRoomDatabaseCreateDatabase;
        keepRoomDatabaseCreateDatabase = keepDatabase;
        if (keepRoomDatabaseCreateDatabase == null) {
            keepRoomDatabaseCreateDatabase = KeepRoomDatabase.INSTANCE.createDatabase(new ContextWrapper(BaseApplication.INSTANCE.getInstance()) {
                {
                    super(baseApplication);
                }

                @Override
                public File getDatabasePath(String name) {
                    File file = new File(FilePath.BASE_PATH + '/' + SessionData.getSchoolId() + "/databases_keep/" + BaseApplication.INSTANCE.getInstance().getPackageName() + '/' + SessionData.getUserId() + '/' + Configuration.getEnvironmentDirName$default(0, 1, null) + '/' + name);
                    FileUtil.createParentDir(file);
                    return file;
                }
            });
            keepDatabase = keepRoomDatabaseCreateDatabase;
        }
        return keepRoomDatabaseCreateDatabase;
    }

    public final LauncherDatabase getLauncherDatabase() {
        LauncherDatabase launcherDatabaseCreateDatabase = launcherDatabase;
        if (launcherDatabaseCreateDatabase == null) {
            synchronized (this) {
                LauncherDatabase.Companion companion = LauncherDatabase.INSTANCE;
                final BaseApplication companion2 = BaseApplication.INSTANCE.getInstance();
                launcherDatabaseCreateDatabase = companion.createDatabase(new ContextWrapper(companion2) {
                    {
                        super(companion2);
                    }

                    @Override
                    public File getDatabasePath(String name) {
                        File file = new File(super.getDatabasePath(name).getParent() + '/' + Configuration.getEnvironmentDirName$default(0, 1, null) + '/' + name);
                        FileUtil.createParentDir(file);
                        return file;
                    }
                });
                launcherDatabase = launcherDatabaseCreateDatabase;
            }
        }
        return launcherDatabaseCreateDatabase;
    }

    public final synchronized ThemeDatabase getThemeDatabase() {
        ThemeDatabase themeDatabaseCreateDatabase;
        themeDatabaseCreateDatabase = themeDatabase;
        if (themeDatabaseCreateDatabase == null) {
            themeDatabaseCreateDatabase = ThemeDatabase.INSTANCE.createDatabase(new ContextWrapper(BaseApplication.INSTANCE.getInstance()) {
                {
                    super(baseApplication);
                }

                @Override
                public File getDatabasePath(String name) {
                    String str = FilePath.BASE_PATH + '/' + SessionData.getSchoolId() + "/databases/" + BaseApplication.INSTANCE.getInstance().getPackageName() + '/' + SessionData.getUserId() + '/' + Configuration.getEnvironmentDirName$default(0, 1, null) + '/' + name;
                    MyLog.i("[Lc]::Db-Theme", "主题数据库路径：" + str);
                    File file = new File(str);
                    FileUtil.createParentDir(file);
                    return file;
                }
            });
            themeDatabase = themeDatabaseCreateDatabase;
        }
        return themeDatabaseCreateDatabase;
    }

    public final synchronized UserRoomDatabase getUserDatabase() {
        UserRoomDatabase userRoomDatabaseCreateDatabase;
        userRoomDatabaseCreateDatabase = userDatabase;
        if (userRoomDatabaseCreateDatabase == null) {
            userRoomDatabaseCreateDatabase = UserRoomDatabase.INSTANCE.createDatabase(new ContextWrapper(BaseApplication.INSTANCE.getInstance()) {
                {
                    super(baseApplication);
                }

                @Override
                public File getDatabasePath(String name) {
                    String str = FilePath.BASE_PATH + '/' + SessionData.getSchoolId() + "/databases/" + BaseApplication.INSTANCE.getInstance().getPackageName() + '/' + SessionData.getUserId() + '/' + Configuration.getEnvironmentDirName$default(0, 1, null) + '/' + name;
                    File file = new File(str);
                    MyLog.i("[Lc]::Db-UserData", "用户数据库路径：" + str);
                    FileUtil.createParentDir(file);
                    return file;
                }
            });
            userDatabase = userRoomDatabaseCreateDatabase;
        }
        return userRoomDatabaseCreateDatabase;
    }
}
