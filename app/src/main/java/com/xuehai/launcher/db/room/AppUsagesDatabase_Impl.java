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
import com.xuehai.launcher.db.room.dao.AppUsagesDao;
import com.xuehai.launcher.db.room.dao.AppUsagesDao_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class AppUsagesDatabase_Impl extends AppUsagesDatabase {
    private volatile AppUsagesDao _appUsagesDao;

    @Override
    public AppUsagesDao appUsagesDao() {
        AppUsagesDao appUsagesDao;
        if (this._appUsagesDao != null) {
            return this._appUsagesDao;
        }
        synchronized (this) {
            if (this._appUsagesDao == null) {
                this._appUsagesDao = new AppUsagesDao_Impl(this);
            }
            appUsagesDao = this._appUsagesDao;
        }
        return appUsagesDao;
    }

    @Override
    public void clearAllTables() throws SQLException {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `app_usages`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "app_usages");
    }

    @Override
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate(5) {
            @Override
            public void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `app_usages` (`id` TEXT NOT NULL, `package_name` TEXT NOT NULL, `version_name` TEXT, `install_time` INTEGER NOT NULL, `used_time` INTEGER NOT NULL, `pre_install_time` INTEGER NOT NULL, `pre_used_time` INTEGER NOT NULL, `day_start` INTEGER NOT NULL, `update_at` INTEGER NOT NULL, `last_time_used` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '0ba97f2631e874693d1f97fe7fdb29fd')");
            }

            @Override
            public void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `app_usages`");
                if (AppUsagesDatabase_Impl.this.mCallbacks != null) {
                    int size = AppUsagesDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) AppUsagesDatabase_Impl.this.mCallbacks.get(i)).onDestructiveMigration(supportSQLiteDatabase);
                    }
                }
            }

            @Override
            protected void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
                if (AppUsagesDatabase_Impl.this.mCallbacks != null) {
                    int size = AppUsagesDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) AppUsagesDatabase_Impl.this.mCallbacks.get(i)).onCreate(supportSQLiteDatabase);
                    }
                }
            }

            @Override
            public void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
                AppUsagesDatabase_Impl.this.mDatabase = supportSQLiteDatabase;
                AppUsagesDatabase_Impl.this.internalInitInvalidationTracker(supportSQLiteDatabase);
                if (AppUsagesDatabase_Impl.this.mCallbacks != null) {
                    int size = AppUsagesDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) AppUsagesDatabase_Impl.this.mCallbacks.get(i)).onOpen(supportSQLiteDatabase);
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
                HashMap map = new HashMap(10);
                map.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map.put("package_name", new TableInfo.Column("package_name", "TEXT", true, 0, null, 1));
                map.put("version_name", new TableInfo.Column("version_name", "TEXT", false, 0, null, 1));
                map.put("install_time", new TableInfo.Column("install_time", "INTEGER", true, 0, null, 1));
                map.put("used_time", new TableInfo.Column("used_time", "INTEGER", true, 0, null, 1));
                map.put("pre_install_time", new TableInfo.Column("pre_install_time", "INTEGER", true, 0, null, 1));
                map.put("pre_used_time", new TableInfo.Column("pre_used_time", "INTEGER", true, 0, null, 1));
                map.put("day_start", new TableInfo.Column("day_start", "INTEGER", true, 0, null, 1));
                map.put("update_at", new TableInfo.Column("update_at", "INTEGER", true, 0, null, 1));
                map.put("last_time_used", new TableInfo.Column("last_time_used", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("app_usages", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "app_usages");
                if (tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(true, null);
                }
                return new RoomOpenHelper.ValidationResult(false, "app_usages(com.xuehai.launcher.db.room.entities.AppUsages).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
        }, "0ba97f2631e874693d1f97fe7fdb29fd", "d188e75f1ffba98a0fa2b5f9a6075163")).build());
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
        map.put(AppUsagesDao.class, AppUsagesDao_Impl.getRequiredConverters());
        return map;
    }
}
