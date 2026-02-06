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
import com.xuehai.launcher.db.room.dao.AppDao;
import com.xuehai.launcher.db.room.dao.AppDao_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class LauncherDatabase_Impl extends LauncherDatabase {
    private volatile AppDao _appDao;

    @Override
    public AppDao appDao() {
        AppDao appDao;
        if (this._appDao != null) {
            return this._appDao;
        }
        synchronized (this) {
            if (this._appDao == null) {
                this._appDao = new AppDao_Impl(this);
            }
            appDao = this._appDao;
        }
        return appDao;
    }

    @Override
    public void clearAllTables() throws SQLException {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `app_detail`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "app_detail");
    }

    @Override
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate(6) {
            @Override
            public void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `app_detail` (`package_name` TEXT NOT NULL, `app_id` TEXT, `app_code` TEXT, `app_name` TEXT, `version_code` INTEGER NOT NULL, `version_name` TEXT, `download_url` TEXT, `md5` TEXT, `type` INTEGER NOT NULL, `order` INTEGER NOT NULL, `program_type` INTEGER NOT NULL, `beautify_icon` TEXT, `show` INTEGER NOT NULL, `needUpdate` INTEGER NOT NULL, `updated_at` INTEGER NOT NULL, PRIMARY KEY(`package_name`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd007f9153c439287e7fc59d0779e81b4')");
            }

            @Override
            public void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `app_detail`");
                if (LauncherDatabase_Impl.this.mCallbacks != null) {
                    int size = LauncherDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) LauncherDatabase_Impl.this.mCallbacks.get(i)).onDestructiveMigration(supportSQLiteDatabase);
                    }
                }
            }

            @Override
            protected void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
                if (LauncherDatabase_Impl.this.mCallbacks != null) {
                    int size = LauncherDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) LauncherDatabase_Impl.this.mCallbacks.get(i)).onCreate(supportSQLiteDatabase);
                    }
                }
            }

            @Override
            public void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
                LauncherDatabase_Impl.this.mDatabase = supportSQLiteDatabase;
                LauncherDatabase_Impl.this.internalInitInvalidationTracker(supportSQLiteDatabase);
                if (LauncherDatabase_Impl.this.mCallbacks != null) {
                    int size = LauncherDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) LauncherDatabase_Impl.this.mCallbacks.get(i)).onOpen(supportSQLiteDatabase);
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
                HashMap map = new HashMap(15);
                map.put("package_name", new TableInfo.Column("package_name", "TEXT", true, 1, null, 1));
                map.put("app_id", new TableInfo.Column("app_id", "TEXT", false, 0, null, 1));
                map.put("app_code", new TableInfo.Column("app_code", "TEXT", false, 0, null, 1));
                map.put("app_name", new TableInfo.Column("app_name", "TEXT", false, 0, null, 1));
                map.put("version_code", new TableInfo.Column("version_code", "INTEGER", true, 0, null, 1));
                map.put("version_name", new TableInfo.Column("version_name", "TEXT", false, 0, null, 1));
                map.put("download_url", new TableInfo.Column("download_url", "TEXT", false, 0, null, 1));
                map.put("md5", new TableInfo.Column("md5", "TEXT", false, 0, null, 1));
                map.put("type", new TableInfo.Column("type", "INTEGER", true, 0, null, 1));
                map.put("order", new TableInfo.Column("order", "INTEGER", true, 0, null, 1));
                map.put("program_type", new TableInfo.Column("program_type", "INTEGER", true, 0, null, 1));
                map.put("beautify_icon", new TableInfo.Column("beautify_icon", "TEXT", false, 0, null, 1));
                map.put("show", new TableInfo.Column("show", "INTEGER", true, 0, null, 1));
                map.put("needUpdate", new TableInfo.Column("needUpdate", "INTEGER", true, 0, null, 1));
                map.put("updated_at", new TableInfo.Column("updated_at", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("app_detail", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "app_detail");
                if (tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(true, null);
                }
                return new RoomOpenHelper.ValidationResult(false, "app_detail(com.xuehai.launcher.db.room.entities.AppDetail).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
        }, "d007f9153c439287e7fc59d0779e81b4", "c2e5ff6d1167fa32370ad83e2306ffe6")).build());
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
        map.put(AppDao.class, AppDao_Impl.getRequiredConverters());
        return map;
    }
}
