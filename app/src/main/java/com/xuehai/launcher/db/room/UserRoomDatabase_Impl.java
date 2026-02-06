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
import com.xuehai.launcher.db.room.dao.AppEditionDao;
import com.xuehai.launcher.db.room.dao.AppEditionDao_Impl;
import com.xuehai.launcher.db.room.dao.ControlModeDao;
import com.xuehai.launcher.db.room.dao.ControlModeDao_Impl;
import com.xuehai.launcher.db.room.dao.CountingDao;
import com.xuehai.launcher.db.room.dao.CountingDao_Impl;
import com.xuehai.launcher.db.room.dao.DataVersionDao;
import com.xuehai.launcher.db.room.dao.DataVersionDao_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class UserRoomDatabase_Impl extends UserRoomDatabase {
    private volatile AppEditionDao _appEditionDao;
    private volatile ControlModeDao _controlModeDao;
    private volatile CountingDao _countingDao;
    private volatile DataVersionDao _dataVersionDao;

    @Override
    public AppEditionDao appEditionDao() {
        AppEditionDao appEditionDao;
        if (this._appEditionDao != null) {
            return this._appEditionDao;
        }
        synchronized (this) {
            if (this._appEditionDao == null) {
                this._appEditionDao = new AppEditionDao_Impl(this);
            }
            appEditionDao = this._appEditionDao;
        }
        return appEditionDao;
    }

    @Override
    public void clearAllTables() throws SQLException {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `counting`");
            writableDatabase.execSQL("DELETE FROM `data_version`");
            writableDatabase.execSQL("DELETE FROM `app_edition`");
            writableDatabase.execSQL("DELETE FROM `control_mode`");
            writableDatabase.execSQL("DELETE FROM `control_mode_app`");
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
    public ControlModeDao controlModeDao() {
        ControlModeDao controlModeDao;
        if (this._controlModeDao != null) {
            return this._controlModeDao;
        }
        synchronized (this) {
            if (this._controlModeDao == null) {
                this._controlModeDao = new ControlModeDao_Impl(this);
            }
            controlModeDao = this._controlModeDao;
        }
        return controlModeDao;
    }

    @Override
    public CountingDao countingDao() {
        CountingDao countingDao;
        if (this._countingDao != null) {
            return this._countingDao;
        }
        synchronized (this) {
            if (this._countingDao == null) {
                this._countingDao = new CountingDao_Impl(this);
            }
            countingDao = this._countingDao;
        }
        return countingDao;
    }

    @Override
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "counting", "data_version", "app_edition", "control_mode", "control_mode_app");
    }

    @Override
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate(19) {
            @Override
            public void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `counting` (`key` TEXT NOT NULL, `count` INTEGER NOT NULL, PRIMARY KEY(`key`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `data_version` (`key` TEXT NOT NULL, `version` INTEGER NOT NULL, PRIMARY KEY(`key`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `app_edition` (`id` TEXT NOT NULL, `edition_name` TEXT NOT NULL, `order` INTEGER NOT NULL, `status` INTEGER NOT NULL, `selected` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `control_mode` (`mode_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `mode_type` INTEGER NOT NULL, `enabled` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `committed_duration` INTEGER NOT NULL, `selected` INTEGER NOT NULL, `locked` INTEGER NOT NULL, `locked_until` INTEGER NOT NULL, `evaluateUntil` INTEGER NOT NULL, `order` INTEGER NOT NULL, `noneType` INTEGER NOT NULL, PRIMARY KEY(`mode_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `control_mode_app` (`id` TEXT NOT NULL, `mode_id` INTEGER NOT NULL, `app_name` TEXT NOT NULL, `package_name` TEXT NOT NULL, `icon_url` TEXT NOT NULL, `control` INTEGER NOT NULL, `show` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `enabled` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'ddf313dbcbb4ac6aec38067144834ab0')");
            }

            @Override
            public void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `counting`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `data_version`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `app_edition`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `control_mode`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `control_mode_app`");
                if (UserRoomDatabase_Impl.this.mCallbacks != null) {
                    int size = UserRoomDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) UserRoomDatabase_Impl.this.mCallbacks.get(i)).onDestructiveMigration(supportSQLiteDatabase);
                    }
                }
            }

            @Override
            protected void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
                if (UserRoomDatabase_Impl.this.mCallbacks != null) {
                    int size = UserRoomDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) UserRoomDatabase_Impl.this.mCallbacks.get(i)).onCreate(supportSQLiteDatabase);
                    }
                }
            }

            @Override
            public void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
                UserRoomDatabase_Impl.this.mDatabase = supportSQLiteDatabase;
                UserRoomDatabase_Impl.this.internalInitInvalidationTracker(supportSQLiteDatabase);
                if (UserRoomDatabase_Impl.this.mCallbacks != null) {
                    int size = UserRoomDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) UserRoomDatabase_Impl.this.mCallbacks.get(i)).onOpen(supportSQLiteDatabase);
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
                HashMap map = new HashMap(2);
                map.put("key", new TableInfo.Column("key", "TEXT", true, 1, null, 1));
                map.put("count", new TableInfo.Column("count", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("counting", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "counting");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "counting(com.xuehai.launcher.db.room.entities.Counting).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(2);
                map2.put("key", new TableInfo.Column("key", "TEXT", true, 1, null, 1));
                map2.put("version", new TableInfo.Column("version", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("data_version", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "data_version");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(false, "data_version(com.xuehai.launcher.db.room.entities.DataVersion).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                HashMap map3 = new HashMap(5);
                map3.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map3.put("edition_name", new TableInfo.Column("edition_name", "TEXT", true, 0, null, 1));
                map3.put("order", new TableInfo.Column("order", "INTEGER", true, 0, null, 1));
                map3.put("status", new TableInfo.Column("status", "INTEGER", true, 0, null, 1));
                map3.put("selected", new TableInfo.Column("selected", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("app_edition", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(supportSQLiteDatabase, "app_edition");
                if (!tableInfo5.equals(tableInfo6)) {
                    return new RoomOpenHelper.ValidationResult(false, "app_edition(com.xuehai.launcher.db.room.entities.AppEdition).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
                }
                HashMap map4 = new HashMap(12);
                map4.put("mode_id", new TableInfo.Column("mode_id", "INTEGER", true, 1, null, 1));
                map4.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                map4.put("mode_type", new TableInfo.Column("mode_type", "INTEGER", true, 0, null, 1));
                map4.put("enabled", new TableInfo.Column("enabled", "INTEGER", true, 0, null, 1));
                map4.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, 1));
                map4.put("committed_duration", new TableInfo.Column("committed_duration", "INTEGER", true, 0, null, 1));
                map4.put("selected", new TableInfo.Column("selected", "INTEGER", true, 0, null, 1));
                map4.put("locked", new TableInfo.Column("locked", "INTEGER", true, 0, null, 1));
                map4.put("locked_until", new TableInfo.Column("locked_until", "INTEGER", true, 0, null, 1));
                map4.put("evaluateUntil", new TableInfo.Column("evaluateUntil", "INTEGER", true, 0, null, 1));
                map4.put("order", new TableInfo.Column("order", "INTEGER", true, 0, null, 1));
                map4.put("noneType", new TableInfo.Column("noneType", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo7 = new TableInfo("control_mode", map4, new HashSet(0), new HashSet(0));
                TableInfo tableInfo8 = TableInfo.read(supportSQLiteDatabase, "control_mode");
                if (!tableInfo7.equals(tableInfo8)) {
                    return new RoomOpenHelper.ValidationResult(false, "control_mode(com.xuehai.launcher.db.room.entities.ControlMode).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
                }
                HashMap map5 = new HashMap(9);
                map5.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                map5.put("mode_id", new TableInfo.Column("mode_id", "INTEGER", true, 0, null, 1));
                map5.put("app_name", new TableInfo.Column("app_name", "TEXT", true, 0, null, 1));
                map5.put("package_name", new TableInfo.Column("package_name", "TEXT", true, 0, null, 1));
                map5.put("icon_url", new TableInfo.Column("icon_url", "TEXT", true, 0, null, 1));
                map5.put("control", new TableInfo.Column("control", "INTEGER", true, 0, null, 1));
                map5.put("show", new TableInfo.Column("show", "INTEGER", true, 0, null, 1));
                map5.put("duration", new TableInfo.Column("duration", "INTEGER", true, 0, null, 1));
                map5.put("enabled", new TableInfo.Column("enabled", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo9 = new TableInfo("control_mode_app", map5, new HashSet(0), new HashSet(0));
                TableInfo tableInfo10 = TableInfo.read(supportSQLiteDatabase, "control_mode_app");
                if (tableInfo9.equals(tableInfo10)) {
                    return new RoomOpenHelper.ValidationResult(true, null);
                }
                return new RoomOpenHelper.ValidationResult(false, "control_mode_app(com.xuehai.launcher.db.room.entities.ControlModeApp).\n Expected:\n" + tableInfo9 + "\n Found:\n" + tableInfo10);
            }
        }, "ddf313dbcbb4ac6aec38067144834ab0", "22e4919309ada609db0cba3d365e3e37")).build());
    }

    @Override
    public DataVersionDao dataVersionDao() {
        DataVersionDao dataVersionDao;
        if (this._dataVersionDao != null) {
            return this._dataVersionDao;
        }
        synchronized (this) {
            if (this._dataVersionDao == null) {
                this._dataVersionDao = new DataVersionDao_Impl(this);
            }
            dataVersionDao = this._dataVersionDao;
        }
        return dataVersionDao;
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
        map.put(CountingDao.class, CountingDao_Impl.getRequiredConverters());
        map.put(DataVersionDao.class, DataVersionDao_Impl.getRequiredConverters());
        map.put(AppEditionDao.class, AppEditionDao_Impl.getRequiredConverters());
        map.put(ControlModeDao.class, ControlModeDao_Impl.getRequiredConverters());
        return map;
    }
}
