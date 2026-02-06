package com.xuehai.launcher.db.room;

import android.database.SQLException;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.xuehai.launcher.db.room.dao.AppHistoryDao;
import com.xuehai.launcher.db.room.dao.AppHistoryDao_Impl;
import com.xuehai.launcher.db.room.dao.AppUsageSamplingDao;
import com.xuehai.launcher.db.room.dao.AppUsageSamplingDao_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class KeepRoomDatabase_Impl extends KeepRoomDatabase {
    private volatile AppHistoryDao _appHistoryDao;
    private volatile AppUsageSamplingDao _appUsageSamplingDao;

    @Override
    public AppHistoryDao appHistoryDao() {
        AppHistoryDao appHistoryDao;
        if (this._appHistoryDao != null) {
            return this._appHistoryDao;
        }
        synchronized (this) {
            if (this._appHistoryDao == null) {
                this._appHistoryDao = new AppHistoryDao_Impl(this);
            }
            appHistoryDao = this._appHistoryDao;
        }
        return appHistoryDao;
    }

    @Override
    public AppUsageSamplingDao appUsageSamplingDao() {
        AppUsageSamplingDao appUsageSamplingDao;
        if (this._appUsageSamplingDao != null) {
            return this._appUsageSamplingDao;
        }
        synchronized (this) {
            if (this._appUsageSamplingDao == null) {
                this._appUsageSamplingDao = new AppUsageSamplingDao_Impl(this);
            }
            appUsageSamplingDao = this._appUsageSamplingDao;
        }
        return appUsageSamplingDao;
    }

    @Override
    public void clearAllTables() throws SQLException {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `app_usage_sampling`");
            writableDatabase.execSQL("DELETE FROM `app_history`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "app_usage_sampling", "app_history");
    }

    @Override
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate(3) {
            @Override
            public void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `app_usage_sampling` (`id` TEXT NOT NULL, `package_name` TEXT NOT NULL, `version_name` TEXT, `tag` TEXT NOT NULL, `used_time` INTEGER NOT NULL, `user_used_time` INTEGER NOT NULL, `sync_used_time` INTEGER NOT NULL, `day_start` INTEGER NOT NULL, `update_at` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `app_history` (`package_name` TEXT NOT NULL, `last_visit_time` INTEGER NOT NULL, PRIMARY KEY(`package_name`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a83046f3322367a7f812a9aa4bdb295a')");
            }

            @Override
            public void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `app_usage_sampling`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `app_history`");
                if (KeepRoomDatabase_Impl.this.mCallbacks != null) {
                    int size = KeepRoomDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) KeepRoomDatabase_Impl.this.mCallbacks.get(i)).onDestructiveMigration(supportSQLiteDatabase);
                    }
                }
            }

            @Override
            protected void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
                if (KeepRoomDatabase_Impl.this.mCallbacks != null) {
                    int size = KeepRoomDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) KeepRoomDatabase_Impl.this.mCallbacks.get(i)).onCreate(supportSQLiteDatabase);
                    }
                }
            }

            @Override
            public void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
                KeepRoomDatabase_Impl.this.mDatabase = supportSQLiteDatabase;
                KeepRoomDatabase_Impl.this.internalInitInvalidationTracker(supportSQLiteDatabase);
                if (KeepRoomDatabase_Impl.this.mCallbacks != null) {
                    int size = KeepRoomDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) KeepRoomDatabase_Impl.this.mCallbacks.get(i)).onOpen(supportSQLiteDatabase);
                    }
                }
            }

            @Override
            public void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override
            public void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            @Override
            protected RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
                HashMap map = new HashMap(9);
                map.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map.put("package_name", new TableInfo.Column("package_name", "TEXT", true, 0, null, 1));
                map.put("version_name", new TableInfo.Column("version_name", "TEXT", false, 0, null, 1));
                map.put("tag", new TableInfo.Column("tag", "TEXT", true, 0, null, 1));
                map.put("used_time", new TableInfo.Column("used_time", "INTEGER", true, 0, null, 1));
                map.put("user_used_time", new TableInfo.Column("user_used_time", "INTEGER", true, 0, null, 1));
                map.put("sync_used_time", new TableInfo.Column("sync_used_time", "INTEGER", true, 0, null, 1));
                map.put("day_start", new TableInfo.Column("day_start", "INTEGER", true, 0, null, 1));
                map.put("update_at", new TableInfo.Column("update_at", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("app_usage_sampling", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "app_usage_sampling");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "app_usage_sampling(com.xuehai.launcher.db.room.entities.AppUsageSampling).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(2);
                map2.put("package_name", new TableInfo.Column("package_name", "TEXT", true, 1, null, 1));
                map2.put("last_visit_time", new TableInfo.Column("last_visit_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("app_history", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "app_history");
                if (tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(true, null);
                }
                return new RoomOpenHelper.ValidationResult(false, "app_history(com.xuehai.launcher.db.room.entities.AppHistory).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
            }
        }, "a83046f3322367a7f812a9aa4bdb295a", "7148841ff5f8247e405579e56858fe15")).build());
    }

    @Override
    public List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return Arrays.asList(new Migration[0]);
    }

    @Override
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(AppUsageSamplingDao.class, AppUsageSamplingDao_Impl.getRequiredConverters());
        map.put(AppHistoryDao.class, AppHistoryDao_Impl.getRequiredConverters());
        return map;
    }
}
