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
import com.xuehai.launcher.db.room.dao.ThemeDao;
import com.xuehai.launcher.db.room.dao.ThemeDao_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class ThemeDatabase_Impl extends ThemeDatabase {
    private volatile ThemeDao _themeDao;

    @Override
    public void clearAllTables() throws SQLException {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `theme_detail`");
            writableDatabase.execSQL("DELETE FROM `theme_app`");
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
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "theme_detail", "theme_app");
    }

    @Override
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate(3) {
            @Override
            public void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `theme_detail` (`theme_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `publicity` TEXT NOT NULL, `previews` TEXT, `desktop_bg` TEXT NOT NULL, `desktop_bg_zjy` TEXT NOT NULL, `user_center_bg` TEXT NOT NULL, `universal_bg` TEXT NOT NULL, `using` INTEGER NOT NULL, `appIcons` TEXT, PRIMARY KEY(`theme_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `theme_app` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `package_name` TEXT NOT NULL, `theme_id` INTEGER NOT NULL, `app_name` TEXT NOT NULL, `display_size` INTEGER NOT NULL, `beautify_icon` TEXT NOT NULL, `font_color` TEXT NOT NULL, `background_color` TEXT NOT NULL)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'dc50efbb89666d5f7d06016350acd680')");
            }

            @Override
            public void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `theme_detail`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `theme_app`");
                if (ThemeDatabase_Impl.this.mCallbacks != null) {
                    int size = ThemeDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ThemeDatabase_Impl.this.mCallbacks.get(i)).onDestructiveMigration(supportSQLiteDatabase);
                    }
                }
            }

            @Override
            protected void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
                if (ThemeDatabase_Impl.this.mCallbacks != null) {
                    int size = ThemeDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ThemeDatabase_Impl.this.mCallbacks.get(i)).onCreate(supportSQLiteDatabase);
                    }
                }
            }

            @Override
            public void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
                ThemeDatabase_Impl.this.mDatabase = supportSQLiteDatabase;
                ThemeDatabase_Impl.this.internalInitInvalidationTracker(supportSQLiteDatabase);
                if (ThemeDatabase_Impl.this.mCallbacks != null) {
                    int size = ThemeDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) ThemeDatabase_Impl.this.mCallbacks.get(i)).onOpen(supportSQLiteDatabase);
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
                map.put("theme_id", new TableInfo.Column("theme_id", "INTEGER", true, 1, null, 1));
                map.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                map.put("publicity", new TableInfo.Column("publicity", "TEXT", true, 0, null, 1));
                map.put("previews", new TableInfo.Column("previews", "TEXT", false, 0, null, 1));
                map.put("desktop_bg", new TableInfo.Column("desktop_bg", "TEXT", true, 0, null, 1));
                map.put("desktop_bg_zjy", new TableInfo.Column("desktop_bg_zjy", "TEXT", true, 0, null, 1));
                map.put("user_center_bg", new TableInfo.Column("user_center_bg", "TEXT", true, 0, null, 1));
                map.put("universal_bg", new TableInfo.Column("universal_bg", "TEXT", true, 0, null, 1));
                map.put("using", new TableInfo.Column("using", "INTEGER", true, 0, null, 1));
                map.put("appIcons", new TableInfo.Column("appIcons", "TEXT", false, 0, null, 1));
                TableInfo tableInfo = new TableInfo("theme_detail", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "theme_detail");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "theme_detail(com.xuehai.launcher.db.room.entities.ThemeDetail).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(8);
                map2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                map2.put("package_name", new TableInfo.Column("package_name", "TEXT", true, 0, null, 1));
                map2.put("theme_id", new TableInfo.Column("theme_id", "INTEGER", true, 0, null, 1));
                map2.put("app_name", new TableInfo.Column("app_name", "TEXT", true, 0, null, 1));
                map2.put("display_size", new TableInfo.Column("display_size", "INTEGER", true, 0, null, 1));
                map2.put("beautify_icon", new TableInfo.Column("beautify_icon", "TEXT", true, 0, null, 1));
                map2.put("font_color", new TableInfo.Column("font_color", "TEXT", true, 0, null, 1));
                map2.put("background_color", new TableInfo.Column("background_color", "TEXT", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("theme_app", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "theme_app");
                if (tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(true, null);
                }
                return new RoomOpenHelper.ValidationResult(false, "theme_app(com.xuehai.launcher.db.room.entities.ThemeApp).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
            }
        }, "dc50efbb89666d5f7d06016350acd680", "695fe0055795e91b97cbcd7817a09f71")).build());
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
        map.put(ThemeDao.class, ThemeDao_Impl.getRequiredConverters());
        return map;
    }

    @Override
    public ThemeDao themeDao() {
        ThemeDao themeDao;
        if (this._themeDao != null) {
            return this._themeDao;
        }
        synchronized (this) {
            if (this._themeDao == null) {
                this._themeDao = new ThemeDao_Impl(this);
            }
            themeDao = this._themeDao;
        }
        return themeDao;
    }
}
