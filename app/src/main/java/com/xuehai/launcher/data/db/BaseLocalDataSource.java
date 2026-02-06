package com.xuehai.launcher.data.db;

import android.database.sqlite.SQLiteDatabase;
import com.xuehai.greendao.DaoMaster;
import com.xuehai.greendao.DaoSession;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.db.MyDaoMaster;
import com.xuehai.launcher.db.room.dao.AppDao;
import com.xuehai.launcher.db.room.dao.AppEditionDao;
import com.xuehai.launcher.db.room.dao.AppHistoryDao;
import com.xuehai.launcher.db.room.dao.ControlModeDao;
import com.xuehai.launcher.db.room.dao.CountingDao;
import com.xuehai.launcher.db.room.dao.DataVersionDao;
import com.xuehai.launcher.db.room.dao.ThemeDao;
import com.zaze.utils.ZStringUtil;

public class BaseLocalDataSource {
    private static final Object LOCK = new Object();
    private static final int TYPE_MAIN_DB = 1;
    private static volatile DaoMaster daoMaster;
    private static volatile DaoSession daoSession;
    private static SQLiteDatabase database;

    public static void clearDbSession() {
        synchronized (LOCK) {
            MyLog.i("[Lc]::Db", "清除数据库缓存");
            if (database != null) {
                database = null;
            }
            if (daoSession != null) {
                daoSession.clear();
                daoSession = null;
            }
            daoMaster = null;
            DatabaseFactory.INSTANCE.clearDbSession();
        }
    }

    public static DaoMaster getDaoMaster() {
        DaoMaster daoMaster2;
        synchronized (LOCK) {
            if (daoMaster == null) {
                synchronized (DaoMaster.class) {
                    if (daoMaster == null) {
                        daoMaster = new DaoMaster(getDb());
                    }
                }
            }
            daoMaster2 = daoMaster;
        }
        return daoMaster2;
    }

    public static DaoSession getDaoSession() {
        DaoSession daoSession2;
        synchronized (LOCK) {
            if (daoSession == null) {
                synchronized (DaoSession.class) {
                    if (daoSession == null) {
                        if (daoMaster == null) {
                            daoMaster = getDaoMaster();
                        }
                        daoSession = daoMaster.newSession();
                        daoSession.clear();
                    }
                }
            }
            daoSession2 = daoSession;
        }
        return daoSession2;
    }

    public static SQLiteDatabase getDb() {
        SQLiteDatabase sQLiteDatabase;
        synchronized (LOCK) {
            if (database == null || !database.isOpen()) {
                String databaseName = Configuration.getDatabaseName();
                String str = ZStringUtil.format("%s/%d/databases/%s/%d", FilePath.BASE_PATH, Long.valueOf(SessionData.getSchoolId()), BaseApplication.INSTANCE.getInstance().getPackageName(), Long.valueOf(SessionData.getUserId()));
                MyLog.i("[Lc]::Db", "创建数据库 : " + str);
                database = new MyDaoMaster.SdCardOpenHelper(BaseApplication.INSTANCE.getInstance(), str, databaseName).getWritableDatabase();
            }
            sQLiteDatabase = database;
        }
        return sQLiteDatabase;
    }

    public static void preInitDb() {
        try {
            getDb();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    protected AppDao appDao() {
        return DatabaseFactory.INSTANCE.getLauncherDatabase().appDao();
    }

    protected AppEditionDao appEditionDao() {
        return DatabaseFactory.INSTANCE.getUserDatabase().appEditionDao();
    }

    protected AppHistoryDao appHistoryDao() {
        return DatabaseFactory.INSTANCE.getKeepDatabase().appHistoryDao();
    }

    protected ControlModeDao controlModeDao() {
        return DatabaseFactory.INSTANCE.getUserDatabase().controlModeDao();
    }

    protected CountingDao countingDao() {
        return DatabaseFactory.INSTANCE.getUserDatabase().countingDao();
    }

    protected DataVersionDao dataVersionDao() {
        return DatabaseFactory.INSTANCE.getUserDatabase().dataVersionDao();
    }

    protected ThemeDao themeDao() {
        return DatabaseFactory.INSTANCE.getThemeDatabase().themeDao();
    }
}
